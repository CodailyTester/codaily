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

    // 서버 로컬 업로드 디렉토리 (환경변수/설정으로 빼도 됨)
    private static final String UPLOAD_DIR = "uploads";

    // ✅ 체크리스트: "이미지 파일을 서버에 업로드"
    public MealImage upload(MultipartFile file, String uploader) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("빈 파일입니다.");
        }

        // 디렉토리 보장
        Path uploadDir = Paths.get(UPLOAD_DIR);
        Files.createDirectories(uploadDir);

        String original = file.getOriginalFilename() != null ? file.getOriginalFilename() : "unknown";
        String ext = "";
        int dot = original.lastIndexOf('.');
        if (dot > -1) ext = original.substring(dot);
        String stored = UUID.randomUUID().toString().replace("-", "") + ext;

        Path dest = uploadDir.resolve(stored);

        // 실제 파일 저장
        file.transferTo(dest.toFile());

        // ✅ 체크리스트: DB에 저장 경로 기록
        MealImage saved = MealImage.builder()
                .originalFileName(original)
                .storedFileName(stored)
                .storedPath(dest.toAbsolutePath().toString())
                .uploader(uploader)
                .build();

        return repository.save(saved);
    }
}