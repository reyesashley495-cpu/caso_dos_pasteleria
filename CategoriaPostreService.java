package com.pasteleria.service;
import com.pasteleria.domain.*; import java.util.*; public interface CategoriaPostreService {List<CategoriaPostre> listar(); CategoriaPostre buscar(Integer id); void guardar(CategoriaPostre x); void eliminar(Integer id);}
