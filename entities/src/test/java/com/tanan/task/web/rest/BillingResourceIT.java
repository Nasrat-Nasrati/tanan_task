package com.tanan.task.web.rest;

import static com.tanan.task.domain.BillingAsserts.*;
import static com.tanan.task.web.rest.TestUtil.createUpdateProxyForBean;
import static com.tanan.task.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanan.task.IntegrationTest;
import com.tanan.task.domain.Billing;
import com.tanan.task.domain.enumeration.BillingStatus;
import com.tanan.task.repository.BillingRepository;
import com.tanan.task.service.dto.BillingDTO;
import com.tanan.task.service.mapper.BillingMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link BillingResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class BillingResourceIT {

    private static final LocalDate DEFAULT_PERIOD_START = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START = LocalDate.now(ZoneId.systemDefault());

    private static final LocalDate DEFAULT_PERIOD_END = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END = LocalDate.now(ZoneId.systemDefault());

    private static final Integer DEFAULT_API_CALLS = 1;
    private static final Integer UPDATED_API_CALLS = 2;

    private static final Integer DEFAULT_ACTIVE_USERS = 1;
    private static final Integer UPDATED_ACTIVE_USERS = 2;

    private static final Integer DEFAULT_TOTAL_TASKS = 1;
    private static final Integer UPDATED_TOTAL_TASKS = 2;

    private static final Integer DEFAULT_CREDITS_USED = 1;
    private static final Integer UPDATED_CREDITS_USED = 2;

    private static final BigDecimal DEFAULT_ESTIMATED_COST = new BigDecimal(0);
    private static final BigDecimal UPDATED_ESTIMATED_COST = new BigDecimal(1);

    private static final BillingStatus DEFAULT_STATUS = BillingStatus.PENDING;
    private static final BillingStatus UPDATED_STATUS = BillingStatus.PAID;

    private static final LocalDate DEFAULT_DUE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DUE_DATE = LocalDate.now(ZoneId.systemDefault());

    private static final Instant DEFAULT_PAID_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PAID_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/billings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private BillingMapper billingMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restBillingMockMvc;

    private Billing billing;

    private Billing insertedBilling;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Billing createEntity() {
        return new Billing()
            .periodStart(DEFAULT_PERIOD_START)
            .periodEnd(DEFAULT_PERIOD_END)
            .apiCalls(DEFAULT_API_CALLS)
            .activeUsers(DEFAULT_ACTIVE_USERS)
            .totalTasks(DEFAULT_TOTAL_TASKS)
            .creditsUsed(DEFAULT_CREDITS_USED)
            .estimatedCost(DEFAULT_ESTIMATED_COST)
            .status(DEFAULT_STATUS)
            .dueDate(DEFAULT_DUE_DATE)
            .paidAt(DEFAULT_PAID_AT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Billing createUpdatedEntity() {
        return new Billing()
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .apiCalls(UPDATED_API_CALLS)
            .activeUsers(UPDATED_ACTIVE_USERS)
            .totalTasks(UPDATED_TOTAL_TASKS)
            .creditsUsed(UPDATED_CREDITS_USED)
            .estimatedCost(UPDATED_ESTIMATED_COST)
            .status(UPDATED_STATUS)
            .dueDate(UPDATED_DUE_DATE)
            .paidAt(UPDATED_PAID_AT);
    }

    @BeforeEach
    void initTest() {
        billing = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedBilling != null) {
            billingRepository.delete(insertedBilling);
            insertedBilling = null;
        }
    }

    @Test
    @Transactional
    void createBilling() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);
        var returnedBillingDTO = om.readValue(
            restBillingMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            BillingDTO.class
        );

        // Validate the Billing in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedBilling = billingMapper.toEntity(returnedBillingDTO);
        assertBillingUpdatableFieldsEquals(returnedBilling, getPersistedBilling(returnedBilling));

        insertedBilling = returnedBilling;
    }

    @Test
    @Transactional
    void createBillingWithExistingId() throws Exception {
        // Create the Billing with an existing ID
        billing.setId(1L);
        BillingDTO billingDTO = billingMapper.toDto(billing);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPeriodStartIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setPeriodStart(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setPeriodEnd(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkApiCallsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setApiCalls(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveUsersIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setActiveUsers(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalTasksIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setTotalTasks(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreditsUsedIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setCreditsUsed(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstimatedCostIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setEstimatedCost(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setStatus(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDueDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        billing.setDueDate(null);

        // Create the Billing, which fails.
        BillingDTO billingDTO = billingMapper.toDto(billing);

        restBillingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllBillings() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        // Get all the billingList
        restBillingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(billing.getId().intValue())))
            .andExpect(jsonPath("$.[*].periodStart").value(hasItem(DEFAULT_PERIOD_START.toString())))
            .andExpect(jsonPath("$.[*].periodEnd").value(hasItem(DEFAULT_PERIOD_END.toString())))
            .andExpect(jsonPath("$.[*].apiCalls").value(hasItem(DEFAULT_API_CALLS)))
            .andExpect(jsonPath("$.[*].activeUsers").value(hasItem(DEFAULT_ACTIVE_USERS)))
            .andExpect(jsonPath("$.[*].totalTasks").value(hasItem(DEFAULT_TOTAL_TASKS)))
            .andExpect(jsonPath("$.[*].creditsUsed").value(hasItem(DEFAULT_CREDITS_USED)))
            .andExpect(jsonPath("$.[*].estimatedCost").value(hasItem(sameNumber(DEFAULT_ESTIMATED_COST))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].dueDate").value(hasItem(DEFAULT_DUE_DATE.toString())))
            .andExpect(jsonPath("$.[*].paidAt").value(hasItem(DEFAULT_PAID_AT.toString())));
    }

    @Test
    @Transactional
    void getBilling() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        // Get the billing
        restBillingMockMvc
            .perform(get(ENTITY_API_URL_ID, billing.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(billing.getId().intValue()))
            .andExpect(jsonPath("$.periodStart").value(DEFAULT_PERIOD_START.toString()))
            .andExpect(jsonPath("$.periodEnd").value(DEFAULT_PERIOD_END.toString()))
            .andExpect(jsonPath("$.apiCalls").value(DEFAULT_API_CALLS))
            .andExpect(jsonPath("$.activeUsers").value(DEFAULT_ACTIVE_USERS))
            .andExpect(jsonPath("$.totalTasks").value(DEFAULT_TOTAL_TASKS))
            .andExpect(jsonPath("$.creditsUsed").value(DEFAULT_CREDITS_USED))
            .andExpect(jsonPath("$.estimatedCost").value(sameNumber(DEFAULT_ESTIMATED_COST)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.dueDate").value(DEFAULT_DUE_DATE.toString()))
            .andExpect(jsonPath("$.paidAt").value(DEFAULT_PAID_AT.toString()));
    }

    @Test
    @Transactional
    void getNonExistingBilling() throws Exception {
        // Get the billing
        restBillingMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingBilling() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the billing
        Billing updatedBilling = billingRepository.findById(billing.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedBilling are not directly saved in db
        em.detach(updatedBilling);
        updatedBilling
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .apiCalls(UPDATED_API_CALLS)
            .activeUsers(UPDATED_ACTIVE_USERS)
            .totalTasks(UPDATED_TOTAL_TASKS)
            .creditsUsed(UPDATED_CREDITS_USED)
            .estimatedCost(UPDATED_ESTIMATED_COST)
            .status(UPDATED_STATUS)
            .dueDate(UPDATED_DUE_DATE)
            .paidAt(UPDATED_PAID_AT);
        BillingDTO billingDTO = billingMapper.toDto(updatedBilling);

        restBillingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, billingDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO))
            )
            .andExpect(status().isOk());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedBillingToMatchAllProperties(updatedBilling);
    }

    @Test
    @Transactional
    void putNonExistingBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, billingDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(billingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateBillingWithPatch() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the billing using partial update
        Billing partialUpdatedBilling = new Billing();
        partialUpdatedBilling.setId(billing.getId());

        partialUpdatedBilling
            .periodStart(UPDATED_PERIOD_START)
            .activeUsers(UPDATED_ACTIVE_USERS)
            .totalTasks(UPDATED_TOTAL_TASKS)
            .dueDate(UPDATED_DUE_DATE)
            .paidAt(UPDATED_PAID_AT);

        restBillingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBilling.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBilling))
            )
            .andExpect(status().isOk());

        // Validate the Billing in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBillingUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedBilling, billing), getPersistedBilling(billing));
    }

    @Test
    @Transactional
    void fullUpdateBillingWithPatch() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the billing using partial update
        Billing partialUpdatedBilling = new Billing();
        partialUpdatedBilling.setId(billing.getId());

        partialUpdatedBilling
            .periodStart(UPDATED_PERIOD_START)
            .periodEnd(UPDATED_PERIOD_END)
            .apiCalls(UPDATED_API_CALLS)
            .activeUsers(UPDATED_ACTIVE_USERS)
            .totalTasks(UPDATED_TOTAL_TASKS)
            .creditsUsed(UPDATED_CREDITS_USED)
            .estimatedCost(UPDATED_ESTIMATED_COST)
            .status(UPDATED_STATUS)
            .dueDate(UPDATED_DUE_DATE)
            .paidAt(UPDATED_PAID_AT);

        restBillingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBilling.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBilling))
            )
            .andExpect(status().isOk());

        // Validate the Billing in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBillingUpdatableFieldsEquals(partialUpdatedBilling, getPersistedBilling(partialUpdatedBilling));
    }

    @Test
    @Transactional
    void patchNonExistingBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, billingDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(billingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(billingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamBilling() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        billing.setId(longCount.incrementAndGet());

        // Create the Billing
        BillingDTO billingDTO = billingMapper.toDto(billing);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBillingMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(billingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Billing in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteBilling() throws Exception {
        // Initialize the database
        insertedBilling = billingRepository.saveAndFlush(billing);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the billing
        restBillingMockMvc
            .perform(delete(ENTITY_API_URL_ID, billing.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return billingRepository.count();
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

    protected Billing getPersistedBilling(Billing billing) {
        return billingRepository.findById(billing.getId()).orElseThrow();
    }

    protected void assertPersistedBillingToMatchAllProperties(Billing expectedBilling) {
        assertBillingAllPropertiesEquals(expectedBilling, getPersistedBilling(expectedBilling));
    }

    protected void assertPersistedBillingToMatchUpdatableProperties(Billing expectedBilling) {
        assertBillingAllUpdatablePropertiesEquals(expectedBilling, getPersistedBilling(expectedBilling));
    }
}
