package com.mycompany.business.repositories;

import org.springframework.data.repository.CrudRepository;

import com.mycompany.business.entities.NominaEmpleado;

/** Acceso a la tabla nominas. */
public interface NominaRepository extends CrudRepository<NominaEmpleado, String> {

}