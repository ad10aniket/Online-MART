package eCommerse.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import eCommerse.entity.Product;
import eCommerse.request.GetProductsReqDTO;
import eCommerse.service.ProductsService;

@RestController
public class ProductController {

	@Autowired
	ProductsService productsService;

	@PostMapping(value = "/products", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

<<<<<<< Updated upstream
	public ResponseEntity<Product> addProduct(@RequestPart("product") GetProductsReqDTO getProductsReqDTO,
			@RequestPart("image") MultipartFile imageFile) throws IOException {
=======
    @PostMapping("/createProducts")
    public Product create(@RequestBody Product product) {
        System.out.println("Calling creating product method!!!!");
        return service.createProduct(product);
    }

    @GetMapping("/getProducts/{id}")
    public Product getOne(@PathVariable int id) {
        System.out.println("Calling app products!!!!");
        return service.getProductById(id);
    }

        @GetMapping("/getProducts")
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @PutMapping("/updateProducts/{id}")
    public Product update(@PathVariable int id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }
}
>>>>>>> Stashed changes

		Product savedProduct = productsService.saveProduct(getProductsReqDTO, imageFile);
		return ResponseEntity.ok(savedProduct);
	}
}