package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.UserDTO;
import utils.DBUtils;

public class UserDAO {

    public UserDTO login(String email, String password) throws Exception {
        String sql = "SELECT user_id, full_name, email, password_hash, role_name, status "
                   + "FROM Users "
                   + "WHERE email = ? AND password_hash = ? AND status = 'ACTIVE'";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserDTO(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("role_name"),
                            rs.getString("status")
                    );
                }
            }
        }

        return null;
    }
}