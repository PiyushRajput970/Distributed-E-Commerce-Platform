package com.ecommerce.service;

import com.ecommerce.DTO.AddressResponse;
import com.ecommerce.DTO.UserRequest;
import com.ecommerce.DTO.UserResponse;
import com.ecommerce.Entity.Address;
import com.ecommerce.Entity.User;
import com.ecommerce.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

   // List<User> userList = new ArrayList<>();
    //public Long id = 1L;


    public List<UserResponse> getAllUsers(){
       // return userList;
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse).collect(Collectors.toList());
    }


    public String addUser(UserRequest userRequest){
       // user.setId(id++);
       // userList.add(user);
        User user = mapToUser(userRequest);
        userRepository.save(user);
        return "User Added Successfully";
    }

    public Optional<UserResponse> getUserById(String id){

       // return userList.stream().filter(user -> user.getId().equals(id)).findFirst();
        return userRepository.findById(String.valueOf(id))
                .map(this::mapToUserResponse);

    }
    public boolean updateUser(UserRequest userRequest , String id){

        return userRepository.findById(String.valueOf(id))
                .map(existingUser->{
                    existingUser = mapToUser(userRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);

       /* return userList.stream().filter(user1 -> user1.getId().equals(id)).findFirst()
                .map(existingUser->{
                    existingUser.setFirstName(user.getFirstName());
                    existingUser.setLastname(user.getLastname());
                    return true;
                }).orElse(false);
                */


        /*Optional<User> user1 = getUserById(id);
        if(user1.isPresent()){
            user1.get().setLastname(user.getLastname());
            user1.get().setFirstName(user.getFirstName());
            return "User Updated Successfully";
        }else{
            return "User not found";
        }*/
    }

    public UserResponse mapToUserResponse(User user){
        UserResponse ur = new UserResponse();
        ur.setId(user.getId().toString());
        ur.setFirstName(user.getFirstName());
        ur.setLastname(user.getLastname());
        ur.setEmail(user.getEmail());
        ur.setMobile(user.getMobile());
        ur.setRole(user.getRole());
        if(user.getAddress()!=null){
            AddressResponse ar = new AddressResponse();
            ar.setStreet(user.getAddress().getStreet());
            ar.setCity(user.getAddress().getCity());
            ar.setState(user.getAddress().getState());
            ar.setCountry(user.getAddress().getCountry());
            ar.setPincode(user.getAddress().getPincode());
            ur.setAddress(ar);
        }

        return ur;

    }

    public User mapToUser(UserRequest userRequest){
        User user = new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastname(userRequest.getLastname());
        user.setEmail(userRequest.getEmail());
        user.setMobile(userRequest.getMobile());
        if(userRequest.getAddress()!=null){
            Address address = new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setPincode(userRequest.getAddress().getPincode());
            user.setAddress(address);
        }

        return user;
    }
}
