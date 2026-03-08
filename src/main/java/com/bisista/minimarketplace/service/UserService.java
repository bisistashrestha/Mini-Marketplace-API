package com.bisista.minimarketplace.service;

import com.bisista.minimarketplace.dto.AddUserRequestDto;
import com.bisista.minimarketplace.dto.UserDto;
import com.bisista.minimarketplace.entity.User;

public interface UserService {
    UserDto createNewUser(AddUserRequestDto addUserRequestDto);

    User getUserByEmail(String email);

    void save(User user);

    User getByToken(String token);
}
