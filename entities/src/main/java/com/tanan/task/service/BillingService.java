package com.tanan.task.service;

import com.tanan.task.domain.Billing;
import com.tanan.task.repository.BillingRepository;
import com.tanan.task.service.dto.BillingDTO;
import com.tanan.task.service.mapper.BillingMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.tanan.task.domain.Billing}.
 */
@Service
@Transactional
public class BillingService {

    private static final Logger LOG = LoggerFactory.getLogger(BillingService.class);

    private final BillingRepository billingRepository;

    private final BillingMapper billingMapper;

    public BillingService(BillingRepository billingRepository, BillingMapper billingMapper) {
        this.billingRepository = billingRepository;
        this.billingMapper = billingMapper;
    }

    /**
     * Save a billing.
     *
     * @param billingDTO the entity to save.
     * @return the persisted entity.
     */
    public BillingDTO save(BillingDTO billingDTO) {
        LOG.debug("Request to save Billing : {}", billingDTO);
        Billing billing = billingMapper.toEntity(billingDTO);
        billing = billingRepository.save(billing);
        return billingMapper.toDto(billing);
    }

    /**
     * Update a billing.
     *
     * @param billingDTO the entity to save.
     * @return the persisted entity.
     */
    public BillingDTO update(BillingDTO billingDTO) {
        LOG.debug("Request to update Billing : {}", billingDTO);
        Billing billing = billingMapper.toEntity(billingDTO);
        billing = billingRepository.save(billing);
        return billingMapper.toDto(billing);
    }

    /**
     * Partially update a billing.
     *
     * @param billingDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<BillingDTO> partialUpdate(BillingDTO billingDTO) {
        LOG.debug("Request to partially update Billing : {}", billingDTO);

        return billingRepository
            .findById(billingDTO.getId())
            .map(existingBilling -> {
                billingMapper.partialUpdate(existingBilling, billingDTO);

                return existingBilling;
            })
            .map(billingRepository::save)
            .map(billingMapper::toDto);
    }

    /**
     * Get all the billings.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<BillingDTO> findAll() {
        LOG.debug("Request to get all Billings");
        return billingRepository.findAll().stream().map(billingMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one billing by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<BillingDTO> findOne(Long id) {
        LOG.debug("Request to get Billing : {}", id);
        return billingRepository.findById(id).map(billingMapper::toDto);
    }

    /**
     * Delete the billing by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Billing : {}", id);
        billingRepository.deleteById(id);
    }
}
