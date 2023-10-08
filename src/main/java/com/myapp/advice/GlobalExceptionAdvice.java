package com.myapp.advice;

import com.myapp.exception.*;
import org.apache.tomcat.util.http.fileupload.impl.FileSizeLimitExceededException;
import org.apache.tomcat.util.http.fileupload.impl.SizeLimitExceededException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionAdvice {
    @Value("${spring.servlet.multipart.max-file-size}")
    private String maxFileSize;
    @ExceptionHandler(LoginException.class)
    public ResponseEntity<Map<String, String>> handleLoginException(LoginException loginException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", loginException.getMessage());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleUserNotFoundException(UserNotFoundException userNotFoundException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", userNotFoundException.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    @ExceptionHandler(SignupException.class)
    public ResponseEntity<Map<String, String>> handleSignupException(SignupException signupException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", signupException.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
    @ExceptionHandler(WaitingListException.class)
    public ResponseEntity<Map<String, String>> handleWaitingListException(WaitingListException waitingListException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", waitingListException.getMessage());

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }
    @ExceptionHandler(UpdateException.class)
    public ResponseEntity<Map<String, String>> handleUpdateException(UpdateException updateException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", updateException.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(LocationException.class)
    public ResponseEntity<Map<String, String>> handleLocationException(LocationException locationException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", locationException.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    @ExceptionHandler(LocationNotFound.class)
    public ResponseEntity<Map<String, String>> handleLocationNotFoundException(LocationNotFound locationNotFound) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", locationNotFound.getMessage());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }
    @ExceptionHandler(UpdateStatusException.class)
    public ResponseEntity<Map<String, String>> handleStatusUpdateException(UpdateStatusException updateStatusException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", updateStatusException.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(EmailException.class)
    public ResponseEntity<Map<String, String>> handleEmailException(EmailException emailException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", emailException.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(UpdatePasswordException.class)
    public ResponseEntity<Map<String, String>> handleUpdatePasswordException(UpdatePasswordException updatePasswordException) {
        HashMap<String, String> response = new HashMap<>();
        response.put("message", updatePasswordException.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(SizeLimitExceededException.class)
    public ResponseEntity<Map<String,String>> handleSizeLimitException(SizeLimitExceededException sizeLimitExceededException){
        HashMap<String, String> response = new HashMap<>();
        response.put("message", "Image Size Is Too Large Please Upload Less "+maxFileSize+" Size Image");
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(response);
    }
    @ExceptionHandler(FileSizeLimitExceededException.class)
    public ResponseEntity<Map<String,String>> handleFileSizeLimitException(FileSizeLimitExceededException fileSizeLimitExceededException){
        HashMap<String, String> response = new HashMap<>();
        response.put("message", "Image Size Is Too Large Please Upload Less "+maxFileSize+" Size Image");
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(response);
    }
}
