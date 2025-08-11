package service;

@Service
public class UserService {

    // 메모리 저장소 (DB 대신)
    private final List<User> users = new ArrayList<>();

    public void validateEmail(String email) {
        // 1) 이메일 형식 유효성 검사
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("이메일 형식이 올바르지 않습니다.");
        }

        // 2) 이메일 중복 여부 확인
        boolean exists = users.stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(email));

        if (exists) {
            throw new IllegalArgumentException("이미 등록된 이메일입니다.");
        }

        System.out.println("✅ 이메일 검증 통과: " + email);
    }

    // 테스트용: 유저 등록 (DB 없이)
    public void addUser(User user) {
        users.add(user);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
}
