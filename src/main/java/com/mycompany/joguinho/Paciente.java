package com.mycompany.joguinho;

public class Paciente {
    // Guarda o estado de cura de cada animal
    public static boolean coalaCurado = false;
    public static boolean cachorroCurado = false;
    public static boolean gatoCurado = false;
    public static boolean raposaCurada = false;
    public static boolean tartarugaCurada = false;

    // Guarda qual animal está sendo atendido no momento
    public static String pacienteAtual = "";

    // Verifica se todos os 5 foram curados
    public static boolean todosCurados() {
        return coalaCurado && cachorroCurado && gatoCurado && raposaCurada && tartarugaCurada;
    }

    // Reseta tudo quando clicar em "Jogar Novamente"
    public static void reiniciarJogo() {
        coalaCurado = false;
        cachorroCurado = false;
        gatoCurado = false;
        raposaCurada = false;
        tartarugaCurada = false;
        pacienteAtual = "";
    }
}