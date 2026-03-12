package com.blogapplication.nipun.services;

import java.util.List;

import com.blogapplication.nipun.entities.Post;
import com.blogapplication.nipun.payloads.PostDto;

public interface PostService {
	
	PostDto createPost(PostDto postDto,Integer userId,Integer categoryId);
	
	PostDto updatePost(PostDto postDto, Integer postId);
	
	void deletePost(Integer postId);
	
	List<PostDto> getAllPost();
	
	PostDto getPostById(Integer postId);
	
	List<PostDto> getPostsByCategory(Integer categoryId);
	
	List<PostDto> getPostsByUser(Integer userId);
	
	//search posts 
	List<PostDto> searchPosts(String keyword);

}
