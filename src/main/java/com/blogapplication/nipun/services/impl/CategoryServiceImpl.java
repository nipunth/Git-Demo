package com.blogapplication.nipun.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogapplication.nipun.entities.Category;
import com.blogapplication.nipun.exceptions.ResourceNotFoundException;
import com.blogapplication.nipun.payloads.CategoryDto;
import com.blogapplication.nipun.repositories.CategoryRepo;
import com.blogapplication.nipun.services.CategoryService;


@Service
public class CategoryServiceImpl implements CategoryService {
	
	
	@Autowired
	private CategoryRepo categoryRepo;
	
	@Autowired
	private ModelMapper modelMapper;

	
	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {

         Category cat=this.modelMapper.map(categoryDto, Category.class);
         
         Category saveCategory= this.categoryRepo.save(cat);
         
		return this.modelMapper.map(saveCategory, CategoryDto.class);
	}

//	@Override
//	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
//		
//	Category cat= this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category","Categoryid",categoryId));
//	
//	cat.setCategoryTitle(categoryDto.getCategoryTitle());
//	cat.setCategoryDescription(categoryDto.getCategoryDescription());
//	Category updatedCat=this.categoryRepo.save(cat);
//	
//	return this.modelMapper.map(updatedCat, CategoryDto.class);
//	
//		
//	}

	@Override
	public void deleteCategory(Integer categoryId) {


		Category cat= this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category","CategoryId",categoryId));
		
		this.categoryRepo.delete(cat);
		
	}

	@Override
	public CategoryDto getCategory(Integer categoryId) {


		Category cat= this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category","CategoryId",categoryId));
		
		
		return this.modelMapper.map(cat, CategoryDto.class);
	}

	@Override
	public List<CategoryDto> getCategories() {


		List<Category> categories=this.categoryRepo.findAll();
		
		List<CategoryDto> catDtos =categories.stream().map((cat)->this.modelMapper.map(cat, CategoryDto.class)).collect(Collectors.toList());
		
		return catDtos;
		
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, Integer categoryId) {
		// TODO Auto-generated method stub
		return null;
	}

}
