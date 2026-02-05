package com.example.vibely.dto.request;

import com.example.vibely.enums.Gender;
import lombok.Data;

@Data
public class UserRequestDto {
    private Long id;
    private String Name;
    private String UserName;
    private String Email;
    private String Phone;
    private Gender gender;
}
