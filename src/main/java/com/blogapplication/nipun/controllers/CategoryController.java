package com.blogapplication.nipun.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapplication.nipun.payloads.CategoryDto;
import com.blogapplication.nipun.services.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	
	@PostMapping("/")
	public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto categoryDto){
		
		CategoryDto catDto= this.categoryService.createCategory(categoryDto);
		
		return new ResponseEntity<CategoryDto>(catDto,HttpStatus.CREATED);
		
	}
	
	@PutMapping("/{categoryId}")
	public ResponseEntity<CategoryDto> updateCategory(@RequestBody CategoryDto categoryDto, @PathVariable Integer categoryId){
		
		CategoryDto catDto=this.categoryService.updateCategory(categoryDto, categoryId);
		
		return new ResponseEntity<CategoryDto>(catDto,HttpStatus.OK);
	}
	
	@DeleteMapping("/{Id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Integer Id) {
		
		this.categoryService.deleteCategory(Id);
		
		return new ResponseEntity<>(Map.of("message","user deleted successfully"),HttpStatus.OK);
	}
	@GetMapping("/{Id}")
	public ResponseEntity<CategoryDto> getCategory(@PathVariable Integer Id){
		
		CategoryDto cat=this.categoryService.getCategory(Id);
		
		return new ResponseEntity<>(cat,HttpStatus.OK);
	}
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> getAllCategories(){
		
		List<CategoryDto> allCat= this.categoryService.getCategories();
		
		return new ResponseEntity<List<CategoryDto>>(allCat,HttpStatus.OK);
	}
	
	

}
