package com.example.demo.mapper;

import com.example.demo.dto.UserDTO;
import com.example.demo.entity.Person;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;

public class UserMapper {

    public static UserDTO toDTO(User user){
        if(user == null){
            return null;
        }

        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getRole().name(),
                PersonMapper.toDTO(user.getPerson())
        );
    }

    public static User toEntity(UserDTO dto){
        if(dto == null){
            return null;
        }

        User user = new User();
        user.setId(dto.id());
        user.setUsername(dto.username());
        user.setRole(Role.valueOf(dto.role()));

        user.setPassword(null);

        Person person = PersonMapper.toEntity(dto.person());
        user.setPerson(person);

        return user;
    }
}
