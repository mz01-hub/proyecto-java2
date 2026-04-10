package com.hibernate.ferreteria.Servicios;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.ferreteria.DTOs.ArticulosDTO;
import com.hibernate.ferreteria.Repositorios.Repo_Articulos;
import com.hibernate.ferreteria.entity.Articulo;
import com.hibernate.ferreteria.mapper.ArticuloMapper;

@Service
public class ArticuloService {

    @Autowired
    private Repo_Articulos repo;

        public List<ArticulosDTO> serv_consulta(){
        return repo.findAll().stream().map(ArticuloMapper::toDTO)
        .collect(Collectors.toList());
    }

    public ArticulosDTO serv_buscaId(Long id){
        Articulo articuloporId = repo.findById(id.intValue())
            .orElseThrow(() -> new RuntimeException("El artículo con ID " + id + " no existe."));
        return ArticuloMapper.toDTO(articuloporId);
    }

        public ArticulosDTO serv_Inserta(ArticulosDTO dto){
        Articulo articulo = ArticuloMapper.toEntity(dto);
        Articulo insertado = repo.save(articulo);
        return ArticuloMapper.toDTO(insertado);
    }

    public ArticulosDTO serv_Actualiza(ArticulosDTO dto){
        Optional<Articulo> existe = repo.findById(dto.getId().intValue());
        if(existe.isPresent()){
            Articulo articulo = existe.get();
            articulo.setNombreArticulo(dto.getNombreArticulo());
            articulo.setPrecio(dto.getPrecio());
            articulo.setExistencia(dto.getExistencia());

            Articulo actualizado = repo.save(articulo);

            return ArticuloMapper.toDTO(actualizado);
            } else {
                throw new RuntimeException("El artículo con ID " + dto.getId() + " no existe.");
            }
    }

    public String eliminArticulos(Long id){
        if(repo.existsById(id.intValue())){
            repo.deleteById(id.intValue());
            return "Artículo con ID " + id + " eliminado correctamente.";
        } else {
            return "El artículo con ID " + id + " no existe.";
        }
    }

}