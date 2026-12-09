package fr.fms.shopmvc.dao;

import fr.fms.shopmvc.entities.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category getCategoryById(long categoryId);

    Category getCategoryByName(String name);

    List<Category> findByOrderByName();

    List<Category> findByOrderByNameDesc();

    @Transactional
    @Modifying
    @Query("DELETE FROM Article A WHERE A.category.id = :id")
    void deleteCategoryById(@Param("id") Long id);
}
