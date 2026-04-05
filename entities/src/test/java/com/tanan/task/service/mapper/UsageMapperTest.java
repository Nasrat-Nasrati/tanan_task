package com.tanan.task.service.mapper;

import static com.tanan.task.domain.UsageAsserts.*;
import static com.tanan.task.domain.UsageTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsageMapperTest {

    private UsageMapper usageMapper;

    @BeforeEach
    void setUp() {
        usageMapper = new UsageMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUsageSample1();
        var actual = usageMapper.toEntity(usageMapper.toDto(expected));
        assertUsageAllPropertiesEquals(expected, actual);
    }
}
