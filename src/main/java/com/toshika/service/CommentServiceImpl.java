package com.toshika.service;


import com.toshika.modal.Comments;
import com.toshika.modal.Issue;
import com.toshika.modal.User;
import com.toshika.repository.CommentRepository;
import com.toshika.repository.IssueRepository;
import com.toshika.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommentServiceImpl implements CommentService{

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private UserRepository userRepository;


    @Override
    public Comments createComment(Long issueId, Long userId, String content) throws Exception {
        Optional<Issue> issueOptional=issueRepository.findById(issueId);
        Optional<User> userOptional=userRepository.findById(userId);

        if(issueOptional.isEmpty()){
            throw new Exception("issue not found with this id"+issueId);
        }
        if(userOptional.isEmpty()){
            throw new Exception("user not found with this id"+userId);
        }

        Issue issue=issueOptional.get();
        User user=userOptional.get();

        Comments comments=new Comments();
        comments.setIssue(issue);
        comments.setUser(user);
        comments.setCreateDateTime(LocalDateTime.now());
        comments.setContent(content);

        Comments savedComment=commentRepository.save(comments);
        issue.getComments().add(savedComment);

        return savedComment;
    }

    @Override
    public void deleteComment(Long commentId, Long userId) throws Exception {

        Optional<Comments> commentsOptional=commentRepository.findById(commentId);
        Optional<User> userOptional=userRepository.findById(userId);

        if(commentsOptional.isEmpty()){
            throw new Exception("issue not found with this id"+commentId);
        }
        if(userOptional.isEmpty()){
            throw new Exception("user not found with this id"+userId);
        }

        Comments comments=commentsOptional.get();
        User user=userOptional.get();

        if(comments.getUser().equals(user)){
            commentRepository.delete(comments);
        }else{
            throw new Exception("user does not have permission to delete this comment");
        }

    }

    @Override
    public List<Comments> findCommentByIssueId(Long issueId) {
        return commentRepository.findByIssueId(issueId);
    }
}
