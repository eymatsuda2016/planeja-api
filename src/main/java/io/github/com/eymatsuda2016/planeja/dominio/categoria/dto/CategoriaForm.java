package io.github.com.eymatsuda2016.planeja.dominio.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaForm(
        @NotBlank(message = "Campo Mandatório.")
        String nome){
}
