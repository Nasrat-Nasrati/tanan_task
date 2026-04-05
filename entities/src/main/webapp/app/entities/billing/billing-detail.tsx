import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT, APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './billing.reducer';

export const BillingDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const billingEntity = useAppSelector(state => state.billing.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="billingDetailsHeading">
          <Translate contentKey="tananTaskApp.billing.detail.title">Billing</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{billingEntity.id}</dd>
          <dt>
            <span id="periodStart">
              <Translate contentKey="tananTaskApp.billing.periodStart">Period Start</Translate>
            </span>
          </dt>
          <dd>
            {billingEntity.periodStart ? <TextFormat value={billingEntity.periodStart} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="periodEnd">
              <Translate contentKey="tananTaskApp.billing.periodEnd">Period End</Translate>
            </span>
          </dt>
          <dd>
            {billingEntity.periodEnd ? <TextFormat value={billingEntity.periodEnd} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="apiCalls">
              <Translate contentKey="tananTaskApp.billing.apiCalls">Api Calls</Translate>
            </span>
          </dt>
          <dd>{billingEntity.apiCalls}</dd>
          <dt>
            <span id="activeUsers">
              <Translate contentKey="tananTaskApp.billing.activeUsers">Active Users</Translate>
            </span>
          </dt>
          <dd>{billingEntity.activeUsers}</dd>
          <dt>
            <span id="totalTasks">
              <Translate contentKey="tananTaskApp.billing.totalTasks">Total Tasks</Translate>
            </span>
          </dt>
          <dd>{billingEntity.totalTasks}</dd>
          <dt>
            <span id="creditsUsed">
              <Translate contentKey="tananTaskApp.billing.creditsUsed">Credits Used</Translate>
            </span>
          </dt>
          <dd>{billingEntity.creditsUsed}</dd>
          <dt>
            <span id="estimatedCost">
              <Translate contentKey="tananTaskApp.billing.estimatedCost">Estimated Cost</Translate>
            </span>
          </dt>
          <dd>{billingEntity.estimatedCost}</dd>
          <dt>
            <span id="status">
              <Translate contentKey="tananTaskApp.billing.status">Status</Translate>
            </span>
          </dt>
          <dd>{billingEntity.status}</dd>
          <dt>
            <span id="dueDate">
              <Translate contentKey="tananTaskApp.billing.dueDate">Due Date</Translate>
            </span>
          </dt>
          <dd>{billingEntity.dueDate ? <TextFormat value={billingEntity.dueDate} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="paidAt">
              <Translate contentKey="tananTaskApp.billing.paidAt">Paid At</Translate>
            </span>
          </dt>
          <dd>{billingEntity.paidAt ? <TextFormat value={billingEntity.paidAt} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <Translate contentKey="tananTaskApp.billing.tenant">Tenant</Translate>
          </dt>
          <dd>{billingEntity.tenant ? billingEntity.tenant.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/billing" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/billing/${billingEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default BillingDetail;
