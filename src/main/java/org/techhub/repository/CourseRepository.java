package org.techhub.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.techhub.model.CourseModel;

@Repository("courseRepo")
public class CourseRepository
{
	@Autowired
	JdbcTemplate template;
	public boolean isAddNewCourse(CourseModel model)
	{
	    int value = template.update(
	        "insert into course(cname) values(?)",
	        new PreparedStatementSetter() {

	            @Override
	            public void setValues(PreparedStatement ps) throws SQLException {

	                ps.setString(1, model.getCourse());
	            }
	        });

		return value>0?true:false;
   }

	public List<CourseModel> getAllCourse()
	{
	 List<CourseModel> list=template.query("select * from course",new RowMapper<CourseModel>() {

		@Override
		public CourseModel mapRow(ResultSet rs, int rowNum) throws SQLException {
			CourseModel model =new CourseModel();
			model.setId(rs.getInt(1));
			model.setCourse(rs.getString(2));
			return model;
		}

	 });
	 return list;
	}

	public boolean isDelete(int courseId)
	{
		int value=template.update("delete from course where cid="+courseId);
		return value>0?true:false;
	}

	public boolean isUpdate(CourseModel model)
	{
	    int value = template.update(
	            "update course set cname=? where cid=?",
	            new PreparedStatementSetter() {

	                @Override
	                public void setValues(PreparedStatement ps) throws SQLException {

	                    ps.setString(1, model.getCourse());
	                    ps.setInt(2, model.getId());

	                }
	            });

	    return value > 0 ? true : false;
	}
}
