package fr.fms.shopmvc.web;

import fr.fms.shopmvc.dao.ArticleRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ArticleController {
    private final ArticleRepository articleRepository;

    public ArticleController(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @GetMapping("/index")
    public String index(Model model, @RequestParam(name="page", defaultValue = "0") int page) {
        model.addAttribute("articleList", articleRepository.findAll(PageRequest.of(page, 5)));

        return "articles";
    }
}
