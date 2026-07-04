package edu.steve.java_spring.service.status_issue;

import edu.steve.java_spring.model.StatusIssue;
import java.util.List;

public interface StatusIssueService {
    List<StatusIssue> findAllStatusIssues();
    StatusIssue findStatusIssueById(Integer id);
    StatusIssue createStatusIssue(StatusIssue statusIssue);
    StatusIssue updateStatusIssue(Integer id, StatusIssue statusIssue);
    boolean deleteStatusIssue(Integer id);
}
