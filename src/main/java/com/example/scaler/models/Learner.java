package com.example.scaler.models;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Entity;
@Setter
@Getter
@Entity
public class Learner extends BaseModel{

    private String name;
    private String email;

}
