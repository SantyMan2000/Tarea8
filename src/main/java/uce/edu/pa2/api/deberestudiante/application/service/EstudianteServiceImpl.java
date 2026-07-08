package uce.edu.pa2.api.deberestudiante.application.service;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.pa2.api.deberestudiante.domain.model.Auditoria;
import uce.edu.pa2.api.deberestudiante.domain.model.Estudiante;
import uce.edu.pa2.api.deberestudiante.domain.repository.IEstudianteRepository;

@ApplicationScoped
public class EstudianteServiceImpl implements IEstudianteService {

    @Inject
    private IEstudianteRepository estudianteRepository;

    @Inject
    private IAuditoriaService auditoriaService;

    @Override
    public void guardar(Estudiante estudiante) {

        long inicio = System.currentTimeMillis();

        estudianteRepository.insertar(estudiante);

        long fin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo("guardar");
        auditoria.setArgumentos(estudiante.getNombre() + "," + estudiante.getApellido());
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(fin - inicio);

        auditoriaService.guardarAuditoria(auditoria);

        System.out.println("Metodo: guardar");
        System.out.println("Argumentos: " + auditoria.getArgumentos());
        System.out.println("Tiempo: " + auditoria.getTiempoEjecucionMs() + " ms");
    }

    @Override
    public void actualizar(Estudiante estudiante) {

        long inicio = System.currentTimeMillis();

        estudianteRepository.actualizar(estudiante);

        long fin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo("actualizar");
        auditoria.setArgumentos("id=" + estudiante.getId());
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(fin - inicio);

        auditoriaService.guardarAuditoria(auditoria);

        System.out.println("Metodo: actualizar");
        System.out.println("Argumentos: id=" + estudiante.getId());
        System.out.println("Tiempo: " + auditoria.getTiempoEjecucionMs() + " ms");
    }

    @Override
    public void eliminar(Integer id) {

        long inicio = System.currentTimeMillis();

        estudianteRepository.eliminar(id);

        long fin = System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo("eliminar");
        auditoria.setArgumentos("id=" + id);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucionMs(fin - inicio);

        auditoriaService.guardarAuditoria(auditoria);

        System.out.println("Metodo: eliminar");
        System.out.println("Argumentos: id=" + id);
        System.out.println("Tiempo: " + auditoria.getTiempoEjecucionMs() + " ms");
    }

@Override
public List<Estudiante> listar() {
    return estudianteRepository.listar();
}
}