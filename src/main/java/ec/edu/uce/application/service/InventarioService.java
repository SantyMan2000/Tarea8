package ec.edu.uce.application.service;

import ec.edu.uce.application.service.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class InventarioService {

    @MedirTiempo
    @Transactional(Transactional.TxType.REQUIRES_NEW)
    public void actualizarStock() {
        System.out.println("InventarioService ejecutándose en: " + Thread.currentThread().getName());
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}
