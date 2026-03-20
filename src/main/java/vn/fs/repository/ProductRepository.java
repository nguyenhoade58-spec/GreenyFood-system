package vn.fs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import vn.fs.entities.Product;

/**
 * @author DongTHD
 *
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	/*
	 * // List product by category
	 * 
	 * @Query(value = "SELECT * FROM products WHERE category_id = ?", nativeQuery =
	 * true) public List<Product> listProductByCategory(Long categoryId);
	 * 
	 * // Top 10 product by category
	 * 
	 * @Query(value = "SELECT * FROM products AS b WHERE b.category_id = ?;",
	 * nativeQuery = true) List<Product> listProductByCategory10(Long categoryId);
	 * 
	 * // List product new
	 * 
	 * @Query(value = "SELECT * FROM products ORDER BY entered_date DESC limit 20;",
	 * nativeQuery = true) public List<Product> listProductNew20();
	 * 
	 * // Search Product
	 * 
	 * @Query(value = "SELECT * FROM products WHERE product_name LIKE %?1%" ,
	 * nativeQuery = true) public List<Product> searchProduct(String productName);
	 * 
	 * // count quantity by product
	 * 
	 * @Query(value = "SELECT c.category_id,c.category_name,\r\n" +
	 * "COUNT(*) AS SoLuong\r\n" + "FROM products p\r\n" +
	 * "JOIN categories c ON p.category_id = c.category_id\r\n" +
	 * "GROUP BY c.category_name;" , nativeQuery = true) List<Object[]>
	 * listCategoryByProductName();
	 * 
	 * // Top 20 product best sale
	 * 
	 * @Query(value = "SELECT p.product_id,\r\n" + "COUNT(*) AS SoLuong\r\n" +
	 * "FROM order_details p\r\n" +
	 * "JOIN products c ON p.product_id = c.product_id\r\n" +
	 * "GROUP BY p.product_id\r\n" + "ORDER by SoLuong DESC limit 20;", nativeQuery
	 * = true) public List<Object[]> bestSaleProduct20();
	 * 
	 * @Query(value = "select * from products o where product_id in :ids",
	 * nativeQuery = true) List<Product> findByInventoryIds(@Param("ids")
	 * List<Integer> listProductId);
	 */
	
	
	// đang chỉnh sửa 
	/*
	 * // List product by category
	 * 
	 * @Query(value = "SELECT * FROM products WHERE category_id = ?1", nativeQuery =
	 * true) List<Product> listProductByCategory(Long categoryId);
	 * 
	 * // Top 10 product by category
	 * 
	 * @Query(value = "SELECT TOP 10 * FROM products WHERE category_id = ?1",
	 * nativeQuery = true) List<Product> listProductByCategory10(Long categoryId);
	 * 
	 * // List 20 newest products
	 * 
	 * @Query(value = "SELECT TOP 20 * FROM products ORDER BY entered_date DESC",
	 * nativeQuery = true) List<Product> listProductNew20();
	 * 
	 * // Search Product
	 * 
	 * @Query(value =
	 * "SELECT * FROM products WHERE product_name LIKE %:productName%", nativeQuery
	 * = true) List<Product> searchProduct(@Param("productName") String
	 * productName);
	 */
	
	
	
	
	
	
	
	
	
	
	// List product by category (chỉ lấy sản phẩm đang bán)
	@Query(value = "SELECT * FROM products WHERE category_id = ?1 AND status = 1", nativeQuery = true)
	List<Product> listProductByCategory(Long categoryId);

	// Top 10 product by category
	@Query(value = "SELECT TOP 10 * FROM products WHERE category_id = ?1 AND status = 1", nativeQuery = true)
	List<Product> listProductByCategory10(Long categoryId);

	// List 20 newest products
	@Query(value = "SELECT TOP 20 * FROM products WHERE status = 1 ORDER BY entered_date DESC", nativeQuery = true)
	List<Product> listProductNew20();

	// Search Product
	@Query(value = "SELECT * FROM products WHERE product_name LIKE %:productName% AND status = 1", nativeQuery = true)
	List<Product> searchProduct(@Param("productName") String productName);
	
	
	
	// đang chỉnh sửa
    
    // Count quantity by product category
    @Query(value = "SELECT c.category_id, c.category_name, COUNT(*) AS SoLuong " +
                   "FROM products p " +
                   "JOIN categories c ON p.category_id = c.category_id " +
                   "GROUP BY c.category_id, c.category_name", nativeQuery = true)
    List<Object[]> listCategoryByProductName();
    
    // Top 20 best sale products
    @Query(value = "SELECT TOP 20 p.product_id, COUNT(*) AS SoLuong " +
                   "FROM order_details p " +
                   "JOIN products c ON p.product_id = c.product_id " +
                   "GROUP BY p.product_id " +
                   "ORDER BY SoLuong DESC", nativeQuery = true)
    List<Object[]> bestSaleProduct20();
    
    // Find products by list of IDs
    @Query(value = "SELECT * FROM products WHERE product_id IN (:ids)", nativeQuery = true)
    List<Product> findByInventoryIds(@Param("ids") List<Long> listProductId);
	
	
	

}
