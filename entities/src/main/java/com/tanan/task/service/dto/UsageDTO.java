package com.tanan.task.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.tanan.task.domain.Usage} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UsageDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate date;

    @NotNull
    private Integer apiCalls;

    @NotNull
    private Integer tasksCreated;

    @NotNull
    private Integer tasksCompleted;

    private Integer uniqueUsers;

    @NotNull
    private Instant createdAt;

    private TenantDTO tenant;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getApiCalls() {
        return apiCalls;
    }

    public void setApiCalls(Integer apiCalls) {
        this.apiCalls = apiCalls;
    }

    public Integer getTasksCreated() {
        return tasksCreated;
    }

    public void setTasksCreated(Integer tasksCreated) {
        this.tasksCreated = tasksCreated;
    }

    public Integer getTasksCompleted() {
        return tasksCompleted;
    }

    public void setTasksCompleted(Integer tasksCompleted) {
        this.tasksCompleted = tasksCompleted;
    }

    public Integer getUniqueUsers() {
        return uniqueUsers;
    }

    public void setUniqueUsers(Integer uniqueUsers) {
        this.uniqueUsers = uniqueUsers;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public TenantDTO getTenant() {
        return tenant;
    }

    public void setTenant(TenantDTO tenant) {
        this.tenant = tenant;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UsageDTO)) {
            return false;
        }

        UsageDTO usageDTO = (UsageDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, usageDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UsageDTO{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            ", apiCalls=" + getApiCalls() +
            ", tasksCreated=" + getTasksCreated() +
            ", tasksCompleted=" + getTasksCompleted() +
            ", uniqueUsers=" + getUniqueUsers() +
            ", createdAt='" + getCreatedAt() + "'" +
            ", tenant=" + getTenant() +
            "}";
    }
}
