package com.example.scaler.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Instructor extends BaseModel{

    private String name;
    private String email;
}
