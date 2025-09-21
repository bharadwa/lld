package com.example.scaler.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity(name="lectures")
@Data
public class Lecture extends BaseModel{

    private String name;
    private String description;
}
