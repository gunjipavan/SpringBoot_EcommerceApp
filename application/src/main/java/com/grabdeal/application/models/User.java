package com.grabdeal.application.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.action.internal.OrphanRemovalAction;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
//when a bean is converted into entity then it must have @Id @GeneratedValue annotates to define primary key and it must have noArgsConstructor to allow spring to create instance for consumers
//@AllArgsConstructor//this is optional for spring but as it is needed for business logics
@Entity(name = "user_datatable")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long phone;
    private String emailID;
    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.CUSTOMER;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;
    @CreationTimestamp
    private LocalDateTime createdDTM;
    @UpdateTimestamp
    private LocalDateTime updatedDTM;

}
