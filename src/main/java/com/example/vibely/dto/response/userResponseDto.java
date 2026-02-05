package com.example.vibely.dto.response;

import com.example.vibely.enums.Gender;
import lombok.Data;

@Data
public class userResponseDto {
    private Long id;
    private String Name;
    private String UserName;
    private String Email;
    private Gender gender;
    private String Phone;

}
