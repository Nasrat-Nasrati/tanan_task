import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Translate, ValidatedField, ValidatedForm, isNumber, translate } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getTenants } from 'app/entities/tenant/tenant.reducer';
import { convertDateTimeFromServer, convertDateTimeToServer, displayDefaultDateTime } from 'app/shared/util/date-utils';

import { createEntity, getEntity, reset, updateEntity } from './usage.reducer';

export const UsageUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tenants = useAppSelector(state => state.tenant.entities);
  const usageEntity = useAppSelector(state => state.usage.entity);
  const loading = useAppSelector(state => state.usage.loading);
  const updating = useAppSelector(state => state.usage.updating);
  const updateSuccess = useAppSelector(state => state.usage.updateSuccess);

  const handleClose = () => {
    navigate('/usage');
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
    if (values.tasksCreated !== undefined && typeof values.tasksCreated !== 'number') {
      values.tasksCreated = Number(values.tasksCreated);
    }
    if (values.tasksCompleted !== undefined && typeof values.tasksCompleted !== 'number') {
      values.tasksCompleted = Number(values.tasksCompleted);
    }
    if (values.uniqueUsers !== undefined && typeof values.uniqueUsers !== 'number') {
      values.uniqueUsers = Number(values.uniqueUsers);
    }
    values.createdAt = convertDateTimeToServer(values.createdAt);

    const entity = {
      ...usageEntity,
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
          createdAt: displayDefaultDateTime(),
        }
      : {
          ...usageEntity,
          createdAt: convertDateTimeFromServer(usageEntity.createdAt),
          tenant: usageEntity?.tenant?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="tananTaskApp.usage.home.createOrEditLabel" data-cy="UsageCreateUpdateHeading">
            <Translate contentKey="tananTaskApp.usage.home.createOrEditLabel">Create or edit a Usage</Translate>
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
                  id="usage-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              )}
              <ValidatedField
                label={translate('tananTaskApp.usage.date')}
                id="usage-date"
                name="date"
                data-cy="date"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.usage.apiCalls')}
                id="usage-apiCalls"
                name="apiCalls"
                data-cy="apiCalls"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.usage.tasksCreated')}
                id="usage-tasksCreated"
                name="tasksCreated"
                data-cy="tasksCreated"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.usage.tasksCompleted')}
                id="usage-tasksCompleted"
                name="tasksCompleted"
                data-cy="tasksCompleted"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                  validate: v => isNumber(v) || translate('entity.validation.number'),
                }}
              />
              <ValidatedField
                label={translate('tananTaskApp.usage.uniqueUsers')}
                id="usage-uniqueUsers"
                name="uniqueUsers"
                data-cy="uniqueUsers"
                type="text"
              />
              <ValidatedField
                label={translate('tananTaskApp.usage.createdAt')}
                id="usage-createdAt"
                name="createdAt"
                data-cy="createdAt"
                type="datetime-local"
                placeholder="YYYY-MM-DD HH:mm"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField id="usage-tenant" name="tenant" data-cy="tenant" label={translate('tananTaskApp.usage.tenant')} type="select">
                <option value="" key="0" />
                {tenants
                  ? tenants.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button as={Link as any} id="cancel-save" data-cy="entityCreateCancelButton" to="/usage" replace variant="info">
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

export default UsageUpdate;
