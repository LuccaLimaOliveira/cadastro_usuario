package com.developer.cadastro_usuario.infrastructure.repository;

import com.developer.cadastro_usuario.infrastructure.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

//Interface facilitador | JPA= Métdos prontos salvar bd, etc | <Name Table, Tipo de dado ID>
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    //Caso der algum erro não pode deletar
    @Transactional
    void deleteByEmail(String email);

}
