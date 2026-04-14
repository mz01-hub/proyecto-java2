package com.hibernate.ferreteria.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hibernate.ferreteria.DTOs.ArticulosDTO;
import com.hibernate.ferreteria.Servicios.ArticuloService;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {
    
    @Autowired
    private ArticuloService servicio;

    @GetMapping
    public List<ArticulosDTO>listar(){
        return servicio.serv_consulta();
    }

    @GetMapping("/{id}")
    public ArticulosDTO obtenerPorId(@PathVariable Long id){
        return servicio.serv_buscaId(id);
    }

    @PostMapping
    public ArticulosDTO insertar(@RequestBody ArticulosDTO dto){
        return servicio.serv_Inserta(dto);
    }

    @PutMapping("/{id}")
    public ArticulosDTO actualizArticulo(@PathVariable Long id, @RequestBody ArticulosDTO dto){
        dto.setId(id);
        return servicio.serv_Actualiza(dto);
    }

    @DeleteMapping("/{id}")
    public String eliminarArticulo(@PathVariable Long id){
        return servicio.eliminArticulos(id);
    }

}
