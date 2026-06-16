package com.sibasish.portfolio_backend.service;

import com.sibasish.portfolio_backend.dto.UserRequest;
import com.sibasish.portfolio_backend.exception.UserNotFoundException;
import com.sibasish.portfolio_backend.model.User;
import com.sibasish.portfolio_backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
   private final UserRepository userRepository;

   public UserService(UserRepository userRepository) {
       this.userRepository = userRepository;
   }

   public Mono<User> createUser(UserRequest userRequest) {
       User user = new User();
       user.setUsername(userRequest.getUsername());
       user.setEmail(userRequest.getEmail());
       return userRepository.save(user);
   }

   public Flux<User> getAllUsers() {
       return userRepository.findAll();
   }

   public Mono<User> getUserById(Long id) {
       return userRepository
               .findById(id)
               .switchIfEmpty(
                       Mono.error(new UserNotFoundException("User not found!")));
   }
}
