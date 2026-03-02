package com.example.loldata.DTO;

import lombok.Data;

import java.util.Set;

@Data
public class UserDTO {
    private String username;
    private String email;
    private String password;
    private Set<String> role;

}
