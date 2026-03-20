package vn.fs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.fs.entities.OrderDetail;

/**
 * @author DongTHD
 *
 */
@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {

	/*
	 * @Query(value = "select * from order_details where order_id = ?;", nativeQuery
	 * = true) List<OrderDetail> findByOrderId(Long id);
	 * 
	 * // Statistics by product sold
	 * 
	 * @Query(value = "SELECT p.product_name , \r\n" +
	 * "SUM(o.quantity) as quantity ,\r\n" + "SUM(o.quantity * o.price) as sum,\r\n"
	 * + "AVG(o.price) as avg,\r\n" + "Min(o.price) as min, \r\n" +
	 * "max(o.price) as max\r\n" + "FROM order_details o\r\n" +
	 * "INNER JOIN products p ON o.product_id = p.product_id\r\n" +
	 * "GROUP BY p.product_name;", nativeQuery = true) public List<Object[]> repo();
	 * 
	 * // Statistics by category sold
	 * 
	 * @Query(value = "SELECT c.category_name , \r\n" +
	 * "SUM(o.quantity) as quantity ,\r\n" + "SUM(o.quantity * o.price) as sum,\r\n"
	 * + "AVG(o.price) as avg,\r\n" + "Min(o.price) as min,\r\n" +
	 * "max(o.price) as max \r\n" + "FROM order_details o\r\n" +
	 * "INNER JOIN products p ON o.product_id = p.product_id\r\n" +
	 * "INNER JOIN categories c ON p.category_id = c.category_id\r\n" +
	 * "GROUP BY c.category_name;", nativeQuery = true) public List<Object[]>
	 * repoWhereCategory();
	 * 
	 * // Statistics of products sold by year
	 * 
	 * @Query(value = "Select YEAR(od.order_date) ,\r\n" +
	 * "SUM(o.quantity) as quantity ,\r\n" + "SUM(o.quantity * o.price) as sum,\r\n"
	 * + "AVG(o.price) as avg,\r\n" + "Min(o.price) as min,\r\n" +
	 * "max(o.price) as max \r\n" + "FROM order_details o\r\n" +
	 * "INNER JOIN orders od ON o.order_id = od.order_id\r\n" +
	 * "GROUP BY YEAR(od.order_date);", nativeQuery = true) public List<Object[]>
	 * repoWhereYear();
	 * 
	 * // Statistics of products sold by month
	 * 
	 * @Query(value = "Select month(od.order_date) ,\r\n" +
	 * "SUM(o.quantity) as quantity ,\r\n" + "SUM(o.quantity * o.price) as sum,\r\n"
	 * + "AVG(o.price) as avg,\r\n" + "Min(o.price) as min,\r\n" +
	 * "max(o.price) as max\r\n" + "FROM order_details o\r\n" +
	 * "INNER JOIN orders od ON o.order_id = od.order_id\r\n" +
	 * "GROUP BY month(od.order_date);", nativeQuery = true) public List<Object[]>
	 * repoWhereMonth();
	 * 
	 * // Statistics of products sold by quarter
	 * 
	 * @Query(value = "Select QUARTER(od.order_date),\r\n" +
	 * "SUM(o.quantity) as quantity ,\r\n" + "SUM(o.quantity * o.price) as sum,\r\n"
	 * + "AVG(o.price) as avg,\r\n" + "Min(o.price) as min,\r\n" +
	 * "max(o.price) as max\r\n" + "FROM order_details o\r\n" +
	 * "INNER JOIN orders od ON o.order_id = od.order_id\r\n" +
	 * "GROUP By QUARTER(od.order_date);", nativeQuery = true) public List<Object[]>
	 * repoWhereQUARTER();
	 * 
	 * // Statistics by user
	 * 
	 * @Query(value = "SELECT c.user_id,\r\n" + "SUM(o.quantity) as quantity,\r\n" +
	 * "SUM(o.quantity * o.price) as sum,\r\n" + "AVG(o.price) as avg,\r\n" +
	 * "Min(o.price) as min,\r\n" + "max(o.price) as max\r\n" +
	 * "FROM order_details o\r\n" +
	 * "INNER JOIN orders p ON o.order_id = p.order_id\r\n" +
	 * "INNER JOIN user c ON p.user_id = c.user_id\r\n" + "GROUP BY c.user_id;",
	 * nativeQuery = true) public List<Object[]> reportCustommer();
	 */

	
	
	
	
	// Lấy chi tiết đơn hàng theo orderId
    @Query(value = "SELECT * FROM order_details WHERE order_id = ?1", nativeQuery = true)
    List<OrderDetail> findByOrderId(Long id);

    // Thống kê theo sản phẩm
    @Query(value = "SELECT p.product_name, " +
            "SUM(o.quantity) AS quantity, " +
            "SUM(o.quantity * o.price) AS sum, " +
            "AVG(o.price) AS avg, " +
            "MIN(o.price) AS min, " +
            "MAX(o.price) AS max " +
            "FROM order_details o " +
            "INNER JOIN products p ON o.product_id = p.product_id " +
            "GROUP BY p.product_name", nativeQuery = true)
    List<Object[]> repo();

    // Thống kê theo loại sản phẩm
    @Query(value = "SELECT c.category_name, " +
            "SUM(o.quantity) AS quantity, " +
            "SUM(o.quantity * o.price) AS sum, " +
            "AVG(o.price) AS avg, " +
            "MIN(o.price) AS min, " +
            "MAX(o.price) AS max " +
            "FROM order_details o " +
            "INNER JOIN products p ON o.product_id = p.product_id " +
            "INNER JOIN categories c ON p.category_id = c.category_id " +
            "GROUP BY c.category_name", nativeQuery = true)
    List<Object[]> repoWhereCategory();

    // Thống kê theo năm
    @Query(value = "SELECT YEAR(od.order_date), " +
            "SUM(o.quantity) AS quantity, " +
            "SUM(o.quantity * o.price) AS sum, " +
            "AVG(o.price) AS avg, " +
            "MIN(o.price) AS min, " +
            "MAX(o.price) AS max " +
            "FROM order_details o " +
            "INNER JOIN orders od ON o.order_id = od.order_id " +
            "GROUP BY YEAR(od.order_date)", nativeQuery = true)
    List<Object[]> repoWhereYear();

    // Thống kê theo tháng
    @Query(value = "SELECT MONTH(od.order_date), " +
            "SUM(o.quantity) AS quantity, " +
            "SUM(o.quantity * o.price) AS sum, " +
            "AVG(o.price) AS avg, " +
            "MIN(o.price) AS min, " +
            "MAX(o.price) AS max " +
            "FROM order_details o " +
            "INNER JOIN orders od ON o.order_id = od.order_id " +
            "GROUP BY MONTH(od.order_date)", nativeQuery = true)
    List<Object[]> repoWhereMonth();

	
	  // Thống kê theo quý (SQL Server: DATEPART QUARTER)
	  
	  @Query(value = "SELECT DATEPART(QUARTER, od.order_date), " +
	  "SUM(o.quantity) AS quantity, " + "SUM(o.quantity * o.price) AS sum, " +
	  "AVG(o.price) AS avg, " + "MIN(o.price) AS min, " + "MAX(o.price) AS max " +
	  "FROM order_details o " + "INNER JOIN orders od ON o.order_id = od.order_id "
	  + "GROUP BY DATEPART(QUARTER, od.order_date)", nativeQuery = true)
	  List<Object[]> repoWhereQuarter();
	 
    
 // Thống kê sản phẩm bán theo quý
	/*
	 * @Query(value =
	 * "SELECT DATEPART(QUARTER, o.order_date) AS Quarter, SUM(od.quantity) AS TotalSold "
	 * + "FROM order_details od " + "JOIN orders o ON od.order_id = o.order_id " +
	 * "GROUP BY DATEPART(QUARTER, o.order_date)", nativeQuery = true)
	 * List<Object[]> repoWhereQUARTER();
	 */
    
    
    
    

	
	  // Thống kê theo khách hàng
	  
	  @Query(value = "SELECT c.user_id, " + "SUM(o.quantity) AS quantity, " +
	  "SUM(o.quantity * o.price) AS sum, " + "AVG(o.price) AS avg, " +
	  "MIN(o.price) AS min, " + "MAX(o.price) AS max " + "FROM order_details o " +
	  "INNER JOIN orders p ON o.order_id = p.order_id " +
	  "INNER JOIN users c ON p.user_id = c.user_id " + "GROUP BY c.user_id",
	  nativeQuery = true) List<Object[]> reportCustomer();
	 
	
    
    // Thống kê theo khách hàng
	/*
	 * @Query(value =
	 * "SELECT u.user_id, u.fullname, COUNT(o.order_id) AS TotalOrders, SUM(od.quantity) AS TotalProducts "
	 * + "FROM orders o " + "JOIN users u ON o.user_id = u.user_id " +
	 * "JOIN order_details od ON o.order_id = od.order_id " +
	 * "GROUP BY u.user_id, u.fullname", nativeQuery = true) List<Object[]>
	 * reportCustommer();
	 * 
	 */
	
}
