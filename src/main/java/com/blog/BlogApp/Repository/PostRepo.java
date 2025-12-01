package com.blog.BlogApp.Repository;

import com.blog.BlogApp.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post,Integer> {
}
