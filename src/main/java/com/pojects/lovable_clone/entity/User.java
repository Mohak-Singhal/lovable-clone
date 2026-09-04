package com.pojects.lovable_clone.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;

     String email;
     String passwordHash;
     String name;

     Instant createdAt;
     Instant updatedAt;
     Instant deletedAt;
}
