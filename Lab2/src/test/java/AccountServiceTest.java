import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

// Import static bắt buộc để nhận diện assertTrue, assertFalse, assertEquals
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Comprehensive AccountService Test Suite")
class AccountServiceTest {

    private AccountService service;

    @BeforeEach
    void setup() {
        // Khởi tạo đối tượng trực tiếp từ Default Package
        service = new AccountService();
    }

    @ParameterizedTest(name = "Valid Case {index}: Email = \"{0}\"")
    @ValueSource(strings = {
            "john@example.com",
            "alice.b@mail.co.uk",
            "carol_99@domain.io"
    })
    void isValidEmail_ValidEmails_ReturnsTrue(String email) {
        boolean result = service.isValidEmail(email);
        assertTrue(result, "Cấu trúc email hợp lệ bắt buộc phải trả về true");
    }

    @ParameterizedTest(name = "Invalid Case {index}: Email = \"{0}\"")
    @CsvSource(value = {
            "bobmail.com",
            "missing@dot",
            "'@nodomain.com'",
            "'   '",             // Bọc nháy đơn bảo toàn khoảng trắng tốt cho JDK 24
            "NULL"
    }, nullValues = "NULL")
    void isValidEmail_InvalidEmails_ReturnsFalse(String email) {
        boolean result = service.isValidEmail(email);
        assertFalse(result, "Email sai định dạng, trống hoặc null phải bị từ chối (false)");
    }

    @ParameterizedTest(name = "CSV Row {index}: User=\"{0}\", Email=\"{2}\" -> Expected={3}")
    @CsvFileSource(resources = "/test-data.csv", numLinesToSkip = 1)
    void registerAccount_FromCsvFileDataset(String username, String password, String email, boolean expected) {
        boolean actual = service.registerAccount(username, password, email);
        assertEquals(expected, actual,
                () -> String.format("Bộ dữ liệu thử nghiệm (%s, %s, %s) không khớp kỳ vọng: %b",
                        username, password, email, expected));
    }

    @Test
    @DisplayName("Edge Case: Mật khẩu dài đúng 6 ký tự -> false")
    void registerAccount_PasswordLengthExactlySix_ReturnsFalse() {
        String username = "bob_edge";
        String password = "abcdef";
        String email = "bob.edge@mail.com";

        boolean actual = service.registerAccount(username, password, email);
        assertFalse(actual, "Độ dài mật khẩu bằng 6 không thỏa mãn điều kiện lớn hơn 6.");
    }

    @Test
    @DisplayName("Edge Case: Mật khẩu dài đúng 7 ký tự -> true")
    void registerAccount_PasswordLengthExactlySeven_ReturnsTrue() {
        String username = "bob_edge";
        String password = "abcdefg";
        String email = "bob.edge@mail.com";

        boolean actual = service.registerAccount(username, password, email);
        assertTrue(actual, "Mật khẩu dài 7 ký tự đã thỏa mãn điều kiện đầu vào.");
    }

    @Test
    @DisplayName("Null Safety Case: Toàn bộ dữ liệu null -> false")
    void registerAccount_AllParametersNullReferences_ReturnsFalse() {
        boolean actual = service.registerAccount(null, null, null);
        assertFalse(actual, "Hệ thống phải xử lý an toàn khi gặp dữ liệu rỗng (null).");
    }
}