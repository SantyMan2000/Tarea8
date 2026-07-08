package uce.edu.pa2.api.deberestudiante.interceptor;


import java.time.LocalDateTime;
import java.util.Arrays;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

import uce.edu.pa2.api.deberestudiante.application.service.IAuditoriaService;
import uce.edu.pa2.api.deberestudiante.domain.model.Auditoria;



@Interceptor
@AuditoriaIntercept
public class AuditoriaInterceptor {


    @Inject
    IAuditoriaService auditoriaService;



    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {


        long inicio = System.currentTimeMillis();


        Object resultado = context.proceed();


        long fin = System.currentTimeMillis();



        Auditoria auditoria = new Auditoria();

        auditoria.setNombreMetodo(
                context.getMethod().getName()
        );


        auditoria.setArgumentos(
                Arrays.toString(context.getParameters())
        );


        auditoria.setFechaHoraEjecucion(
                LocalDateTime.now()
        );


        auditoria.setTiempoEjecucionMs(
                fin - inicio
        );



        auditoriaService.guardarAuditoria(auditoria);


        System.out.println("======================");
        System.out.println("METODO: "
                + auditoria.getNombreMetodo());

        System.out.println("ARGUMENTOS: "
                + auditoria.getArgumentos());

        System.out.println("TIEMPO: "
                + auditoria.getTiempoEjecucionMs()
                + " ms");

        System.out.println("======================");



        return resultado;
    }

}