package com.myapp.impl;

import com.myapp.dao.IssuesDao;
import com.myapp.dto.IssuesDto;
import com.myapp.entity.Issues;
import com.myapp.payload.response.SaveIssuesResponse;
import com.myapp.repositry.IssuesRepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IssuesDaoImpl implements IssuesDao {
    @Autowired
    private IssuesRepositry issuesRepositry;
    @Override
    public SaveIssuesResponse saveIssue(IssuesDto issuesDto) {
        Issues issues=new Issues();
        issues.setId(issuesDto.getId());
        issues.setName(issuesDto.getName());
        issues.setEmail(issuesDto.getEmail());
        issues.setIssue(issuesDto.getIssue());
        issuesRepositry.save(issues);

        SaveIssuesResponse saveIssuesResponse=new SaveIssuesResponse("Issue Saved Successfully!!");

        return saveIssuesResponse;
    }
}
