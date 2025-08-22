import java.util.ArrayList;

import javax.swing.JOptionPane;

public class App {
    public static void main(String args[]) {
        ArrayList<Cuenta> cuentas = new ArrayList<Cuenta>();
        String menu = """
                1. Crear cuenta
                2. Mostrar todas las cuentas
                3. Mostrar cuenta
                4. Actualizar cuenta
                5. Eliminar cuenta
                6. Salir
                """;
        int opcion = 0;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (opcion) {
                case 1:
                    String numeroCuenta = JOptionPane.showInputDialog("Ingrese el numero de cuenta");
                    String contrasenha = JOptionPane.showInputDialog("Ingrese la contraseña");
                    double saldoInicial = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo inicial"));
                    double interesAnual = 0.1;
                    Cuenta cuentaNueva = new Cuenta(numeroCuenta, contrasenha, saldoInicial, interesAnual);
                    cuentas.add(cuentaNueva);
                    break;
                case 2:
                    String cuentasString = "";
                    for (Cuenta cuentaAuxiliar : cuentas) {
                        cuentasString += cuentaAuxiliar + "\n";
                    }
                    /*
                     * for (int i = 0; i < cuentas.size(); i++) {
                     * cuentasString += cuentas.get(i) + "\n";
                     * }
                     */
                    JOptionPane.showMessageDialog(null, cuentasString);
                    break;
                case 3:
                    String numeroCuentaBuscar = JOptionPane.showInputDialog("Ingrese el numero de cuenta a buscar");
                    boolean encontrado = false;
                    for (Cuenta cuentaAuxiliar : cuentas) {
                        if (cuentaAuxiliar.getNumeroCuenta().equals(numeroCuentaBuscar)) {
                            JOptionPane.showMessageDialog(null, cuentaAuxiliar);
                            encontrado = true;
                        }
                    }

                    if (!encontrado)
                        JOptionPane.showMessageDialog(null, "Cuenta no encontrada");

                    break;
                case 4:
                    String numeroCuentaActualizar = JOptionPane.showInputDialog("Ingrese el numero de cuenta a buscar");
                    boolean encontradoActualizar = false;
                    for (Cuenta cuentaAuxiliar : cuentas) {
                        if (cuentaAuxiliar.getNumeroCuenta().equals(numeroCuentaActualizar)) {
                            int rtaConsignarRetirar = Integer.parseInt(JOptionPane.showInputDialog("""
                                    1. Retirar
                                    2. Consignar
                                    """));
                            if (rtaConsignarRetirar == 1) {
                                double cantidadRetirar = Double
                                        .parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad a retirar"));
                                String resultadoRetiro = cuentaAuxiliar.retirar(cantidadRetirar);
                                JOptionPane.showMessageDialog(null, resultadoRetiro);
                            } else if (rtaConsignarRetirar == 2) {
                                double cantidadConsignar = Double
                                        .parseDouble(JOptionPane.showInputDialog("Ingrese la cantidad a consignar"));
                                cuentaAuxiliar.setSaldo(cantidadConsignar);
                            }
                        }
                    }
                    break;
                case 5:
                    String numeroCuentaEliminar = JOptionPane.showInputDialog("Ingrese el numero de cuenta a eliminar");
                    
                    boolean encontradoEliminar = false;
                    for (int i = 0; i < cuentas.size(); i++) {
                        if (cuentas.get(i).getNumeroCuenta().equals(numeroCuentaEliminar)) {
                            encontradoEliminar = true;
                            String contrasenhaCuentaEliminar = JOptionPane
                            .showInputDialog("Ingrese la contraseña de la cuenta a eliminar");
                            if (cuentas.get(i).getContrasenha().equals(contrasenhaCuentaEliminar)) {
                                cuentas.remove(i);
                                JOptionPane.showMessageDialog(null, "La cuenta se eliminó");
                            }else{
                                JOptionPane.showMessageDialog(null, "La contraseña es incorrecta");
                            }
                        }
                    }
                    if (!encontradoEliminar) {
                        JOptionPane.showMessageDialog(null, "La cuenta no se encontró");
                    }
                    break;
                default:
                    break;
            }
        } while (opcion != 6);
        /*
         * Cuenta cuentaClaudia = new Cuenta("123", "234", 20000, 0.05);
         * JOptionPane.showMessageDialog(null,cuentaClaudia.verSaldo());
         * JOptionPane.showMessageDialog(null,cuentaClaudia.retirar(50000));
         */

        // Cuenta cuentaSergio = new Cuenta("789", "admin", 100000,0.02);
        // JOptionPane.showMessageDialog(null, cuentaSergio);
    }
}