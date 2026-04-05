import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tenant.reducer';

export const TenantDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const tenantEntity = useAppSelector(state => state.tenant.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tenantDetailsHeading">
          <Translate contentKey="tananTaskApp.tenant.detail.title">Tenant</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.id}</dd>
          <dt>
            <span id="name">
              <Translate contentKey="tananTaskApp.tenant.name">Name</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.name}</dd>
          <dt>
            <span id="subdomain">
              <Translate contentKey="tananTaskApp.tenant.subdomain">Subdomain</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.subdomain}</dd>
          <dt>
            <span id="createdAt">
              <Translate contentKey="tananTaskApp.tenant.createdAt">Created At</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.createdAt ? <TextFormat value={tenantEntity.createdAt} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="updatedAt">
              <Translate contentKey="tananTaskApp.tenant.updatedAt">Updated At</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.updatedAt ? <TextFormat value={tenantEntity.updatedAt} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="isActive">
              <Translate contentKey="tananTaskApp.tenant.isActive">Is Active</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.isActive ? 'true' : 'false'}</dd>
          <dt>
            <span id="subscriptionTier">
              <Translate contentKey="tananTaskApp.tenant.subscriptionTier">Subscription Tier</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.subscriptionTier}</dd>
        </dl>
        <Button as={Link as any} to="/tenant" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/tenant/${tenantEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default TenantDetail;
