package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueDao extends JpaRepository<Issue, Integer> {
}
