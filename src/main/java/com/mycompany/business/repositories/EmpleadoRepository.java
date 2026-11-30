package com.mycompany.business.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.mycompany.business.entities.Empleado;

/**
 * Sustituye a EmpleadoDAO: Spring Data JPA genera la implementación.
 * findById, save, existsById... ya vienen hechos en CrudRepository.
 */
public interface EmpleadoRepository extends CrudRepository<Empleado, String> {

    /** Todos los empleados ordenados por nombre (la consulta se deduce del nombre del método). */
    List<Empleado> findAllByOrderByNombreAsc();

    /**
     * Búsqueda por cualquier campo. Nombre y DNI buscan por coincidencia parcial
     * (si vienen vacíos, "%%" las acepta todas); sexo, categoría y años buscan por valor exacto,
     * y si vienen a null ese campo no filtra.
     */
    @Query("SELECT e FROM Empleado e "
            + "WHERE e.nombre LIKE CONCAT('%', :nombre, '%') "
            + "AND e.dni LIKE CONCAT('%', :dni, '%') "
            + "AND (:sexo IS NULL OR e.sexo = :sexo) "
            + "AND (:categoria IS NULL OR e.categoria = :categoria) "
            + "AND (:anyos IS NULL OR e.anyos = :anyos) "
            + "ORDER BY e.nombre")
    List<Empleado> buscar(@Param("nombre") String nombre,
                          @Param("dni") String dni,
                          @Param("sexo") String sexo,
                          @Param("categoria") Integer categoria,
                          @Param("anyos") Integer anyos);
}