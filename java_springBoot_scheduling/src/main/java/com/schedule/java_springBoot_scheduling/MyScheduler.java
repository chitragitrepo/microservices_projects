package com.schedule.java_springBoot_scheduling;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Logger;

@Component
//@EnableAsync
@Slf4j
public class MyScheduler {
    @Autowired
    private ThreadPoolTaskScheduler threadPoolTaskScheduler;

    //private static final Logger LOGGER = LoggerFactory.getLogger(MyScheduler.class);
//    @Scheduled(fixedDelay = 1000)
//    @Scheduled(fixedRate = 1000)
    //@Async // for parallel exceution of tasks
    //@Scheduled(fixedRateString = "PT02S", initialDelay = 1000)
//    @Scheduled(cron = "*/2 * * * * *") // for every 2 secs this scheduler will execute
    //@Scheduled(cron = "0 */2 * * * *")
    @Scheduled(cron = "${cron.expression.value}")
    public void scheduler(){

        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy  HH:mm:ss");
        String formattedDatAndTime = localDateTime.format(formatter);
        log.info("Scheduler date and time : "+formattedDatAndTime);
//        try {
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
    }

    public void noOfThreads(){

        //logic returns 3

        threadPoolTaskScheduler.setPoolSize(3);
    }
}
