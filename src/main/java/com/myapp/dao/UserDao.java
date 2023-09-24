package com.myapp.dao;

import com.myapp.dto.LocationDto;
import com.myapp.dto.LoginDto;
import com.myapp.dto.UpdateUserProfileDto;
import com.myapp.dto.UserDto;
import com.myapp.dto.WaitingListUsersDto;
import com.myapp.exception.LocationException;
import com.myapp.exception.LocationNotFound;
import com.myapp.exception.LoginException;
import com.myapp.exception.SignupException;
import com.myapp.exception.UpdateException;
import com.myapp.exception.UpdateStatusException;
import com.myapp.exception.WaitingListException;
import com.myapp.payload.response.LocationResponse;
import com.myapp.payload.response.LoginMessage;
import com.myapp.payload.response.SignupResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserDao {
    SignupResponse addUser(UserDto userDTO) throws SignupException;
    LoginMessage loginUser(LoginDto loginDTO) throws LoginException;
    List<WaitingListUsersDto> getWaitingListUserDetails(String email,String status) throws WaitingListException;
    List<WaitingListUsersDto> getWaitingListUserDetailsForSelectedgender(String email,String gender,String status);
    boolean setStatusToConnected(String email)throws UpdateStatusException;
    boolean setStatusToDisconnected(String email)throws UpdateStatusException;
    String updateProfile(UpdateUserProfileDto updateUserProfileDto)throws UpdateException;
    boolean saveImage(MultipartFile file) throws UpdateException;
    String generateOtp(UserDto userDto) throws SignupException;
    String setUserLocation(LocationDto loginDto)throws LocationException;
    LocationResponse getUserLocation(String email)throws LocationException,LocationNotFound;
    List<LocationResponse> getAllUserLocation()throws LocationException,LocationNotFound;
}
