package com.mthor.lifebooking.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    private Long id;
    private String name;
    private String lastName;
    private String document;
    private String email;
    private String phone;

}
