package com.thinkconstructive.rest_demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thinkconstructive.rest_demo.model.CloudVendor;


@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorServiceAPI {
	
	CloudVendor cloudvendor;
	
	@GetMapping({"vendorID"})
	public CloudVendor getCloudVendorDetails(String vendorId)
	{
		return new CloudVendor("c1", "Nikhil", "Akola", "8656877201");
		
	//	return cloudvendor;
	}
	@PostMapping
	public String createCloudVendorDetails(@RequestBody CloudVendor cloudvendor)
	{
		this.cloudvendor = cloudvendor;
		
		return "Cloud vendor created successfully";
		
	}

}
