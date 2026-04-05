package com.tanan.task.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tanan.task.domain.enumeration.BillingStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Billing.
 */
@Entity
@Table(name = "billing")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Billing implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "period_start", nullable = false)
    private LocalDate periodStart;

    @NotNull
    @Column(name = "period_end", nullable = false)
    private LocalDate periodEnd;

    @NotNull
    @Column(name = "api_calls", nullable = false)
    private Integer apiCalls;

    @NotNull
    @Column(name = "active_users", nullable = false)
    private Integer activeUsers;

    @NotNull
    @Column(name = "total_tasks", nullable = false)
    private Integer totalTasks;

    @NotNull
    @Column(name = "credits_used", nullable = false)
    private Integer creditsUsed;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "10000")
    @Column(name = "estimated_cost", precision = 21, scale = 2, nullable = false)
    private BigDecimal estimatedCost;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private BillingStatus status;

    @NotNull
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "paid_at")
    private Instant paidAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "appUsers", "tasks", "usages", "billings" }, allowSetters = true)
    private Tenant tenant;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Billing id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getPeriodStart() {
        return this.periodStart;
    }

    public Billing periodStart(LocalDate periodStart) {
        this.setPeriodStart(periodStart);
        return this;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return this.periodEnd;
    }

    public Billing periodEnd(LocalDate periodEnd) {
        this.setPeriodEnd(periodEnd);
        return this;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public Integer getApiCalls() {
        return this.apiCalls;
    }

    public Billing apiCalls(Integer apiCalls) {
        this.setApiCalls(apiCalls);
        return this;
    }

    public void setApiCalls(Integer apiCalls) {
        this.apiCalls = apiCalls;
    }

    public Integer getActiveUsers() {
        return this.activeUsers;
    }

    public Billing activeUsers(Integer activeUsers) {
        this.setActiveUsers(activeUsers);
        return this;
    }

    public void setActiveUsers(Integer activeUsers) {
        this.activeUsers = activeUsers;
    }

    public Integer getTotalTasks() {
        return this.totalTasks;
    }

    public Billing totalTasks(Integer totalTasks) {
        this.setTotalTasks(totalTasks);
        return this;
    }

    public void setTotalTasks(Integer totalTasks) {
        this.totalTasks = totalTasks;
    }

    public Integer getCreditsUsed() {
        return this.creditsUsed;
    }

    public Billing creditsUsed(Integer creditsUsed) {
        this.setCreditsUsed(creditsUsed);
        return this;
    }

    public void setCreditsUsed(Integer creditsUsed) {
        this.creditsUsed = creditsUsed;
    }

    public BigDecimal getEstimatedCost() {
        return this.estimatedCost;
    }

    public Billing estimatedCost(BigDecimal estimatedCost) {
        this.setEstimatedCost(estimatedCost);
        return this;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public BillingStatus getStatus() {
        return this.status;
    }

    public Billing status(BillingStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(BillingStatus status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return this.dueDate;
    }

    public Billing dueDate(LocalDate dueDate) {
        this.setDueDate(dueDate);
        return this;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Instant getPaidAt() {
        return this.paidAt;
    }

    public Billing paidAt(Instant paidAt) {
        this.setPaidAt(paidAt);
        return this;
    }

    public void setPaidAt(Instant paidAt) {
        this.paidAt = paidAt;
    }

    public Tenant getTenant() {
        return this.tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public Billing tenant(Tenant tenant) {
        this.setTenant(tenant);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Billing)) {
            return false;
        }
        return getId() != null && getId().equals(((Billing) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Billing{" +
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
            "}";
    }
}
