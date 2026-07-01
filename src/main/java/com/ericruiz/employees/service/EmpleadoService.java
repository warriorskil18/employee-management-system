package com.ericruiz.employees.service;

import java.util.*;

import com.ericruiz.employees.model.*;
import com.ericruiz.employees.exception.*;

public class EmpleadoService {
	
	private List<Empleado> empleados = new ArrayList<>();
	
	//Agregar Empleado
	public void agregarEmpleado(Empleado empleado) {
		empleados.add(empleado);
	}
	
	//Se listan empleados
	public List<Empleado> listarEmpleados(){
		return empleados;
	}
	
	public Empleado buscarPorId(int id) throws EmpleadoNoEncontradoException {
		for (Empleado emp : empleados) {
			if (emp.getId() == id) {
				return emp;
			}
		}
		throw new EmpleadoNoEncontradoException("Empleado con ID " + id + " no encontrado");	
	}
	
	public boolean eliminarEmpleado(int id) throws EmpleadoNoEncontradoException{
		for (Empleado emp : empleados) {
			if (emp.getId() == id) {
				empleados.remove(emp);
					return true;
			}
		}
		throw new EmpleadoNoEncontradoException("No se pudo eliminar. ID: " + id + " no encontrado");	
	}
	
	public boolean actualizarSalario(int id, double nuevoSalario) throws EmpleadoNoEncontradoException {
		for (Empleado emp : empleados) {
			if (emp.getId() == id) {
				emp.setSalario(nuevoSalario);
				return true;
			}
		}
		throw new EmpleadoNoEncontradoException("No se puedo actualizar salario. ID " + id + " no encontrado");	
	}
	

}
