package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

public class User implements Serializable {
    private UUID id;
    private String fullName;
    private int age;
    private String email;
    private String password;
    private LocalDateTime localDateTime;

    public User(UUID id, String fullName, int age, String email, String password, LocalDateTime localDateTime) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.email = email;
        this.password = password;
        this.localDateTime = localDateTime;
    }


    public UUID getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", localDateTime=" + localDateTime +
                '}';
    }
}
