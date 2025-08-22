package com.dvp.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dvp.Entity.Dealer;
import com.dvp.repository.DealerRepository;

@Service
public class DealerService {
	private final DealerRepository repo;
	
	public DealerService(DealerRepository repo) {
		this.repo=repo;
	}
	public Dealer createdealer(Dealer d) {
		return repo.save(d);
	}
	public Dealer getdealerById(long id) {
		return repo.findById(id).orElseThrow();
	}
	public List<Dealer> listofAllDealer(){
		return repo.findAll();
	}
	public Dealer updateDealer(long id ,Dealer updatedDel) {
		Dealer d=getdealerById(id);
		d.setName(updatedDel.getName());
		d.setEmail(updatedDel.getEmail());
		d.setSubscriptionType(updatedDel.getSubscriptionType());
		return repo.save(d);
	}
	public void deleteDealer(long id) {
//		System.out.println("deleted successfully");
		repo.deleteById(id);
	}

}
