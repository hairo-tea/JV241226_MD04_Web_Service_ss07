package ra.session07.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.session07.model.dto.productDto.requestDto.ProductCreateRequest;
import ra.session07.model.dto.productDto.requestDto.ProductUpdateRequest;
import ra.session07.model.dto.productDto.responseDto.ProductResponse;
import ra.session07.model.entity.Product;
import ra.session07.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // thêm,
    public Product createProduct(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setStock(request.getStock());
        try {
            return productRepository.save(product);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //lấy theo id
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // sửa,
    public Product updateProduct(ProductUpdateRequest request, Long id) {
        Product product = getProductById(id);
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setStock(request.getStock());
        try {
            return productRepository.save(product);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // xóa,
    public boolean deleteProduct(Long id) {
        Product product = getProductById(id);
        if (product != null) {
            try {
                productRepository.delete(product);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    // lấy danh sách sản phẩm.
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
}
