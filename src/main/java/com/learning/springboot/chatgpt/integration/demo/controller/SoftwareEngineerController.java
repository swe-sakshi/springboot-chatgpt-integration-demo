package com.learning.springboot.chatgpt.integration.demo.controller;

import com.learning.springboot.chatgpt.integration.demo.dto.SoftwareEngineer;
import com.learning.springboot.chatgpt.integration.demo.exceptions.ResourceNotFoundException;
import com.learning.springboot.chatgpt.integration.demo.service.SoftwareEngineerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {

	private final SoftwareEngineerService softwareEngineerService;

	public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
		this.softwareEngineerService = softwareEngineerService;
	}

	@GetMapping
	public List<SoftwareEngineer> getEngineers() {
		return softwareEngineerService.getAllSoftwareEngineers();
	}

	@PostMapping
	public void addNewSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer) {
		softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
	}

	@GetMapping("{id}")
	public SoftwareEngineer getEngineerById(@PathVariable Integer id) throws ResourceNotFoundException {
		return softwareEngineerService.getSoftwareEngineerById(id);
	}
}

