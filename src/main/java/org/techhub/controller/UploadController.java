package org.techhub.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.techhub.model.CourseModel;
import org.techhub.model.MaterialModel;
import org.techhub.service.CourseService;
import org.techhub.service.StudyMaterialService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("upload")
public class UploadController {

    @Autowired
    CourseService courseService;

    @Autowired
    StudyMaterialService materialService;

    @RequestMapping("/material")
    public String uploadMaterial(Map<String, List<CourseModel>> map) {
        List<CourseModel> list = courseService.getAllCourses();
        map.put("clist", list);
        return "uploadmaterial";
    }

    @PostMapping("/savematerial")
    public String saveMaterial(MaterialModel model,
                               Map<String,String> map) {

        MultipartFile fileData = model.getMaterial();

        try {

            String uploadPath =
                "C:\\Users\\rutuj\\Downloads\\MVCCurdApp\\MVCCurdApp\\src\\main\\webapp\\studymaterial";

            File folder = new File(uploadPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = fileData.getOriginalFilename();

            File destination =
                new File(folder, fileName);

            fileData.transferTo(destination);

            boolean status = materialService.isSave(model);

            if(status) {
                map.put("msg",
                    "File Uploaded and Saved Successfully");
            }
            else {
                map.put("msg",
                    "File Uploaded but Database Save Failed");
            }

        } catch(Exception e) {
            e.printStackTrace();
            map.put("msg", e.getMessage());
        }

        return "uploadmaterial";
    }
    @GetMapping("/viewmaterial")
    public String viewMaterial(Map<String,Object> map) {

        List<MaterialModel> list =
                materialService.getAllMaterial();

        map.put("mlist", list);

        return "viewmaterial";
    }

    @RequestMapping("/download")
    public void downloadFile(@RequestParam("fileName") String fileName,
                             HttpServletResponse response) throws IOException {

        String path =
        		"C:\\Users\\rutuj\\Downloads\\MVCCurdApp\\MVCCurdApp\\src\\main\\webapp\\studymaterial";

        File file = new File(path, fileName);

        response.setContentType("application/octet-stream");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=\"" + file.getName() + "\"");

        FileInputStream fin = new FileInputStream(file);

        byte[] buffer = new byte[4096];
        int bytesRead;

        while ((bytesRead = fin.read(buffer)) != -1) {
            response.getOutputStream().write(buffer, 0, bytesRead);
        }

        fin.close();
    }

    @RequestMapping("/deletematerial")
    public String deleteMaterial(@RequestParam("smid") int smid)
    {
        materialService.deleteMaterial(smid);

        return "redirect:/upload/viewmaterial";
    }

    @PostMapping("/updatematerial")
    public String updateMaterial(MaterialModel model)
    {
        System.out.println("SMID = " + model.getSmid());
        System.out.println("TOPIC = " + model.getName());
        System.out.println("COURSE ID = " + model.getCourse());

        materialService.updateMaterial(model);

        return "redirect:/upload/viewmaterial";
    }
    @RequestMapping("/editmaterial")
    public String editMaterial(
            @RequestParam("smid") int smid,
            Map<String,Object> map)
    {
        MaterialModel model = materialService.getMaterialById(smid);

        List<CourseModel> list = courseService.getAllCourses();

        map.put("material", model);
        map.put("clist", list);

        return "editmaterial";
    }

}
