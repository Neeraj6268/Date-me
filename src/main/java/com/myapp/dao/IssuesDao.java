package com.myapp.dao;

import com.myapp.dto.IssuesDto;

public interface IssuesDao {
    public String saveIssue(IssuesDto issuesDto);
}
