package ec.edu.uce.application.service;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class NotificacionService {

    @MedirTiempo
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void enviarSMSCliente() {
        System.out.println("NotificacionService ejecutándose en: " + Thread.currentThread().getName());
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}