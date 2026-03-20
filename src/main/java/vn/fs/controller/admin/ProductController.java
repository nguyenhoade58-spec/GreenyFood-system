package vn.fs.controller.admin;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import vn.fs.entities.Category;
import vn.fs.entities.Product;
import vn.fs.entities.User;
import vn.fs.repository.CategoryRepository;
import vn.fs.repository.ProductRepository;
import vn.fs.repository.UserRepository;

/**
 * @author DongTHD
 *
 */
@Controller
@RequestMapping("/admin")
public class ProductController {

	@Value("${upload.path}")
	private String pathUploadImage;

	@Autowired
	ProductRepository productRepository;

	@Autowired
	CategoryRepository categoryRepository;

	@Autowired
	UserRepository userRepository;

	@ModelAttribute(value = "user")
	public User user(Model model, Principal principal, User user) {

		if (principal != null) {
			model.addAttribute("user", new User());
			user = userRepository.findByEmail(principal.getName());
			model.addAttribute("user", user);
		}

		return user;
	}

	public ProductController(CategoryRepository categoryRepository, ProductRepository productRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	// hiển thị danh sách sản phẩm - danh sách bảng

	/*
	 * @ModelAttribute("products") public List<Product> showProduct(Model model) {
	 * List<Product> products = productRepository.findAll();
	 * model.addAttribute("products", products);
	 * 
	 * return products; }
	 */
	
	
	/*
	 * @ModelAttribute("products") public List<Product> showProduct(Model model) {
	 * List<Product> products = productRepository.findAll() .stream() .filter(p ->
	 * Boolean.TRUE.equals(p.getStatus())) .toList(); model.addAttribute("products",
	 * products); return products; }
	 */
	
	
	@ModelAttribute("products")
	public List<Product> showProduct(Model model) {
	    List<Product> products = productRepository.findAll();
	    model.addAttribute("products", products);
	    return products;
	}
	
	
// đang chỉnh sửa ở trên 
	/*
	 * @GetMapping(value = "/products") public String products(Model model,
	 * Principal principal) { Product product = new Product();
	 * model.addAttribute("product", product);
	 * 
	 * return "admin/products"; }
	 */
	
	@GetMapping(value = "/products")
	public String products(Model model, Principal principal) {
	    Product product = new Product();
	    model.addAttribute("product", product);
	    return "admin/products";
	}
	
	
	

	// thêm sản phẩm

	@PostMapping(value = "/addProduct")
	public String addProduct(@ModelAttribute("product") Product product, ModelMap model,
			@RequestParam("file") MultipartFile file, HttpServletRequest httpServletRequest) {

		try {

			File convFile = new File(pathUploadImage + "/" + file.getOriginalFilename());
			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
		} catch (IOException e) {

		}

		product.setProductImage(file.getOriginalFilename());
		Product p = productRepository.save(product);
		if (null != p) {
			model.addAttribute("message", "Update success");
			model.addAttribute("product", product);
		} else {
			model.addAttribute("message", "Update failure");
			model.addAttribute("product", product);
		}
		return "redirect:/admin/products";
	}
	


	// hiển thị tùy chọn chọn ở thêm sản phẩm
	@ModelAttribute("categoryList")
	public List<Category> showCategory(Model model) {
		List<Category> categoryList = categoryRepository.findAll();
		model.addAttribute("categoryList", categoryList);

		return categoryList;
	}

	
	
	
	// được update
	
	
	  @GetMapping(value = "/editProduct/{id}") public String
	  editCategory(@PathVariable("id") Long id, ModelMap model) { Product product =
	  productRepository.findById(id).orElse(null);
	  
	  model.addAttribute("product", product);
	  
	  return "admin/editProduct"; }
	 
	
	// cập nhật sản phẩm                      đang chỉnh sửa
	  @PostMapping("/updateProduct")
	  public String updateProduct(@ModelAttribute("product") Product product,
	                              @RequestParam("file") MultipartFile file) {
	      // tìm sản phẩm cũ trong DB
	      Product oldProduct = productRepository.findById(product.getProductId())
	                              .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

	      // cập nhật dữ liệu mới
	      oldProduct.setProductName(product.getProductName());
	      oldProduct.setCategory(product.getCategory());
	      oldProduct.setPrice(product.getPrice());
	      oldProduct.setQuantity(product.getQuantity());
	      oldProduct.setDiscount(product.getDiscount());
	      oldProduct.setEnteredDate(product.getEnteredDate());
	      oldProduct.setDescription(product.getDescription());

	      // nếu có upload ảnh mới thì cập nhật
	      if (file != null && !file.isEmpty()) {
	          try {
	              File convFile = new File(pathUploadImage + "/" + file.getOriginalFilename());
	              file.transferTo(convFile);
	              oldProduct.setProductImage(file.getOriginalFilename());
	          } catch (IOException e) {
	              e.printStackTrace();
	          }
	      }
	      // nếu không upload ảnh mới → giữ ảnh cũ

	      productRepository.save(oldProduct);
	      return "redirect:/admin/products";
	  }
	
	
	

	// xóa sản phẩm
	/*
	 * @GetMapping("/deleteProduct/{id}") public String
	 * delProduct(@PathVariable("id") Long id, Model model) {
	 * productRepository.deleteById(id); model.addAttribute("message",
	 * "Delete successful!");
	 * 
	 * return "redirect:/admin/products"; }
	 */
	
	
	
	// Xóa mềm sản phẩm
	@GetMapping("/deleteProduct/{id}")
	public String delProduct(@PathVariable("id") Long id, Model model) {
	    Product product = productRepository.findById(id).orElse(null);
	    if (product != null) {
	        product.setStatus(false); // ẩn sản phẩm
	        productRepository.save(product);
	    }
	    model.addAttribute("message", "Ẩn sản phẩm thành công!");
	    return "redirect:/admin/products";
	}

	// Khôi phục sản phẩm
	@GetMapping("/restoreProduct/{id}")
	public String restoreProduct(@PathVariable("id") Long id, Model model) {
	    Product product = productRepository.findById(id).orElse(null);
	    if (product != null) {
	        product.setStatus(true); // bán lại
	        productRepository.save(product);
	    }
	    model.addAttribute("message", "Khôi phục sản phẩm thành công!");
	    return "redirect:/admin/products";
	}
	
	
	
	// đang chỉnh sửa

	@InitBinder
	public void initBinder(WebDataBinder binder) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(true);
		binder.registerCustomEditor(Date.class, new CustomDateEditor(sdf, true));
	}

}
