package com.mydata;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="H_product")

public class Product implements Serializable
{
	@Id
	private int eid;
	private String pname;
	private float cost;
	private int quantity;
	public Product(){}
	public Product(int eid, String pname, float cost, int quantity) {
		super();
		this.eid = eid;
		this.pname = pname;
		this.cost = cost;
		this.quantity = quantity;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public float getCost() {
		return cost;
	}
	public void setCost(float cost) {
		this.cost = cost;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "Product [eid=" + eid + ", pname=" + pname + ", cost=" + cost + ", quantity=" + quantity + "]";
	}
	
	

}
