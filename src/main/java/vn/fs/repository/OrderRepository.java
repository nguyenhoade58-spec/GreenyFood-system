package vn.fs.repository;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import vn.fs.entities.Order;

/**
 * @author DongTHD
 *
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	/*
	 * @Query(value = "select * from orders where user_id = ?1", nativeQuery = true)
	 * List<Order> findOrderByUserId(Long id);
	 */
	
	/*
	 * @Query(value = "SELECT * FROM orders WHERE user_id = ?1", nativeQuery = true)
	 * List<Order> findByUserId(Long userId);
	 */
	
	
	@Query(value = "SELECT * FROM orders WHERE user_id = :userId",
		       countQuery = "SELECT COUNT(*) FROM orders WHERE user_id = :userId",
		       nativeQuery = true)
		Page<Order> findOrderByUserId(@Param("userId") Long userId, org.springframework.data.domain.Pageable pageable);
	
}
