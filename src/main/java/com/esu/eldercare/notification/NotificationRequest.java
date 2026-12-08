package com.esu.eldercare.notification;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class NotificationRequest {
    @NotNull                   private Long userId;
    @NotBlank @Size(max = 200) private String title;
    @NotBlank                  private String body;
    @NotNull                   private NotificationCategory category;
}
