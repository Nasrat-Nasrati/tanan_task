package com.tanan.task.service.mapper;

import com.tanan.task.domain.Billing;
import com.tanan.task.domain.Tenant;
import com.tanan.task.service.dto.BillingDTO;
import com.tanan.task.service.dto.TenantDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Billing} and its DTO {@link BillingDTO}.
 */
@Mapper(componentModel = "spring")
public interface BillingMapper extends EntityMapper<BillingDTO, Billing> {
    @Mapping(target = "tenant", source = "tenant", qualifiedByName = "tenantId")
    BillingDTO toDto(Billing s);

    @Named("tenantId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TenantDTO toDtoTenantId(Tenant tenant);
}
