package com.myapp.dao;

import com.myapp.dto.IssuesDto;
import com.myapp.payload.response.SaveIssuesResponse;

public interface IssuesDao {
    public SaveIssuesResponse saveIssue(IssuesDto issuesDto);
}
