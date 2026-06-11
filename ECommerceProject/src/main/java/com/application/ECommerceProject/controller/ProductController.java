package com.application.ECommerceProject.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.application.ECommerceProject.model.Products;
import com.application.ECommerceProject.service.ProductService;

@RestController
@RequestMapping("/api/")
@CrossOrigin
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	// when we want to send the response like 200 or 201-resources added or 202 -accepted etc we can use
	// ResponseEntity<>
	
	@GetMapping("products")
	//public List<Products> getAllProducts() {
	public ResponseEntity<List<Products>> getAllProducts(){
		return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.ACCEPTED);
	}
	
	@GetMapping("product/{id}")
	public ResponseEntity<Products> getProductByID(@PathVariable("id") int id){
		Products product = productService.getProductById(id);
		
		if(product.getId()> 0) {
			return new ResponseEntity<>(product, HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
//	@GetMapping("product/id")
//	public ResponseEntity<Products> getProductById(@PathVariable("id") int id)
	
	// here I want to add image to the product soo
	// here in the below line we actually use @RequestBody but in this method we are sending the image we are using @requestPart
	@PostMapping("product")
	public ResponseEntity<?> addProduct(@RequestPart Products product, @RequestPart MultipartFile imageFile) {
		Products savedProduct = null;
		try {
			savedProduct = productService.addOrUpdateProduct(product, imageFile);
			System.out.println(savedProduct);
			return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
		} catch (IOException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("product/{id}/image")
	public ResponseEntity<?> addProductImage(@PathVariable("id") int productId, @RequestPart MultipartFile imageFile){
		
		try {
	        // Find the product by its ID
	        Products existingProduct = productService.getProductById(productId);
	        
	        if (existingProduct == null) {
	            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
	        }

	        // Update image details
	        existingProduct.setImageName(imageFile.getOriginalFilename());
	        existingProduct.setImageType(imageFile.getContentType());
	        existingProduct.setImageData(imageFile.getBytes());
	        Products updatedProduct = productService.saveProduct(existingProduct);

	        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
	    } catch (IOException e) {
	        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	@PutMapping("product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable("id") int id, @ModelAttribute Products product, @RequestPart MultipartFile imageFile){
		
		Products updateProduct = null;
		try {
			updateProduct = productService.addOrUpdateProduct(product, imageFile);
			return new ResponseEntity<>("Upadted the product!!!", HttpStatus.OK);
		}
		catch(IOException e){
			return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
			
		}
	}
	@DeleteMapping("product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Products product = productService.getProductById(id);
        if (product != null) {
            productService.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Not Found", HttpStatus.NOT_FOUND);
        }
    }
	@GetMapping("products/search")
	public ResponseEntity<List<Products>> searchProducts(@RequestParam String keyword) {
		List<Products> products = productService.searchProducts(keyword);
		System.out.println("searching with :" + keyword);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
}
