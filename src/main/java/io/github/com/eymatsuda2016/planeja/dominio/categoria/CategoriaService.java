package io.github.com.eymatsuda2016.planeja.dominio.categoria;

import io.github.com.eymatsuda2016.planeja.common.exceptions.RegistroNaoEncontradoException;
import io.github.com.eymatsuda2016.planeja.common.exceptions.ValidationException;
import io.github.com.eymatsuda2016.planeja.common.validation.ValidationResult;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaEntity;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaForm;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.mapper.CategoriaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.UUID;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaValidator validator;
    @Autowired
    private CategoriaMapper mapper;
    @Autowired
    private CategoriaRepository repository;


    public CategoriaDetalhes criar( CategoriaForm nova) {
        ValidationResult result = validator.validar(nova);

        if(result.isInvalid()){
          throw  new ValidationException(result.getCampoInvalidos());
        }

        CategoriaEntity entity = mapper.ToEntity(nova);
        repository.save(entity);
        return mapper.toDetalhes(entity);
    }

    public Page<CategoriaDetalhes> listar(PageRequest pageRequest) {
        return repository
                .findAll(pageRequest)
                .map(mapper::toDetalhes);
    }
    @Transactional
    public void mudarStatus(UUID id) {
        var categoria = repository
                .findById(id)
                .orElseThrow(RegistroNaoEncontradoException::new);

        categoria.setAtivo(!categoria.getAtivo());
        //repository.save(categoria);
    }
}
