package com.code.service;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.code.dto.ProductDTO;
import com.code.entity.Category;
import com.code.entity.Inventory;
import com.code.entity.Product;
import com.code.repository.CartItemRepository;
import com.code.repository.CategoryRepository;
import com.code.repository.InventoryRepository;
import com.code.repository.OrderItemRepository;
import com.code.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private CartItemRepository cartItemRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    private final String UPLOAD_DIR =
            "C:/product-images/";

    // SAVE PRODUCT
    public void saveProduct(ProductDTO dto)
            throws IOException {

        Product product = new Product();

        product.setName(dto.getName());

        product.setPrice(dto.getPrice());

        Category category =
                categoryRepository.findById(
                        dto.getCategoryId())
                        .orElse(null);

        product.setCategory(category);

        // IMAGE
        if(dto.getImageFile() != null &&
                !dto.getImageFile().isEmpty()) {

            String fileName =
                    UUID.randomUUID()
                            + "_"
                            + dto.getImageFile()
                            .getOriginalFilename();

            File dir = new File(UPLOAD_DIR);

            if(!dir.exists()) {
                dir.mkdirs();
            }

            dto.getImageFile().transferTo(
                    new File(UPLOAD_DIR + fileName));

            product.setImage(fileName);

        } else {

            product.setImage("default.png");
        }

        Product savedProduct =
                productRepository.save(product);

        // CREATE INVENTORY
        Inventory inventory =
                new Inventory();

        inventory.setQuantity(0);

        inventory.setProduct(savedProduct);

        inventoryRepository.save(inventory);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

 // DELETE PRODUCT
    @Transactional
    public void deleteProduct(Long id) {

        Product product =
                productRepository
                        .findById(id)
                        .orElse(null);

        if(product == null) {
            return;
        }

        // DELETE CART ITEMS
        cartItemRepository
                .deleteByProduct(product);

        // DELETE ORDER ITEMS
        orderItemRepository
                .deleteByProduct(product);

        // DELETE INVENTORY
        inventoryRepository
                .deleteByProduct(product);

        // DELETE PRODUCT
        productRepository.delete(product);
    }

    // GET PRODUCT
    public Product getProductById(Long id) {

        return productRepository
                .findById(id)
                .orElse(null);
    }

    // UPDATE PRODUCT
    public void updateProduct(ProductDTO dto)
            throws IOException {

        Product product =
                getProductById(dto.getId());

        if(product == null) {
            return;
        }

        product.setName(dto.getName());

        product.setPrice(dto.getPrice());

        Category category =
                categoryRepository.findById(
                        dto.getCategoryId())
                        .orElse(null);

        product.setCategory(category);

        // UPDATE IMAGE
        if(dto.getImageFile() != null &&
                !dto.getImageFile().isEmpty()) {

            String fileName =
                    UUID.randomUUID()
                            + "_"
                            + dto.getImageFile()
                            .getOriginalFilename();

            File dir = new File(UPLOAD_DIR);

            if(!dir.exists()) {
                dir.mkdirs();
            }

            dto.getImageFile().transferTo(
                    new File(UPLOAD_DIR + fileName));

            product.setImage(fileName);
        }

        productRepository.save(product);
    }
 // GET PRODUCTS BY CATEGORY
    public List<Product> getProductsByCategory(
            Long categoryId) {

        Category category =
                categoryRepository
                .findById(categoryId)
                .orElse(null);

        if(category == null) {

            return getAllProducts();
        }

        return productRepository
                .findByCategory(category);
    }
}