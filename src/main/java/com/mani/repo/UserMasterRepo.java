package com.mani.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mani.entity.UserMaster;

public interface UserMasterRepo extends JpaRepository<UserMaster, Integer>{

}
