package com.web.controller;

import com.web.entity.ReadBook;
import com.web.entity.User;
import com.web.entity.UserProfile;
import com.web.repository.ReadBookRepository;
import com.web.repository.UserProfileRepository;
import com.web.repository.UserRepository;
import com.web.service.FormsUiService;
import com.web.service.GoogleBooksService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;



@Controller
public class PageController {
    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final GoogleBooksService googleBooksService;
    private final ReadBookRepository readBookRepository;

    public PageController(UserRepository userRepository, UserProfileRepository userProfileRepository, GoogleBooksService googleBooksService, ReadBookRepository readBookRepository) {
        this.userRepository = userRepository;
        this.userProfileRepository = userProfileRepository;
        this.googleBooksService = googleBooksService;
        this.readBookRepository = readBookRepository;
    }

    @GetMapping("/account")
    public String account(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findByEmailIgnoreCase(email).orElse(null);
        if (user != null) {
            model.addAttribute("userName", user.getName());
            UserProfile profile = userProfileRepository.findByUserId(user.getId()).orElse(null);
            model.addAttribute("profile", profile);
            model.addAttribute("readBooks", readBookRepository.findByUserIdOrderByIdDesc(user.getId()));
        } else {
            model.addAttribute("readBooks", List.of());
        }
        return "account";
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "about";
    }

    @GetMapping("/catalog")
    public String catalog(@RequestParam(name = "q", defaultValue = "") String query,
                          @RequestParam(name = "page", defaultValue = "1") int page,
                          Model model) {
        int pageSize = 12;
        int startIndex = (page - 1) * pageSize;
        String searchQuery = query.isBlank() ? "bestsellers" : query;
        List<com.web.entity.Book> books = googleBooksService.fetchBooks(searchQuery, pageSize, startIndex);
        model.addAttribute("books", books);
        model.addAttribute("query", query);
        model.addAttribute("currentPage", page);
        model.addAttribute("hasNext", books.size() == pageSize);
        model.addAttribute("prevPage", Math.max(1, page - 1));
        model.addAttribute("nextPage", page + 1);
        return "catalog";
    }


    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("logFields", FormsUiService.getLoginFields());
        return "public/authorization/login-page";
    }
    @GetMapping("/user-information")

    public String informationPage(Model model){
        model.addAttribute("infoFields", FormsUiService.getProfileFields());
        return "public/authorization/user-information";
    }

    @GetMapping("/registration")
    public String registrationPage(Model model) {
        model.addAttribute("regFields", FormsUiService.getRegistrationFields());
        return "public/authorization/registration-page";
    }
}
