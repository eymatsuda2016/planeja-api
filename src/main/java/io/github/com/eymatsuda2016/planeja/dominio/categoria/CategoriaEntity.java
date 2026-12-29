package io.github.com.eymatsuda2016.planeja.dominio.categoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Entity
@Getter
@Setter
public class CategoriaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private Boolean ativo;

    @PrePersist
    public void prePersist() {
        setAtivo(true);
    }
}
