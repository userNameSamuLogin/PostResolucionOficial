
package ar.com.pimpinela.repositorio;

import ar.com.pimpinela.model.CuentaCorriente;
import java.util.List;
import java.util.ArrayList;

import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class LecturaArchivo {
    public List<CuentaCorriente> leerArchivo() {
        List<CuentaCorriente> cuentasCorrientes = new ArrayList<CuentaCorriente>();

        File sFile = new File("cuenta.txt");

        try {
            FileReader sFileReader = new FileReader(sFile);
            BufferedReader buffer = new BufferedReader(sFileReader);
            String linea = "";

            while ((linea = buffer.readLine()) != null) { 
                String [] array = linea.split(",");

                CuentaCorriente cc = new CuentaCorriente();

                cc.setTitular(array[0].trim());

                cc.setNumeroCuenta(Integer.parseInt(array[1].trim()));

                cc.setSaldo(Double.parseDouble(array[2].trim()));

                cc.setDescubierto(Double.parseDouble(array[3].trim()));
                cuentasCorrientes.add(cc);
            }
            buffer.close();


            } catch (Exception e) {
                System.out.println("Error al procesar el mensaje.");
            }
            return cuentasCorrientes;

    }

}

