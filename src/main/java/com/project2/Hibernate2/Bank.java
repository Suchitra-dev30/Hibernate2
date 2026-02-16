package com.project2.Hibernate2;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Bank_tab")
public class Bank {
	@Id
	@Column(name="b_id")
	private Integer bid;
	@Column(name="b_name")
	private String bName;
	@Column(name="b_branch")
	private String bBranch;
	@Column(name="b_bncle")
	private Double bBalance;
	public Bank() {
		super();
	}
	public Bank(Integer bid, String bName, String bBranch, Double bBalance) {
		super();
		this.bid = bid;
		this.bName = bName;
		this.bBranch = bBranch;
		this.bBalance = bBalance;
	}
	public Integer getBid() {
		return bid;
	}
	public void setBid(Integer bid) {
		this.bid = bid;
	}
	public String getbName() {
		return bName;
	}
	public void setbName(String bName) {
		this.bName = bName;
	}
	public String getbBranch() {
		return bBranch;
	}
	public void setbBranch(String bBranch) {
		this.bBranch = bBranch;
	}
	public Double getbBalance() {
		return bBalance;
	}
	public void setbBalance(Double bBalance) {
		this.bBalance = bBalance;
	}
	@Override
	public String toString() {
		return "Bank [bid=" + bid + ", bName=" + bName + ", bBranch=" + bBranch + ", bBalance=" + bBalance + "]";
	}
	
}
