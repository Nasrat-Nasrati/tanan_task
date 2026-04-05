package com.tanan.task.web.rest;

import com.tanan.task.repository.UsageRepository;
import com.tanan.task.service.UsageService;
import com.tanan.task.service.dto.UsageDTO;
import com.tanan.task.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.tanan.task.domain.Usage}.
 */
@RestController
@RequestMapping("/api/usages")
public class UsageResource {

    private static final Logger LOG = LoggerFactory.getLogger(UsageResource.class);

    private static final String ENTITY_NAME = "usage";

    @Value("${jhipster.clientApp.name:tanantask}")
    private String applicationName;

    private final UsageService usageService;

    private final UsageRepository usageRepository;

    public UsageResource(UsageService usageService, UsageRepository usageRepository) {
        this.usageService = usageService;
        this.usageRepository = usageRepository;
    }

    /**
     * {@code POST  /usages} : Create a new usage.
     *
     * @param usageDTO the usageDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new usageDTO, or with status {@code 400 (Bad Request)} if the usage has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<UsageDTO> createUsage(@Valid @RequestBody UsageDTO usageDTO) throws URISyntaxException {
        LOG.debug("REST request to save Usage : {}", usageDTO);
        if (usageDTO.getId() != null) {
            throw new BadRequestAlertException("A new usage cannot already have an ID", ENTITY_NAME, "idexists");
        }
        usageDTO = usageService.save(usageDTO);
        return ResponseEntity.created(new URI("/api/usages/" + usageDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, usageDTO.getId().toString()))
            .body(usageDTO);
    }

    /**
     * {@code PUT  /usages/:id} : Updates an existing usage.
     *
     * @param id the id of the usageDTO to save.
     * @param usageDTO the usageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated usageDTO,
     * or with status {@code 400 (Bad Request)} if the usageDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the usageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsageDTO> updateUsage(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody UsageDTO usageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Usage : {}, {}", id, usageDTO);
        if (usageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, usageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!usageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        usageDTO = usageService.update(usageDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, usageDTO.getId().toString()))
            .body(usageDTO);
    }

    /**
     * {@code PATCH  /usages/:id} : Partial updates given fields of an existing usage, field will ignore if it is null
     *
     * @param id the id of the usageDTO to save.
     * @param usageDTO the usageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated usageDTO,
     * or with status {@code 400 (Bad Request)} if the usageDTO is not valid,
     * or with status {@code 404 (Not Found)} if the usageDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the usageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UsageDTO> partialUpdateUsage(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody UsageDTO usageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Usage partially : {}, {}", id, usageDTO);
        if (usageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, usageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!usageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UsageDTO> result = usageService.partialUpdate(usageDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, usageDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /usages} : get all the Usages.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Usages in body.
     */
    @GetMapping("")
    public List<UsageDTO> getAllUsages() {
        LOG.debug("REST request to get all Usages");
        return usageService.findAll();
    }

    /**
     * {@code GET  /usages/:id} : get the "id" usage.
     *
     * @param id the id of the usageDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the usageDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsageDTO> getUsage(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Usage : {}", id);
        Optional<UsageDTO> usageDTO = usageService.findOne(id);
        return ResponseUtil.wrapOrNotFound(usageDTO);
    }

    /**
     * {@code DELETE  /usages/:id} : delete the "id" usage.
     *
     * @param id the id of the usageDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsage(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Usage : {}", id);
        usageService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
