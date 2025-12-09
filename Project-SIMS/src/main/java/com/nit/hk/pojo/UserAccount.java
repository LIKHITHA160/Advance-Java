package com.nit.hk.pojo;

public class UserAccount 
{
	private long Userid;
	private String Username;
	private String password;
	private String email;
	private long mobile;
	
	public UserAccount() {
		//no-op
	}
	
	public long getUserid() {
		return Userid;
	}
	public void setUserid(long userid) {
		Userid = userid;
	}
	
	public String getUsername() {
		return Username;
	}
	public void setUsername(String username) {
		Username = username;
	}
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return "UserAccount [Userid=" + Userid + ", Username=" + Username + ", password=" + password + ", email="
				+ email + ", mobile=" + mobile + "]";
	}

	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	

}
