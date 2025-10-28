package com.denm.salud.servicio;

import java.util.List;

import com.denm.salud.modelo.entidad.Doctor;

public interface IDoctorServicio {
	
	public Doctor insertarDoctor(Doctor doctor);
	public Doctor editarDoctor(int idDoctor);
	public void eliminarDoctor(int idDoctor);
	public List<Doctor> listarDoctor();

}
