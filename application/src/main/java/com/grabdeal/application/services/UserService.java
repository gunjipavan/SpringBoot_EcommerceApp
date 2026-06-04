package com.grabdeal.application.services;

import com.grabdeal.application.dto.AddressDTO;
import com.grabdeal.application.dto.UserRequest;
import com.grabdeal.application.dto.UserResponse;
import com.grabdeal.application.models.Address;
import com.grabdeal.application.models.User;
import com.grabdeal.application.repositories.UserRepository;
import io.cucumber.java.bs.A;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public List<UserResponse> fetchAllUsers(){
        return userRepository.findAll().stream()
                .map(this::mapUserModelToUserResponse).collect(Collectors.toList());
    }

    public void addUser(UserRequest userRequest){
        User user= new User();
        mapUserRequestToUserModel(user, userRequest);
        userRepository.save(user);
    }

    public Optional<UserResponse> fetchUser(long id) {
        return userRepository.findById(id).map(this::mapUserModelToUserResponse);
    }

    public boolean updateUserInfo(Long userId , UserRequest userRequest) {

        return userRepository.findById(userId)
                .map(existingUser -> {
                    mapUserRequestToUserModel(existingUser, userRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);

    }

    private void mapUserRequestToUserModel(User user, UserRequest userRequest){
        user.setPhone(Long.valueOf(userRequest.getPhone()));
        user.setName(userRequest.getName());
        user.setEmailID(userRequest.getEmailID());
        if(userRequest.getAddress() != null) {
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setZipcode(userRequest.getAddress().getZipcode());
            user.setAddress(address);
        }
    }

    public UserResponse mapUserModelToUserResponse(User user){
        UserResponse userResponse= new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setEmailID(user.getEmailID());
        userResponse.setName(user.getName());
        userResponse.setPhone(String.valueOf(user.getPhone()));
        userResponse.setRole(String.valueOf(user.getRole()));
        userResponse.setCreatedDTM(String.valueOf(user.getCreatedDTM()));
        userResponse.setUpdatedDTM(String.valueOf(user.getUpdatedDTM()));
        if(user.getAddress() != null){
            AddressDTO addressDTO= new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setZipcode(user.getAddress().getZipcode());
            addressDTO.setCreatedDTM(String.valueOf(user.getAddress().getCreatedDTM()));
            addressDTO.setUpdatedDTM(String.valueOf(user.getAddress().getUpdatedDTM()));
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }

}
