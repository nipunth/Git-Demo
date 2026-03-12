package com.blogapplication.nipun.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapplication.nipun.payloads.CommentDto;
import com.blogapplication.nipun.services.CommentService;

@RestController
@RequestMapping("/api")
public class CommentController {
	
	@Autowired
	private CommentService commentService;
	
	@PostMapping("/post/{postId}/comments")
	public ResponseEntity<CommentDto> createComment(@RequestBody CommentDto commentDto,
			@PathVariable Integer postId){
		
		CommentDto createdComment=this.commentService.createComment(commentDto, postId);
		
		return new ResponseEntity<CommentDto>(createdComment,HttpStatus.CREATED);	
		
	}
	
	@DeleteMapping("/comments/{commentId}")
	public ResponseEntity<?> deleteComment(@PathVariable Integer CommentId){
		
		this.commentService.deleteComment(CommentId);
		
		return ResponseEntity.ok("Comment deleted successfully");
	}

}
