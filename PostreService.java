package com.pasteleria.service;
import com.pasteleria.domain.*; import java.util.*; public interface PostreService {List<Postre> listar(); Postre buscar(Integer id); void guardar(Postre x); void eliminar(Integer id);}
