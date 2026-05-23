@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product addProduct(ProductForm form) {
        Product p = new Product();
        p.setCode(form.getCode());
        p.setName(form.getName());
        p.setPrice(form.getPrice());
        return productRepository.save(p);
    }
}