package com.bnb.base;

import com.bnb.factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.Properties;

public class BaseTest {
    WebDriver driver;
    DriverFactory df;
    Properties prop;

    @BeforeTest
    public void setup(){
        df= new DriverFactory();
        prop = df.initProp();
        driver=df.initDriver(prop);
    }

    @AfterTest
    public void teardown(){
        //driver.quit();
    }







}
