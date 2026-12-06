package org.example.authservice.DTOS.Drivers;


import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DriverLoginDTO {
    private String email;
    private String password;
}
