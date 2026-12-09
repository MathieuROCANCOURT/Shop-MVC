package fr.fms.shopmvc.dao;

import fr.fms.shopmvc.entities.Article;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Article findById(long id);

    List<Article> findAll();

    Page<Article> findAll(@NonNull Pageable pageable);

    Page<Article> searchArticleByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Article> searchArticleByNameContainingIgnoreCaseAndCategory_Id(String name, long categoryId, Pageable pageable);

    void deleteById(long id);
}
