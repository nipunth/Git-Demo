package com.blogapplication.nipun.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapplication.nipun.entities.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
