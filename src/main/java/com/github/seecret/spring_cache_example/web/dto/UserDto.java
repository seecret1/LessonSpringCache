package com.github.seecret.spring_cache_example.web.dto;

import com.github.seecret.spring_cache_example.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDto implements Serializable {

    private Long id;

    private String name;

    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getName());
    }
}
