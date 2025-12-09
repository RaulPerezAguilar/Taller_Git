/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actividad_02_ud3_ed;

/**
 * Clase que representa una cuenta bancaria con operaciones básicas
 * como ingreso, retirada y consulta de estado.
 * 
 * Permite almacenar información del titular, el número de cuenta,
 * el saldo disponible y el tipo de interés asociado.
 * 
 * @author Ana
 */
public class CCuenta {

    /** Nombre del titular de la cuenta. */
    protected String nombre;
    /** Número de cuenta. */
    private String cuenta;
    /** Saldo disponible en la cuenta. */
    private double saldo;
    /** Tipo de interés aplicado a la cuenta. */
    private double tipoInterés;

    /**
     * Constructor por defecto de la clase CCuenta.
     */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros.
     *
     * @param nom Nombre del titular de la cuenta.
     * @param cue Número de cuenta.
     * @param sal Saldo inicial.
     * @param tipo Tipo de interés de la cuenta.
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInterés = tipo;
    }

    /**
     * Asigna un nombre al titular de la cuenta.
     *
     * @param nom Nombre del titular.
     */
    public void asignarNombre(String nom) {
        nombre = nom;
    }

    /**
     * Devuelve el nombre del titular de la cuenta.
     *
     * @return Nombre del titular.
     */
    public String obtenerNombre() {
        return nombre;
    }

    /**
     * Devuelve el estado actual de la cuenta (saldo disponible).
     *
     * @return Saldo actual.
     */
    public double estado() {
        return saldo;
    }

    /**
     * Realiza un ingreso en la cuenta.
     *
     * @param cantidad Monto a ingresar.
     * @throws Exception Si la cantidad es negativa.
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");

        setSaldo(saldo + cantidad);
    }

    /**
     * Realiza una retirada de dinero en la cuenta.
     *
     * @param cantidad Monto a retirar.
     * @throws Exception Si la cantidad es negativa o no hay saldo suficiente.
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede retirar una cantidad negativa");

        if (estado() < cantidad)
            throw new Exception("No hay suficiente saldo");

        setSaldo(saldo - cantidad);
    }

    /**
     * Devuelve el número de cuenta.
     *
     * @return Número de cuenta.
     */
    public String obtenerCuenta() {
        return cuenta;
    }

    /**
     * Establece el número de cuenta.
     *
     * @param cuenta Número de cuenta.
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * Establece el saldo de la cuenta.
     *
     * @param saldo Nuevo saldo.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obtiene el tipo de interés actual.
     *
     * @return Tipo de interés.
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /**
     * Establece un nuevo tipo de interés.
     *
     * @param tipoInterés Tipo de interés a asignar.
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}
