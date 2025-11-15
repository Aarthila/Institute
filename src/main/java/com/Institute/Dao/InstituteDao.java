package com.Institute.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Repository.InstituteRepository;

@Repository
public class InstituteDao {
	@Autowired
	InstituteRepository ir;
	
	public String postValue(List<InstituteEntity> a)
	{
		ir.saveAll(a);
		return "Saved Successfully";
	}
	public List<InstituteEntity> getAll()
	{
		return ir.findAll();
	}
	public InstituteEntity get(Integer a)
	{
		InstituteEntity x=ir.findById(a).get();
		return x;
	}
	public String getDel(Integer a)
	{
		ir.deleteById(a);
		return "Delete Successfully";
	}

}
