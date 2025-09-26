package com.green.servlet.listener;

import java.sql.SQLException;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import org.apache.tomcat.dbcp.dbcp2.BasicDataSource;
import com.green.servlet.dao.MemberDAO;


@WebListener
public class ContextLoaderListener implements ServletContextListener {
	
	BasicDataSource ds;
	
	public void contextInitialized(ServletContextEvent event)  { //초기화시 호출됨
		System.out.println("Listener 구동중.........");
		try {
			ServletContext sc = event.getServletContext();
			ds = new BasicDataSource();
			ds.setDriverClassName(sc.getInitParameter("driver"));
			ds.setUrl(sc.getInitParameter("url"));
			ds.setUsername(sc.getInitParameter("username"));
			ds.setPassword(sc.getInitParameter("password"));					
		
			MemberDAO memberDao = new MemberDAO();
			memberDao.setDataSource(ds);
			sc.setAttribute("memberDao", memberDao);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
        
    public void contextDestroyed(ServletContextEvent sce)  { //종료시 호출됨
    	try {
    		if(ds!=null)
    			ds.close();
    		} catch(SQLException e) {
    			e.printStackTrace();
    		}
    	
    }
	
}
