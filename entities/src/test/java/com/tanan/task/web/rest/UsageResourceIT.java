package com.tanan.task.web.rest;

import static com.tanan.task.domain.UsageAsserts.*;
import static com.tanan.task.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanan.task.IntegrationTest;
import com.tanan.task.domain.Usage;
import com.tanan.task.repository.UsageRepository;
import com.tanan.task.service.dto.UsageDTO;
import com.tanan.task.service.mapper.UsageMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link UsageResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class UsageResourceIT {

    private static final LocalDate DEFAULT_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final Integer DEFAULT_API_CALLS = 1;
    private static final Integer UPDATED_API_CALLS = 2;

    private static final Integer DEFAULT_TASKS_CREATED = 1;
    private static final Integer UPDATED_TASKS_CREATED = 2;

    private static final Integer DEFAULT_TASKS_COMPLETED = 1;
    private static final Integer UPDATED_TASKS_COMPLETED = 2;

    private static final Integer DEFAULT_UNIQUE_USERS = 1;
    private static final Integer UPDATED_UNIQUE_USERS = 2;

    private static final Instant DEFAULT_CREATED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/usages";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UsageRepository usageRepository;

    @Autowired
    private UsageMapper usageMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUsageMockMvc;

    private Usage usage;

    private Usage insertedUsage;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Usage createEntity() {
        return new Usage()
            .date(DEFAULT_DATE)
            .apiCalls(DEFAULT_API_CALLS)
            .tasksCreated(DEFAULT_TASKS_CREATED)
            .tasksCompleted(DEFAULT_TASKS_COMPLETED)
            .uniqueUsers(DEFAULT_UNIQUE_USERS)
            .createdAt(DEFAULT_CREATED_AT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Usage createUpdatedEntity() {
        return new Usage()
            .date(UPDATED_DATE)
            .apiCalls(UPDATED_API_CALLS)
            .tasksCreated(UPDATED_TASKS_CREATED)
            .tasksCompleted(UPDATED_TASKS_COMPLETED)
            .uniqueUsers(UPDATED_UNIQUE_USERS)
            .createdAt(UPDATED_CREATED_AT);
    }

    @BeforeEach
    void initTest() {
        usage = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedUsage != null) {
            usageRepository.delete(insertedUsage);
            insertedUsage = null;
        }
    }

    @Test
    @Transactional
    void createUsage() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);
        var returnedUsageDTO = om.readValue(
            restUsageMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UsageDTO.class
        );

        // Validate the Usage in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUsage = usageMapper.toEntity(returnedUsageDTO);
        assertUsageUpdatableFieldsEquals(returnedUsage, getPersistedUsage(returnedUsage));

        insertedUsage = returnedUsage;
    }

    @Test
    @Transactional
    void createUsageWithExistingId() throws Exception {
        // Create the Usage with an existing ID
        usage.setId(1L);
        UsageDTO usageDTO = usageMapper.toDto(usage);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usage.setDate(null);

        // Create the Usage, which fails.
        UsageDTO usageDTO = usageMapper.toDto(usage);

        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkApiCallsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usage.setApiCalls(null);

        // Create the Usage, which fails.
        UsageDTO usageDTO = usageMapper.toDto(usage);

        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTasksCreatedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usage.setTasksCreated(null);

        // Create the Usage, which fails.
        UsageDTO usageDTO = usageMapper.toDto(usage);

        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTasksCompletedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usage.setTasksCompleted(null);

        // Create the Usage, which fails.
        UsageDTO usageDTO = usageMapper.toDto(usage);

        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreatedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usage.setCreatedAt(null);

        // Create the Usage, which fails.
        UsageDTO usageDTO = usageMapper.toDto(usage);

        restUsageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllUsages() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        // Get all the usageList
        restUsageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(usage.getId().intValue())))
            .andExpect(jsonPath("$.[*].date").value(hasItem(DEFAULT_DATE.toString())))
            .andExpect(jsonPath("$.[*].apiCalls").value(hasItem(DEFAULT_API_CALLS)))
            .andExpect(jsonPath("$.[*].tasksCreated").value(hasItem(DEFAULT_TASKS_CREATED)))
            .andExpect(jsonPath("$.[*].tasksCompleted").value(hasItem(DEFAULT_TASKS_COMPLETED)))
            .andExpect(jsonPath("$.[*].uniqueUsers").value(hasItem(DEFAULT_UNIQUE_USERS)))
            .andExpect(jsonPath("$.[*].createdAt").value(hasItem(DEFAULT_CREATED_AT.toString())));
    }

    @Test
    @Transactional
    void getUsage() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        // Get the usage
        restUsageMockMvc
            .perform(get(ENTITY_API_URL_ID, usage.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(usage.getId().intValue()))
            .andExpect(jsonPath("$.date").value(DEFAULT_DATE.toString()))
            .andExpect(jsonPath("$.apiCalls").value(DEFAULT_API_CALLS))
            .andExpect(jsonPath("$.tasksCreated").value(DEFAULT_TASKS_CREATED))
            .andExpect(jsonPath("$.tasksCompleted").value(DEFAULT_TASKS_COMPLETED))
            .andExpect(jsonPath("$.uniqueUsers").value(DEFAULT_UNIQUE_USERS))
            .andExpect(jsonPath("$.createdAt").value(DEFAULT_CREATED_AT.toString()));
    }

    @Test
    @Transactional
    void getNonExistingUsage() throws Exception {
        // Get the usage
        restUsageMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUsage() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usage
        Usage updatedUsage = usageRepository.findById(usage.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUsage are not directly saved in db
        em.detach(updatedUsage);
        updatedUsage
            .date(UPDATED_DATE)
            .apiCalls(UPDATED_API_CALLS)
            .tasksCreated(UPDATED_TASKS_CREATED)
            .tasksCompleted(UPDATED_TASKS_COMPLETED)
            .uniqueUsers(UPDATED_UNIQUE_USERS)
            .createdAt(UPDATED_CREATED_AT);
        UsageDTO usageDTO = usageMapper.toDto(updatedUsage);

        restUsageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, usageDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO))
            )
            .andExpect(status().isOk());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUsageToMatchAllProperties(updatedUsage);
    }

    @Test
    @Transactional
    void putNonExistingUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, usageDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(usageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUsageWithPatch() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usage using partial update
        Usage partialUpdatedUsage = new Usage();
        partialUpdatedUsage.setId(usage.getId());

        partialUpdatedUsage.apiCalls(UPDATED_API_CALLS).tasksCreated(UPDATED_TASKS_CREATED).uniqueUsers(UPDATED_UNIQUE_USERS);

        restUsageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUsage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUsage))
            )
            .andExpect(status().isOk());

        // Validate the Usage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUsageUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedUsage, usage), getPersistedUsage(usage));
    }

    @Test
    @Transactional
    void fullUpdateUsageWithPatch() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usage using partial update
        Usage partialUpdatedUsage = new Usage();
        partialUpdatedUsage.setId(usage.getId());

        partialUpdatedUsage
            .date(UPDATED_DATE)
            .apiCalls(UPDATED_API_CALLS)
            .tasksCreated(UPDATED_TASKS_CREATED)
            .tasksCompleted(UPDATED_TASKS_COMPLETED)
            .uniqueUsers(UPDATED_UNIQUE_USERS)
            .createdAt(UPDATED_CREATED_AT);

        restUsageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUsage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUsage))
            )
            .andExpect(status().isOk());

        // Validate the Usage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUsageUpdatableFieldsEquals(partialUpdatedUsage, getPersistedUsage(partialUpdatedUsage));
    }

    @Test
    @Transactional
    void patchNonExistingUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, usageDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(usageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(usageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUsage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usage.setId(longCount.incrementAndGet());

        // Create the Usage
        UsageDTO usageDTO = usageMapper.toDto(usage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsageMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(usageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Usage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUsage() throws Exception {
        // Initialize the database
        insertedUsage = usageRepository.saveAndFlush(usage);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the usage
        restUsageMockMvc
            .perform(delete(ENTITY_API_URL_ID, usage.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return usageRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Usage getPersistedUsage(Usage usage) {
        return usageRepository.findById(usage.getId()).orElseThrow();
    }

    protected void assertPersistedUsageToMatchAllProperties(Usage expectedUsage) {
        assertUsageAllPropertiesEquals(expectedUsage, getPersistedUsage(expectedUsage));
    }

    protected void assertPersistedUsageToMatchUpdatableProperties(Usage expectedUsage) {
        assertUsageAllUpdatablePropertiesEquals(expectedUsage, getPersistedUsage(expectedUsage));
    }
}
