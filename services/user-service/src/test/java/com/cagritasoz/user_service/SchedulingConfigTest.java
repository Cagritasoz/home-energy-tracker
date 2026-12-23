package com.cagritasoz.user_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.scheduling.annotation.ScheduledAnnotationBeanPostProcessor;

import static org.assertj.core.api.Assertions.assertThat;

// The switch of the scheduler. The scheduler is what makes every @Scheduled job fire, and the test contexts that need no
// job rely on it being off: a job that is only parked at a long interval still runs its first tick at start-up, in the
// middle of the first test. The bean checked here is the one @EnableScheduling registers; without it no @Scheduled method
// is ever called.
class SchedulingConfigTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withUserConfiguration(SchedulingConfig.class);

    @Test
    void scheduler_isOn_whenNothingSaysOtherwise() {

        runner.run(context -> assertThat(context).hasSingleBean(ScheduledAnnotationBeanPostProcessor.class));

    }

    @Test
    void scheduler_isOn_whenEnabledIsTrue() {

        runner.withPropertyValues("app.scheduling.enabled=true")
                .run(context -> assertThat(context).hasSingleBean(ScheduledAnnotationBeanPostProcessor.class));

    }

    @Test
    void scheduler_isOff_whenEnabledIsFalse() {

        runner.withPropertyValues("app.scheduling.enabled=false")
                .run(context -> assertThat(context).doesNotHaveBean(ScheduledAnnotationBeanPostProcessor.class));

    }
}
