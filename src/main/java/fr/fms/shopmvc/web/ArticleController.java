package fr.fms.shopmvc.web;

import fr.fms.shopmvc.dao.ArticleRepository;
import fr.fms.shopmvc.dao.CategoryRepository;
import fr.fms.shopmvc.dto.ArticleDto;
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
    private final CategoryRepository categoryRepository;

    public ArticleController(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = "keyword", defaultValue = "") String keyword,
                        @RequestParam(name = "categoryId", defaultValue = "0") long categoryId) {
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);

        if (categoryId == 0) {
            model.addAttribute("articleList", articleRepository.searchArticleByNameContainingIgnoreCase(keyword, PageRequest.of(page, 5)));
        } else {
            model.addAttribute("articleList", articleRepository.searchArticleByNameContainingIgnoreCaseAndCategory_Id(keyword, categoryId, PageRequest.of(page, 5)));
        }
        model.addAttribute("categoryList", categoryRepository.findAll());
        return "articles";
    }

    @GetMapping("/addarticle")
    public String addArticle(Model model) {
        Article article = new Article();
        article.setPrice(new BigDecimal(10));
        model.addAttribute("article", article);

        return "addarticle";
    }

    @GetMapping("/editarticle")
    public String editArticle(@RequestParam("id") long id, Model model) {
        Article article = articleRepository.findById(id).orElseThrow();

        model.addAttribute("article", new ArticleDto(
                article.getId(),
                article.getName(),
                article.getBrand(),
                article.getDescription(),
                article.getPrice(),
                article.getCategory().getId()));
        model.addAttribute(CATEGORY_LIST_STRING, categoryRepository.findAll());

        return ADD_ARTICLE;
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
