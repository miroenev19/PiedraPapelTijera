/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package piedrapapeltijera;

import java.util.Scanner;

/**
 *
 * @author miro
 */
public class PiedraPapelTijera {
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("       Piedra, papel o tijera       ");
        System.out.println("************************************");

        // nombre del jugador
        System.out.print("Como te llamas?");
        String nombreJugador = sc.nextLine();

        // bucle de validacion del nombre
        while (nombreJugador.isBlank()) {
            System.out.println("El nombre del jugador no debe estar vacio! ");
            nombreJugador = sc.nextLine();
        }

        // transformacion del nombre al formato correcto
        int longitudNombreJugador = nombreJugador.length();
        char primeraLetra = nombreJugador.charAt(0);

        if (Character.isLowerCase(primeraLetra)) {
            primeraLetra = Character.toUpperCase(primeraLetra);
        }

        String demasLetras = nombreJugador.substring(1, longitudNombreJugador).toLowerCase();
        String nombreJugadorBien = "";
        nombreJugadorBien = primeraLetra + demasLetras;

        System.out.print("\nNombre del jugador: " + nombreJugadorBien.trim() + "\n");

        //***********************************************
        //bucle principal del juego
        //***********************************************
        int partidasJugadas = 0;
        int partidasGanadasJugador = 0;
        int partidasGanadasMaquina = 0;
        int rondasConEmpates = 0;
        String otraPartida;
        do {

            //***********************************************
            // validacion del numero de rondas
            //***********************************************
            int contadorNoDigitos = 0;
            int rondasEntero;
            String rondas;
            boolean seguir = true;

            do {

                seguir = true;

                int rondaContador = 1;
                int resultadoJugador = 0;
                int resultadoMaquina = 0;

                do {

                    // pedimos el numero de rondas como cadena
                    // para comprobar que no contiene letras
                    do {
                        System.out.println("\nAl mejor de cuantas rondas? (impar, 1-9): ");
                        rondas = sc.nextLine();

                        if (rondas.isBlank()) {
                            System.out.println("Error. Debe ser un numero impar entre 1 y 9 ");
                        }

                    } while (rondas.isBlank());

                    contadorNoDigitos = 0;

                    for (int i = 0; i <= rondas.length() - 1; i++) {

                        char caracteres = rondas.charAt(i);

                        if (!Character.isDigit(caracteres)) {
                            contadorNoDigitos++;
                        }
                    }
                    if (contadorNoDigitos > 0) {
                        System.out.println("Error. Debe ser un numero impar entre 1 y 9 ");
                    }

                } while (contadorNoDigitos > 0);

                rondasEntero = Integer.parseInt(rondas);

                // comprobamos que el numero sea impar y est entre 1 y 9
                if (rondasEntero % 2 == 0 || rondasEntero < 1 || rondasEntero > 9) {
                    System.out.println("Error. Debe ser un numero impar entre 1 y 9 ");

                } else {
                    seguir = false;
                }

            } while (seguir == true);

            //***********************************************
            //inicializacion partida
            //***********************************************
            int rondaContador = 1;
            int resultadoJugador = 0;
            int resultadoMaquina = 0;
            String jugadaJugador;

            int victoriasNecesarias = rondasEntero / 2 + 1;

            //***********************************************
            //rondas
            //***********************************************
            do {

                // jugadas del jgador y la maquina
                do {

                    System.out.print(
                            "\nRonda " + rondaContador + " [" + nombreJugadorBien.trim() + " "
                            + resultadoJugador + " - " + resultadoMaquina + " Maquina]\n"
                            + " 1) Piedra 2) Papel 3) Tijera > "
                    );

                    jugadaJugador = sc.nextLine();

                    if (jugadaJugador.equalsIgnoreCase("1")) {
                        jugadaJugador = "piedra";
                        seguir = true;

                    } else if (jugadaJugador.equalsIgnoreCase("2")) {
                        jugadaJugador = "papel";
                        seguir = true;

                    } else if (jugadaJugador.equalsIgnoreCase("3")) {
                        jugadaJugador = "tijera";
                        seguir = true;

                    } else if (jugadaJugador.equalsIgnoreCase("Piedra")) {
                        jugadaJugador = "piedra";
                        seguir = true;

                    } else if (jugadaJugador.equalsIgnoreCase("Papel")) {
                        jugadaJugador = "papel";
                        seguir = true;

                    } else if (jugadaJugador.equalsIgnoreCase("Tijera")) {
                        jugadaJugador = "tijera";
                        seguir = true;

                    } else {
                        System.out.println("Jugada invalida");
                        seguir = false;
                    }

                } while (seguir == false);

                //***********************************************
                //jugada mquina
                //***********************************************
                double numeroAleatorio = (double) Math.random();
                String jugadaMaquina = "";

                if (numeroAleatorio > 0 && numeroAleatorio <= 0.33) {
                    jugadaMaquina = "piedra";

                } else if (numeroAleatorio > 0.33 && numeroAleatorio <= 0.66) {
                    jugadaMaquina = "papel";

                } else if (numeroAleatorio > 0.66 && numeroAleatorio < 1) {
                    jugadaMaquina = "tijera";
                }

                System.out.println("\nTu: " + jugadaJugador + "   Maquina: " + jugadaMaquina);
        
        
        //***********************************************
        //determinar quien gana
        //***********************************************

                if (jugadaJugador.contentEquals(jugadaMaquina)) {

                    System.out.println("Empate. No cuenta.");

                } else {

                    if (jugadaJugador.equals("tijera") && jugadaMaquina.equals("papel")
                            || jugadaJugador.equals("piedra") && jugadaMaquina.equals("tijera")
                            || jugadaJugador.equals("papel") && jugadaMaquina.equals("piedra")) {

                        System.out.println("\nGanas la ronda!");
                        resultadoJugador++;

                    } else {

                        System.out.println("\nGana la maquina.");
                        resultadoMaquina++;
                    }

                    rondaContador++;

                }

                //gana el jugador cuando
                // piedra-tijera, tijera-papel, papel-piedra
                rondasConEmpates++;
            } while (resultadoJugador < victoriasNecesarias
                    && resultadoMaquina < victoriasNecesarias);

        
        //***********************************************
        //resultado de la partida
        //***********************************************

            if (resultadoJugador > resultadoMaquina) {

                System.out.printf(
                        "\nResultado: %s %d - %d Máquina%n¡Enhorabuena, %s! Has ganado la partida :D",
                        nombreJugadorBien.trim(), resultadoJugador, resultadoMaquina, nombreJugadorBien.trim()
                );
                partidasGanadasJugador++;
            } else if (resultadoJugador < resultadoMaquina) {

                System.out.printf(
                        "\nResultado: %s %d - %d Máquina%nLo siento, %s. He ganado yo :)",
                        nombreJugadorBien.trim(), resultadoJugador, resultadoMaquina, nombreJugadorBien.trim()
                );
                partidasGanadasMaquina++;
            }        
        //***********************************************
        //pregunta si quiere otra partida
        //***********************************************

            ++partidasJugadas;

            do {
                System.out.println("\n\n¿Otra partida? (S/N): ");
                otraPartida = sc.nextLine();
                if (otraPartida.equalsIgnoreCase("s")) {
                } else if (otraPartida.equalsIgnoreCase("n")) {
                    // ==========================================
                    // ESTADÍSTICAS FINALES
                    // ==========================================
                    System.out.printf(
                            "************************************\n"
                            + " ESTADÍSTICAS\n"
                            + "************************************\nPartidas jugadas:%d \n"
                            + " Ganadas por %s: %d \n"
                            + " Ganadas por la máquina: %d \n"
                            + " Rondas jugadas (con empates): %d \n"
                            + " GRACIAS POR JUGAR CONMIGO!! ",
                             partidasJugadas, nombreJugadorBien.trim(), partidasGanadasJugador, partidasGanadasMaquina, rondasConEmpates);
                }
            } while (!(otraPartida.equalsIgnoreCase("s")
                    || otraPartida.equalsIgnoreCase("n")));
        } while (otraPartida.equalsIgnoreCase("s")); 

    }
    
}
