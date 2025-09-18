package com.learning.springboot.chatgpt.integration.demo.service;

import com.learning.springboot.chatgpt.integration.demo.dao.SoftwareEngineerRepository;
import com.learning.springboot.chatgpt.integration.demo.dto.SoftwareEngineer;
import com.learning.springboot.chatgpt.integration.demo.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {
	private final SoftwareEngineerRepository softwareEngineerRepo;
	private final AiService aiService;

	public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepo, AiService aiService) {
		this.softwareEngineerRepo = softwareEngineerRepo;
		this.aiService = aiService;
	}

	public List<SoftwareEngineer> getAllSoftwareEngineers() {
		return softwareEngineerRepo.findAll();
	}

	public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
		String prompt = """
				based on the programming tech stack %s that %s has given 
				Provide a full learning path and recommendations for this person
				""".formatted(
						softwareEngineer.getTechStack(),
						softwareEngineer.getName()
		);
		String chatResponse = aiService.chat(prompt);
		softwareEngineer.setLearningPathRecommendation(chatResponse);
		softwareEngineerRepo.save(softwareEngineer);
	}

	public SoftwareEngineer getSoftwareEngineerById(Integer id) throws ResourceNotFoundException {
		//return softwareEngineerRepo.findById(id).orElseThrow(() -> new IllegalStateException("Software Engineer with this id does not exist" + id));
		return softwareEngineerRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("software engineer with this id does not exist" + id));
	}
}
