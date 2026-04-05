package com.tanan.task.domain;

import static com.tanan.task.domain.AppUserTestSamples.*;
import static com.tanan.task.domain.TaskTestSamples.*;
import static com.tanan.task.domain.TenantTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.tanan.task.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Task.class);
        Task task1 = getTaskSample1();
        Task task2 = new Task();
        assertThat(task1).isNotEqualTo(task2);

        task2.setId(task1.getId());
        assertThat(task1).isEqualTo(task2);

        task2 = getTaskSample2();
        assertThat(task1).isNotEqualTo(task2);
    }

    @Test
    void tenantTest() {
        Task task = getTaskRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        task.setTenant(tenantBack);
        assertThat(task.getTenant()).isEqualTo(tenantBack);

        task.tenant(null);
        assertThat(task.getTenant()).isNull();
    }

    @Test
    void appUserTest() {
        Task task = getTaskRandomSampleGenerator();
        AppUser appUserBack = getAppUserRandomSampleGenerator();

        task.setAppUser(appUserBack);
        assertThat(task.getAppUser()).isEqualTo(appUserBack);

        task.appUser(null);
        assertThat(task.getAppUser()).isNull();
    }
}
