import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, isNumber, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getTenants } from 'app/entities/tenant/tenant.reducer';
import { BillingStatus } from 'app/shared/model/enumerations/billing-status.model';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './billing.reducer';

export const BillingUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tenants = useAppSelector(state => state.tenant.entities);
  const billingEntity = useAppSelector(state => state.billing.entity);
  const loading = useAppSelector(state => state.billing.loading);
  const updating = useAppSelector(state => state.billing.updating);
  const updateSuccess = useAppSelector(state => state.billing.updateSuccess);
  const billingStatusValues = Object.keys(BillingStatus);

  const handleClose = () => {
    navigate('/billing');
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTenants({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }
    if (values.apiCalls !== undefined && typeof values.apiCalls !== 'number') {
      values.apiCalls = Number(values.apiCalls);
    }
    if (values.activeUsers !== undefined && typeof values.activeUsers !== 'number') {
      values.activeUsers = Number(values.activeUsers);
    }
    if (values.totalTasks !== undefined && typeof values.totalTasks !== 'number') {
      values.totalTasks = Number(values.totalTasks);
    }
    if (values.creditsUsed !== undefined && typeof values.creditsUsed !== 'number') {
      values.creditsUsed = Number(values.creditsUsed);
    }
    if (values.estimatedCost !== undefined && typeof values.estimatedCost !== 'number') {
      values.estimatedCost = Number(values.estimatedCost);
    }
    values.paidAt = convertDateTimeToServer(values.paidAt);

    const entity = {
      ...billingEntity,
      ...values,
      tenant: tenants.find(it => it.id.toString() === values.tenant?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {
          paidAt: displayDefaultDateTime(),
        }
      : {
          status: 'PENDING',
          ...billingEntity,
          paidAt: convertDateTimeFromServer(billingEntity.paidAt),
          tenant: billingEntity?.tenant?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="tananTaskApp.billing.home.createOrEditLabel" data-cy="BillingCreateUpdateHeading">
            <Translate contentKey="tananTaskApp.billing.home.createOrEditLabel">Create or edit a Billing</Translate>
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField
                  name="id"
                  required
                  readOnly
                  id="billing-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('tananTaskApp.billing.periodStart')}
                id="billing-periodStart"
                name="periodStart"
                data-cy="periodStart"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.periodEnd')}
                id="billing-periodEnd"
                name="periodEnd"
                data-cy="periodEnd"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.apiCalls')}
                id="billing-apiCalls"
                name="apiCalls"
                data-cy="apiCalls"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.activeUsers')}
                id="billing-activeUsers"
                name="activeUsers"
                data-cy="activeUsers"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.totalTasks')}
                id="billing-totalTasks"
                name="totalTasks"
                data-cy="totalTasks"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.creditsUsed')}
                id="billing-creditsUsed"
                name="creditsUsed"
                data-cy="creditsUsed"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.estimatedCost')}
                id="billing-estimatedCost"
                name="estimatedCost"
                data-cy="estimatedCost"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  min: { value: 0, message: translate('entity.validation.min', { min: 0 }) },
                  max: { value: 10000, message: translate('entity.validation.max', { max: 10000 }) },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.status')}
                id="billing-status"
                name="status"
                data-cy="status"
                type="select"
              >
                {billingStatusValues.map(billingStatus => (
                  <option value={billingStatus} key={billingStatus}>
                    {translate(`tananTaskApp.BillingStatus.${billingStatus}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label={translate('tananTaskApp.billing.dueDate')}
                id="billing-dueDate"
                name="dueDate"
                data-cy="dueDate"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.billing.paidAt')}
                id="billing-paidAt"
                name="paidAt"
                data-cy="paidAt"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
              />
              <ValidatedField
                id="billing-tenant"
                name="tenant"
                data-cy="tenant"
                label={translate('tananTaskApp.billing.tenant')}
                type="select"
              >
                <option value="" key="0" />
                {tenants
                  ? tenants.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/billing" replace variant="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">
                  <Translate contentKey="entity.action.back">Back</Translate>
                </span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp;
                <Translate contentKey="entity.action.save">Save</Translate>
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default BillingUpdate;
