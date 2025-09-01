package ra.session07.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.session07.model.dto.productDto.requestDto.ProductCreateRequest;
import ra.session07.model.dto.productDto.requestDto.ProductUpdateRequest;
import ra.session07.model.dto.productDto.responseDto.ProductResponse;
import ra.session07.model.entity.Product;
import ra.session07.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    //GET /products: Lấy danh sách sản phẩm.
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    //POST /products/add: Thêm sản phẩm mới.
    @PostMapping("/add")
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductCreateRequest request) {
        Product product = productService.createProduct(request);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
    }

    //PUT /products/edit/{id}: Cập nhật thông tin sản phẩm.
    @PutMapping("/edit/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody ProductUpdateRequest request) {
        Product product = productService.updateProduct(request, id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }

    //DELETE /products/delete/{id}: Xóa sản phẩm.
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        boolean result = productService.deleteProduct(id);
        if (result) {
            return new ResponseEntity<>(HttpStatus.OK);
        }else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
