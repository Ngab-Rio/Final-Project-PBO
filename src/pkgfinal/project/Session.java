package pkgfinal.project;

import pkgfinal.project.model.Pengguna;

/**
 * Menyimpan data pengguna yang sedang login selama aplikasi berjalan.
 */
public final class Session {

    private static Pengguna currentUser;

    private Session() {
    }

    public static void login(Pengguna user) {
        currentUser = user;
    }

    public static Pengguna getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static boolean isAdmin() {
        return currentUser != null && "Admin".equals(currentUser.getRole());
    }

    public static void logout() {
        currentUser = null;
    }
}
