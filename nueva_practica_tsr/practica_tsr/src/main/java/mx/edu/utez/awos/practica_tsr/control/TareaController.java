package mx.edu.utez.awos.practica_tsr.control;


import mx.edu.utez.awos.practica_tsr.model.Tarea;
import mx.edu.utez.awos.practica_tsr.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {
    @Autowired
    TareaService tareaService;

    @GetMapping()
    public List<Tarea> consultarTareas(){
        List<Tarea> tarea = tareaService.consultarTareas();
        return tarea;
    }

    @PostMapping()
    public Tarea registrarTarea(@RequestBody Tarea tarea){
        Tarea tareaNueva = tareaService.crear(tarea);
        return tareaNueva;
    }

    @GetMapping("/{id}")
    public Optional<Tarea> consultarPorId(@PathVariable Long id) {
        return tareaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Tarea actualizarTarea(@PathVariable Long id, @RequestBody Tarea tarea){
        return tareaService.actualizar(id, tarea);
    }



    @DeleteMapping("/{id}")
    public void eliminarTarea(@PathVariable Long id) {
        tareaService.eliminarTarea(id);
    }

}
