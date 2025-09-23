package edu.galileo.agenda.model.repository;

import org.springframework.data.repository.CrudRepository;

import edu.galileo.agenda.model.Contacto;
import java.util.List;

public interface ContactoRepository extends CrudRepository<Contacto, Integer> {
    List<Contacto> findAll();

}
