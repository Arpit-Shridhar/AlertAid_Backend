package com.provider.service.JourneyService.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue /* ... */
    private Long id;
    private String name;
    private  String eamilId;
    private Long mobileNo;
    private String landMark;

}
