package com.bank.authservice.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true,nullable = false)
    private String userName;
    @Column(nullable = false)
    private String password;
    private boolean enable=true;  /**ye hme permanently btata h user enable hai ya disable hai**/
    private String branchId;
    private String employeeCode;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns =@JoinColumn(name = "role_id") )
    private Set<Role> roles;
    private String phoneNumber;
    private String email;
    /** hum blow jo field le rhe h, ye hme temprery btayega ki user block hai ya unBlock hai,
     * manlo User ne login attempt complete kr liye hai, mtlb agar hum limit set kr dete hai ki,
     * Ek IP ek device ID se ek bar me, user 5 bar hit kr sakta hai login Api ko, to jese hi
     * bo 5 attempt hote hai, hum user ko block kr denge jiske bad user temprary Block ho
     * jayega and 20 ya 25 minut bad bo automatic Unblock hoga, jiske bad agin he can use
     * login api
     * **/

    private boolean accountNonLocked=true;
    private int failedAttempts;
    private LocalDateTime lockedTime;
}
