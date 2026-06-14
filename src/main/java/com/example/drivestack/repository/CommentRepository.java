package com.example.drivestack.repository;

import com.example.drivestack.model.Comment;
import com.example.drivestack.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findALlByPost(Post post);
    // JPQL
    @Query(value = "SELECT c FROM Comment c WHERE c.post.id = :postId ORDER BY c.commentedDate DESC")
    List<Comment> findAllCommentsByPostId(@Param("postId") Long postId);
}
