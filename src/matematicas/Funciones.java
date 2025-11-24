package matematicas;

public class Funciones{

    

        /**
         * Comprueba si un numero es capicua
         *
         * @param num Numero entero a comprobar
         * @return true si el número es capicúa, false en caso contrario
         */
        public static boolean esCapicua(int num) {
            int original = num;
            int invertido = 0;

            while (num > 0) {
                int digito = num % 10;
                invertido = invertido * 10 + digito;
                num /= 10;
            }
          

            return original == invertido;
        }

        /**
         * Comprueba si un numero es primo
         *
         * @param num Numero entero a comprobar.
         * @return true si el número es primo, false en caso contrario
         */
        public static boolean esPrimo(int num) {
            if (num <= 1) {
                return false;
            }

            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    return false;
                }
            }

            return true;
        }

        /**
         * Devuelve el menor numero primo mayor que el numero dado
         *
         * @param num Numero entero de referencia
         * @return El siguiente numero primo mayor que num
         */
        public static int siguientePrimo(int num) {
            int candidato = num + 1;

            while (true) {
                int divisor = 2;
                boolean esPrimo = true;

                while (divisor <= Math.sqrt(candidato)) {
                    if (candidato % divisor == 0) {
                        esPrimo = false;
                        break;
                    }
                    divisor++;
                }

                if (esPrimo) {
                    return candidato;
                }

                candidato++;
            }
        }

        /**
         * Calcula la potencia de un numero
         *
         * @param base Numero base
         * @param exponente Exponente
         * @return Resultado de base^exponente
         */
        public static int potencia(int base, int exponente) {
            int resultado = 1;

            for (int i = 1; i <= exponente; i++) {
                resultado *= base;
            }

            return resultado;
        }

        /**
         * Cuenta los digitos de un numero entero
         *
         * @param num Numero entero.
         * @return Cantidad de dígitos
         */
        public static int contadorDigitos(int num) {
            if (num == 0) {
                return 1;
            }

            num = Math.abs(num);

            int contador = 0;
            while (num > 0) {
                num /= 10;
                contador++;
            }

            return contador;
        }

        /**
         * Invierte los digitos de un numero entero.
         *
         * @param num Numero entero
         * @return Numero invertido
         */
        public static int volteaNumero(int num) {
            int invertido = 0;

            while (num != 0) {
                int digito = num % 10;
                invertido = invertido * 10 + digito;
                num /= 10;
            }

            return invertido;
        }

        /**
         * Devuelve el digito en una posicion determinada
         *
         * @param num Numero entero
         * @param pos Posicion (empezando desde 0 por la izquierda)
         * @return Digito en la posicion indicada, o -1 si no existe
         */
        public static int encuentraDigito(int num, int pos) {
            String numeroStr = String.valueOf(Math.abs(num));
            if (pos < 0 || pos >= numeroStr.length()) {
                return -1;
            }
            return Character.getNumericValue(numeroStr.charAt(pos));
        }

        /**
         * Devuelve la posicion de la primera ocurrencia de un digito
         *
         * @param num Numero entero
         * @param dig Dígito a buscar
         * @return Posición del digito, o -1 si no se encuentra
         */
        public static int posicionDigito(int num, int dig) {
            String numeroStr = String.valueOf(Math.abs(num));

            for (int i = 0; i < numeroStr.length(); i++) {
                if (Character.getNumericValue(numeroStr.charAt(i)) == dig) {
                    return i;
                }
            }

            return -1;
        }

        /**
         * Quita n digitos por detras desde la derecha de un numero
         *
         * @param num Numero entero
         * @param n Cantidad de dígitos a quitar
         * @return Numero resultante
         */
        public static int quitardigitosDetras(int num, int n) {
            int signo = 1;
            if (num < 0) {
                signo = -1;
                num = -num;
            }

            int potencia = 1;
            for (int i = 0; i < n; i++) {
                potencia *= 10;
            }

            int resultado = num / potencia;

            return resultado * signo;
        }

        /**
         * Quita n digitos por delante desde la izquierda de un numero
         *
         * @param num Numero entero
         * @param n Cantidad de dígitos a quitar
         * @return Numero resultante
         */
        public static int quitardigitosDelante(int num, int n) {
            int signo = 1;
            if (num < 0) {
                signo = -1;
                num = -num;
            }

            int temp = num;
            int totalDigitos = 0;
            while (temp > 0) {
                temp /= 10;
                totalDigitos++;
            }

            if (n >= totalDigitos) {
                return 0;
            }

            int potencia = 1;
            for (int i = 0; i < totalDigitos - n; i++) {
                potencia *= 10;
            }

            int resultado = num % potencia;

            return resultado * signo;
        }

        /**
         * Añade un digito por detras desde la derecha
         *
         * @param num Numero entero
         * @param dig Digito a añadir
         * @return Numero resultante
         */
        public static int solapaporDetras(int num, int dig) {
            if (dig < 0 || dig > 9) {
                throw new IllegalArgumentException("El dígito debe estar entre 0 y 9");
            }
            return num * 10 + dig;
        }

        /**
         * Añade un digito por delante desde la izquierda
         *
         * @param num Numero entero
         * @param digito Digito a añadir
         * @return Numero resultante
         */
        public static int anadirDigitoPorDelante(int num, int digito) {
            if (digito < 0 || digito > 9) {
            }

            int signo = 1;
            if (num < 0) {
                signo = -1;
                num = -num;
            }

            int temp = num;
            int totalDigitos = 0;
            while (temp > 0) {
                temp /= 10;
                totalDigitos++;
            }

            int potencia = 1;
            for (int i = 0; i < totalDigitos; i++) {
                potencia *= 10;
            }

            int resultado = digito * potencia + num;

            return resultado * signo;
        }

        /**
         * Devuelve un subnumero comprendido entre dos posiciones
         *
         * @param num Numero entero
         * @param inicio Posición inicial
         * @param fin Posición final (inclusive)
         * @return Subnumero extraido, o -1 si las posiciones son inválidas
         */
        public static int trozoNum(int num, int inicio, int fin) {
            int signo = 1;
            if (num < 0) {
                signo = -1;
                num = -num;
            }

            int temp = num;
            int totalDigitos = 0;
            while (temp > 0) {
                temp /= 10;
                totalDigitos++;
            }

            if (inicio < 0 || fin >= totalDigitos || inicio > fin) {
                return -1;
            }

            int digitosDerecha = totalDigitos - fin - 1;

            int reducido = num / potencia10(digitosDerecha);

            int subNumero = reducido % potencia10(fin - inicio + 1);

            return subNumero * signo;
        }

        /**
         * Calcula 10^exp
         *
         * @param exp Exponente
         * @return Potencia de 10
         */
        public static int potencia10(int exp) {
            int resultado = 1;
            for (int i = 0; i < exp; i++) {
                resultado *= 10;
            }
            return resultado;
        }

        public static int juntarNumeros(int num1, int num2) {

            int temp = num2;
            int digitos = 0;
            if (temp == 0) {
                digitos = 1;
            } else {
                while (temp > 0) {
                    temp /= 10;
                    digitos++;
                }
            }

            int potencia = 1;
            for (int i = 0; i < digitos; i++) {
                potencia *= 10;
            }

            return num1 * potencia + num2;
        }
    }
