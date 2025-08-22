package com.dvp.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

@Configuration
public class SchedulerConfig {
	
	@Bean
	public TaskScheduler taskScheduler() {
		ThreadPoolTaskScheduler sch = new ThreadPoolTaskScheduler();
		sch.setPoolSize(2);
		sch.setThreadNamePrefix("payment-callback-");
		sch.initialize();
		return sch;
	}

}
