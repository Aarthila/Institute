package com.Institute.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Service.InstituteService;

@RestController
@RequestMapping(value="/mob/api")
public class InstituteController {
	@Autowired
	InstituteService is;
	
	@PostMapping(value="/postvalue")
	public String postValue(@RequestBody List<InstituteEntity> a)
	{
		return is.postValue(a);
	}
	@GetMapping(value="/getvalue")
	public List<InstituteEntity> getAll()
	{
		return is.getAll();
	}
	@GetMapping("/getvalue/{a}")
	public InstituteEntity get(@PathVariable Integer a)
	{
		return is.get(a);
	}
	@DeleteMapping("/getdelete/{a}")
	public String getDel(@PathVariable Integer a)
	{
		return is.getDel(a);
	}
//	@PutMapping("/getput/{a}")
//	public String getPut(@RequestParam InstituteEntity i,@PathVariable Integer a)
//	{
//		return is.getPut(i,a);
//	}
	

}
