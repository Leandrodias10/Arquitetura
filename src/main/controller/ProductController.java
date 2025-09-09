// controller/Productcontroller.java
import com.exemplo.demo.model.Product;
import com.exemplo.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // GET: http://localhost;8080/api/products
    @GetMapping
    public List<product> getALLProducts() {
        return productService.getALLProducts();
    }

    // POST: http://localhost;8080/api/products
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);

    }
}