package util;

public class ValidadorCedulaEc {

    public static boolean validarCedula(String cedula) {
        if (cedula == null || cedula.length() != 10) {
            return false;
        }

        try {
            int tercerDigito = Integer.parseInt(cedula.substring(2, 3));
            if (tercerDigito >= 6) return false; // El tercer dígito debe ser menor a 6 para personas naturales

            int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            int verificador = Integer.parseInt(cedula.substring(9, 10));
            int suma = 0;
            int digito;

            for (int i = 0; i < 9; i++) {
                digito = Integer.parseInt(cedula.substring(i, i + 1)) * coeficientes[i];
                suma += (digito > 9) ? digito - 9 : digito;
            }

            int digitoVerificadorCalculado = (suma % 10 == 0) ? 0 : 10 - (suma % 10);
            return digitoVerificadorCalculado == verificador;

        } catch (NumberFormatException e) {
            return false;
        }
    }
}
