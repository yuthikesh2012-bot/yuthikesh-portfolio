package com.yuthikesh.portfolio.controller;

import com.yuthikesh.portfolio.model.ContactMessage;
import com.yuthikesh.portfolio.model.ProjectItem;
import com.yuthikesh.portfolio.model.ThemeSetting;
import com.yuthikesh.portfolio.repository.ContactMessageRepository;
import com.yuthikesh.portfolio.repository.ProjectItemRepository;
import com.yuthikesh.portfolio.repository.ThemeSettingRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    private final ProjectItemRepository projectRepo;
    private final ContactMessageRepository contactRepo;
    private final ThemeSettingRepository themeRepo;

    @Value("${portfolio.admin.pin:2007}")
    private String adminPin;

    public PortfolioController(ProjectItemRepository projectRepo,
                               ContactMessageRepository contactRepo,
                               ThemeSettingRepository themeRepo) {
        this.projectRepo = projectRepo;
        this.contactRepo = contactRepo;
        this.themeRepo = themeRepo;
    }

    private void verifyAdmin(String pin) {
        if (pin == null || !pin.equals(adminPin)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Admin PIN");
        }
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "ONLINE");
        status.put("database", "PostgreSQL");
        return status;
    }

    @PostMapping("/admin/verify")
    public Map<String, Boolean> checkPin(@RequestHeader(value = "X-Admin-Pin", required = false) String pin) {
        verifyAdmin(pin);
        Map<String, Boolean> res = new HashMap<>();
        res.put("authorized", true);
        return res;
    }

    @GetMapping("/projects")
    public List<ProjectItem> getProjects() {
        return projectRepo.findAllByOrderByIndexCodeAsc();
    }

    @PostMapping("/projects")
    public ProjectItem addProject(@RequestHeader(value = "X-Admin-Pin", required = false) String pin,
                                  @RequestBody ProjectItem project) {
        verifyAdmin(pin);
        return projectRepo.save(project);
    }

    @PutMapping("/projects/{id}")
    public ProjectItem updateProject(@RequestHeader(value = "X-Admin-Pin", required = false) String pin,
                                     @PathVariable Long id,
                                     @RequestBody ProjectItem updated) {
        verifyAdmin(pin);
        ProjectItem existing = projectRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
        existing.setIndexCode(updated.getIndexCode());
        existing.setTitle(updated.getTitle());
        existing.setSubtitle(updated.getSubtitle());
        existing.setCategory(updated.getCategory());
        existing.setSummary(updated.getSummary());
        existing.setHighlights(updated.getHighlights());
        existing.setTech(updated.getTech());
        existing.setGithubUrl(updated.getGithubUrl());
        return projectRepo.save(existing);
    }

    @DeleteMapping("/projects/{id}")
    public Map<String, Boolean> deleteProject(@RequestHeader(value = "X-Admin-Pin", required = false) String pin,
                                              @PathVariable Long id) {
        verifyAdmin(pin);
        projectRepo.deleteById(id);
        Map<String, Boolean> res = new HashMap<>();
        res.put("deleted", true);
        return res;
    }

    @PostMapping("/contact")
    public Map<String, Object> submitContact(@Valid @RequestBody ContactMessage msg) {
        ContactMessage saved = contactRepo.save(msg);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("id", saved.getId());
        response.put("message", "Inquiry stored in PostgreSQL");
        return response;
    }

    @GetMapping("/messages")
    public List<ContactMessage> getMessages(@RequestHeader(value = "X-Admin-Pin", required = false) String pin) {
        verifyAdmin(pin);
        return contactRepo.findAll();
    }

    @GetMapping("/theme")
    public ThemeSetting getTheme() {
        return themeRepo.findById("default").orElseGet(() -> themeRepo.save(new ThemeSetting()));
    }

    @PutMapping("/theme")
    public ThemeSetting updateTheme(@RequestHeader(value = "X-Admin-Pin", required = false) String pin,
                                    @RequestBody ThemeSetting updated) {
        verifyAdmin(pin);
        updated.setProfileKey("default");
        return themeRepo.save(updated);
    }
}