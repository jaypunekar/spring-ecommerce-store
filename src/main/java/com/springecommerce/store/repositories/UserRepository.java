package com.springecommerce.store.repositories;

import com.springecommerce.store.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
