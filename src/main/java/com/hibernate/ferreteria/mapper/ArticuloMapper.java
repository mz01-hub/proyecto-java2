package com.hibernate.ferreteria.mapper;

import com.hibernate.ferreteria.DTOs.ArticulosDTO;
import com.hibernate.ferreteria.entity.Articulo;

public class ArticuloMapper {
    public static ArticulosDTO toDTO(Articulo articulo) {
        return new ArticulosDTO(
            Long.valueOf(articulo.getId()),
            articulo.getNombreArticulo(),
            articulo.getPrecio(),
            articulo.getExistencia()
        );
    }

    public static Articulo toEntity(ArticulosDTO articuloDTO) {
        Articulo articulo = new Articulo();
        if (articuloDTO.getId() != null) {
            articulo.setId(articuloDTO.getId().intValue());
        }
        articulo.setNombreArticulo(articuloDTO.getNombreArticulo());
        articulo.setPrecio(articuloDTO.getPrecio());
        articulo.setExistencia(articuloDTO.getExistencia());
        return articulo;
    }

}
