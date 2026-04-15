package com.example.demo123.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Employee {
    @Size(min=6, max=12, message = "Size should be less than 12 and more than 6 char")
    private String name;
    @NotNull
    private int id;
    private Address address;
}
