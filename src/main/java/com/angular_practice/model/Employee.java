package com.angular_practice.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Entity
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;
    @Column(name = "full_name")
    String fullName;
    @Column
    String email;
    @Column(name = "phone_number")
    String phoneNumber;
    @Column(name = "birth_date")
    Date birthDate;
}
