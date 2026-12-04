package com.pasteleria.service;
import com.pasteleria.domain.*; import java.util.*; public interface UsuarioService {List<Usuario> listar(); Usuario buscar(Integer id); void guardar(Usuario x); void eliminar(Integer id);}
