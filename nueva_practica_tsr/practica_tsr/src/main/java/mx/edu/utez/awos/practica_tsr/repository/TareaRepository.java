package mx.edu.utez.awos.practica_tsr.repository;


import mx.edu.utez.awos.practica_tsr.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {




}
