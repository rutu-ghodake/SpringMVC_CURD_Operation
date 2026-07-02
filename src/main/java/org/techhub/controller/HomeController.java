package org.techhub.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.techhub.model.Login;

@Controller
public class HomeController
{     @RequestMapping(value="/",method=RequestMethod.GET)
	  public String homePage()
	  {
		  return "home";
	  }
	 @RequestMapping(value="/validate",method=RequestMethod.POST)
	public String validateUser(Login login, Map<String,String> map )
	{
		   if(login.getUsername().equals("admin") && login.getPassword().equals("admin"))
		   {
			   map.put("msg","Welcome Admin");
			   return "admindashboard";
		   }
		   else
		{
			   map.put("msg","invalid username and password");
			return "home";
		}
	}
	 @GetMapping("/addNewCourse")
	 public String addNewCourse()
	 {
		 return "addcourse";
	 }

}
