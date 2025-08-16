// Controller
package controller;

import com.glucohealth.image.entity.MealImage;
import com.glucohealth.image.service.ImageUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
public class ImageUploadController {

    private final ImageUploadService imageUploadService;

    @PostMapping("/upload")
    public ResponseEntity<MealImage> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("uploader") String uploader
    ) throws Exception {
        MealImage saved = imageUploadService.uploadImage(file, uploader);
        return ResponseEntity.ok(saved);
    }
}
