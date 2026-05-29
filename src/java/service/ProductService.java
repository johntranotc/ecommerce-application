package service;

import dao.ProductDAO;
import java.util.List;
import model.ProductDTO;

public class ProductService {

    private final ProductDAO productDAO = new ProductDAO();

    public List<ProductDTO> getAllActiveProducts() throws Exception {
        return productDAO.getAllActiveProducts();
    }

    public ProductDTO getProductById(int productId) throws Exception {
        return productDAO.getProductById(productId);
    }

    public List<ProductDTO> searchProducts(String keyword, Double minPrice, Double maxPrice) throws Exception {
        return productDAO.searchProducts(keyword, minPrice, maxPrice);
    }

    public List<ProductDTO> searchProducts(String keyword, Double minPrice, Double maxPrice, String sort) throws Exception {
        return productDAO.searchProducts(keyword, minPrice, maxPrice, sort);
    }
}
