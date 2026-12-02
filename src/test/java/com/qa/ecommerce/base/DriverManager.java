package com.qa.ecommerce.base;

import com.qa.ecommerce.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class DriverManager {

    private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final String AD_HOSTS_RULES = "--host-resolver-rules="
            + "MAP *.googlesyndication.com 127.0.0.1, "
            + "MAP *.doubleclick.net 127.0.0.1, "
            + "MAP *.googleadservices.com 127.0.0.1, "
            + "MAP adservice.google.com 127.0.0.1";

    private DriverManager() {
    }

    public static void initDriver(String browser) {
        String browserName = browser == null ? "chrome" : browser.trim().toLowerCase(Locale.ROOT);
        WebDriver driver;
        switch (browserName) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "edge":
                driver = createEdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Navegador no soportado: " + browser + ". Valores permitidos: chrome, edge");
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicit.wait")));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("page.load.timeout")));
        if (!ConfigReader.getBoolean("headless")) {
            driver.manage().window().maximize();
        }
        DRIVER.set(driver);
        LOGGER.info("Navegador iniciado: {}", browserName);
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("El driver no fue inicializado");
        }
        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
                LOGGER.info("Navegador cerrado");
            } finally {
                DRIVER.remove();
            }
        }
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments(commonArguments());
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        return new ChromeDriver(options);
    }

    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments(commonArguments());
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        return new EdgeDriver(options);
    }

    private static List<String> commonArguments() {
        List<String> arguments = new ArrayList<>();
        arguments.add("--no-sandbox");
        arguments.add("--disable-dev-shm-usage");
        arguments.add("--disable-notifications");
        arguments.add("--remote-allow-origins=*");
        arguments.add("--disable-blink-features=AutomationControlled");
        arguments.add("--window-size=1920,1080");
        if (ConfigReader.getBoolean("headless")) {
            arguments.add("--headless=new");
        }
        if (ConfigReader.getBoolean("block.ads")) {
            arguments.add(AD_HOSTS_RULES);
        }
        String userAgent = ConfigReader.get("user.agent", "");
        if (!userAgent.isEmpty()) {
            arguments.add("--user-agent=" + userAgent);
        }
        return arguments;
    }
}
