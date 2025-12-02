package com.tcs.dao;

import com.tcs.model.Customer;

public interface CustomerDao {
	void addCustomer(Customer customer);

	Customer getCustomerById(long customerId);

	Customer getCustomerByMobile(String mobileNo);
}
