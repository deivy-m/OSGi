package com.ejemplo.osgi.provider;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class ProviderActivator implements BundleActivator, MiServicio {
    private ServiceRegistration<?> registration;

    @Override
    public String darMensaje() {
        return "Conexion exitosa";
    }

    @Override
    public void start(BundleContext context) throws Exception {
        registration = context.registerService(MiServicio.class.getName(), this, null);
        System.out.println("Servicio registrado");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        if (registration != null) {
            registration.unregister();
        }
        System.out.println("Servicio retirado");
    }
}