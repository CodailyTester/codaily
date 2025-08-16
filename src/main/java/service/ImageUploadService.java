// Service
package service;

import com.glucohealth.image.entity.MealImage;
import com.glucohealth.image.repository.MealImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class ImageUploadService {

    private final MealImageRepository repository;
    private final String uploadDir = "uploads"; // 로컬 저장 경로

    public MealImage uploadImage(MultipartFile file, String uploader) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("파일이 비어있습니다.");
        }

        Files.createDirectories(Paths.get(uploadDir));

        String filePath = uploadDir + File.separator + file.getOriginalFilename();
        Path path = Paths.get(filePath);
        file.transferTo(path.toFile());

        MealImage image = MealImage.builder()
                .fileName(file.getOriginalFilename())
                .fileUrl(path.toAbsolutePath().toString())
                .uploader(uploader)
                .build();

        return repository.save(image);
    }
}
