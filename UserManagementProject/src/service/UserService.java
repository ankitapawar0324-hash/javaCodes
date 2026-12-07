package service;

import customException.UserInfoNotAvailableException;
import customException.UserNotFoundException;


public interface UserService 
{
    void createUser();
    
    void displayUserInfo() throws UserInfoNotAvailableException;
    
    void updateUserInfo();
    
    void deleteUserInfo()  throws UserNotFoundException;
}
