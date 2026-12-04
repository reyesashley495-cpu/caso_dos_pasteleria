package com.pasteleria.service;
import com.pasteleria.domain.*; import java.util.*; public interface ParametroService {List<Parametro> listar(); Parametro buscar(Integer id); void guardar(Parametro x); void eliminar(Integer id);}
