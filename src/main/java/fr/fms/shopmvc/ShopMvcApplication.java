package fr.fms.shopmvc;

import fr.fms.shopmvc.dao.ArticleRepository;
import fr.fms.shopmvc.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopMvcApplication implements CommandLineRunner {
    ArticleRepository articleRepository;

    public ShopMvcApplication(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    static void main(String[] args) {
        SpringApplication.run(ShopMvcApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        articleRepository.save(new Article(null, "Samsung S50", 300));
        articleRepository.save(new Article(null, "iPhone 51", 400));
        articleRepository.save(new Article(null, "Huawei P53", 200));
        articleRepository.save(new Article(null, "Xiaomi MT63", 500));
        articleRepository.save(new Article(null, "Sony Xperia 96", 9800.23));
        articleRepository.save(new Article(null, "Oppo A67", 154.99));

        articleRepository.findAll().forEach(System.out::println);
    }

}
