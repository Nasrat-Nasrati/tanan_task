package com.tanan.task.domain;

import static com.tanan.task.domain.AppUserTestSamples.*;
import static com.tanan.task.domain.BillingTestSamples.*;
import static com.tanan.task.domain.TaskTestSamples.*;
import static com.tanan.task.domain.TenantTestSamples.*;
import static com.tanan.task.domain.UsageTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.tanan.task.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TenantTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Tenant.class);
        Tenant tenant1 = getTenantSample1();
        Tenant tenant2 = new Tenant();
        assertThat(tenant1).isNotEqualTo(tenant2);

        tenant2.setId(tenant1.getId());
        assertThat(tenant1).isEqualTo(tenant2);

        tenant2 = getTenantSample2();
        assertThat(tenant1).isNotEqualTo(tenant2);
    }

    @Test
    void appUserTest() {
        Tenant tenant = getTenantRandomSampleGenerator();
        AppUser appUserBack = getAppUserRandomSampleGenerator();

        tenant.addAppUser(appUserBack);
        assertThat(tenant.getAppUsers()).containsOnly(appUserBack);
        assertThat(appUserBack.getTenant()).isEqualTo(tenant);

        tenant.removeAppUser(appUserBack);
        assertThat(tenant.getAppUsers()).doesNotContain(appUserBack);
        assertThat(appUserBack.getTenant()).isNull();

        tenant.appUsers(new HashSet<>(Set.of(appUserBack)));
        assertThat(tenant.getAppUsers()).containsOnly(appUserBack);
        assertThat(appUserBack.getTenant()).isEqualTo(tenant);

        tenant.setAppUsers(new HashSet<>());
        assertThat(tenant.getAppUsers()).doesNotContain(appUserBack);
        assertThat(appUserBack.getTenant()).isNull();
    }

    @Test
    void taskTest() {
        Tenant tenant = getTenantRandomSampleGenerator();
        Task taskBack = getTaskRandomSampleGenerator();

        tenant.addTask(taskBack);
        assertThat(tenant.getTasks()).containsOnly(taskBack);
        assertThat(taskBack.getTenant()).isEqualTo(tenant);

        tenant.removeTask(taskBack);
        assertThat(tenant.getTasks()).doesNotContain(taskBack);
        assertThat(taskBack.getTenant()).isNull();

        tenant.tasks(new HashSet<>(Set.of(taskBack)));
        assertThat(tenant.getTasks()).containsOnly(taskBack);
        assertThat(taskBack.getTenant()).isEqualTo(tenant);

        tenant.setTasks(new HashSet<>());
        assertThat(tenant.getTasks()).doesNotContain(taskBack);
        assertThat(taskBack.getTenant()).isNull();
    }

    @Test
    void usageTest() {
        Tenant tenant = getTenantRandomSampleGenerator();
        Usage usageBack = getUsageRandomSampleGenerator();

        tenant.addUsage(usageBack);
        assertThat(tenant.getUsages()).containsOnly(usageBack);
        assertThat(usageBack.getTenant()).isEqualTo(tenant);

        tenant.removeUsage(usageBack);
        assertThat(tenant.getUsages()).doesNotContain(usageBack);
        assertThat(usageBack.getTenant()).isNull();

        tenant.usages(new HashSet<>(Set.of(usageBack)));
        assertThat(tenant.getUsages()).containsOnly(usageBack);
        assertThat(usageBack.getTenant()).isEqualTo(tenant);

        tenant.setUsages(new HashSet<>());
        assertThat(tenant.getUsages()).doesNotContain(usageBack);
        assertThat(usageBack.getTenant()).isNull();
    }

    @Test
    void billingTest() {
        Tenant tenant = getTenantRandomSampleGenerator();
        Billing billingBack = getBillingRandomSampleGenerator();

        tenant.addBilling(billingBack);
        assertThat(tenant.getBillings()).containsOnly(billingBack);
        assertThat(billingBack.getTenant()).isEqualTo(tenant);

        tenant.removeBilling(billingBack);
        assertThat(tenant.getBillings()).doesNotContain(billingBack);
        assertThat(billingBack.getTenant()).isNull();

        tenant.billings(new HashSet<>(Set.of(billingBack)));
        assertThat(tenant.getBillings()).containsOnly(billingBack);
        assertThat(billingBack.getTenant()).isEqualTo(tenant);

        tenant.setBillings(new HashSet<>());
        assertThat(tenant.getBillings()).doesNotContain(billingBack);
        assertThat(billingBack.getTenant()).isNull();
    }
}
