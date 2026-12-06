package org.example.authservice.Entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name="passenger_auth")
public class PassengerAuth extends BaseEntity {

    @Column(unique = true)
    private String email;
    private String password;
    private Long no_service= 0L;
   final private String role="PASSENGER";
}
