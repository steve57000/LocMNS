package edu.steve.java_spring.controller;

import edu.steve.java_spring.model.EquipmentIssue;
import edu.steve.java_spring.service.equipment_issue.EquipmentIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment-issues")
public class EquipmentIssueController {

    protected EquipmentIssueService equipmentIssueService;

    @Autowired
    public EquipmentIssueController(EquipmentIssueService equipmentIssueService) {
        this.equipmentIssueService = equipmentIssueService;
    }

    @GetMapping
    public ResponseEntity<List<EquipmentIssue>> getAllEquipmentIssues() {
        List<EquipmentIssue> issues = equipmentIssueService.findAllEquipmentIssues();
        return ResponseEntity.ok(issues);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipmentIssue> getEquipmentIssueById(@PathVariable Integer id) {
        EquipmentIssue issue = equipmentIssueService.findEquipmentIssueById(id);
        if (issue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(issue);
    }

    @PostMapping
    public ResponseEntity<EquipmentIssue> createEquipmentIssue(@RequestBody EquipmentIssue equipmentIssue) {
        EquipmentIssue createdIssue = equipmentIssueService.createEquipmentIssue(equipmentIssue);
        return ResponseEntity.ok(createdIssue);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentIssue> updateEquipmentIssue(@PathVariable Integer id, @RequestBody EquipmentIssue equipmentIssue) {
        EquipmentIssue updatedIssue = equipmentIssueService.updateEquipmentIssue(id, equipmentIssue);
        if (updatedIssue == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedIssue);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipmentIssue(@PathVariable Integer id) {
        boolean deleted = equipmentIssueService.deleteEquipmentIssue(id);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
