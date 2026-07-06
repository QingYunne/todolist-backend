package com.arstialmq.todolist.repository;


import com.arstialmq.todolist.entity.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ToDoListRepository extends JpaRepository<ToDoList, UUID> {

}
