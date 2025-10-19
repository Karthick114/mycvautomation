package com.karthick.cv;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MyCv {
    private String name;
    private int age;
    private String address;
    private String email;
    private String qualification;
    private String skills;
    private String experience;
}
