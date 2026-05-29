package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.CategoryDTO;
import utils.DBUtils;

public class CategoryDAO {

    public List<CategoryDTO> getAllActiveCategories() throws Exception {
        List<CategoryDTO> list = new ArrayList<>();

        String sql = "SELECT category_id, category_name, description, status "
                   + "FROM Categories "
                   + "WHERE status = 'ACTIVE' "
                   + "ORDER BY category_name";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new CategoryDTO(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getString("description"),
                        rs.getString("status")
                ));
            }
        }

        return list;
    }
}