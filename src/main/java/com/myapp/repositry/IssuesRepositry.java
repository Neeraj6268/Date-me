package com.myapp.repositry;

import com.myapp.entity.Issues;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssuesRepositry extends JpaRepository<Issues,Long> {

}
