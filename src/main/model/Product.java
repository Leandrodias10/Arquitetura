//model/Product.java
public class Product {
    private Long id;;
    private String name;

    // Construtor vazio (obrigatorio para sedderialização)
    public Product() {}

    // Construtor de campos
    public Product(long id , String name) {
        this.id = id;
        this.name = name;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; } 
    public String getName() { return name; }
    public void setname(String name) {this.name = name }
    
}