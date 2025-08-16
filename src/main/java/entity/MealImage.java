// Entity
package entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "meal_images")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class MealImage {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 업로드 당시 원본 파일명
    @Column(nullable = false)
    private String originalFileName;

    // 실제 저장된 고유 파일명 (충돌 방지용 UUID 등)
    @Column(nullable = false, unique = true)
    private String storedFileName;

    // ✅ 체크리스트: "이미지 파일 경로를 데이터베이스에 저장"
    // 서버 로컬 경로(또는 S3 URL 등)를 DB에 저장
    @Column(nullable = false, length = 1024)
    private String storedPath;

    private String uploader;

    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}

