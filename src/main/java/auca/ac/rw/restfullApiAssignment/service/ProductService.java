package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;


    public String addNewProduct(Product product) {
        // Check if product with same name already exists
        if (productRepository.existsByName(product.getName())) {
            return "Product with name " + product.getName() + " already exists";
        }
        productRepository.save(product);
        return "Product added successfully";
    }
    public List<Product> searchByCategory(String categoryName){
      if (categoryName == null || categoryName.isEmpty()) {
          return null;
      }
      List<Product> products = productRepository.findByCategory(categoryName);
      return products != null && !products.isEmpty() ? products : null;
    }
    
    public List<Product> searchByPriceAndBrand(Double price, String brand){
      if (price == null || brand == null || brand.isEmpty()) {
          return null;
      }
      List<Product> products = productRepository.findByPriceAndBrand(price, brand);
      return products != null && !products.isEmpty() ? products : null;
    }
  //--------------------------------------------------------
      //select or read all product
      public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    // select or read by id
    public Product getProductById(Long id) {
      Optional<Product> product = productRepository.findById(id);

      return product.orElse(null);
    }
    // update product
    public String updateProduct(Long id, Product updatedProduct) {
      if (id == null || updatedProduct == null) {
          return "Product not found";
      }
      Optional<Product> existingProduct = productRepository.findById(id);
      if (existingProduct.isPresent()) {
          Product product = existingProduct.get();
          product.setName(updatedProduct.getName());
          product.setDescription(updatedProduct.getDescription());
          product.setPrice(updatedProduct.getPrice());
          product.setCategory(updatedProduct.getCategory());
          product.setStockQuantity(updatedProduct.getStockQuantity());
          product.setBrand(updatedProduct.getBrand());
          productRepository.save(product);
          return "Product updated successfully";
      } else {
          return "Product not found";
      }
    }
    
    // delete product
    public String deleteProduct(Long id) {
        if (id == null) {
            return "Product not found";
        }
        Optional<Product> existingProduct = productRepository.findById(id);
        if (existingProduct.isPresent()) {
            productRepository.deleteById(id);
            return "Product deleted successfully";
        } else {
            return "Product not found";
        }
    }
}
