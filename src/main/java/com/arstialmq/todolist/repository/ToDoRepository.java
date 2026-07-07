package com.arstialmq.todolist.repository;


import com.arstialmq.todolist.entity.ToDo;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface ToDoRepository extends JpaRepository<ToDo, Long>, JpaSpecificationExecutor<ToDo> {
    Optional<ToDo> findByIdAndOwner(Long id, UUID owner);
}
