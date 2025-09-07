package com.nt.service;

import java.util.List;

import com.nt.Model.CloudVendor;

public interface CloudVendorService {
	
	public String createCloudVendor(CloudVendor cloudvendor);
	public String updateCloudVendor(CloudVendor cloudvendor);
	public String deleteCloudVendor(String vendorId);
	public CloudVendor getCloudVendor(String venodrId);
	public List<CloudVendor> getAllCloudVendor();
	//public List<CloudVendor> getByVendorName(String vendorName);

}
