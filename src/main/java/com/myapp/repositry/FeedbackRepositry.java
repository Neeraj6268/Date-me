package com.myapp.repositry;

import com.myapp.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@EnableJpaRepositories
@Repository
public interface FeedbackRepositry extends JpaRepository<Feedback,Long> {
    Feedback findByEmail(String email);

}
