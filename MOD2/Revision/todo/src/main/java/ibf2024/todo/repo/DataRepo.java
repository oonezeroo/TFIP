package ibf2024.todo.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import ibf2024.todo.model.Todo;
import ibf2024.todo.util.Util;

@Repository
public class DataRepo {

    @Autowired
    @Qualifier(Util.REDIS_ONE)
    RedisTemplate<String, String> template;

    public void createTodo(Todo todo) {
        List<String> listOfId = template.opsForList().range(Util.DATABASE_TODO_ID, 0, -1);
        String id = todo.getId().toString();
        if (!listOfId.contains(id)) {
            template.opsForList().rightPush(Util.DATABASE_TODO_ID, todo.getId().toString());
            template.opsForList().rightPush(Util.DATABASE_TODO_KEY, todo.toString());
        }

    }

    public List<String> getAll() {
        return template.opsForList().range(Util.DATABASE_TODO_KEY, 0, -1);

    }

    public String getById(String id) {
        long index = template.opsForList().indexOf(Util.DATABASE_TODO_ID, id);
        return template.opsForList().index(Util.DATABASE_TODO_KEY, index);
    }

    public void deleteById(String id, Todo todo) {
        Long index = template.opsForList().indexOf(Util.DATABASE_TODO_ID, id);
        if (index >= 0) {
            template.opsForList().remove(Util.DATABASE_TODO_ID, 0, id);
            template.opsForList().remove(Util.DATABASE_TODO_KEY, 1, todo.toString());
        }
    }

    public void updateById(String id, Todo todo) {
        Long index = template.opsForList().indexOf(Util.DATABASE_TODO_ID, id);
        template.opsForList().set(Util.DATABASE_TODO_KEY, index, todo.toString());
    }

}
