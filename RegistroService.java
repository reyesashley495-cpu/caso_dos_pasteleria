package com.pasteleria.service;
import com.pasteleria.domain.Usuario; public interface RegistroService {void registrar(Usuario usuario); boolean activar(String token);}
