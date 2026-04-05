package com.tanan.task.domain;

import static com.tanan.task.domain.BillingTestSamples.*;
import static com.tanan.task.domain.TenantTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.tanan.task.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BillingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Billing.class);
        Billing billing1 = getBillingSample1();
        Billing billing2 = new Billing();
        assertThat(billing1).isNotEqualTo(billing2);

        billing2.setId(billing1.getId());
        assertThat(billing1).isEqualTo(billing2);

        billing2 = getBillingSample2();
        assertThat(billing1).isNotEqualTo(billing2);
    }

    @Test
    void tenantTest() {
        Billing billing = getBillingRandomSampleGenerator();
        Tenant tenantBack = getTenantRandomSampleGenerator();

        billing.setTenant(tenantBack);
        assertThat(billing.getTenant()).isEqualTo(tenantBack);

        billing.tenant(null);
        assertThat(billing.getTenant()).isNull();
    }
}
