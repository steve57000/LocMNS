package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.Issue;
import edu.steve.java_spring.service.issue.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/issues")
public class IssueController {

    protected IssueService issueService;

    @Autowired
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    // Récupérer tous les incidents
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        List<Issue> issues = issueService.findAllIssues();
        return ResponseEntity.ok(issues);
    }

    // Récupérer un incident par son id
    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(@PathVariable Integer id) {
        Issue issue = issueService.findIssueById(id);
        if (issue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(issue);
    }

    // Créer un nouvel incident
    @PostMapping
    public ResponseEntity<Issue> createIssue(@RequestBody Issue issue) {
        Issue createdIssue = issueService.createIssue(issue);
        return ResponseEntity.ok(createdIssue);
    }

    // Mettre à jour un incident existant
    @PutMapping("/{id}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Integer id, @RequestBody Issue issue) {
        Issue updatedIssue = issueService.updateIssue(id, issue);
        if (updatedIssue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedIssue);
    }

    // Supprimer un incident
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(@PathVariable Integer id) {
        boolean deleted = issueService.deleteIssue(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}