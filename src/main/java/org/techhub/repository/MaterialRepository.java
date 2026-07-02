package org.techhub.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.techhub.model.MaterialModel;

@Repository("materialRepo")
public class MaterialRepository {

    @Autowired
    JdbcTemplate template;

    public boolean isSave(MaterialModel model) {

        int value = template.update(
            "INSERT INTO smaterial(topic, filename, cid) VALUES(?,?,?)",
            ps -> {
                ps.setString(1, model.getName());
                ps.setString(2, model.getMaterial().getOriginalFilename());
                ps.setInt(3, model.getCourse());
            });

        return value > 0?true:false;
    }

    public List<MaterialModel> getAllMaterial() {

        return template.query(
                "select * from smaterial",
                (rs, rowNum) -> {

                    MaterialModel model = new MaterialModel();

                    model.setSmid(rs.getInt("smid"));
                    model.setName(rs.getString("topic"));
                    model.setFilename(rs.getString("filename"));
                    model.setCourse(rs.getInt("cid"));

                    return model;
                });
    }

    public boolean deleteMaterial(int smid)
    {
        int value = template.update(
                "delete from smaterial where smid=?",
                smid);

        return value > 0;
    }

    public MaterialModel getMaterialById(int smid)
    {
        return template.queryForObject(
                "select * from smaterial where smid=?",
                (rs,rowNum)->{

                    MaterialModel m = new MaterialModel();

                    m.setSmid(rs.getInt("smid"));
                    m.setName(rs.getString("topic"));
                    m.setFilename(rs.getString("filename"));
                    m.setCourse(rs.getInt("cid"));

                    return m;
                },
                smid);
    }

    public boolean updateMaterial(MaterialModel model)
    {
        int value = template.update(
                "update smaterial set topic=?,cid=? where smid=?",
                model.getName(),
                model.getCourse(),
                model.getSmid());

        return value > 0;
    }
}