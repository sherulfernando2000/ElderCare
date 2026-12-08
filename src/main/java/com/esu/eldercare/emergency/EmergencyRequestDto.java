package com.esu.eldercare.emergency;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmergencyRequestDto {
    @NotNull private AlertType alertType;
    private String location;        // e.g. "Room 3, Building A"
}
