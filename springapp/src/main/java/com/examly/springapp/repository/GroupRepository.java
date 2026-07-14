package com.examly.springapp.repository;

import com.examly.springapp.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    List<Group> findByIsArchivedFalse();
    List<Group> findByNameContainingIgnoreCase(String name);
}
