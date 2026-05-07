package com.mustafakahvci.commitwars.service;

import com.mustafakahvci.commitwars.dto.CreateUserRequest;
import com.mustafakahvci.commitwars.dto.UserResponse;
import com.mustafakahvci.commitwars.model.User;
import com.mustafakahvci.commitwars.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByGithubUsername(request.getGithubUsername())) {
            throw new RuntimeException("GitHub username already exists.");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setGithubUsername(request.getGithubUsername());

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getGithubUsername(),
                savedUser.getCreatedAt()
        );
    }
}