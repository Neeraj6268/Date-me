package com.myapp.controller;

import com.myapp.dao.IssuesDao;
import com.myapp.dto.IssuesDto;
import com.myapp.payload.response.SaveIssuesResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class IssuesController {
    @Autowired
    private IssuesDao issuesDao;

    @PostMapping(path = "/saveissues")
    public ResponseEntity<SaveIssuesResponse> saveIssues(@RequestBody IssuesDto issuesDto){
        return ResponseEntity.ok(issuesDao.saveIssue(issuesDto));
    }
}
