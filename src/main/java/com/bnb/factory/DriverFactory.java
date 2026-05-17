package com.bnb.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class DriverFactory {

    WebDriver driver;
    Properties prop;
    FileInputStream fis;


    public WebDriver initDriver(Properties prop) {
        String browser = prop.getProperty("browser");
        String url = prop.getProperty("url");
        switch (browser) {
            case "chrome":
                driver= new ChromeDriver();
                break;
            case "firefox":
                driver=new FirefoxDriver();
                break;
            case "safari":
                driver=new SafariDriver();
                break;
            case "edge":
                driver= new EdgeDriver();
                break;

            default:
                System.out.println("invalid browser");
        }
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.get(url);
        return driver;
    }

    public Properties initProp()  {

        try {
            fis = new FileInputStream("./src/test/resources/config.properties");
            prop= new Properties();
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return prop;
    }


}
