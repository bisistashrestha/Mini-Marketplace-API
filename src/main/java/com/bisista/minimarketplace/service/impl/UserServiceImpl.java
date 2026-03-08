package com.bisista.minimarketplace.service.impl;

import com.bisista.minimarketplace.dto.AddUserRequestDto;
import com.bisista.minimarketplace.dto.LoginDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.User;
import com.bisista.minimarketplace.repository.UserRepository;
import com.bisista.minimarketplace.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto createNewUser(AddUserRequestDto addUserRequestDto) {
        User newUser = modelMapper.map(addUserRequestDto, User.class);
        User user = userRepository.save(newUser);
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public User getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "User Not found with Email: " + email));
        return modelMapper.map(user, User.class);
    }

    @Override
    public void save(User user) {
        userRepository.save(user);
    }

    @Override
    public User getByToken(String token) {
        User user = userRepository.findByToken(token)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "User Session time out."));
        return modelMapper.map(user, User.class);
    }


}
