package com.mustafakahvci.commitwars.repository;

import com.mustafakahvci.commitwars.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByGithubUsername(String githubUsername);
}