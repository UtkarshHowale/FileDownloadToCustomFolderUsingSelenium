package com.file_download;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class DownloadFileToCustomFolder {

    public static void main(String[] args) throws InterruptedException {

        String downloadFolderPath = System.getProperty("user.dir") + File.separator + "JenkinsDownload";
        File jenkinsDownloadFolder = new File(downloadFolderPath);

        if (!jenkinsDownloadFolder.exists()) {

            System.out.println("Jenkins Folder Not Present !!!");

            if (jenkinsDownloadFolder.mkdir()) {

                System.out.println("Created Jenkins Download Folder !!!");
            }
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadFolderPath);
        prefs.put("download.prompt_for_download", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        WebDriver wd = new ChromeDriver(options);
        wd.get("https://get.jenkins.io/war-stable/2.516.2/jenkins.war");

        // Check file downloaded successfully
        File jenkinsFile = new File(jenkinsDownloadFolder, "jenkins.war");

        int timeOutSeconds = 30;
        int elapsedTime = 0;

        while (elapsedTime < timeOutSeconds && !jenkinsFile.exists()) {

            Thread.sleep(1000);
            elapsedTime++;
            System.out.println("Waiting For File To Download....");
        }
        if (jenkinsFile.exists()) {

            System.out.println("File Downloaded Successfully !!!");
        } else {

            System.err.println("File Couldn't Downloaded !! Timeout Error !!");
        }
    }
}
