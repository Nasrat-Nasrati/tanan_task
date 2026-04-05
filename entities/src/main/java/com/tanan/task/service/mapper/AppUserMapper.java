package com.tanan.task.service.mapper;

import com.tanan.task.domain.AppUser;
import com.tanan.task.domain.Tenant;
import com.tanan.task.service.dto.AppUserDTO;
import com.tanan.task.service.dto.TenantDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AppUser} and its DTO {@link AppUserDTO}.
 */
@Mapper(componentModel = "spring")
public interface AppUserMapper extends EntityMapper<AppUserDTO, AppUser> {
    @Mapping(target = "tenant", source = "tenant", qualifiedByName = "tenantId")
    AppUserDTO toDto(AppUser s);

    @Named("tenantId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TenantDTO toDtoTenantId(Tenant tenant);
}
