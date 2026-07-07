package com.arstialmq.todolist.specification;

import com.arstialmq.todolist.entity.ToDo;
import org.springframework.data.jpa.domain.Specification;

import java.util.UUID;

public final class TodoSpecification {

    private TodoSpecification() {}
    public static Specification<ToDo> hasCompleted(Boolean completed) {
        return (root, query, cb) ->
                cb.equal(root.get("completed"), completed);
    }

    public static Specification<ToDo> hasKeyword(String keyword) {
        String pattern = "%" + keyword.toLowerCase() + "%";

        return (root, query, cb) ->
                cb.or(
                        cb.like(cb.lower(root.get("title")), pattern),
                        cb.like(cb.lower(root.get("description")), pattern)
                );
    }

    public static Specification<ToDo> hasOwner(UUID owner){
        return (root, query, cb) ->
                cb.equal(root.get("owner"), owner);
    }
}
