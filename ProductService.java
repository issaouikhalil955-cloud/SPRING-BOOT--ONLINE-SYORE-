public interface ProductService {
    Product addProduct(ProductForm productForm);

    List<Product> getAllProducts();
}