package com.carplatform.repository;

import com.carplatform.model.Car;
import com.carplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

List<Car> findByOwner(User owner);

List<Car> findBySoldFalse();

List<Car> findByBrandIgnoreCaseAndSoldFalse(String brand);

@Query("SELECT c FROM Car c WHERE c.sold = false " +
        "AND (:minPrice IS NULL OR c.price >= :minPrice) " +
        "AND (:maxPrice IS NULL OR c.price <= :maxPrice) " +
        "AND (:brand IS NULL OR LOWER(c.brand) LIKE LOWER(CONCAT('%', :brand, '%'))) " +
        "AND (:productionYear IS NULL OR c.productionYear = :productionYear) " +
        "ORDER BY c.createdAt DESC")
List<Car> searchCars(@Param("brand") String brand,
                      @Param("minPrice") Double minPrice,
                      @Param("maxPrice") Double maxPrice,
                      @Param("productionYear") Integer productionYear);
}