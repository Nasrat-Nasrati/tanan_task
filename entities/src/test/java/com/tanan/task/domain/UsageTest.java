package com.tanan.task.domain;

import static com.tanan.task.domain.TenantTestSamples.*;
import static com.tanan.task.domain.UsageTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.tanan.task.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UsageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Usage.class);
        Usage usage1 = getUsageSample1();
        Usage usage2 = new Usage();
        assertThat(usage1).isNotEqualTo(usage2);

        usage2.setId(usage1.getId());
        assertThat(usage1).isEqualTo(usage2);

        usage2 = getUsageSample2();
        assertThat(usage1).isNotEqualTo(usage2);
    }

    @Test
    void tenantTest() {
        Usage usage = getUsageRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        usage.setTenant(tenantBack);
        assertThat(usage.getTenant()).isEqualTo(tenantBack);

        usage.tenant(null);
        assertThat(usage.getTenant()).isNull();
    }
}
