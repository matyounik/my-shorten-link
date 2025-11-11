package academy.prog.myshortenlink;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class StatController {
    private final UrlService urlService;
    public StatController(UrlService urlService) {
        this.urlService = urlService;
    }
    @GetMapping("/stat-page")
    public String statPage(Model model) {
        model.addAttribute("stats", urlService.getStatistics());
        return "stat";
    }
}