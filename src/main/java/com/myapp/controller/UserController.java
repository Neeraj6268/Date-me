package com.myapp.controller;

import com.myapp.dao.UserDao;
import com.myapp.dto.LocationDto;
import com.myapp.dto.LoginDto;
import com.myapp.dto.UpdateUserProfileDto;
import com.myapp.dto.UserDto;
import com.myapp.dto.WaitingListUsersDto;
import com.myapp.exception.*;
import com.myapp.payload.response.*;
import com.myapp.utility.StringToUserConverter;
import org.apache.tomcat.util.http.fileupload.impl.FileSizeLimitExceededException;
import org.apache.tomcat.util.http.fileupload.impl.SizeLimitExceededException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
public class UserController {
    @Autowired
    private UserDao userDao;

    @PostMapping(path = "/signup")
    public ResponseEntity<SignupResponse> saveUser(@RequestBody UserDto userDto)
            throws SignupException
    {
      SignupResponse response = userDao.addUser(userDto);
      return ResponseEntity.ok(response);
    }
    @PostMapping(path = "/login")
    public ResponseEntity<LoginMessage> loginUser(@RequestBody LoginDto loginDto) throws LoginException
    {
        LoginMessage loginResponse = userDao.loginUser(loginDto);
        return ResponseEntity.ok(loginResponse);
    }
    @GetMapping(path = "/waiting-list-users/{email}/{status}")
    public ResponseEntity<List<WaitingListUsersDto>> getWaitingListUsers(@PathVariable String email
            ,@PathVariable String status) throws WaitingListException {
        return ResponseEntity.ok(userDao.getWaitingListUserDetails(email,status));
    }
    @GetMapping(path = "/waiting-list-users-for-selected-gender/{email}/{gender}/{status}")
    public ResponseEntity<List<WaitingListUsersDto>> getWaitingListUsersForSelectedGender(@PathVariable String email
            ,@PathVariable String gender,@PathVariable String status)throws WaitingListException{
        return ResponseEntity.ok(userDao.getWaitingListUserDetailsForSelectedgender(email,gender,status));
    }

    @PutMapping(path = "/update-status-to-connected/{email}")
    public ResponseEntity<Boolean> updateStatusToConnected(@PathVariable String email)throws UpdateStatusException{
         return  ResponseEntity.ok(userDao.setStatusToConnected(email));
    }
    @PutMapping(path = "/update-status-to-disconnected/{email}")
    public ResponseEntity<Boolean> updateStatusToDisconnected(@PathVariable String email)throws UpdateStatusException{
         return ResponseEntity.ok( userDao.setStatusToDisconnected(email));
    }
    @PutMapping(path = "/update-profile")
    public ResponseEntity<UpdateProfileResponse> updateProfile(@RequestBody UpdateUserProfileDto updateUserProfileDto
            ) throws UpdateException {

//        StringToUserConverter converter=new StringToUserConverter();
//        UpdateUserProfileDto updateUserProfileDto1=converter.convert(updateUserProfileDto);
        UpdateProfileResponse response= userDao.updateProfile(updateUserProfileDto);

        return ResponseEntity.ok(response);
    }
    @PutMapping(path = "/update-profile-photo/{email}")
    public ResponseEntity<UpdateProfilePhotoResponse> updateProfilePhoto(@PathVariable String email
            ,@RequestParam("profilePhoto") MultipartFile profilePhoto) throws UpdateException, SizeLimitExceededException
    , FileSizeLimitExceededException {
        System.out.println("Inside api...");

//        StringToUserConverter converter=new StringToUserConverter();
//        UpdateUserProfileDto updateUserProfileDto1=converter.convert(updateUserProfileDto);
        UpdateProfilePhotoResponse response= userDao.updateProfilePhoto(email,profilePhoto);

//        return ResponseEntity.status(HttpStatus.OK).contentType(MediaType.valueOf("image/png")).body(response);
        return ResponseEntity.ok(response);
    }
    @PostMapping(path = "/save-image")
    public ResponseEntity<Boolean> updateProfile2(@RequestParam("file") MultipartFile multipartFile) throws UpdateException {
        boolean response= userDao.saveImage(multipartFile);
        return ResponseEntity.ok(response);
    }
    @PutMapping(path = "/set-location")
    public ResponseEntity<SetLocationResponse> setUserLocation(@RequestBody LocationDto locationDto) throws LocationException {
        SetLocationResponse response= userDao.setUserLocation(locationDto);
        return ResponseEntity.ok(response);
    }
    @GetMapping(path="/get-location/{email}")
     public ResponseEntity<LocationResponse> getUserLocation(@PathVariable String email) throws LocationException,LocationNotFound {
        LocationResponse response= userDao.getUserLocation(email);
        return ResponseEntity.ok(response);
    }
    @GetMapping(path="/get-all-users-location")
     public ResponseEntity<List<LocationResponse>> getUserLocation() throws LocationException,LocationNotFound {
        List<LocationResponse> response= userDao.getAllUserLocation();
        return ResponseEntity.ok(response);
    }
    @GetMapping(path="/send-otp/{email}")
    public ResponseEntity<Integer> getOtp(@PathVariable String email) throws EmailException {
        Integer response= userDao.sendOtp(email);
        return ResponseEntity.ok(response);
    }
    @PutMapping(path="/update-password/{email}/{password}")
    public ResponseEntity<UpdatePasswordResponse> updatePassword(@PathVariable String email
            , @PathVariable String password) throws UpdatePasswordException {
        UpdatePasswordResponse response= userDao.updatePassword(email,password);
        return ResponseEntity.ok(response);
    }
    @GetMapping(path="/get-current-user/{email}")
    public ResponseEntity<CurrentUserResponse> getCurrentUser(@PathVariable String email
           ) throws UserNotFoundException {
        CurrentUserResponse response= userDao.getCurrentUserData(email);
        return ResponseEntity.ok(response);
    }
    @GetMapping(path="/get-user-status/{email}")
    public ResponseEntity<UserStatusResponse> getUserStatus(@PathVariable String email
    ) throws UserNotFoundException {
        System.out.println("Inside status..");
        UserStatusResponse response= userDao.getUserStatus(email);
        return ResponseEntity.ok(response);
    }
}
