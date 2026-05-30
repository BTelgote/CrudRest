package com.thinkconstructive.rest_demo.model;

public class CloudVendor {
	private String vendorID;
	private String vendorName;
	private String vendorAddress;
	private String vendorPhoneNumber;

	public String getVendorID() {
		return vendorID;
	}
	public void setVendorID(String vendorID) {
		this.vendorID = vendorID;
	}
	
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorAddress() {
		return vendorAddress;
	}
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}
	public String getVendorPhoneNumber() {
		return vendorPhoneNumber;
	}
	public void setVendorPhoneNumber(String vendorPhoneNumber) {
		this.vendorPhoneNumber = vendorPhoneNumber;
	}
	public CloudVendor(String vendorID, String vendorName, String vendorAddress, String vendorPhoneNumber) {
		super();
		this.vendorID = vendorID;
		this.vendorName = vendorName;
		this.vendorAddress = vendorAddress;
		this.vendorPhoneNumber = vendorPhoneNumber;
	}
	public CloudVendor() {
	
		// TODO Auto-generated constructor stub
	}
	public CloudVendor(Object vendorID2, Object vendorName2, Object vendorAddress2, Object vendorPhoneNumber2) {
		// TODO Auto-generated constructor stub
	}
	
}
