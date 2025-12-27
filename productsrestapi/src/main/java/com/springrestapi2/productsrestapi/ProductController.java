package com.springrestapi2.productsrestapi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.springrestapi2.productsrestapi.entities.Product;
import com.springrestapi2.productsrestapi.services.ProductServices;

@RestController
@RequestMapping("/tanvi/api")
public class ProductController {
	@Autowired
	private ProductServices prodServ;
	@GetMapping("/showAll")
	public List<Product> showall()
	{
		List<Product>list=prodServ.showAllProducts();
		return list;
	}
@GetMapping("/search/{prodid}")
public Product searchProduct(@PathVariable int prodid ) 
{
	Product obj=prodServ.searchByProductid(prodid);
	if(obj!=null) {
		return obj;
	}
	else
	{
		return null;
	}
}
@PostMapping("/addProduct")	
public String  addAll(Product obj)
{
	String status="";
	prodServ.addNewProduct(obj);
	if(obj!=null) {
		prodServ.addNewProduct(obj);
		obj.setProdid(obj.getProdid());
		obj.setModel_name(obj.getModel_name());
		obj.setBrand(obj.getBrand());
		obj.setPrice(obj.getPrice());
		obj.setStockquantity(obj.getStockquantity());
		obj.setFeatures(obj.getFeatures());
		obj.setWarranty_period(obj.getWarranty_period());
		status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
@DeleteMapping("/deleteProduct")
public String deleteProduct(int prodid,Product obj)
{
	String status=prodServ.deleteProduct(prodid);
if(obj!=null)
{
	status="success";
}
else
{
	status="failed";
}
return status;
}
@PutMapping("/updateProductByModel_name")
public String  updateProduct1(int prodid,String model_name,Product obj)
{

	String status=prodServ.updateProductByModel_name(prodid,model_name);
	if(obj !=null)
	{
	obj.setModel_name(model_name);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
@PutMapping("/updateProductByBrand")
public String  updateProduct2(int prodid,String brand,Product obj)
{

	String status=prodServ.updateProductByModel_name(prodid,brand);
	if(obj !=null)
	{
	obj.setModel_name(brand);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
@PutMapping("/updateProductByStockQuantity")
public String  updateProduct3(int prodid,int stockquantity,Product obj)
{

	String status=prodServ.updateProductByStockQuantity(prodid,stockquantity);
	if(obj !=null)
	{
	obj.setStockquantity(stockquantity);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
@PutMapping("/updateProductByFeatures")
public String  updateProduct4(int prodid,String features,Product obj)
{

	String status=prodServ.updateProductByFeatures(prodid,features);
	if(obj !=null)
	{
	obj.setFeatures(features);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
@PutMapping("/updateProductByWarranty_period")
public String  updateProduct5(int prodid,String warranty_period,Product obj)
{

	String status=prodServ.updateProductByWarranty_period(prodid,warranty_period);
	if(obj !=null)
	{
	obj.setWarranty_period(warranty_period);
	status="success";
	}
	else
	{
		status="failed";
	}
	return status;
}
}

