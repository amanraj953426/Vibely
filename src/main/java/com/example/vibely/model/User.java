package com.example.vibely.model;

import com.example.vibely.enums.Gender;
import lombok.Data;
@Data
public class User {
    private Long id;
    private String Name;
    private String UserName;
    private String Email;
    private String Phone;
    private Gender gender;
    private String Password;

}
