package edu.steve.java_spring.service.status_issue;

import edu.steve.java_spring.dao.StatusIssueDao;
import edu.steve.java_spring.model.StatusIssue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StatusIssueServiceImpl implements StatusIssueService {

    protected StatusIssueDao statusIssueDao;

    @Autowired
    public StatusIssueServiceImpl(StatusIssueDao statusIssueDao) {
        this.statusIssueDao = statusIssueDao;
    }

    @Override
    public List<StatusIssue> findAllStatusIssues() {
        return statusIssueDao.findAll();
    }

    @Override
    public StatusIssue findStatusIssueById(Integer id) {
        Optional<StatusIssue> statusIssue = statusIssueDao.findById(id);
        return statusIssue.orElse(null);
    }

    @Override
    public StatusIssue createStatusIssue(StatusIssue statusIssue) {
        return statusIssueDao.save(statusIssue);
    }

    @Override
    public StatusIssue updateStatusIssue(Integer id, StatusIssue statusIssue) {
        StatusIssue existingStatusIssue = findStatusIssueById(id);
        if (existingStatusIssue != null) {
            existingStatusIssue.setStatus(statusIssue.getStatus());
            return statusIssueDao.save(existingStatusIssue);
        }
        return null;
    }

    @Override

    public boolean deleteStatusIssue(Integer id) {
        if (statusIssueDao.existsById(id)) {
            statusIssueDao.deleteById(id);
            return true;
        }
        return false;
    }
}
