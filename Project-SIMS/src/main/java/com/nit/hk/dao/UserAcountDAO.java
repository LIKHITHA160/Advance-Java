package com.nit.hk.dao;
import java.util.ArrayList;
import java.util.Properties;

import java.io.InputStream;
import java.io.IOException;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.nit.hk.pojo.UserAccount;

public class UserAcountDAO {
	     private Connection connection;
	     private PreparedStatement insertPstmt;
	     private PreparedStatement loginPstmt;
	     private PreparedStatement selectPstmt;
	     private PreparedStatement updatePstmt;
	     private PreparedStatement deletePstmt;
	     
	     public boolean openConnection() {
	    	 try {
	    		   Properties props=new Properties();
	    		   InputStream inputstream =getClass().getClassLoader().getResourceAsStream("driverinfo.properties");
	    		   props.load(inputstream);
	    		   String dbDriver=props.getProperty("DB_Driver");
	    		   String dbURL=props.getProperty("DB_URL");
	    		   String dbUSN=props.getProperty("DB_USN");
	    		   String dbPWD=props.getProperty("DB_PWD");
	    		   
	    		   Class.forName(dbDriver);
	    		   connection =DriverManager.getConnection(dbURL, dbUSN, dbPWD);
	    		   System.out.println("UserAcountDAO.openConnection()"+connection);
	    		   return true;
	    	 }catch(SQLException |IOException |ClassNotFoundException e) {
	    		 e.printStackTrace();
	    	 }
	    	 return false;
	    		 
	    	    
	    	   }//openconnection end
	     //====================================================================//
	     public void closeConnection() {
	    	 try {
	    		 if(connection!=null)
	    		  connection.close();
	    	  }catch(SQLException e) {
	    		  e.printStackTrace();
	    	  }
	    	 }
	     //===========================================================//
	     //createstatement
	     public boolean CreatePreparedStatement() {
	    	 try {
	    		 StringBuilder insertQueryBuilder=new StringBuilder();
	    		 insertQueryBuilder.append("insert into user_account(user_id,username,password,email,mobile)\n");
                 insertQueryBuilder.append("values(?,?,?,?,?)");
                 insertPstmt=connection.prepareStatement(insertQueryBuilder.toString());
                 
         //login
                 StringBuilder loginQueryBuilder=new StringBuilder();
	    		 loginQueryBuilder.append("select user_id from User_Account\n");
                 loginQueryBuilder.append("where username=?\n");
                 loginQueryBuilder.append("and password=?\n");
                 loginPstmt=connection.prepareStatement(loginQueryBuilder.toString());
          //select
                 StringBuilder selectQueryBuilder=new StringBuilder();
	    		 selectQueryBuilder.append("select user_id,username,password,email,mobile \n");
                 selectQueryBuilder.append("from user_account\n");
                 selectQueryBuilder.append("where user_id=?\n");
                 selectPstmt=connection.prepareStatement(selectQueryBuilder.toString());
           //update
                 StringBuilder updateQueryBuilder=new StringBuilder();
                 updateQueryBuilder.append("update user_account\n");
                 updateQueryBuilder.append("set password=?,email=?,mobile=?\n");
                 updateQueryBuilder.append("where user_id=?\n");
                 updatePstmt=connection.prepareStatement(updateQueryBuilder.toString());
                 
            //Delete
                 StringBuilder deleteQueryBuilder=new StringBuilder();
                 deleteQueryBuilder.append("delete from user_account \n");
                 deleteQueryBuilder.append("where user_id=?\n");
                 deletePstmt =connection.prepareStatement(deleteQueryBuilder.toString());
                 
                 return true;
	    	 }catch(SQLException e) {
	    		 e.printStackTrace();
	    	 }
	    	 return false;
	     }//createpreparedstatement close
	     //===============================================================//
	     public void closeprepareStatement() {
	    	 try {if(insertPstmt!=null)insertPstmt.close();}
	    	 catch(SQLException e) {e.printStackTrace();}
	    	 
	    	 try {if(loginPstmt!=null) loginPstmt.close();}
	    	 catch(SQLException e) {e.printStackTrace();}
	    	 
	    	 try {if(selectPstmt!=null) selectPstmt.close();}
	    	 catch(SQLException e) {e.printStackTrace();}
	    	 
	    	 try {if( updatePstmt!=null) updatePstmt.close();}
	    	 catch(SQLException e) {e.printStackTrace();}
	    	 
	    	 try {if(deletePstmt!=null) deletePstmt.close();}
	    	 catch(SQLException e) {e.printStackTrace();}
	    	 
	    	 }
	     //================================================================//
	     public boolean create(UserAccount account) {
	    	 try {
	    		 insertPstmt.setLong(1, account.getUserid());
	    		 insertPstmt.setString(2, account.getUsername());
	    		 insertPstmt.setString(3, account.getPassword());
	    		 insertPstmt.setString(4, account.getEmail());
	    		 insertPstmt.setLong(5, account.getMobile());
	    		 
	    		 insertPstmt.executeUpdate();
	    		 return true;
	    	 }catch(SQLException e) {e.printStackTrace();}
	    	 return false;
	    		 
	    	 }
	     //=====================================================================//
	     //verify username,password
	     public long login(String username,String password) {
	    	 try {
	    		   loginPstmt.setString(1, username);
	    		   loginPstmt.setString(2, password);
	    		   
	    		   ResultSet rs=loginPstmt.executeQuery();
	    		   if(rs.next())
	    			   return rs.getLong(1);
	    	  }catch(SQLException e)
	    	 {
	    		  e.printStackTrace();
	    	 }
	    	 return -1;
	     
	     }
	   //============================================================================//
	   public UserAccount getAccount(long userid) {
		   try {
			   selectPstmt.setLong(1, userid);
			   try(ResultSet rs=selectPstmt.executeQuery()){
				   UserAccount account=new UserAccount();
				   if(rs.next()) {
					   account.setUserid(rs.getLong(1));
					   account.setUsername(rs.getString(2));
					   account.setPassword(rs.getString(3));
					   account.setEmail(rs.getString(4));
					   account.setMobile(rs.getLong(5));
					   return account;
					   
				   }
			   }
			   
		    }catch(SQLException e)
		   {
		    	e.printStackTrace();
		   }
		   return null;
	   }
	   //========================================================//
	   public ArrayList<UserAccount>getAccounts(){
		   ArrayList<UserAccount>accountlist=new ArrayList<>();
		   try(Statement stmt=connection.createStatement();
			   ResultSet rs=stmt.executeQuery("select * from user_account order by user_id");
			  ){
			      while(rs.next()) {
			    	  UserAccount account=new UserAccount();
			    	  account.setUserid(rs.getLong(1));
			    	  account.setUsername(rs.getString(2));
			    	  account.setPassword(rs.getString(3));
			    	  account.setEmail(rs.getString(4));
			    	  account.setMobile(rs.getLong(5));
			    	  
			    	  accountlist.add(account);
			         }
			      return accountlist;
		      }catch(SQLException e) {
		    	  e.printStackTrace();
		      }
		   return null;
		   
			 }
	   //========================================================================//
	   //update
	   public UserAccount update(long Userid) {
		     return getAccount(Userid);
		   }
	   public boolean save (UserAccount account) {
		   try {
			     updatePstmt.setString(1,account.getPassword());
			     updatePstmt.setString(2,account.getEmail());
			     updatePstmt.setLong(3,account.getMobile());
			     updatePstmt.setLong(4,account.getUserid());
			     
			     int updatedcount=updatePstmt.executeUpdate();
			     if(updatedcount==0)
			    	 return false;
			     else
			    	 return true;
		   }catch(SQLException e) {
			   e.printStackTrace();
		   }
		   return false;

		     }
	   //=======================================================//
	   //delete
	   public boolean delete(long Userid) {
		   try {
			   deletePstmt.setLong(1, Userid);
			   int deletedRows=deletePstmt.executeUpdate();
			   if(deletedRows==1)
				   return true;
		     }catch(SQLException e) {
		    	 e.printStackTrace();
		     }
		   return false;
				   
		   }
	   }
	   
	     
	     
	


