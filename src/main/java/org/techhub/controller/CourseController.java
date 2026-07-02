package org.techhub.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;
import org.techhub.model.CourseModel;
import org.techhub.service.CourseService;

@Controller
@RequestMapping("course")
public class CourseController {
	@Autowired
	CourseService courseService;
      @GetMapping("/save")
      public String save(CourseModel model,Map<String,String>map)
      {
          boolean result=courseService.isAddNewCourse(model);
    	   if(result)
    	   {
    		   map.put("msg","Course save sucessfully ");
    	   }
    	   else
    	   {
    		   map.put("msg","Course notsave.......... ");
    	   }
          return "addcourse";
      }
      @GetMapping("/viewcourse")
      public String viewCourses(Map<String,List<CourseModel>> map)
      {
    	  List<CourseModel> list=courseService.GetAllCourses();
    	  map.put("clist", list);
    	  return "viewcourse";
      }

      @GetMapping("/deletecourse")
      public RedirectView viewCourse(@RequestParam("cid") Integer id)
      {
    	  boolean result=courseService.isDelete(id);
    	  RedirectView rv=new RedirectView();
    	  rv.setUrl("viewcourse");
    	  return rv;

      }
      @GetMapping("/updcourse")
      public String updateCourse(@RequestParam("cid") Integer cid,@RequestParam("name") String name,Map<String, String> map )
      {
    	  map.put("cid",""+cid);
    	  map.put("name",name);
    	  return "updatecourse";
      }
      @GetMapping("/finalupdate")
      public RedirectView finalUpdate(CourseModel model )
      {
    	  courseService.isUpdate(model);

    	    RedirectView rv = new RedirectView();
    	    rv.setUrl("viewcourse");

    	    return rv;
      }
}
