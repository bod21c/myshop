package net.musecom.myshop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig extends WebSecurityConfigurerAdapter {
  
   private final UserDetailsService customUserDetailsService;	
	
   /** 정적 리소스 보안필터에서 제외 시킴 */
   @Override
   public void configure(WebSecurity web){
	   web.ignoring().antMatchers(
		  "/res/**", "/css/**", "/js/**", "images/**"	   
	   );
   }
   
   /** 경로별 접근 **/
   @Override
   public void configure(HttpSecurity http) throws Exception {
	   http
	     .authorizeRequests()
	        .antMatchers("/admin/**").hasRole("ADMIN")
	        .antMatchers("/order/**", "/wish/**", "/review/**").hasAnyRole("USER","ADMIN")
	        .anyRequest().permitAll()
	     .and()
	     .formLogin()
	        .loginPage("/login")
	        .loginProcessingUrl("/login")
	        .usernameParameter("username")
	        .passwordParameter("password")
	        .defaultSuccessUrl("/", true)
	        .failureUrl("/login?error")
	        .permitAll()
	     .and()
	     .logout() 
	        .logoutUrl("/logout")
	        .logoutSuccessUrl("/login?logout")
	        .invalidateHttpSession(true)
	        .deleteCookies("JESSIONID")
	        .permitAll()
	     .and()
	     .csrf();
   }
   
   /** 패스워드 인코더 연결 **/
   @Override
   protected void configure(AuthenticationManagerBuilder auth) {
	   auth.authenticationProvider(daoAuthenticationProvider());
   }
   
   @Bean
   public PasswordEncoder passwordEncoder() {
	   return new BCryptPasswordEncoder();
   }
   
   @Bean
   public DaoAuthenticationProvider daoAuthenticationProvider() {
      DaoAuthenticationProvider p = new DaoAuthenticationProvider();
      p.setUserDetailsService(customUserDetailsService);
      p.setPasswordEncoder(passwordEncoder());
      return p;
   }
}
