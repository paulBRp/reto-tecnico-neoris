package com.banco.gestionclientes.infraestructura.output.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.banco.gestionclientes.infraestructura.output.persistence.entity.ClienteEntity;

@Repository
public interface ClienteRepositoryJpa extends JpaRepository<ClienteEntity, Long> {
	Optional<ClienteEntity> findByClienteId(String clienteId);

	Optional<ClienteEntity> findByIdentificacion(String clienteId);

}
