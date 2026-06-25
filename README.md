# SPRING-FRAMEWORK and SPRING-BOOT (Spring6)

Java EE was heavy and complex so spring came into picture
Prerequisites- Java (threads, exception handling and collections, OOPs, interfaces), Maven(preferred) or Gradle, JDBC, Hibernate, Spring data JPA, XML, JSON, JDK-17(for spring6), IDE (IntelliJ or Eclipse)



IoC- principle/concept
DI- Design pattern/implementation



**Client---------Controller--Service--Models--------DB**



To use Service object inside Controller class, we would require its reference inside Controller class. We have to create object using new keyword. Let someone else take care of creation of these objects. Its not only about creating the object but, managing and destroying the object as well.
Giving control to someone else for object creation is IoC

How do we implement IoC in java--> using DI(dependency injection)

Ways to achieve DI:

1. Constructor Injection
2. Setter Injection
3. Field Injection- loose coupling



Spring Boot

1. We have to tell the framework which objects needs to be created using the config or properties files
2. Installed and configured tomcat server. But now Spring boot to build project in less time.

war=web archive

Visit: start.spring.io (this is spring initializer)
Project= Maven
Language= Java
Spring Boot= 4.1.0
Group= sneha
Artifact= ecommercetelusko
Packaging= jar
Click Generate

Unzip and open pom.xml in IntelliJ
Create Hello.java -----------------------
package com.sneha.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

&#x20;   @RequestMapping("/")
    public String greet(){
        return "Hello World!";
    }

}





Open DemoApplication.Java, then Right click and run
Open browser at localhost:8080

What is the starting point of a spring boot application? The class containing main() with annotation @SpringBootApplication

Convention over configuration- means Spring boot will do a lot more stuff before you ask



Dependency Injection Using Spring-Boot-----------------
Spring Can create objects of different classes, but we do not want the object of each one of them.
Whatever object are created they are created inside JVM, So first Spring container (IoC container), which itself is an object is created inside JVM

\------------------------------------------------

|       JVM                                    |

|	--------------------------------------||

|	|		IoC		      ||

|	|				      ||

|	|				      ||

|	--------------------------------------||

\------------------------------------------------



Now, this container is created by the following stmt:
SpringApplication.run(MyAppApplication.class, args);
The above mentioned run() returns an object of ApplicationContext class
ApplicationContext context=SpringApplication.run(MyAppApplication.class, args);
In Dev class, it must be mentioned that it is a component using, @Component

Here spring is injecting the Dependency, this is known as Dependency Injection.



**@Autowired** --> for automatic dependency injection, allowing the Spring IoC container to find, resolve, and inject collaborating beans into your class automatically.
**@Primary** --> to define a default bean when multiple beans of the same data type exist in the application context.
**@Qualifier** --> to resolve ambiguity during dependency injection.

Use of ApplicationContext: automatically link dependent objects. Instantiates all Beans at application startup.
Autowired=connect=wiring
component= we will get the object; autowired= we will connect that object



Use of ApplicationContext: automatically link dependent objects. Instantiates all Beans at application startup.

Autowired=connect=wiring

component= we will get the object; autowired= we will connect that object



for Field injection and setter injection, we have to write the @Autowired annotation. It is default for constructor.

Field injection:

@Autowired

Laptop laptop;



Setter injection:

@Autowired

public void setLaptop(Laptop laptop){...}



Constructor injection:

public Dev(Laptop laptop){

this.laptop=laptop;

}



Dependency injection helps achieve loose coupling in Java.



Spring without Boot:working with spring framework



Click: MavenArchtype

name project, jdk version, catalog as internal, archtype as quickstart, advanced setting as groupID.



1\. Get the IoC container

&#x09;a. Get external library by adding spring dependency. Reload changes

&#x09;b. Create ApplicationContext reference as:

&#x09;	ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml"); //container is created

&#x09;	Dev obj= context.getBean(Dev.class);

&#x09;	obj.build();

&#x09;c. main> resources> spring.xml; create this folder

&#x09;d. Mention configuartion in the above file

\----------------------------------------------------------------

spring.xml:

<bean>

&#x20;   <bean id="Dev" class="com.sneha.Dev">

&#x09;

&#x20;   </bean>

</bean>



Dev obj= (Dev)context.getBean(Dev.class);



replace the outer bean tag by searching net which provides bean definition (search for "spring 6 bean configuration xml)

https://docs.spring.io/spring-framework/docs/4.2.x/spring-framework-reference/html/xsd-configuration.html



<?xml version="1.0" encoding="UTF-8"?>

<beans xmlns="http://www.springframework.org/schema/beans"

&#x20;   xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"

&#x20;   xsi:schemaLocation="

&#x20;       http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd">



&#x20;   <!-- bean definitions here -->



</beans>



Only those object would be created which are mentioned as Bean in the spring.xml configuration file.

If the bean is mentioned more than one time, then that mnay objects would be created. Following code would create three objects in IoC Container

<bean id="dev" class="com.sneha.Dev"></bean>

<bean id="laptop" class="com.sneha.Laptop"></bean>

<bean id="dev1" class="com.sneha.Dev"></bean>



\----------------------------------------------------------------

Constructor and Setter Injection in Spring:



When we want reference of one class in other, make changes in spring.xml file. here we are also assigning value to an instance variable 'age'. This is known as Setter Injection.

<bean id="Dev" class="com.sneha.Dev">

&#x09;<property name="age" value="12" />

</bean>



Assigning value to instance variable via constructor. This is known as Constructor Injection. lap1 is just the id the object we have created in configuration file spring.xml

<bean id="Dev" class="com.sneha.Dev">

&#x09;<constructor-arg name="age" value="14" />

&#x09;//or <constructor-arg index="0" value="12" />

&#x09;//<constructor-arg index="1" value="100000" />

&#x09;<property name="laptop" ref="lap1" />

&#x09;//or <constructor-arg ref="lap1" /> this is constructor injection

</bean>



when using property tag, we must have setter methods for the instance variables.



\----------------------------------------------------------------

Autowiring in Spring:



<bean id="dev" class="com.sneha.Dev" autowire="byName"> </bean>

<bean id="com" class="com.sneha.Laptop" primary="true"> </bean>



\---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Spring 6:



Need for Spring Boot MVC:

Spring will use Servlet on tomcat behind the scenes. In spring boot, we get embedded tomcat. 

Layers: controller - to accept the request, Service layer, repository layer. 

\---------------------------------------------------------

Spring Boot web:



start.spring.io --> add dependencies> spring web, spring boot devtools (for live reload), MySQL driver (to use DB)



@Controller

public class HomeController{

@RequestMapping("/")

public String greet(){

return "Welcome!!";//client is looking for a file

}

}

So, instead of returning a file, we can make this controller as  arrest controller

@RestController

public class HomeController{

@RequestMapping("/")

@ResponseBody

public String greet(){

return "Welcome!!";//client is looking for a file

}

}



@RestController-->It tells Spring that the class will handle HTTP requests and that every method will return data directly, not a view (like JSP/HTML).

@Controller--> It tells Spring that the class will handle incoming HTTP requests and return views (HTML pages) rather than raw data.

@RequestMapping-->to map incoming HTTP requests to specific controller methods.

@ResponseBody-->to directly send the return value of a controller method as an HTTP response, instead of resolving it to a view. It helps in building RESTful web services where data is returned in JSON or XML format.



Front controller is created by Spring and it creates a control mapping for each controller, that's how spring knows which controller to call for a particular request.











































