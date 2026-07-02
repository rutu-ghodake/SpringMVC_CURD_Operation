package org.techhub.model;

import org.springframework.web.multipart.MultipartFile;

public class MaterialModel {

    private String name;
    private int course;
    private String filename;
    public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public int getSmid() {
		return smid;
	}

	public void setSmid(int smid) {
		this.smid = smid;
	}

	private MultipartFile material;
    private int smid;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public MultipartFile getMaterial() {
        return material;
    }

    public void setMaterial(MultipartFile material) {
        this.material = material;
    }
}