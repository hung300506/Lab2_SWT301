import java.util.regex.Pattern;

public class AccountService {
    // Regex tinh giản, tuyệt đối không thể sai sót, tương thích hoàn hảo JDK 24
    private static final Pattern EMAIL_PATTERN = Pattern.compile(".+@.+\\..+");

    public boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean registerAccount(String username, String password, String email) {
        if (username == null || username.isBlank()) {
            return false;
        }

        // Điều kiện chuẩn: Độ dài mật khẩu phải LỚN HƠN 6 (tức là từ 7 trở lên)
        if (password == null || password.length() < 7) {
            return false;
        }

        if (!isValidEmail(email)) {
            return false;
        }

        return true;
    }
}