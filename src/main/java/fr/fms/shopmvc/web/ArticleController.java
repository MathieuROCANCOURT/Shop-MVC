package fr.fms.shopmvc.web;

import fr.fms.shopmvc.dao.ArticleRepository;
import fr.fms.shopmvc.dao.CategoryRepository;
import fr.fms.shopmvc.dao.CommandRepository;
import fr.fms.shopmvc.dto.ArticleDto;
import fr.fms.shopmvc.entities.Article;
import fr.fms.shopmvc.entities.Command;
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
import java.util.ArrayList;
import java.util.List;

@Controller
public class ArticleController {
    private static final String INDEX_PAGE_REDIRECTION = "redirect:/index";
    private static final String ADD_ARTICLE = "addarticle";
    private static final String CATEGORY_LIST_STRING = "categoryList";
    private static final String CATEGORY_ID_STRING = "categoryId";
    private static final String KEYWORD_STRING = "keyword";
    private static final String ARTICLE_LIST_STRING = "articleList";

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    private final CommandRepository commandRepository;

    public ArticleController(ArticleRepository articleRepository, CategoryRepository categoryRepository, CommandRepository commandRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
        this.commandRepository = commandRepository;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name = "page", defaultValue = "0") int page,
                        @RequestParam(name = KEYWORD_STRING, defaultValue = "") String keyword,
                        @RequestParam(name = CATEGORY_ID_STRING, defaultValue = "0") long categoryId) {
        if (categoryId == 0) {
            model.addAttribute(ARTICLE_LIST_STRING, articleRepository.searchArticleByNameContainingIgnoreCase(keyword, PageRequest.of(page, 5)));
        } else {
            model.addAttribute(ARTICLE_LIST_STRING, articleRepository.searchArticleByNameContainingIgnoreCaseAndCategory_Id(keyword, categoryId, PageRequest.of(page, 5)));
        }

        model.addAttribute(KEYWORD_STRING, keyword);
        model.addAttribute(CATEGORY_ID_STRING, categoryId);
        model.addAttribute(CATEGORY_LIST_STRING, categoryRepository.findAll());
        model.addAttribute("numberArticleCommand", commandRepository.findAll().getFirst().getArticles().toArray().length);

        return "articles";
    }

    @GetMapping("/addarticle")
    public String addArticle(Model model) {
        ArticleDto articleDto = new ArticleDto();
        articleDto.setPrice(BigDecimal.TEN);

        model.addAttribute("article", articleDto);
        model.addAttribute(CATEGORY_LIST_STRING, categoryRepository.findAll());

        return ADD_ARTICLE;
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
    public String saveArticle(@ModelAttribute("article") @Valid ArticleDto articleDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(CATEGORY_LIST_STRING, categoryRepository.findAll());
            return ADD_ARTICLE;
        }

        articleRepository.save(new Article(
                articleDto.getId(),
                articleDto.getName(),
                articleDto.getBrand(),
                articleDto.getDescription(),
                articleDto.getPrice(),
                categoryRepository.findById(articleDto.getCategoryId()).orElseThrow()
        ));
        return INDEX_PAGE_REDIRECTION;
    }


    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name = "page", defaultValue = "0") int page,
                                @RequestParam(name = KEYWORD_STRING, defaultValue = "") String keyword,
                                @RequestParam(name = CATEGORY_ID_STRING, defaultValue = "0") long categoryId,
                                RedirectAttributes redirectAttributes) {
        articleRepository.deleteById(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute(KEYWORD_STRING, keyword);
        redirectAttributes.addAttribute(CATEGORY_ID_STRING, categoryId);

        return INDEX_PAGE_REDIRECTION;
    }

    @PostMapping("/addbasket")
    public String addBasket(@RequestParam("id") Long id,
                            @RequestParam(name = "page", defaultValue = "0") int page,
                            @RequestParam(name = KEYWORD_STRING, defaultValue = "") String keyword,
                            @RequestParam(name = CATEGORY_ID_STRING, defaultValue = "0") long categoryId,
                            RedirectAttributes redirectAttributes) {
        Article article = articleRepository.findById(id).orElseThrow();
        Command command;

        if (commandRepository.findAll().isEmpty()) {
            command = new Command();
            command.setArticles(List.of(article));
        } else {
            command = commandRepository.findAll().getFirst();
            command.getArticles().add(article);
        }

        commandRepository.save(command);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute(KEYWORD_STRING, keyword);
        redirectAttributes.addAttribute(CATEGORY_ID_STRING, categoryId);

        return INDEX_PAGE_REDIRECTION;
    }

    @GetMapping("/command")
    public String command(Model model) {
        List<Article> listArticle = commandRepository.findAll().getFirst().getArticles();

        BigDecimal total = BigDecimal.ZERO;
        for (Article article: listArticle) {
            total = total.add(article.getPrice());
        }

        model.addAttribute(ARTICLE_LIST_STRING, listArticle);
        model.addAttribute("total", total);

        return "command";
    }

    @PostMapping("/validCommand")
    public String validCommand() {
        Command command = commandRepository.findAll().getFirst();

        command.setArticles(new ArrayList<Article>());

        commandRepository.save(command);

        return "redirect:index";
    }

    @PostMapping("/deleteCommand")
    public String deleteAnArticleCommand(@RequestParam("id") long id) {
        Command command = commandRepository.findAll().getFirst();

        List<Article> articleList = command.getArticles();
        articleList.remove(articleRepository.findById(id).orElseThrow());

        commandRepository.save(command);

        return "redirect:command";
    }
}
