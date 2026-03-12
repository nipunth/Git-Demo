package com.blogapplication.nipun.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogapplication.nipun.entities.User;
import com.blogapplication.nipun.exceptions.ResourceNotFoundException;
import com.blogapplication.nipun.payloads.UserDto;
import com.blogapplication.nipun.repositories.UserRepo;
import com.blogapplication.nipun.services.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	
	@Override
	public UserDto createUser(UserDto userDto) {
		
		User savedUser = this.userRepo.save(dtoToUser(userDto));
		
		return userToDto(savedUser);
	}

//	@Override
//	public UserDto updateUser(UserDto userDto, Integer userId) {
//	
//		User user = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
//		user.setName(userDto.getName());
//		user.setEmail(userDto.getEmail());
//		user.setPassword(userDto.getPassword());
//		user.setId(userDto.getId());
//		user.setAbout(userDto.getAbout());
//		
//		User updatedUser=this.userRepo.save(user);
//		return userToDto(updatedUser);
		
		
			
		
		
	

	@Override
	public UserDto getUserById(Integer userId) {
		User user = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("user","Id",userId));
		
		
		return this.userToDto(user);
	}

	@Override
	public List<UserDto> getAllUsers() {
		
		List<User> users= this.userRepo.findAll();
		
		List<UserDto> userDto= users.stream().map(user->this.userToDto(user)).collect(Collectors.toList());
		
		
		return userDto;
	}

	@Override
	public void deleteUser(Integer userId) {
		
		 User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","Id",userId));
		 
		 this.userRepo.delete(user);
	}
	
	public User dtoToUser(UserDto userDto) {
		
		User user = this.modelMapper.map(userDto, User.class);
		/*user.setId(userDto.getId());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setName(userDto.getName());
		user.setAbout(userDto.getAbout());*/
		
		return user;		
	}
	
	public UserDto userToDto(User user) {
		
		UserDto userDto=this.modelMapper.map(user, UserDto.class);
		
		/*userDto.setId(user.getId());
		userDto.setEmail(user.getEmail());
		userDto.setPassword(user.getPassword());
		userDto.setName(user.getName());
		userDto.setAbout(user.getAbout());*/
		
		return userDto;
	}

	@Override
	public UserDto updateUser(UserDto user, Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}
	

}
