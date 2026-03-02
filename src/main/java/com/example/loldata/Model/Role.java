package com.example.loldata.Model;
import com.example.loldata.ENUM.ERole;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING) // Salva il nome del ruolo come stringa nel DB (es. "ROLE_USER")
    @Column(length = 20)
    private ERole name;
}