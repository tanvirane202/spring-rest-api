package com.springrestapi2.productsrestapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springrestapi2.productsrestapi.entities.Product;
import com.springrestapi2.productsrestapi.repositories.ProductRepository;

@Service
public class ProductServices {
	@Autowired
	private ProductRepository prodRepo;
	
	public List<Product> showAllProducts()
	{
		List<Product>list=prodRepo.findAll();
		return list;
	}

public Product searchByProductid(int prodid)
{
	Product obj=prodRepo.findByProdid(prodid);
	if(obj!=null) 
	{
     return obj;
	}
	else
	{
	return null;
	}
}

public Product addNewProduct(Product obj)
{

	if(obj!=null)
	{
		obj.setProdid(obj.getProdid());
		obj.setModel_name(obj.getModel_name());
		obj.setBrand(obj.getBrand());
		obj.setPrice(obj.getPrice());
		obj.setStockquantity(obj.getStockquantity());
		obj.setFeatures(obj.getFeatures());
		obj.setWarranty_period(obj.getWarranty_period());
		prodRepo.save(obj);
		return obj;
	
	}
	else
	{
		return null;
	}
}
public String  deleteProduct(int prodid)
{
	String status;
	Product obj=prodRepo.findByProdid(prodid);
	if(obj!=null)
	{
		 prodRepo.delete(obj);
		 status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByModel_name(int prodid, String model_name)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setModel_name(model_name);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByBrand(int prodid, String brand)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setBrand(brand);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByPrice(int prodid,float price)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setPrice(price);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByStockQuantity(int prodid,int stockquantity)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setStockquantity(stockquantity);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByFeatures(int prodid,String features)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setFeatures(features);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
public String updateProductByWarranty_period(int prodid,String warranty_period)
{
	String status="";
	Product obj=prodRepo.findByProdid(prodid);
	if(obj !=null)
	{
	obj.setWarranty_period(warranty_period);
	prodRepo.save(obj);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}

}
