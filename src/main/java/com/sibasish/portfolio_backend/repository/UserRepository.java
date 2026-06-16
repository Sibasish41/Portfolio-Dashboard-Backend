package com.sibasish.portfolio_backend.repository;

import com.sibasish.portfolio_backend.model.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface UserRepository extends ReactiveCrudRepository<User, Long> {

}
