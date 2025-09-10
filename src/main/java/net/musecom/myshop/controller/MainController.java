package net.musecom.myshop.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.UsersDto;
import net.musecom.myshop.service.UsersService;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class MainController {

	private final UsersService usersService;
	private final PasswordEncoder passwordEncoder;
	
	@GetMapping({"", "/"})
    public String home(Model model) {
    	model.addAttribute("msg", "스프링에서 thymeleaf를 사용");
    	return "index";
    }

	@GetMapping("/join")
	public String joinForm(HttpServletRequest request, Model model) {
		CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
		model.addAttribute("_csrf", csrfToken);
		//System.out.println(csrfToken.getParameterName() + ", " + csrfToken.getToken());
		return "join";
	}
	
	@PostMapping("/join")
	@Transactional
	public String joinOk(@ModelAttribute("user") UsersDto user, RedirectAttributes rs) {
		
		//비밀번호 해시
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		//기본 포인트 
		if(user.getCurrentPoints() == null) {
		   user.setCurrentPoints(10);
		}
		
		usersService.create(user);
		
		return "redirect:/";
	}
	
	@GetMapping("/login")
	public String loginForm(Model model) {
		return "login";
	}
	
	@GetMapping("/cart")
	public String cartList(Model model) {
		return "cart/index";
	}
	
	@GetMapping("/order")
	public String orderForm(Model model) {
		return "order/index";
	}
	
	@GetMapping("/review")
	public String reviewForm(Model model) {
		return "review/index";
	}
}
