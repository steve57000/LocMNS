package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.StatusIssue;
import edu.steve.java_spring.service.status_issue.StatusIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/status-issues")
public class StatusIssueController {

    protected StatusIssueService statusIssueService;

    @Autowired
    public StatusIssueController(StatusIssueService statusIssueService) {
        this.statusIssueService = statusIssueService;
    }

    @GetMapping
    public ResponseEntity<List<StatusIssue>> getAllStatusIssues() {
        List<StatusIssue> statusIssues = statusIssueService.findAllStatusIssues();
        return ResponseEntity.ok(statusIssues);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatusIssue> getStatusIssueById(@PathVariable Integer id) {
        StatusIssue statusIssue = statusIssueService.findStatusIssueById(id);
        if (statusIssue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(statusIssue);
    }

    @PostMapping
    public ResponseEntity<StatusIssue> createStatusIssue(@RequestBody StatusIssue statusIssue) {
        StatusIssue createdStatusIssue = statusIssueService.createStatusIssue(statusIssue);
        return ResponseEntity.ok(createdStatusIssue);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StatusIssue> updateStatusIssue(@PathVariable Integer id, @RequestBody StatusIssue statusIssue) {
        StatusIssue updatedStatusIssue = statusIssueService.updateStatusIssue(id, statusIssue);
        if (updatedStatusIssue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStatusIssue);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStatusIssue(@PathVariable Integer id) {
        boolean deleted = statusIssueService.deleteStatusIssue(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
