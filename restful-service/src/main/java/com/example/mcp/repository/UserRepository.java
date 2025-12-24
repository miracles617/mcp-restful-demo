package com.example.mcp.repository;

import com.example.mcp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByDepartment(String department);
    List<User> findByUsernameContaining(String username);
}
