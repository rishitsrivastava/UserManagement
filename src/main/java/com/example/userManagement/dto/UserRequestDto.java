package com.example.userManagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class UserRequestDto {

    @Positive(message = "Id must be positive")
    private int Id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
