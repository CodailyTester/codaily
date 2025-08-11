package controller;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/validate-email")
    public ResponseEntity<String> validateEmail(@RequestParam String email) {
        userService.validateEmail(email);
        return ResponseEntity.ok("이메일 사용 가능
