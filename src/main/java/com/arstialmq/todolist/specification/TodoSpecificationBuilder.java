package com.arstialmq.todolist.specification;

import com.arstialmq.todolist.dto.request.TodoSearchRequest;
import com.arstialmq.todolist.entity.ToDo;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.UUID;

public class TodoSpecificationBuilder {
    public static Specification<ToDo> build(TodoSearchRequest request, UUID owner) {

        Specification<ToDo> specification = Specification.unrestricted();
        specification = specification.and(
                TodoSpecification.hasOwner(owner)
        );
        if (StringUtils.hasText(request.getKeyword())) {
            specification = specification.and(
                    TodoSpecification.hasKeyword(request.getKeyword())
            );
        }
        if (request.getCompleted() != null) {
            specification = specification.and(
                    TodoSpecification.hasCompleted(request.getCompleted())
            );
        }
        return specification;
    }
}
