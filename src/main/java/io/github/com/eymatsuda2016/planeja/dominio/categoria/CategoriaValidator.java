package io.github.com.eymatsuda2016.planeja.dominio.categoria;

import io.github.com.eymatsuda2016.planeja.common.validation.CampoInvalido;
import io.github.com.eymatsuda2016.planeja.common.validation.ValidationResult;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoriaValidator {

    @Autowired
    private CategoriaRepository repository;

    public ValidationResult validar(CategoriaForm nova) {
        var result = ValidationResult.novo();
        var existeCategoriaCadastrado = repository.existsByNome(nova.nome());

        if (existeCategoriaCadastrado) {
                result.add(new CampoInvalido("nome"
                        ,"Categoria Já Cadastrada Anteriormente" ));
                }
        return result;
    }
}
