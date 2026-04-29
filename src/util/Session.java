package util;

/**
 * Stores the currently logged-in user's data for the duration of the session.
 * Set fields after a successful login; call clear() on logout.
 */
public class Session {

    public static int    userId   = -1;
    public static String fullName = "";
    public static String email    = "";
    public static String role     = "";

    public static void clear() {
        userId   = -1;
        fullName = "";
        email    = "";
        role     = "";
    }

    public static boolean isLoggedIn() {
        return userId != -1;
    }
}