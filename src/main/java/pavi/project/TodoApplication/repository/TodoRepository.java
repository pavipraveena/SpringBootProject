package pavi.project.TodoApplication.repository;

import pavi.project.TodoApplication.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TodoRepository extends JpaRepository<Todo, Long> {

}
