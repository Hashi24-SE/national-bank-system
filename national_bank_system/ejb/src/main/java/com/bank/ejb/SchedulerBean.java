package com.bank.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

//import javax.ejb.Schedule;
//import javax.ejb.Singleton;
//import javax.ejb.Startup;

@Singleton
@Startup
public class SchedulerBean {

    @Schedule(hour = "*", minute = "*/1", persistent = false)
    public void sendReport() {
        System.out.println("Running scheduled task...");
        // Daily/Hourly reporting, cleanup, etc.
    }
}
