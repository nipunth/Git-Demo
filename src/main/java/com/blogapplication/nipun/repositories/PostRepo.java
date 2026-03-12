package com.blogapplication.nipun.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.nipun.entities.Category;
import com.blogapplication.nipun.entities.Post;
import com.blogapplication.nipun.entities.User;

public interface PostRepo extends JpaRepository<Post, Integer> {
	
	List<Post> findByUsers(User user);
	
	List<Post> findByCategory(Category category);
	
	List<Post> findByTitleContaining(String title);

}
