package org.techhub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.techhub.model.CourseModel;
import org.techhub.repository.CourseRepository;
@Service("courseService")
public class CourseService {
    @Autowired
    CourseRepository courseRepo;
    public boolean isAddNewCourse(CourseModel model)
    {
    	return courseRepo.isAddNewCourse(model);
    }
    public List<CourseModel>GetAllCourses()
    {
    	return courseRepo.getAllCourse();
    }
    public boolean isDelete(int courseId)
    {
    	return courseRepo.isDelete(courseId);
    }
    public boolean isUpdate(CourseModel model )
    {
    	return courseRepo.isUpdate(model);
    }

    public List<CourseModel> getAllCourses()
    {
        return courseRepo.getAllCourse();
    }
}
