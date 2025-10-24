package com.toshika.service;


import com.toshika.modal.Issue;
import com.toshika.request.IssueRequest;
import java.util.List;
import java.util.Optional;
import com.toshika.modal.User;

public interface IssueService {

    Issue getIssueById(Long issueId) throws Exception;

    List<Issue> getIssueByProjectId(Long projectId) throws Exception;

    Issue createIssue(IssueRequest issue,User user) throws Exception;

   // Optional<Issue> updateIssue(Long issueId, IssueRequest updateIssue, Long userId) throws Exception;

    void  deleteIssue(Long issueId, Long userId) throws Exception;

   // List<Issue> getIssueByAssigneeId(Long assigneeId) throws Exception;

    //List<Issue> searchIssues(String title, String status, String priority,Long assigneeId) throws Exception;

    Issue addUsertoIssue(Long issueId, Long userId) throws Exception;

    Issue updateStatus(Long issueId, String status) throws Exception;
}
