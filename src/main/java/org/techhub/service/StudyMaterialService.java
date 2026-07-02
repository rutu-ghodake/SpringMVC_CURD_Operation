package org.techhub.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.techhub.model.MaterialModel;
import org.techhub.repository.MaterialRepository;

@Service("materialService")
public class StudyMaterialService {

    @Autowired
    MaterialRepository materialRepo;

    public boolean isSave(MaterialModel model) {
        return materialRepo.isSave(model);
    }
    public List<MaterialModel> getAllMaterial() {
        return materialRepo.getAllMaterial();
    }
    public boolean deleteMaterial(int smid)
    {
        return materialRepo.deleteMaterial(smid);
    }

    public MaterialModel getMaterialById(int smid)
    {
        return materialRepo.getMaterialById(smid);
    }

    public boolean updateMaterial(MaterialModel model)
    {
        return materialRepo.updateMaterial(model);
    }
}
