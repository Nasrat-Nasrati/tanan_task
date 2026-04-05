package com.tanan.task.service.mapper;

import com.tanan.task.domain.Tenant;
import com.tanan.task.domain.Usage;
import com.tanan.task.service.dto.TenantDTO;
import com.tanan.task.service.dto.UsageDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Usage} and its DTO {@link UsageDTO}.
 */
@Mapper(componentModel = "spring")
public interface UsageMapper extends EntityMapper<UsageDTO, Usage> {
    @Mapping(target = "tenant", source = "tenant", qualifiedByName = "tenantId")
    UsageDTO toDto(Usage s);

    @Named("tenantId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TenantDTO toDtoTenantId(Tenant tenant);
}
