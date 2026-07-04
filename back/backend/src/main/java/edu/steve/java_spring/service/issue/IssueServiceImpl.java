package edu.steve.java_spring.service.issue;

import edu.steve.java_spring.dao.IssueDao;
import edu.steve.java_spring.model.Issue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IssueServiceImpl implements IssueService {

    protected IssueDao issueDao;

    @Autowired
    public IssueServiceImpl(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Override
    public List<Issue> findAllIssues() {
        return issueDao.findAll();
    }

    @Override
    public Issue findIssueById(Integer id) {
        Optional<Issue> issue = issueDao.findById(id);
        return issue.orElse(null);
    }

    @Override
    public Issue createIssue(Issue issue) {
        return issueDao.save(issue);
    }

    @Override
    public Issue updateIssue(Integer id, Issue issue) {
        Issue existingIssue = findIssueById(id);
        if (existingIssue != null) {
            existingIssue.setReportDate(issue.getReportDate());
            existingIssue.setResolutionDate(issue.getResolutionDate());
            existingIssue.setDescription(issue.getDescription());
            existingIssue.setStatus(issue.getStatus());
            existingIssue.setReportedBy(issue.getReportedBy());
            existingIssue.setEquipment(issue.getEquipment());
            return issueDao.save(existingIssue);
        }
        return null;
    }

    @Override
    public boolean deleteIssue(Integer id) {
        if (issueDao.existsById(id)) {
            issueDao.deleteById(id);
            return true;
        }
        return false;
    }
}
