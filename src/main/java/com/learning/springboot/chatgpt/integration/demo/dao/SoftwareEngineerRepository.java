package com.learning.springboot.chatgpt.integration.demo.dao;


import com.learning.springboot.chatgpt.integration.demo.dto.SoftwareEngineer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftwareEngineerRepository extends JpaRepository<SoftwareEngineer, Integer> {
}
