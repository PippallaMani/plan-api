package com.mani.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.mani.entity.EligibilityDetails;
import com.mani.repo.EligibilityDetailsRepo;

@Component
public class AppRunner implements ApplicationRunner {
	@Autowired
	private EligibilityDetailsRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {

		EligibilityDetails entity = new EligibilityDetails();
		entity.setEligId(1);
		entity.setName("mani");
		entity.setMobile((long) 919919191);
		entity.setEmail("mani2gmail.com");
		entity.setGender('M');
		entity.setSsn((long) 58946666);
		entity.setPlanName("Snap");
		entity.setPlanStatus("Approve");
		repo.save(entity);

		EligibilityDetails entity1 = new EligibilityDetails();
		entity1.setEligId(2);
		entity1.setName("raju");
		entity1.setMobile((long) 9199891);
		entity1.setEmail("raju@gmail.com");
		entity1.setGender('M');
		entity1.setSsn((long) 58546666);
		entity1.setPlanName("Medical");
		entity1.setPlanStatus("Denied");
		repo.save(entity1);

		EligibilityDetails entity2 = new EligibilityDetails();
		entity2.setEligId(3);
		entity2.setName("charan");
		entity2.setMobile((long) 9199891);
		entity2.setEmail("charan@gmail.com");
		entity2.setGender('M');
		entity2.setSsn((long) 585856666);
		entity2.setPlanName("CCAP");
		entity2.setPlanStatus("Closed");
		repo.save(entity2);

	}

}
