package com.tanan.task.service.dto;

import com.tanan.task.domain.enumeration.BillingStatus;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.tanan.task.domain.Billing} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BillingDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate periodStart;

    @NotNull
    private LocalDate periodEnd;

    @NotNull
    private Integer apiCalls;

    @NotNull
    private Integer activeUsers;

    @NotNull
    private Integer totalTasks;

    @NotNull
    private Integer creditsUsed;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "10000")
    private BigDecimal estimatedCost;

    @NotNull
    private BillingStatus status;

    @NotNull
    private LocalDate dueDate;

    private Instant paidAt;

    private TenantDTO tenant;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public Integer getApiCalls() {
        return apiCalls;
    }

    public void setApiCalls(Integer apiCalls) {
        this.apiCalls = apiCalls;
    }

    public Integer getActiveUsers() {
        return activeUsers;
    }

    public void setActiveUsers(Integer activeUsers) {
        this.activeUsers = activeUsers;
    }

    public Integer getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(Integer totalTasks) {
        this.totalTasks = totalTasks;
    }

    public Integer getCreditsUsed() {
        return creditsUsed;
    }

    public void setCreditsUsed(Integer creditsUsed) {
        this.creditsUsed = creditsUsed;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public BillingStatus getStatus() {
        return status;
    }

    public void setStatus(BillingStatus status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Instant getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(Instant paidAt) {
        this.paidAt = paidAt;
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
        if (!(o instanceof BillingDTO)) {
            return false;
        }

        BillingDTO billingDTO = (BillingDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, billingDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BillingDTO{" +
            "id=" + getId() +
            ", periodStart='" + getPeriodStart() + "'" +
            ", periodEnd='" + getPeriodEnd() + "'" +
            ", apiCalls=" + getApiCalls() +
            ", activeUsers=" + getActiveUsers() +
            ", totalTasks=" + getTotalTasks() +
            ", creditsUsed=" + getCreditsUsed() +
            ", estimatedCost=" + getEstimatedCost() +
            ", status='" + getStatus() + "'" +
            ", dueDate='" + getDueDate() + "'" +
            ", paidAt='" + getPaidAt() + "'" +
            ", tenant=" + getTenant() +
            "}";
    }
}
