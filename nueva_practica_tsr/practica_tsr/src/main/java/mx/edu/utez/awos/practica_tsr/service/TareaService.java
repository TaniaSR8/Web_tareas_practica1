package mx.edu.utez.awos.practica_tsr.service;


import mx.edu.utez.awos.practica_tsr.model.Tarea;
import mx.edu.utez.awos.practica_tsr.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    public Tarea listar(Tarea unaTarea) {
        Tarea tareaExistente = tareaRepository.save(unaTarea);

        if(tareaExistente != null){
            throw new RuntimeException("La tarea ya existe");
        }
        Tarea tareaGuardada = tareaRepository.save(unaTarea);
        return tareaGuardada;

    }


    @Transactional(readOnly = true)
    public List<Tarea> consultarTareas(){
        return tareaRepository.findAll();
    }



    @Transactional(readOnly = true)
    public Optional<Tarea> buscarPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea crear(Tarea tarea ){
    return tareaRepository.save(tarea);

    }

    public Tarea actualizar(Long id, Tarea tarea){
        Optional<Tarea> optTarea = tareaRepository.findById(id);
        if(optTarea.isPresent()){
            Tarea tareaExistente = optTarea.get();
            tareaExistente.setTitulo(tarea.getTitulo());
            tareaExistente.setCompletada(tarea.getCompletada());
            return tareaRepository.save(tareaExistente);

        }else{
            throw new RuntimeException("La tarea no existe");
        }
    }

    public void eliminarTarea(Long id){
            if(tareaRepository.existsById(id)){
                tareaRepository.deleteById(id);
            }else{
                throw new RuntimeException("La tarea no existe, no se puede eliminar    ");
            }

    }



}
