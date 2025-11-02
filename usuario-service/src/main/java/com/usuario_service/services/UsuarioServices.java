package com.usuario_service.services;

import java.util.List;

import com.usuario_service.modelos.Carro;
import com.usuario_service.modelos.Moto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.usuario_service.entities.Usuario;
import com.usuario_service.repository.UsuarioRepository;

@Service
public class UsuarioServices {

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private  UsuarioRepository userRepository;

    public List<Carro> getCarros(int usuarioId){
        List<Carro> carros = restTemplate.getForObject("http://localhost:8082/carro/usuario/" + usuarioId, List.class);
        return carros;
    }

    public List<Moto> getMoto(int usuarioId){
        List<Moto> motos = restTemplate.getForObject("http://localhost:8083/motos/usuario/" + usuarioId, List.class);
        return motos;
    }

    public List<Usuario> getAll(){
        return userRepository.findAll();
    }

    public Usuario getUsuarioById(int id){
        return userRepository.findById(id).orElse(null);
    }

    public Usuario save(Usuario usuario){
        Usuario nuevoUsuario = userRepository.save(usuario);
        return nuevoUsuario;
    }

}
