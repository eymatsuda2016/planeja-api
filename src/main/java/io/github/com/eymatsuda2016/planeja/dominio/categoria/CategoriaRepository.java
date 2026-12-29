package io.github.com.eymatsuda2016.planeja.dominio.categoria;

import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, UUID> {
     boolean existsByNome(String nome);
}
