package edu.steve.java_spring.service.issue;

import edu.steve.java_spring.model.Issue;
import java.util.List;

public interface IssueService {
    List<Issue> findAllIssues();
    Issue findIssueById(Integer id);
    Issue createIssue(Issue issue);
    Issue updateIssue(Integer id, Issue issue);
    boolean deleteIssue(Integer id);
}
