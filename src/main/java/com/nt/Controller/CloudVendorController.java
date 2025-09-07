package com.nt.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.Model.CloudVendor;
import com.nt.service.CloudVendorService;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorController {
	
	@Autowired
	CloudVendorService cloudservice;
	
	@PostMapping("/")
	public String createCloudVendor(@RequestBody CloudVendor cloudvendor) {
		 cloudservice.createCloudVendor(cloudvendor);
		 return "Record created successfully";
	}
	
	
	@GetMapping("/")
	public List<CloudVendor> getAllVendor() {
		return cloudservice.getAllCloudVendor();
	}
	
	@PutMapping("/")
	public String updateVendor(@RequestBody CloudVendor cloudVendor) {
		cloudservice.updateCloudVendor(cloudVendor);
		return "Record updated successfully";
		
	}
	
	@DeleteMapping("/{vendorId}")
	public String deleteCloudVendor(@PathVariable("vendorId") String vendorId) {
		cloudservice.deleteCloudVendor(vendorId);
		return "Record deleted successfully" ;
	}
	
	@GetMapping("/{vendorId}")
	public CloudVendor getVendorById(@PathVariable("vendorId") String vendorId) {
		return cloudservice.getCloudVendor(vendorId);
		
	}
	
	

}
