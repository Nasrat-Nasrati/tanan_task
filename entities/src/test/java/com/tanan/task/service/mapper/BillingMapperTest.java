package com.tanan.task.service.mapper;

import static com.tanan.task.domain.BillingAsserts.*;
import static com.tanan.task.domain.BillingTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BillingMapperTest {

    private BillingMapper billingMapper;

    @BeforeEach
    void setUp() {
        billingMapper = new BillingMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getBillingSample1();
        var actual = billingMapper.toEntity(billingMapper.toDto(expected));
        assertBillingAllPropertiesEquals(expected, actual);
    }
}
