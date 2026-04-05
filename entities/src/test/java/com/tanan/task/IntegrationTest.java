package com.tanan.task;

import com.tanan.task.config.AsyncSyncConfiguration;
import com.tanan.task.config.EmbeddedSQL;
import com.tanan.task.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        TananTaskApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.tanan.task.config.JacksonHibernateConfiguration.class,
    }
)
@EmbeddedSQL
public @interface IntegrationTest {}
