package com.nit.hk.listener;
import com.nit.hk.dao.UserAcountDAO;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;


@WebListener
public class HttpSessionListenerHandler implements HttpSessionListener {
	
	@Override
	public void sessionCreated(HttpSessionEvent se)  { 
		
		//Creating UseAccountDAO object
		UserAcountDAO accountDAO = new UserAcountDAO();
		
		//opening DB connection
		accountDAO.openConnection();
		
		//creating PreparedStatements
		accountDAO.CreatePreparedStatement();
		
		//adding accountDao object to session as attribute
		se.getSession().setAttribute("accountDAO", accountDAO);
		
		System.out.println("AccountDAO object is stored in session: "+ se.getSession());
		
	}

    public void sessionDestroyed(HttpSessionEvent se)  {
	UserAcountDAO  accountDAO = (UserAcountDAO)se.getSession().getAttribute("accountDAO");
	accountDAO.closeprepareStatement();
	accountDAO.closeConnection();
	accountDAO = null;
	System.out.println("AccountDAO object is unreferenced and destored from session: "+ se.getSession());
    }
	
}

