package org.tradepulse.shop_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(
        name = "storage-service",
        configuration = FeignConfig.class
)
public interface StorageServiceClient {

    @PostMapping(
            value="/api/v1/storage/upload",
            consumes="multipart/form-data"
    )
    FileUploadResponse upload(
            @RequestPart MultipartFile file
    );

}
