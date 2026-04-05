package com.tanan.task.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.tanan.task.domain.enumeration.SubscriptionTier;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Tenant.
 */
@Entity
@Table(name = "tenant")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Tenant implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @NotNull
    @Size(max = 50)
    @Pattern(regexp = "^[a-z0-9-]+$")
    @Column(name = "subdomain", length = 50, nullable = false, unique = true)
    private String subdomain;

    @NotNull
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @NotNull
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "subscription_tier", nullable = false)
    private SubscriptionTier subscriptionTier;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tenant")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "tasks", "tenant" }, allowSetters = true)
    private Set<AppUser> appUsers = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tenant")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "tenant", "appUser" }, allowSetters = true)
    private Set<Task> tasks = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tenant")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "tenant" }, allowSetters = true)
    private Set<Usage> usages = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tenant")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "tenant" }, allowSetters = true)
    private Set<Billing> billings = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Tenant id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public Tenant name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubdomain() {
        return this.subdomain;
    }

    public Tenant subdomain(String subdomain) {
        this.setSubdomain(subdomain);
        return this;
    }

    public void setSubdomain(String subdomain) {
        this.subdomain = subdomain;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public Tenant createdAt(Instant createdAt) {
        this.setCreatedAt(createdAt);
        return this;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return this.updatedAt;
    }

    public Tenant updatedAt(Instant updatedAt) {
        this.setUpdatedAt(updatedAt);
        return this;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Tenant isActive(Boolean isActive) {
        this.setIsActive(isActive);
        return this;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public SubscriptionTier getSubscriptionTier() {
        return this.subscriptionTier;
    }

    public Tenant subscriptionTier(SubscriptionTier subscriptionTier) {
        this.setSubscriptionTier(subscriptionTier);
        return this;
    }

    public void setSubscriptionTier(SubscriptionTier subscriptionTier) {
        this.subscriptionTier = subscriptionTier;
    }

    public Set<AppUser> getAppUsers() {
        return this.appUsers;
    }

    public void setAppUsers(Set<AppUser> appUsers) {
        if (this.appUsers != null) {
            this.appUsers.forEach(i -> i.setTenant(null));
        }
        if (appUsers != null) {
            appUsers.forEach(i -> i.setTenant(this));
        }
        this.appUsers = appUsers;
    }

    public Tenant appUsers(Set<AppUser> appUsers) {
        this.setAppUsers(appUsers);
        return this;
    }

    public Tenant addAppUser(AppUser appUser) {
        this.appUsers.add(appUser);
        appUser.setTenant(this);
        return this;
    }

    public Tenant removeAppUser(AppUser appUser) {
        this.appUsers.remove(appUser);
        appUser.setTenant(null);
        return this;
    }

    public Set<Task> getTasks() {
        return this.tasks;
    }

    public void setTasks(Set<Task> tasks) {
        if (this.tasks != null) {
            this.tasks.forEach(i -> i.setTenant(null));
        }
        if (tasks != null) {
            tasks.forEach(i -> i.setTenant(this));
        }
        this.tasks = tasks;
    }

    public Tenant tasks(Set<Task> tasks) {
        this.setTasks(tasks);
        return this;
    }

    public Tenant addTask(Task task) {
        this.tasks.add(task);
        task.setTenant(this);
        return this;
    }

    public Tenant removeTask(Task task) {
        this.tasks.remove(task);
        task.setTenant(null);
        return this;
    }

    public Set<Usage> getUsages() {
        return this.usages;
    }

    public void setUsages(Set<Usage> usages) {
        if (this.usages != null) {
            this.usages.forEach(i -> i.setTenant(null));
        }
        if (usages != null) {
            usages.forEach(i -> i.setTenant(this));
        }
        this.usages = usages;
    }

    public Tenant usages(Set<Usage> usages) {
        this.setUsages(usages);
        return this;
    }

    public Tenant addUsage(Usage usage) {
        this.usages.add(usage);
        usage.setTenant(this);
        return this;
    }

    public Tenant removeUsage(Usage usage) {
        this.usages.remove(usage);
        usage.setTenant(null);
        return this;
    }

    public Set<Billing> getBillings() {
        return this.billings;
    }

    public void setBillings(Set<Billing> billings) {
        if (this.billings != null) {
            this.billings.forEach(i -> i.setTenant(null));
        }
        if (billings != null) {
            billings.forEach(i -> i.setTenant(this));
        }
        this.billings = billings;
    }

    public Tenant billings(Set<Billing> billings) {
        this.setBillings(billings);
        return this;
    }

    public Tenant addBilling(Billing billing) {
        this.billings.add(billing);
        billing.setTenant(this);
        return this;
    }

    public Tenant removeBilling(Billing billing) {
        this.billings.remove(billing);
        billing.setTenant(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tenant)) {
            return false;
        }
        return getId() != null && getId().equals(((Tenant) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Tenant{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", subdomain='" + getSubdomain() + "'" +
            ", createdAt='" + getCreatedAt() + "'" +
            ", updatedAt='" + getUpdatedAt() + "'" +
            ", isActive='" + getIsActive() + "'" +
            ", subscriptionTier='" + getSubscriptionTier() + "'" +
            "}";
    }
}
