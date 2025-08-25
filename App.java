import java.util.ArrayList;

import javax.swing.JOptionPane;

public class App {
    public static void main(String args[]) {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        String menu = """
                1. Registrar usuario
                2. Iniciar sesión
                3. Salir
                """;
        int opcion = 0;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la opción deseada \n" + menu));
            switch (opcion) {
                case 1:
                    String cedula = JOptionPane.showInputDialog("Ingrese cedula");
                    String nombre = JOptionPane.showInputDialog("Ingrese nombre");
                    String apellido = JOptionPane.showInputDialog("Ingrese apellido");
                    String fechaNacimeinto = JOptionPane.showInputDialog("Ingrese fecha de nacimiento");
                    String correo = JOptionPane.showInputDialog("Ingrese correo");
                    String contrasenha = JOptionPane.showInputDialog("Ingrese contraseña");
                    Usuario nuevoUsuario = new Usuario();
                    nuevoUsuario.setCedula(cedula);
                    nuevoUsuario.setNombre(nombre);
                    nuevoUsuario.setApellido(apellido);
                    nuevoUsuario.setFechaNacimiento(fechaNacimeinto);
                    nuevoUsuario.setCorreo(correo);
                    nuevoUsuario.setContrasenha(contrasenha);
                    usuarios.add(nuevoUsuario);
                    break;
                case 2:
                    String correoLogin = JOptionPane.showInputDialog("Ingrese el correo");
                    String contrasenhaLogin = JOptionPane.showInputDialog("Ingrese la contraseña");
                    boolean isLogged = false;
                    for (Usuario usuario : usuarios) {
                        if (usuario.getCorreo().equals(correoLogin)
                                && usuario.getContrasenha().equals(contrasenhaLogin)) {
                            isLogged = true;
                            String menuUsuario = """
                                    1. Crear cuenta
                                    2. ver cuentas
                                    3. consignar
                                    4. retirar
                                    5. salir
                                    """;
                            int opcionUsuario = 0;
                            do {
                                opcionUsuario = Integer.parseInt(JOptionPane.showInputDialog(menuUsuario));
                                switch (opcionUsuario) {
                                    case 1:
                                        double saldoIncial = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el saldo inicial"));
                                        double interesAnual = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el interes anual"));
                                        Cuenta cuenta = new Cuenta(saldoIncial, interesAnual);
                                        usuario.getCuentas().add(cuenta);
                                        break;
                                    case 2:
                                    String cuentasInfo = "";
                                        for (Cuenta cuentaAux : usuario.getCuentas()) {
                                            cuentasInfo+=cuentaAux+"\n";
                                        }
                                        JOptionPane.showMessageDialog(null,cuentasInfo);
                                        break;
                                    case 3:
                                    int numeroCuentaConsignar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de cuenta a consignar"));
                                    double valorConsignar = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el valor a consignar"));
                                    boolean existeCuenta = false;
                                    for (Cuenta cuentaAux : usuario.getCuentas()) {
                                        if (cuentaAux.getNumeroCuenta() == numeroCuentaConsignar) {
                                            existeCuenta = true;
                                            cuentaAux.setSaldo(valorConsignar);
                                        }
                                    }

                                        break;
                                    case 4:
                                    int numeroCuentaRetirar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de cuenta a retirar"));
                                    double valorRetirar = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el valor a retirar"));
                                    boolean existeCuentaRetirar = false;
                                    for (Cuenta cuentaAux : usuario.getCuentas()) {
                                        if (cuentaAux.getNumeroCuenta() == numeroCuentaRetirar) {
                                            existeCuentaRetirar = true;
                                            cuentaAux.retirar(valorRetirar);
                                        }
                                    }
                                    
                                        break;


                                    default:

                                        break;
                                }

                            } while (opcionUsuario!=5);
                        }
                    }
                    if (!isLogged) {
                        JOptionPane.showMessageDialog(null, "Usuario no encontrado, verifique sus credenciales");
                    }

                    break;

                default:
                    break;
            }

        } while (opcion != 3);

    }
}