package com.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;



@Controller
public class MyController {

	@RequestMapping("/hii")
	public String reqHii() {
		return "bye";
	}
	@RequestMapping("/data")
	public String sendData(Model model) {
		model.addAttribute("name","Raju");
		model.addAttribute("phone", 888);
		return "display.jsp";
		
	}
	public ModelAndView sendData2(ModelAndView mv) {
		mv.addObject("name","Ramu");
		mv.addObject("phone",999);
		mv.setViewName("display.jsp");
		return mv;
	}
	@RequestMapping("/req")
	public ModelAndView register(
			@RequestParam(value = "n") String name,
			@RequestParam(value = "p") String phone,
			@RequestParam(value = "e") String email) {
		ModelAndView mv = new ModelAndView();
		mv.addObject(name);
		mv.addObject(phone);
		mv.addObject(email);
		mv.setViewName("display.jsp");
		return mv;
	}
	@RequestMapping("/req2")
	public ModelAndView register2(@ModelAttribute Student s) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("name",s.getName());
		mv.addObject("phone",s.getPhone());
		mv.addObject("email",s.getEmail());
		mv.setViewName("display.jsp");
		return mv;
	}
}
