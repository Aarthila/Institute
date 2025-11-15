package com.Institute.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Institute.Dao.InstituteDao;
import com.Institute.Entity.InstituteEntity;

@Service
public class InstituteService {
	@Autowired
	InstituteDao id;
	public String postValue(List<InstituteEntity> a)
	{
		return id.postValue(a);
	}
	public List<InstituteEntity> getAll()
	{
		return id.getAll();
	}
	public InstituteEntity get(Integer a)
	{
		return id.get(a);
	}
	public String getDel(Integer a)
	{
		return id.getDel(a);
	}
//	public String getPut(InstituteEntity i,Integer a)
//	{
//		return id.getPut(i,a);
//	}
	

}
