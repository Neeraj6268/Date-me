package com.myapp.impl;

import com.myapp.dao.UserDao;
import com.myapp.dto.LocationDto;
import com.myapp.dto.LoginDto;
import com.myapp.dto.UpdateUserProfileDto;
import com.myapp.dto.UserDto;
import com.myapp.dto.WaitingListUsersDto;
import com.myapp.entity.User;
import com.myapp.exception.*;
import com.myapp.payload.response.*;
import com.myapp.repositry.UserRepositry;
import com.myapp.utility.EmailUtility;
import com.myapp.utility.ImageUtility;
import com.myapp.utility.OtpUtility;
import com.myapp.utility.StringToUserConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

@Service
public class UserDaoImpl implements UserDao {
    @Autowired
    private UserRepositry userRepositry;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Lazy
    @Autowired
    private EmailUtility emailUtility;
    private static final Logger logger = Logger.getLogger(UserDaoImpl.class.getName());

    @Override
    public SignupResponse addUser(UserDto userDto) throws SignupException {
        User userTemp = userRepositry.findByEmail(userDto.getEmail());
        SignupResponse signupResponse = new SignupResponse();
        if (userTemp == null) {
            User user = new User(userDto.getId(), userDto.getEmail(), userDto.getName(),
                    userDto.getGender(), this.passwordEncoder.encode(userDto.getPassword()),
                    "disconnected", "NoProfileSelected", "NoProfileSelected",
                    true, false, null, 0, 0);
            userRepositry.save(user);
            signupResponse.setMessage("Registration Successfull!");
            signupResponse.setStatus(true);
        } else {
            throw new SignupException("User Already Registered!");
        }
        return signupResponse;
    }

    @Override
    public LoginMessage loginUser(LoginDto loginDTO) throws LoginException {
        User foundUser = userRepositry.findByEmail(loginDTO.getEmail());
        if (foundUser != null) {
            String password = loginDTO.getPassword();
            String encodedPassword = foundUser.getPassword();
            Boolean isPwdRight = passwordEncoder.matches(password, encodedPassword);
            if (isPwdRight) {
                Optional<User> user = userRepositry.findOneByEmailAndPassword(loginDTO.getEmail(), encodedPassword);
                if (user.isPresent()) {
                    return new LoginMessage(foundUser.getId(), "Login Success", foundUser.getName(),
                            foundUser.getEmail(), foundUser.getFbProfileUrl(), foundUser.getInstaProfileUrl(),
                            foundUser.isPaidUser(), null,foundUser.getGender());
                } else {
                    throw new LoginException("Something went wrong!!");
                }
            } else {
                throw new LoginException("password Not Match");
            }
        } else {
            throw new LoginException("Email not exits");
        }
    }

    @Override
    public List<WaitingListUsersDto> getWaitingListUserDetails(String email, String status)
            throws WaitingListException {
        List<WaitingListUsersDto> waitingListUsers = new ArrayList<>();
        User userTemp = userRepositry.findByEmail(email);
        if(userTemp==null){
            throw new WaitingListException("Something Went Wrong");
        }
        userTemp.setStatus(status);
        try{
            userRepositry.save(userTemp);
        }
        catch (OptimisticLockingFailureException exception){
            throw new WaitingListException(exception.getMessage());
        }
        List<User> users = userRepositry.findAll();

        for (User user : users) {
            if (user.getStatus().equalsIgnoreCase(status) && !user.getEmail().equalsIgnoreCase(email)) {
                WaitingListUsersDto waitingListUsersDto = new WaitingListUsersDto();
                waitingListUsersDto.setName(user.getName());
                waitingListUsersDto.setEmail(user.getEmail());
                waitingListUsersDto.setStatus(user.getStatus());
                waitingListUsers.add(waitingListUsersDto);
            }
        }
        // if(waitingListUsers.isEmpty()){
        // userTemp.setStatus("disconnected");
        // userRepositry.save(userTemp);
        // throw new WaitingListException("No Online user available now please try after
        // sometime!!");
        // }
        return waitingListUsers;
    }

    @Override
    public List<WaitingListUsersDto> getWaitingListUserDetailsForSelectedgender(String email, String gender,
            String status)throws WaitingListException {
        List<WaitingListUsersDto> waitingListUsers = new ArrayList<>();
        User userTemp = userRepositry.findByEmail(email);
        if (userTemp==null){
            throw new WaitingListException("Something Went Wrong");
        }
        userTemp.setStatus(status);
        try{
            userRepositry.save(userTemp);
        }
        catch (OptimisticLockingFailureException exception){
            throw new WaitingListException(exception.getMessage());
        }
        List<User> users = userRepositry.findAll();
        for (User user : users) {
            if (user.getStatus().equalsIgnoreCase(status) && !user.getEmail().equalsIgnoreCase(email)
                    && user.getStatus().equalsIgnoreCase(gender)) {
                WaitingListUsersDto waitingListUsersDto = new WaitingListUsersDto();
                waitingListUsersDto.setName(user.getName());
                waitingListUsersDto.setEmail(user.getEmail());
                waitingListUsersDto.setStatus(user.getStatus());
                waitingListUsers.add(waitingListUsersDto);
            }
        }
        return waitingListUsers;
    }

    @Override
    public boolean setStatusToConnected(String email)throws UpdateStatusException {
        User user = userRepositry.findByEmail(email);
        if (user == null) {
           throw new UpdateStatusException("Something Went Wrong!");
        } 
            user.setStatus("connected");
            User savedUser = userRepositry.save(user);
            return true;
    }

    @Override
    public boolean setStatusToDisconnected(String email)throws UpdateStatusException {
        User user = userRepositry.findByEmail(email);
        if (user == null) {
           throw new UpdateStatusException("Something Went Wrong!");
        } 
            user.setStatus("disconnected");
            User savedUser = userRepositry.save(user);
            return true;
    
    }

    @Override
    public UpdateProfileResponse updateProfile(UpdateUserProfileDto updateUserProfileDto)
            throws UpdateException {
        logger.info("updateUserProfileDto: " + updateUserProfileDto );
//        StringToUserConverter stringToUserConverter=new StringToUserConverter();
//        User updateUserProfileDto= stringToUserConverter.convert(profileDetails);
        User foundUser = userRepositry.findByEmail(updateUserProfileDto.getEmail());
        if (foundUser == null) {
            throw new UpdateException("Something Went Wrong, Please Try Again Later!");
        }


        foundUser.setName(updateUserProfileDto.getName());
        foundUser.setGender(updateUserProfileDto.getGender());
        if (updateUserProfileDto.getFbProfileUrl()!=null && !updateUserProfileDto.getFbProfileUrl().isBlank()) {
            foundUser.setFbProfileUrl(updateUserProfileDto.getFbProfileUrl());
        }
        if (updateUserProfileDto.getInstaProfileUrl()!=null && !updateUserProfileDto.getInstaProfileUrl().isBlank()) {
            foundUser.setInstaProfileUrl(updateUserProfileDto.getInstaProfileUrl());
        }
        User savedUser=userRepositry.save(foundUser);

        UpdateProfileResponse updateProfileResponse=new UpdateProfileResponse();
        updateProfileResponse.setName(savedUser.getName());
        updateProfileResponse.setEmail(savedUser.getEmail());
        updateProfileResponse.setMessage("Profile Updated Successfully!");
        updateProfileResponse.setFbProfileUrl(savedUser.getFbProfileUrl());
        updateProfileResponse.setInstaProfileUrl(savedUser.getInstaProfileUrl());
        updateProfileResponse.setGender(savedUser.getGender());

        return updateProfileResponse;
    }

    @Override
    public UpdateProfilePhotoResponse updateProfilePhoto(String email,MultipartFile profilePhoto) throws UpdateException {
        logger.info( ", profilePhoto: " + profilePhoto);
        User foundUser = userRepositry.findByEmail(email);
        if (foundUser == null) {
            throw new UpdateException("Something Went Wrong, Please Try Again Later!");
        }
        if (profilePhoto==null) {
            System.out.println("Inside profile if");
            foundUser.setProfilePhoto(null);
        }
        else{
            try{
                foundUser.setProfilePhoto(ImageUtility.compressImage(profilePhoto.getBytes()));
            }
            catch(IOException exception){
                throw new UpdateException(exception.getMessage());
            }
        }
        User savedUser= userRepositry.save(foundUser);
        UpdateProfilePhotoResponse updateProfilePhotoResponse=new UpdateProfilePhotoResponse( ImageUtility.decompressImage(savedUser.getProfilePhoto()));
        return updateProfilePhotoResponse;
    }

    @Override
    public boolean saveImage(MultipartFile file) throws UpdateException {
        if (!file.isEmpty()) {
            System.out.println("Inside If..");
            String filename = UUID.randomUUID().toString() + "." + file
                    .getOriginalFilename();

            // Save the image to the user's local file system.
            File imageFile = new File(System.getProperty("user.home") + File.separator, filename);
            // File imageFile = new File(System.getProperty("user.home") + File.separator +
            // "images", filename);

            try {
                file.transferTo(imageFile);
            } catch (IOException ioException) {
                throw new UpdateException(ioException.getMessage());
            }

            return true;
        }
        return false;
    }

    @Override
    public String generateOtp(UserDto userDto) throws SignupException {
        return null;
    }

    @Override
    public SetLocationResponse setUserLocation(LocationDto locationDto) throws LocationException {
        User foundUser = userRepositry.findByEmail(locationDto.getEmail());
        if (foundUser == null) {
            throw new LocationException("Something Went Wrong, User Not Found By Email.");
        }
        foundUser.setCurrLatitude(locationDto.getCurrLatitude());
        foundUser.setCurrLongitude(locationDto.getCurrLongitude());
        userRepositry.save(foundUser);

        return new SetLocationResponse("User Location Updated Successfully!");
    }

    @Override
    public LocationResponse getUserLocation(String email) throws LocationException,LocationNotFound {
        User foundUser = userRepositry.findByEmail(email);
        if (foundUser == null) {
            throw new LocationException("Something Went Wrong, User Not Found By Email.");
        }
        if (foundUser.getCurrLatitude()==0) {
            throw new LocationNotFound("User Location Not Found!");
        }

        LocationResponse locationResponse = new LocationResponse();
        locationResponse.setId(foundUser.getId());
        locationResponse.setEmail(foundUser.getEmail());
        locationResponse.setName(foundUser.getName());
        locationResponse.setFbProfileUrl(foundUser.getFbProfileUrl());
        locationResponse.setInstaProfileUrl(foundUser.getInstaProfileUrl());
        locationResponse.setCurrLatitude(foundUser.getCurrLatitude());
        locationResponse.setCurrLongitude(foundUser.getCurrLongitude());
        locationResponse.setGender(foundUser.getGender());
        if(foundUser.getProfilePhoto()==null){
            locationResponse.setProfilePhoto(null);
        }else {
            locationResponse.setProfilePhoto(ImageUtility.decompressImage(foundUser.getProfilePhoto()));
        }

        return locationResponse;
    }

    @Override
    public List<LocationResponse> getAllUserLocation() throws LocationException,LocationNotFound {
        List<User> allUsers = userRepositry.findAll();
        if (allUsers == null) {
            throw new LocationException("Something Went Wrong, please try again later.");
        }
        List<LocationResponse> allUserLocations = new ArrayList<>();
        for (User user : allUsers) {
            if ((user.getCurrLatitude() !=0) ){
                LocationResponse locationResponse = new LocationResponse();
                locationResponse.setId(user.getId());
                locationResponse.setEmail(user.getEmail());
                locationResponse.setName(user.getName());
                locationResponse.setFbProfileUrl(user.getFbProfileUrl());
                locationResponse.setInstaProfileUrl(user.getInstaProfileUrl());
                locationResponse.setCurrLatitude(user.getCurrLatitude());
                locationResponse.setCurrLongitude(user.getCurrLongitude());
                locationResponse.setGender(user.getGender());
                if(user.getProfilePhoto()!=null){
                    locationResponse.setProfilePhoto(ImageUtility.decompressImage(user.getProfilePhoto()));
                }
                else {
                    locationResponse.setProfilePhoto(null);
                }
                allUserLocations.add(locationResponse);
            }
        }
        if(allUserLocations.isEmpty()){
            throw new LocationNotFound("No Users Found!!");
        }
        return allUserLocations;

    }

    @Override
    public Integer sendOtp(String email)throws EmailException  {
       Integer otp= OtpUtility.generateOTP(4);
        String message = "Dear User,\n" +
                "\n" +
                "You have requested to reset your password for your cherishmate account. To proceed with the password reset, please use the following One-Time Password (OTP):\n" +
                "\n" +
                "OTP: " +otp +" \n"+
                "\n" +
                "Please enter this OTP on the password reset page to complete the process. This OTP is valid for a limited time.\n" +
                "\n" +
                "If you did not initiate this password reset request, please disregard this email. Your account security is important to us.\n" +
                "\n" +
                "Thank you for using cherishmate.";
        this.emailUtility.send(email, " Password Reset OTP", message);
        return otp;
    }

    @Override
    public UpdatePasswordResponse updatePassword(String email, String password) throws UpdatePasswordException {
        User foundUser=userRepositry.findByEmail(email);
        if(foundUser==null){
            throw new UpdatePasswordException("Wrong Email Id");
        }
        foundUser.setPassword( this.passwordEncoder.encode(password));
        User savedUser=userRepositry.save(foundUser);
        if(savedUser==null){
            throw new UpdatePasswordException("Something Went Wrong, Please Try Again Later!!");
        }
        UpdatePasswordResponse updatePasswordResponse=new UpdatePasswordResponse();
        updatePasswordResponse.setMsg("Password Updated Successfully!");
        return updatePasswordResponse;
    }

    @Override
    public CurrentUserResponse getCurrentUserData(String email) throws UserNotFoundException {
        User foundUser=userRepositry.findByEmail(email);
        if(foundUser==null){
            throw new UserNotFoundException("User Not Found By Email");
        }

        CurrentUserResponse currentUserResponse=new CurrentUserResponse();

        currentUserResponse.setId(foundUser.getId());
        currentUserResponse.setEmail(foundUser.getEmail());
        currentUserResponse.setName(foundUser.getName());
        currentUserResponse.setGender(foundUser.getGender());
        currentUserResponse.setActiveUser(foundUser.isActiveUser());
        currentUserResponse.setPaidUser(foundUser.isPaidUser());
        currentUserResponse.setFbProfileUrl(foundUser.getFbProfileUrl());
        currentUserResponse.setInstaProfileUrl(foundUser.getInstaProfileUrl());
        currentUserResponse.setProfilePhoto(foundUser.getProfilePhoto());
        if(foundUser.getProfilePhoto()!=null){
            currentUserResponse.setProfilePhoto(ImageUtility.decompressImage(foundUser.getProfilePhoto()));
        }
        else {
            currentUserResponse.setProfilePhoto(null);
        }
        currentUserResponse.setCurrLatitude(foundUser.getCurrLatitude());
        currentUserResponse.setCurrLongitude(foundUser.getCurrLongitude());

        return currentUserResponse;
    }

    @Override
    public UserStatusResponse getUserStatus(String email) throws UserNotFoundException {
        System.out.println("Inside get status..");
        User foundUser=userRepositry.findByEmail(email);

        if(foundUser==null){
            throw new UserNotFoundException("User Not Found By Email");
        }
        System.out.println("Inside get status..");
        UserStatusResponse userStatusResponse=new UserStatusResponse();
        userStatusResponse.setStatus(foundUser.getStatus());

        return userStatusResponse;
    }

}
