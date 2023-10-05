package com.myapp.controller;

import com.myapp.dao.IssuesDao;
import com.myapp.dto.IssuesDto;
import com.myapp.payload.response.SaveIssuesResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class IssuesController {
    @Autowired
    private IssuesDao issuesDao;

    @PostMapping(path = "/saveissues")
    @ResponseStatus(code = HttpStatus.OK)
    public void saveIssues(@RequestBody IssuesDto issuesDto){
         issuesDao.saveIssue(issuesDto);
    }
}
