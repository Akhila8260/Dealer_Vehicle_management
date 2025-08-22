package com.dvp.Controller;

import java.util.List;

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

import com.dvp.Entity.Dealer;
import com.dvp.services.DealerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/dealers")
public class DealerController {
	
	private final DealerService service;
	
	public DealerController(DealerService service) {
		this.service=service;
	}
	@PostMapping(consumes = "application/json", produces = "application/json")
	@ResponseStatus(HttpStatus.CREATED)
	public Dealer createDealer(@Valid @RequestBody Dealer d) {
		return service.createdealer(d);
	}
	@GetMapping("{id}")
	public Dealer getByid(@PathVariable long id) {
		return service .getdealerById(id);
	}
	@GetMapping
	public List<Dealer>list(){
		return service.listofAllDealer();
	}
	@PutMapping("/{id}")
	public Dealer updateDealer(@PathVariable long id ,@Valid @RequestBody Dealer d) {
		return service.updateDealer(id, d);
	}
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteByid(@PathVariable long id) {
		service.deleteDealer(id);
	}

	

}
