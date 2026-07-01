package com.ericruiz.employees.model;

import java.util.Date;

public class Empleado {

	
	private int id;
	private String nombre;
	private String apellido;
	private double salario;
	private Date fechaIngreso;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	
	
	public Empleado(int id, String nombre, String apellido, double salario, Date fechaIngreso) {
		this.id = id;
		this.nombre = nombre;
		this.apellido = apellido;
		this.salario = salario;
		this.fechaIngreso = fechaIngreso;
		
	}
	
	public void mostrarEmpleado() {
		System.out.println("ID: " + id);
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellido: :" + apellido);
		System.out.println("Salario: :" + salario);
		System.out.println("Fecha ingreso: :" + fechaIngreso);
		
	}
	
}
