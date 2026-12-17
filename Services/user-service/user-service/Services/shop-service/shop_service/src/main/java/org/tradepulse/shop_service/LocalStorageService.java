package org.tradepulse.shop_service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class LocalStorageService implements StorageService {

    @Override
    public String upload(MultipartFile file) {

        // Temporary implementation
        return "/uploads/" + file.getOriginalFilename();

    }

}
