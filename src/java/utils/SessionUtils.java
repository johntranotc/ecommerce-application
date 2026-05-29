package utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import model.UserDTO;

public class SessionUtils {

    public static final String LOGIN_USER = "LOGIN_USER";

    private SessionUtils() {
    }

    public static UserDTO getLoginUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (UserDTO) session.getAttribute(LOGIN_USER);
    }

    public static boolean isLoggedIn(HttpServletRequest request) {
        return getLoginUser(request) != null;
    }

    public static void setLoginUser(HttpServletRequest request, UserDTO user) {
        request.getSession(true).setAttribute(LOGIN_USER, user);
    }

    public static void logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }

    public static boolean isAdmin(HttpServletRequest request) {
        UserDTO user = getLoginUser(request);
        return user != null
                && user.getRoleName() != null
                && "ADMIN".equalsIgnoreCase(user.getRoleName());
    }

    public static boolean isStaff(HttpServletRequest request) {
        UserDTO user = getLoginUser(request);
        return user != null
                && user.getRoleName() != null
                && "STAFF".equalsIgnoreCase(user.getRoleName());
    }
}
