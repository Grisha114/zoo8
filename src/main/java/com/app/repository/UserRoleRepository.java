package com.app.repository;
import com.app.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    List<UserRole> findByUserRoleNameContainingIgnoreCase(String name);
}
