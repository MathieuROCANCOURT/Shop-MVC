package fr.fms.shopmvc.web;

import fr.fms.shopmvc.dao.ArticleRepository;
import fr.fms.shopmvc.entities.Article;
import jakarta.validation.Valid;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
public class ArticleController {
    private final ArticleRepository articleRepository;

    public ArticleController(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        model.addAttribute("keyword", keyword);
        model.addAttribute("articleList", articleRepository.searchArticleByNameContainingIgnoreCase(keyword, PageRequest.of(page, 5)));

        return "articles";
    }

    @GetMapping("/addarticle")
    public String addArticle(Model model) {
        Article article = new Article();
        article.setPrice(new BigDecimal(10));
        model.addAttribute("article", article);

        return "addarticle";
    }

    @PostMapping("/savearticle")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "addarticle";
        }

        articleRepository.save(article);
        return "redirect:/index";
    }


    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = "keyword", defaultValue = "") String keyword,
                                RedirectAttributes redirectAttributes) {
        articleRepository.deleteById(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/index";
    }
}
