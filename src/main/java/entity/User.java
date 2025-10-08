package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "user_tab")
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class User {
    @GeneratedValue(generator = "user_gen", strategy = GenerationType.IDENTITY)
    @SequenceGenerator(sequenceName = "User_seq" , name = "user" , allocationSize = 1)
    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private int number;

}
