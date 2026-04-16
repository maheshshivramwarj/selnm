package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class maheshsel {



    public static void main(String[] args){

        // Setup drivers
        WebDriverManager.chromedriver().setup();
        WebDriver chromeDriver = new ChromeDriver();
        chromeDriver.get("https://www.google.com");
        chromeDriver.manage().window().maximize();
        ;

        // Get titles
        System.out.println("Page Title: " + chromeDriver.getTitle());
        // System.out.println("Page source:" +chromeDriver.getPageSource());
        System.out.println("currenturl" +chromeDriver.getCurrentUrl());

        chromeDriver.close();

        System.out.println("done");

    }}




