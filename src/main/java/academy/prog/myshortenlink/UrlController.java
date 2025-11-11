package academy.prog.myshortenlink;


import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;


import java.net.URI;
import java.util.List;


@Controller
public class UrlController {
    private final UrlService urlService;
    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }


    @PostMapping("/shorten")
    @ResponseBody
    public ShortenUrlDTO shorten(@RequestBody UrlDTO request) {
        var id = urlService.shortenUrl(request.getUrl());
        String shortenUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/my/{id}")
                .buildAndExpand(id)
                .toUriString();
        ShortenUrlDTO result = new ShortenUrlDTO();
        result.setUrl(request.getUrl());
        result.setShortUrl(shortenUrl);
        return result;
    }


    @GetMapping("/my/{id}")
    public ResponseEntity<Void> redirect(@PathVariable Long id) {
        var longUrl = urlService.getUrlById(id);
        if (longUrl == null) return ResponseEntity.notFound().build();
        var headers = new HttpHeaders();
        headers.setLocation(URI.create(longUrl));
        headers.setCacheControl("must-revalidate, no-cache, no-store");
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }


    @DeleteMapping("/my/{id}")
    public String deleteAndRedirect(@PathVariable Long id) {
        urlService.deleteUrlById(id);
        return "redirect:/stat-page";
    }


    @GetMapping("/stat")
    @ResponseBody
    public List<UrlStatDTO> statistics() {
        return urlService.getStatistics();
    }
}