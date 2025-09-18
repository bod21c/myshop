package net.musecom.myshop.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;
import net.musecom.myshop.dto.AddressDto;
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
		request.getSession();
		//CsrfToken csrfToken = (CsrfToken) request.getAttribute(CsrfToken.class.getName());
		//model.addAttribute("_csrf", csrfToken);
		//System.out.println(csrfToken.getParameterName() + ", " + csrfToken.getToken());
		return "join";
	}
	
	@PostMapping("/join")
	@Transactional
	public String joinOk(
			@ModelAttribute("user") UsersDto user, 
			HttpServletRequest request,
			RedirectAttributes rs, 
			Model model) {
		
		try {
			
			//비밀번호 인코딩
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			
			//포인터 적용 (추후 관리자 모드에서 포인트 가져와야 함)
			if(user.getCurrentPoints()==null) user.setCurrentPoints(3000);
			
			//유저 저장
			long userId = usersService.create(user);
			//System.out.println("아이디 : " + userId);
			//주소 등록할지 결정을 위해 체크박스 확인
			String useAddress = request.getParameter("useAddress");
	        boolean addAddress = "ok".equalsIgnoreCase(useAddress);
            //System.out.println("useAddress :" + useAddress );
            
		    if(addAddress) {
		       AddressDto adto = new AddressDto();
		       adto.setAddress1(request.getParameter("address1"));
		       adto.setAddress2(request.getParameter("address2"));
		       adto.setZipcode(request.getParameter("zipcode"));
		       adto.setRecipientName(request.getParameter("recipient_name"));
		       adto.setRecipientPhone(request.getParameter("recipient_phone"));
		       adto.setIsDefault("on".equalsIgnoreCase(request.getParameter("is_default")) ? 1: 0);     
		       adto.setUserId(userId);
               //System.out.println(adto.toString());
		       usersService.createAddress(adto);
		    }
		    
		    return "redirect:/login?joined";
		    
		}catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("error", "회원가입실패" + e.getMessage());
			return "join";
		}
	}
	
	@GetMapping("/login")
	public String loginForm(HttpServletRequest request, Model model) {
		request.getSession();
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
