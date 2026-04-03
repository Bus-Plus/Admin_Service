package com.example.admin_service;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.admin_service.model.PassType;
import com.example.admin_service.repository.PassTypeRepository;

@DataJpaTest
class AdminServiceApplicationTests {

	@Autowired
	private PassTypeRepository passTypeRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testPassTypeRepositoryCrud() {
		PassType passType = new PassType("test-id", "Student");
		passTypeRepository.save(passType);

		assertThat(passTypeRepository.findById("test-id")).isPresent()
				.hasValueSatisfying(pt -> assertThat(pt.getPassType()).isEqualTo("Student"));
	}

}
