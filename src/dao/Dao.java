package dao;

import java.util.ArrayList;

import model.Employee;
import model.Product;

public interface Dao {
	
	public void connect();

	public void disconnect();

	public Employee getEmployee(int employeeId, String password);

	/**
	 * get the inventory stored in the data source
	 * 
	 * @return list of products
	 */
	public ArrayList<Product> getInventory();

	/**
	 * write the inventory in the data source
	 * 
	 * @param
	 * @return
	 */
	public boolean writeInventory(ArrayList<Product> inventory);

	/**
	 * add a new product in the data source
	 *
	 * @param product to add
	 */
	public void addProduct(Product product);

	/**
	 * delete a product from the data source
	 *
	 * @param productId id of the product to delete
	 */
	public void deleteProduct(int productId);

	/**
	 * update a product in the data source
	 *
	 * @param product to update
	 */
	public void updateProduct(Product product);

}
