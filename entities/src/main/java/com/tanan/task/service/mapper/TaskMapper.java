package com.tanan.task.service.mapper;

import com.tanan.task.domain.AppUser;
import com.tanan.task.domain.Task;
import com.tanan.task.domain.Tenant;
import com.tanan.task.service.dto.AppUserDTO;
import com.tanan.task.service.dto.TaskDTO;
import com.tanan.task.service.dto.TenantDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Task} and its DTO {@link TaskDTO}.
 */
@Mapper(componentModel = "spring")
public interface TaskMapper extends EntityMapper<TaskDTO, Task> {
    @Mapping(target = "tenant", source = "tenant", qualifiedByName = "tenantId")
    @Mapping(target = "appUser", source = "appUser", qualifiedByName = "appUserId")
    TaskDTO toDto(Task s);

    @Named("tenantId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TenantDTO toDtoTenantId(Tenant tenant);

    @Named("appUserId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AppUserDTO toDtoAppUserId(AppUser appUser);
}
