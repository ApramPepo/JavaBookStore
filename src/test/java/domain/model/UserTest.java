package domain.model;

import com.bookstore.javabookstore.domain.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void create_WithValidData_ShouldThisCreateACustomerUser() {
        User user = User.create("john_doe", "johndoe@example.com", "$2a$12$ExampleHash");

        assertNotNull(user.getId());
        assertEquals("john_doe", user.getUsername());
        assertEquals("johndoe@example.com", user.getEmail());
        assertEquals("$2a$12$ExampleHash", user.getPasswordHash());
        assertEquals(User.Role.CUSTOMER, user.getRole());
    }

    @Test
    void promote_toAdmin_WhenCalled_ShouldChangeUsersRoleToAdmin() {
        User user = User.create("john_doe", "johndoe@example.com", "$2a$12$ExampleHash");

        user.promoteToAdmin();
        assertEquals(User.Role.ADMIN, user.getRole());
    }

    @Test
    void creat_shortUserName_ShouldThrowAnExceptionError(){
        assertThrows(IllegalArgumentException.class, () -> {
            User user = User.create("john_doe", "invalid-email-format", "$2a$12$ExampleHash");
        });
    }

    @Test
    void changeEmail_whenCalledShouldThrowAnUnsupportedArgumentError() {
        User user = User.create("john_doe", "johndoe@example.com", "$2a$12$ExampleHash");
        assertThrows(UnsupportedOperationException.class, () -> {
           user.changeEmail("newemail@example.com");
        });
    }
}
