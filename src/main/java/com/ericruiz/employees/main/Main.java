package com.ericruiz.employees.main;

import java.util.*;

import com.ericruiz.employees.exception.EmpleadoNoEncontradoException;
import com.ericruiz.employees.model.*;
import com.ericruiz.employees.service.*;

public class Main {

	public static void main(String[] args) {

		Empleado encontrado = null;
		
		Empleado e1 = new Empleado(10, "Juan", "Pérez", 18000, new Date());
		Empleado e2 = new Empleado(10, "Juan", "Pérez", 18000, new Date());

		System.out.println("== : " + (e1 == e2));
		System.out.println("equals(): " + e1.equals(e2));
		
		System.out.println("Nombres desde e1 " + e1.getNombre());
		System.out.println("Nombres desde e2 " + e2.getNombre());
		
		
		EmpleadoService service = new EmpleadoService();
		
		service.agregarEmpleado(new Empleado(1, "Eric", "Ruiz", 15000, new Date()));
		service.agregarEmpleado(new Empleado(2, "Ana", "Lopez", 18000, new Date()));
		service.agregarEmpleado(new Empleado(3, "Carlos", "Perez", 20000, new Date()));
		
		for (Empleado emp : service.listarEmpleados()) {
			emp.mostrarEmpleado();
			System.out.println("------------------------------------------");
		}
		
		
		//Actualizacion de CRUD
		try {
			service.actualizarSalario(2, 25000);
		} catch (EmpleadoNoEncontradoException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			service.eliminarEmpleado(1);
		} catch (EmpleadoNoEncontradoException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
		encontrado = service.buscarPorId(3);
		} catch (EmpleadoNoEncontradoException e) {
			
			e.printStackTrace();
		}
		
		System.out.println("\n" + "CRUD" + "\n");
		for (Empleado emp : service.listarEmpleados()) {
			emp.mostrarEmpleado();
			System.out.println("------------------------------------------");
		}
		System.out.println("Empleado encontrado: ");
		if (encontrado != null) {
		encontrado.mostrarEmpleado();
		}
		try {
		    service.buscarPorId(10);
		} catch (EmpleadoNoEncontradoException e) {
		    System.out.println(e.getMessage());
		}
		
	}

}
