package nxp.auth;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import nxp.core.Role;
import nxp.core.User;

/**
 * The login SYSTEM: validates credentials and returns the User (with a Role).
 * Student and teacher accounts are kept in SEPARATE lists, and every account keeps its
 * username (email) and password as separate fields. Swap the maps for a database later.
 */
public final class AuthService {
    private AuthService() {}

    /** One login: the password is stored apart from the username (the map key) and from the profile (User). */
    private record Account(String password, User user) {}

    // STUDENT accounts: username (email, lower-case) -> account
    private static final Map<String, Account> STUDENT_ACCOUNTS = Map.of(
        "mariomimay12@gmail.com", new Account("mario123",
            new User("mariomimay12@gmail.com", "Mario A. Mimay", Role.STUDENT)));

    // TEACHER accounts: username (email, lower-case) -> account
    private static final Map<String, Account> TEACHER_ACCOUNTS = Map.of(
        "teacher@gmail.com", new Account("teacher123",
            new User("teacher@gmail.com", "Ronalyn Furio", Role.TEACHER)));

    // Add ADMIN_ACCOUNTS here (Role.ADMIN) when that portal exists.
    private static final List<Map<String, Account>> ALL_ACCOUNTS = List.of(STUDENT_ACCOUNTS, TEACHER_ACCOUNTS);

    public static boolean isValidEmail(String e) { return e.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$"); }

    public static Optional<User> authenticate(String email, String password) {
        String username = email.trim().toLowerCase();
        for (Map<String, Account> accounts : ALL_ACCOUNTS) {
            Account a = accounts.get(username);
            if (a != null && a.password().equals(password)) return Optional.of(a.user());
        }
        return Optional.empty();
    }
}
