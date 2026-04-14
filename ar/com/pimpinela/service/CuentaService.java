


package ar.com.pimpinela.service;
import ar.com.pimpinela.model.*;
import java.util.List;

public interface CuentaService {

    void agregarCuenta(CuentaCorriente cuenta);

    CuentaCorriente buscarCuenta(int numero);

    boolean eliminarCuenta(int numero);

    List<CuentaCorriente> obtenerTodas();

    void cargarDesdeRepositorio();

   
    
    
}