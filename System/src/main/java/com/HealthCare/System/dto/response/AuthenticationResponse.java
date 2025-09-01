package com.HealthCare.System.dto.response;

import com.HealthCare.System.model.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    private String token;
    private Long userId;
    private String email;
    private String role; // Keep as String for API responses

    // Add custom builder method to handle enum conversion
    public static class AuthenticationResponseBuilder {
        private String role;

        public AuthenticationResponseBuilder role(Role role) {
            this.role = role != null ? role.name() : null;
            return this;
        }

        public AuthenticationResponseBuilder role(String role) {
            this.role = role;
            return this;
        }
    }
}