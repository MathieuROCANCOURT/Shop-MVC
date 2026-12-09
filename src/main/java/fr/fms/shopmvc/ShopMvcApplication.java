package fr.fms.shopmvc;

import fr.fms.shopmvc.dao.ArticleRepository;
import fr.fms.shopmvc.dao.CategoryRepository;
import fr.fms.shopmvc.entities.Article;
import fr.fms.shopmvc.entities.Category;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;

@SpringBootApplication
public class ShopMvcApplication implements CommandLineRunner {
    ArticleRepository articleRepository;
    CategoryRepository categoryRepository;

    public ShopMvcApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    static void main(String[] args) {
        SpringApplication.run(ShopMvcApplication.class, args);
    }

    @Override
    public void run(String @NonNull ... args) {
        Category smartphone = new Category();
        Category tablet = new Category();
        Category pc = new Category();

        smartphone.setName("Smartphone");
        tablet.setName("Tablette");
        pc.setName("PC");

        smartphone = categoryRepository.save(smartphone);
        tablet = categoryRepository.save(tablet);
        pc = categoryRepository.save(pc);

        articleRepository.save(new Article(null, "Galaxy S42", "Samsung", "Grand Samsung", new BigDecimal(1000), smartphone));
        articleRepository.save(new Article(null, "iPhone 28, 5 Perfect Pro Max Super", "Apple",  "Meilleur iPhone de l'histoire",new BigDecimal(2000), smartphone));
        articleRepository.save(new Article(null, "SpaceTab", "Samsung", "Tablette miniature", new BigDecimal(100), tablet));
        articleRepository.save(new Article(null, "ePad", "Apple", "Écran OLED", BigDecimal.valueOf(99.99), tablet));
        articleRepository.save(new Article(null, "R510", "Asus", "PC Gaming", new BigDecimal(2000), pc));
        articleRepository.save(new Article(null, "F2200X", "MSI", "Meilleur PC Gaming Qualité/Prix", new BigDecimal(1000), pc));
    }

}
