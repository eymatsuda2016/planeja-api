package io.github.com.eymatsuda2016.planeja.dominio.categoria;

import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.com.eymatsuda2016.planeja.dominio.categoria.dto.CategoriaForm;

public interface CategoriaMapper {
    CategoriaEntity ToEntity(CategoriaForm nova);

    CategoriaDetalhes toDetalhes(CategoriaEntity entity);
}
