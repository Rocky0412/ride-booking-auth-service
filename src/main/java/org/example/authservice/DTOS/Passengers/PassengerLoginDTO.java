package org.example.authservice.DTOS.Passengers;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PassengerLoginDTO {

    private String email;
    private String password;

}
