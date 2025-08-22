package com.dvp.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dvp.Dto.VehicleDto;
import com.dvp.Entity.Dealer;
import com.dvp.Entity.Vehicle;
import com.dvp.Enums.SubscriptionType;
import com.dvp.repository.DealerRepository;
import com.dvp.repository.VehicleRepository;

@Service
public class VehiceService {
	
	private final VehicleRepository vrepo;

	private final DealerRepository drepo;
	
	public VehiceService (VehicleRepository vrepo, DealerRepository drepo) {
		this.vrepo=vrepo;
		this.drepo=drepo;
	}
//	for creating a new vehicle for a given dealer
	public VehicleDto createVehicle(long delid, Vehicle v) {
		Dealer d=drepo.findById(delid).orElseThrow(()-> new RuntimeException("Dealer not found with id "+delid));
		v.setDealer(d);
		Vehicle saveVehicle=vrepo.save(v);
		return VehicleDto.from(saveVehicle);
	}
//	Get a Single vehicle By its Id
	public VehicleDto getVehicle(long id) {
		Vehicle v= vrepo.findById(id).orElseThrow(()-> new RuntimeException("Vehicle not found with id:"+id));
		return VehicleDto.from(v);
	}
//	Get all vehicles 
	public List<VehicleDto> listallVehicle(){
		return vrepo.findAll()
				.stream()
				.map(VehicleDto::from)
				.collect(Collectors.toList());
	}
//	Update a vehicle by Id
	public VehicleDto updateVehicle(long id ,Vehicle update) {
		Vehicle v= vrepo.findById(id).orElseThrow(()-> new RuntimeException("Vehicle not found with id:"+id));
		v.setModel(update.getModel());
		v.setPrice(update.getPrice());
		v.setStatus(update.getStatus());
		Vehicle updateVehicle=vrepo.save(v);
		return VehicleDto.from(updateVehicle);
	}
//	Delete vehicle by id 
	public void deleteVehicle(long id) {
		if(!vrepo.existsById(id)) {
			throw new RuntimeException("Vehicle not found with id:"+id);
		}
		vrepo.deleteById(id);
	}
//	get all vehicles of premium dealers
	public List<VehicleDto> getVehicleOfPremiumDealers(){
		return vrepo.findAllByDealersSubscription(SubscriptionType.PREMIUM)
				.stream()
				.map(VehicleDto::from)
				.collect(Collectors.toList());
	}
	
//	get dealers details By Id (not necessary according to question)
	

}
