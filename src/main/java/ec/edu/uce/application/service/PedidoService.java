package ec.edu.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.context.ManagedExecutor;
import java.util.concurrent.CompletableFuture;

@ApplicationScoped
public class PedidoService {

    @Inject
    private ManagedExecutor managedExecutor; // Administrador de hilos de Quarkus

    @Inject
    private MailService mailService;

    @Inject
    private ReporteService reporteService;

    @Inject
    private InventarioService inventarioService;

    @Inject
    private NotificacionService notificacionService;

    // NOTA: No marcamos todo el método como @Transactional si los hilos secundarios 
    // van a manejar sus propias transacciones independientes.
    public void procesarPedidoCompleto() {
        System.out.println("=== INICIANDO PROCESAMIENTO DE PEDIDO CONCURRENTE ===");
        long tiempoInicio = System.currentTimeMillis();

        // 1. Tarea Correo
        CompletableFuture<Void> tareaMail = CompletableFuture.runAsync(() -> {
            mailService.enviarCorreoConfirmacion();
        }, managedExecutor);

        // 2. Tarea Reporte
        CompletableFuture<Void> tareaReporte = CompletableFuture.runAsync(() -> {
            reporteService.generarReportePedido();
        }, managedExecutor);

        // 3. Tarea Inventario
        CompletableFuture<Void> tareaInventario = CompletableFuture.runAsync(() -> {
            inventarioService.actualizarStock();
        }, managedExecutor);

        // 4. Tarea Notificación Push/SMS
        CompletableFuture<Void> tareaNotificacion = CompletableFuture.runAsync(() -> {
            notificacionService.enviarSMSCliente();
        }, managedExecutor);

        // Esperar a que las 4 tareas independientes terminen en paralelo
        CompletableFuture.allOf(tareaMail, tareaReporte, tareaInventario, tareaNotificacion).join();

        long tiempoTotal = System.currentTimeMillis() - tiempoInicio;
        System.out.println("=== PEDIDO PROCESADO EN TOTAL: " + tiempoTotal + " ms ===");
    }
}