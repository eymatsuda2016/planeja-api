package io.github.com.eymatsuda2016.planeja.dominio.categoria.mapper;

import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaEntity;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaForm;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {
    CategoriaEntity ToEntity(CategoriaForm nova);

    CategoriaDetalhes toDetalhes(CategoriaEntity entity);
}
