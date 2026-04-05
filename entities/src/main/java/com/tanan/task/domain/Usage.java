package com.tanan.task.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Usage.
 */
@Entity
@Table(name = "usage")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Usage implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "date", nullable = false)
    private LocalDate date;

    @NotNull
    @Column(name = "api_calls", nullable = false)
    private Integer apiCalls;

    @NotNull
    @Column(name = "tasks_created", nullable = false)
    private Integer tasksCreated;

    @NotNull
    @Column(name = "tasks_completed", nullable = false)
    private Integer tasksCompleted;

    @Column(name = "unique_users")
    private Integer uniqueUsers;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "appUsers", "tasks", "usages", "billings" }, allowSetters = true)
    private Tenant tenant;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Usage id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public Usage date(LocalDate date) {
        this.setDate(date);
        return this;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getApiCalls() {
        return this.apiCalls;
    }

    public Usage apiCalls(Integer apiCalls) {
        this.setApiCalls(apiCalls);
        return this;
    }

    public void setApiCalls(Integer apiCalls) {
        this.apiCalls = apiCalls;
    }

    public Integer getTasksCreated() {
        return this.tasksCreated;
    }

    public Usage tasksCreated(Integer tasksCreated) {
        this.setTasksCreated(tasksCreated);
        return this;
    }

    public void setTasksCreated(Integer tasksCreated) {
        this.tasksCreated = tasksCreated;
    }

    public Integer getTasksCompleted() {
        return this.tasksCompleted;
    }

    public Usage tasksCompleted(Integer tasksCompleted) {
        this.setTasksCompleted(tasksCompleted);
        return this;
    }

    public void setTasksCompleted(Integer tasksCompleted) {
        this.tasksCompleted = tasksCompleted;
    }

    public Integer getUniqueUsers() {
        return this.uniqueUsers;
    }

    public Usage uniqueUsers(Integer uniqueUsers) {
        this.setUniqueUsers(uniqueUsers);
        return this;
    }

    public void setUniqueUsers(Integer uniqueUsers) {
        this.uniqueUsers = uniqueUsers;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public Usage createdAt(Instant createdAt) {
        this.setCreatedAt(createdAt);
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Tenant getTenant() {
        return this.tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public Usage tenant(Tenant tenant) {
        this.setTenant(tenant);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Usage)) {
            return false;
        }
        return getId() != null && getId().equals(((Usage) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Usage{" +
            "id=" + getId() +
            ", date='" + getDate() + "'" +
            ", apiCalls=" + getApiCalls() +
            ", tasksCreated=" + getTasksCreated() +
            ", tasksCompleted=" + getTasksCompleted() +
            ", uniqueUsers=" + getUniqueUsers() +
            ", createdAt='" + getCreatedAt() + "'" +
            "}";
    }
}
