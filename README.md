Description:
Project-SIMS is an Advance Java web application built using Servlets, JSP, JDBC, and Oracle Database.
It includes user account management features and demonstrates MVC architecture with proper DAO, POJO, and Listener implementations.

Technologies Used:

Java 8+

Servlets

JSP

JDBC

Oracle Database

Apache Tomcat

Eclipse IDE

Project Structure:
Project-SIMS/
│── src/main/java/
│   ├── com.nit.hk.dao/
│   │     ├── UserAccountDAO.java
│   ├── com.nit.hk.listener/
│   │     ├── HttpSessionListenerHandler.java
│   ├── com.nit.hk.pojo/
│   │     ├── UserAccount.java
│   ├── com.nit.hk.servlet/
│         ├── UserAccountServlet.java
│
│── src/main/resources/
│   ├── driverinfo.properties
│
│── src/main/webapp/
│   ├── index.jsp
│   ├── home.jsp
│   ├── login.jsp
│   ├── register.jsp
│   ├── error.jsp
│   ├── accountdisplay.jsp
│
│── src/main/webapp/WEB-INF/
│   ├── web.xml
│   ├── lib/
│       ├── ojdbc11.jar   (Oracle JDBC Driver)
Database Configuration:
driver=oracle.jdbc.driver.OracleDriver
url=jdbc:oracle:thin:@localhost:1521:xe
username=system
password=yourpassword
Sample Table:
CREATE TABLE user_account (
    userid NUMBER PRIMARY KEY,
    username VARCHAR2(50),
    password VARCHAR2(50),
    email VARCHAR2(100)
);

How to Run the Project
1️) Clone the repository
git clone https://github.com/LIKHITHA160/Advance-Java.git

2️ )Import into Eclipse
File → Import → Maven → Existing Maven Projects


or

File → Import → Existing Projects into Workspace

3️ )Add Apache Tomcat Server

Right-click project → Properties

→ Targeted Runtimes

Check: Apache Tomcat

4️ )Add ojdbc11.jar

Place it in:

src/main/webapp/WEB-INF/lib/

5️) Configure Database

Update:

src/main/resources/driverinfo.properties

6️ )Run on Server

Right-click Project → Run As → Run on Server





