package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Model.CloudVendor;
import com.nt.Repository.CloudVendorRepository;

@Service
public class CloudVendorImpl implements CloudVendorService {
	
	@Autowired
	private CloudVendorRepository cloudvendorrepo;
	private Optional<CloudVendor> byId;

	@Override
	public String createCloudVendor(CloudVendor cloudvendor) {
		// TODO Auto-generated method stub
		cloudvendorrepo.save(cloudvendor);
		return "Your data is saved";
	}

	@Override
	public String updateCloudVendor(CloudVendor cloudvendor) {
		// TODO Auto-generated method stub
		cloudvendorrepo.save(cloudvendor);
		return "Your data is updated";
	}

	@Override
	public String deleteCloudVendor(String vendorId) {
		// TODO Auto-generated method stub
		cloudvendorrepo.deleteById(vendorId);
		return "Your data is deleted";
	}

	@Override
	public CloudVendor getCloudVendor(String venodrId) {
		// TODO Auto-generated method stub
		 
		return cloudvendorrepo.findById(venodrId).get();
	}

	@Override
	public List<CloudVendor> getAllCloudVendor() {
		// TODO Auto-generated method stub
		
		return cloudvendorrepo.findAll();
	}

	
}
