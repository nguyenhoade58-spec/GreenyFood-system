package vn.fs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.fs.entities.Favorite;

/**
 * @author DongTHD
 *
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

	// favorite
//	@Query(value = "SELECT * FROM favorites where product_id  = ? and user_id = ?;", nativeQuery = true)
//	public Favorite selectSaves(Long productId, Long userId);
//
//	@Query(value = "SELECT * FROM favorites where user_id = ?;", nativeQuery = true)
//	public List<Favorite> selectAllSaves(Long userId);
//
//	@Query(value = "SELECT Count(favorite_id)  FROM favorites  where user_id = ?;", nativeQuery = true)
//	public Integer selectCountSave(Long userId);
	
	// Lấy 1 favorite theo productId + userId
    @Query(value = "SELECT * FROM favorites WHERE product_id = ?1 AND user_id = ?2", nativeQuery = true)
    Favorite selectSaves(Long productId, Long userId);

    // Lấy tất cả favorites theo userId
    @Query(value = "SELECT * FROM favorites WHERE user_id = ?1", nativeQuery = true)
    List<Favorite> selectAllSaves(Long userId);

    // Đếm số favorites theo userId
    @Query(value = "SELECT COUNT(favorite_id) FROM favorites WHERE user_id = ?1", nativeQuery = true)
    Integer selectCountSave(Long userId);

}
