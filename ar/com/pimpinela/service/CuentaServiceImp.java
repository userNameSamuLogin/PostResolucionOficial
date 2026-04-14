


package ar.com.pimpinela.service;

import ar.com.pimpinela.model.*;
import ar.com.pimpinela.repositorio.*;
import java.util.List;
import java.util.ArrayList;




public class CuentaServiceImp implements CuentaService {

    private List<CuentaCorriente> listaCuentas;

    public CuentaServiceImp() {
        listaCuentas = new ArrayList<>();
    }

    @Override
    public void agregarCuenta(CuentaCorriente cuenta) {
        listaCuentas.add(cuenta);
    }

    @Override
    public CuentaCorriente buscarCuenta(int numero) {
        for (CuentaCorriente c : listaCuentas) {
            if (c.getNumeroCuenta() == numero) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean eliminarCuenta(int numero) {
        CuentaCorriente eliminar = buscarCuenta(numero);

        if (eliminar != null) {
            listaCuentas.remove(eliminar);
            return true;
        }
        return false;
    }

    @Override
    public List<CuentaCorriente> obtenerTodas() {
        return listaCuentas;
    }

    @Override
    public void cargarDesdeRepositorio() {
        LecturaArchivo miau = new LecturaArchivo();

        List<CuentaCorriente> desdeArchivo = miau.leerArchivo();

        this.listaCuentas.addAll(desdeArchivo);
    }


}