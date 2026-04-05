package com.tanan.task.service;

import com.tanan.task.domain.Usage;
import com.tanan.task.repository.UsageRepository;
import com.tanan.task.service.dto.UsageDTO;
import com.tanan.task.service.mapper.UsageMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.tanan.task.domain.Usage}.
 */
@Service
@Transactional
public class UsageService {

    private static final Logger LOG = LoggerFactory.getLogger(UsageService.class);

    private final UsageRepository usageRepository;

    private final UsageMapper usageMapper;

    public UsageService(UsageRepository usageRepository, UsageMapper usageMapper) {
        this.usageRepository = usageRepository;
        this.usageMapper = usageMapper;
    }

    /**
     * Save a usage.
     *
     * @param usageDTO the entity to save.
     * @return the persisted entity.
     */
    public UsageDTO save(UsageDTO usageDTO) {
        LOG.debug("Request to save Usage : {}", usageDTO);
        Usage usage = usageMapper.toEntity(usageDTO);
        usage = usageRepository.save(usage);
        return usageMapper.toDto(usage);
    }

    /**
     * Update a usage.
     *
     * @param usageDTO the entity to save.
     * @return the persisted entity.
     */
    public UsageDTO update(UsageDTO usageDTO) {
        LOG.debug("Request to update Usage : {}", usageDTO);
        Usage usage = usageMapper.toEntity(usageDTO);
        usage = usageRepository.save(usage);
        return usageMapper.toDto(usage);
    }

    /**
     * Partially update a usage.
     *
     * @param usageDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<UsageDTO> partialUpdate(UsageDTO usageDTO) {
        LOG.debug("Request to partially update Usage : {}", usageDTO);

        return usageRepository
            .findById(usageDTO.getId())
            .map(existingUsage -> {
                usageMapper.partialUpdate(existingUsage, usageDTO);

                return existingUsage;
            })
            .map(usageRepository::save)
            .map(usageMapper::toDto);
    }

    /**
     * Get all the usages.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<UsageDTO> findAll() {
        LOG.debug("Request to get all Usages");
        return usageRepository.findAll().stream().map(usageMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one usage by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<UsageDTO> findOne(Long id) {
        LOG.debug("Request to get Usage : {}", id);
        return usageRepository.findById(id).map(usageMapper::toDto);
    }

    /**
     * Delete the usage by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Usage : {}", id);
        usageRepository.deleteById(id);
    }
}
