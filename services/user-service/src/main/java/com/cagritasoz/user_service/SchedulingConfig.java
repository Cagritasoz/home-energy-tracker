package com.cagritasoz.user_service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

// Switches on Spring's scheduler, which fires every @Scheduled job of the service: the outbox relay and purge, the three
// deletion jobs and the processed-events purge. On unless app.scheduling.enabled says false, which only test contexts that
// need no job do.
//
// A job with a very long interval is not off. A fixedDelay job runs its first tick the moment the context has started and
// only the second one waits for the interval, so a context that merely "parks" its jobs still runs every one of them once,
// right when its first test starts. Not scheduling at all is the only way to have no job.
@Configuration(proxyBeanMethods = false)
@EnableScheduling
@ConditionalOnProperty(name = "app.scheduling.enabled", havingValue = "true", matchIfMissing = true)
public class SchedulingConfig {
}
