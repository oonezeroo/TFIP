package practice.file_upload.repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Beer {
    
    @Autowired
    private JdbcTemplate template;

    
}
