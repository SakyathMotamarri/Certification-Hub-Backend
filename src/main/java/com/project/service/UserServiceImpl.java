package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.UserRequestDto;
import com.project.dto.UserResponseDto;
import com.project.exception.ResourceNotFoundException;
import com.project.model.User;
import com.project.repo.UserRepository;

import lombok.RequiredArgsConstructor;

@Service

 // 🔥 REQUIRED
public class UserServiceImpl implements UserService {
	@Autowired
	private  UserRepository userRepository ;
   

    @Override
    public UserResponseDto createUser(UserRequestDto dto) {

        // DTO → Entity
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());

        // SAVE 🔥
        User saved = userRepository.save(user);

        // Entity → DTO
        return new UserResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole()
        );
    }

    @Override
    public UserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }

    @Override
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponseDto(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getRole()))
                .toList();
    }

    @Override
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }

        userRepository.deleteById(id);
    }

	@Override
	public UserResponseDto createUser1(UserRequestDto dto) {
		// TODO Auto-generated method stub
		return null;
	}
}