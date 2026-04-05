import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT, APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './usage.reducer';

export const UsageDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const usageEntity = useAppSelector(state => state.usage.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="usageDetailsHeading">
          <Translate contentKey="tananTaskApp.usage.detail.title">Usage</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{usageEntity.id}</dd>
          <dt>
            <span id="date">
              <Translate contentKey="tananTaskApp.usage.date">Date</Translate>
            </span>
          </dt>
          <dd>{usageEntity.date ? <TextFormat value={usageEntity.date} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="apiCalls">
              <Translate contentKey="tananTaskApp.usage.apiCalls">Api Calls</Translate>
            </span>
          </dt>
          <dd>{usageEntity.apiCalls}</dd>
          <dt>
            <span id="tasksCreated">
              <Translate contentKey="tananTaskApp.usage.tasksCreated">Tasks Created</Translate>
            </span>
          </dt>
          <dd>{usageEntity.tasksCreated}</dd>
          <dt>
            <span id="tasksCompleted">
              <Translate contentKey="tananTaskApp.usage.tasksCompleted">Tasks Completed</Translate>
            </span>
          </dt>
          <dd>{usageEntity.tasksCompleted}</dd>
          <dt>
            <span id="uniqueUsers">
              <Translate contentKey="tananTaskApp.usage.uniqueUsers">Unique Users</Translate>
            </span>
          </dt>
          <dd>{usageEntity.uniqueUsers}</dd>
          <dt>
            <span id="createdAt">
              <Translate contentKey="tananTaskApp.usage.createdAt">Created At</Translate>
            </span>
          </dt>
          <dd>{usageEntity.createdAt ? <TextFormat value={usageEntity.createdAt} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <Translate contentKey="tananTaskApp.usage.tenant">Tenant</Translate>
          </dt>
          <dd>{usageEntity.tenant ? usageEntity.tenant.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/usage" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/usage/${usageEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default UsageDetail;
