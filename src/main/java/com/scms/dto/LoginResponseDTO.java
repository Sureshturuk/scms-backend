package com.scms.dto;

/**
 * Response returned after a successful login. This is the object the
 * Angular client persists in LocalStorage to represent the session.
 */
public class LoginResponseDTO {

    private Long id;
    private String username;
    private String fullName;
    private String role;
    private String message;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(Long id, String username, String fullName, String role, String message) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.role = role;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String username;
        private String fullName;
        private String role;
        private String message;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder role(String role) {
            this.role = role;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public LoginResponseDTO build() {
            return new LoginResponseDTO(id, username, fullName, role, message);
        }
    }
}