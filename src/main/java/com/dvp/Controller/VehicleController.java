package com.dvp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dvp.Dto.VehicleDto;
import com.dvp.Entity.Vehicle;
import com.dvp.services.VehiceService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
	@Autowired
	private VehiceService vservice;
	
	@PostMapping("/dealer/{dealerId}")
	@ResponseStatus(HttpStatus.CREATED)
	public VehicleDto create(@PathVariable long dealerId,@Valid @RequestBody Vehicle v) {
		return vservice.createVehicle(dealerId, v);
	}
	@GetMapping("/{id}")
	public VehicleDto getVehicleById(@PathVariable long id) {
		return vservice.getVehicle(id);
	}
	@GetMapping
	public List<VehicleDto>allvehiclelist(){
		return vservice.listallVehicle();
	}
	@PutMapping("/{id}")
	public VehicleDto updateVehicle(@PathVariable long id, @RequestBody Vehicle vehicle) {
		return vservice.updateVehicle(id, vehicle);
	}
	@DeleteMapping("/{id}")
	public String DeleteVehicle(@PathVariable long id) {
		vservice.deleteVehicle(id);
		return"vehicle deleted Successfully.";
	}
	@GetMapping("/premium")
	public List<VehicleDto> getallvehiclesOfPremiumDealers(){
		return vservice.getVehicleOfPremiumDealers();
		}
}
