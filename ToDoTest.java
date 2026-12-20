package com.todo.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ToDoTest extends BaseTest{
	//TC01
@Test
public void addTask() {
	driver.findElement(By.id("taskInput")).sendKeys("Learn Selenium");
	driver.findElement(By.id("addTask")).click();
	String task = driver.findElement(By.className("taskName")).getText();

    Assert.assertEquals(task, "Learn Selenium");
}
//TC02
@Test
public void completeTask() {

    driver.findElement(By.id("taskInput")).sendKeys("Learn Java");

    driver.findElement(By.id("addTask")).click();

    driver.findElement(By.className("completeTask")).click();

    String taskClass = driver.findElement(By.className("taskName"))
                             .getAttribute("class");

    Assert.assertTrue(taskClass.contains("completed"));
}
//TC03
@Test
public void editTask() {

    driver.findElement(By.id("taskInput")).sendKeys("Learn Java");

    driver.findElement(By.id("addTask")).click();
    driver.findElement(By.className("editTask")).click();
    driver.switchTo().alert().sendKeys("Learn Selenium");
    driver.switchTo().alert().accept();
    String updatedTask = driver.findElement(By.className("taskName")).getText();

    Assert.assertEquals(updatedTask, "Learn Selenium");
}
//TC04
@Test
public void deleteTask() {

    driver.findElement(By.id("taskInput")).sendKeys("Complete Java Project");

    driver.findElement(By.id("addTask")).click();
    driver.findElement(By.className("deleteTask")).click();
    int taskCount = driver.findElements(By.className("taskName")).size();

    Assert.assertEquals(taskCount, 0);
}

//TC05
@Test
public void emptyTaskValidation() {

    driver.findElement(By.id("addTask")).click();
    String message = driver.findElement(By.id("message")).getText();

    Assert.assertEquals(message, "Please enter a task");

}
}
