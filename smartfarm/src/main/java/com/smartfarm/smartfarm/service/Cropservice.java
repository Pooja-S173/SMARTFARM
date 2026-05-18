package com.smartfarm.smartfarm.service;

//package com.smartfarm.smartfarm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.smartfarm.smartfarm.repository.CropRepo;
import com.smartfarm.smartfarm.entity.Crop;
import java.util.List;

@Service
public class Cropservice {

    @Autowired
    private CropRepo cropRepository;

    public Crop saveCrop(Crop crop) {
        return cropRepository.save(crop);
    }

    public List<Crop> getAllCrops() {
        return cropRepository.findAll();
    }
}
