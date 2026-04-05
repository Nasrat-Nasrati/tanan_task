import React, { useEffect, useState } from 'react';
import { Button, Table } from 'react-bootstrap';
import { TextFormat, Translate, getSortState } from 'react-jhipster';
import { Link, useLocation, useNavigate } from 'react-router';

import { faSort, faSortDown, faSortUp } from '@fortawesome/free-solid-svg-icons';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT, APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';
import { overrideSortStateWithQueryParams } from 'app/shared/util/entity-utils';
import { ASC, DESC } from 'app/shared/util/pagination.constants';

import { getEntities } from './billing.reducer';

export const Billing = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [sortState, setSortState] = useState(overrideSortStateWithQueryParams(getSortState(pageLocation, 'id'), pageLocation.search));

  const billingList = useAppSelector(state => state.billing.entities);
  const loading = useAppSelector(state => state.billing.loading);

  const getAllEntities = () => {
    dispatch(
      getEntities({
        sort: `${sortState.sort},${sortState.order}`,
      }),
    );
  };

  const sortEntities = () => {
    getAllEntities();
    const endURL = `?sort=${sortState.sort},${sortState.order}`;
    if (pageLocation.search !== endURL) {
      navigate(`${pageLocation.pathname}${endURL}`);
    }
  };

  useEffect(() => {
    sortEntities();
  }, [sortState.order, sortState.sort]);

  const sort = p => () => {
    setSortState({
      ...sortState,
      order: sortState.order === ASC ? DESC : ASC,
      sort: p,
    });
  };

  const handleSyncList = () => {
    sortEntities();
  };

  const getSortIconByFieldName = (fieldName: string) => {
    const sortFieldName = sortState.sort;
    const order = sortState.order;
    if (sortFieldName !== fieldName) {
      return faSort;
    }
    return order === ASC ? faSortUp : faSortDown;
  };

  return (
    <div>
      <h2 id="billing-heading" data-cy="BillingHeading">
        <Translate contentKey="tananTaskApp.billing.home.title">Billings</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="tananTaskApp.billing.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/billing/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="tananTaskApp.billing.home.createLabel">Create new Billing</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {billingList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="tananTaskApp.billing.id">ID</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('periodStart')}>
                  <Translate contentKey="tananTaskApp.billing.periodStart">Period Start</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('periodStart')} />
                </th>
                <th className="hand" onClick={sort('periodEnd')}>
                  <Translate contentKey="tananTaskApp.billing.periodEnd">Period End</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('periodEnd')} />
                </th>
                <th className="hand" onClick={sort('apiCalls')}>
                  <Translate contentKey="tananTaskApp.billing.apiCalls">Api Calls</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('apiCalls')} />
                </th>
                <th className="hand" onClick={sort('activeUsers')}>
                  <Translate contentKey="tananTaskApp.billing.activeUsers">Active Users</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('activeUsers')} />
                </th>
                <th className="hand" onClick={sort('totalTasks')}>
                  <Translate contentKey="tananTaskApp.billing.totalTasks">Total Tasks</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('totalTasks')} />
                </th>
                <th className="hand" onClick={sort('creditsUsed')}>
                  <Translate contentKey="tananTaskApp.billing.creditsUsed">Credits Used</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('creditsUsed')} />
                </th>
                <th className="hand" onClick={sort('estimatedCost')}>
                  <Translate contentKey="tananTaskApp.billing.estimatedCost">Estimated Cost</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('estimatedCost')} />
                </th>
                <th className="hand" onClick={sort('status')}>
                  <Translate contentKey="tananTaskApp.billing.status">Status</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('status')} />
                </th>
                <th className="hand" onClick={sort('dueDate')}>
                  <Translate contentKey="tananTaskApp.billing.dueDate">Due Date</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('dueDate')} />
                </th>
                <th className="hand" onClick={sort('paidAt')}>
                  <Translate contentKey="tananTaskApp.billing.paidAt">Paid At</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('paidAt')} />
                </th>
                <th>
                  <Translate contentKey="tananTaskApp.billing.tenant">Tenant</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {billingList.map(billing => (
                <tr key={`entity-${billing.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/billing/${billing.id}`} variant="link" size="sm">
                      {billing.id}
                    </Button>
                  </td>
                  <td>
                    {billing.periodStart ? <TextFormat type="date" value={billing.periodStart} format={APP_LOCAL_DATE_FORMAT} /> : null}
                  </td>
                  <td>{billing.periodEnd ? <TextFormat type="date" value={billing.periodEnd} format={APP_LOCAL_DATE_FORMAT} /> : null}</td>
                  <td>{billing.apiCalls}</td>
                  <td>{billing.activeUsers}</td>
                  <td>{billing.totalTasks}</td>
                  <td>{billing.creditsUsed}</td>
                  <td>{billing.estimatedCost}</td>
                  <td>
                    <Translate contentKey={`tananTaskApp.BillingStatus.${billing.status}`} />
                  </td>
                  <td>{billing.dueDate ? <TextFormat type="date" value={billing.dueDate} format={APP_LOCAL_DATE_FORMAT} /> : null}</td>
                  <td>{billing.paidAt ? <TextFormat type="date" value={billing.paidAt} format={APP_DATE_FORMAT} /> : null}</td>
                  <td>{billing.tenant ? <Link to={`/tenant/${billing.tenant.id}`}>{billing.tenant.id}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/billing/${billing.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button as={Link as any} to={`/billing/${billing.id}/edit`} variant="primary" size="sm" data-cy="entityEditButton">
                        <FontAwesomeIcon icon="pencil-alt" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.edit">Edit</Translate>
                        </span>
                      </Button>
                      <Button
                        onClick={() => (window.location.href = `/billing/${billing.id}/delete`)}
                        variant="danger"
                        size="sm"
                        data-cy="entityDeleteButton"
                      >
                        <FontAwesomeIcon icon="trash" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.delete">Delete</Translate>
                        </span>
                      </Button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        ) : (
          !loading && (
            <div className="alert alert-warning">
              <Translate contentKey="tananTaskApp.billing.home.notFound">No Billings found</Translate>
            </div>
          )
        )}
      </div>
    </div>
  );
};

export default Billing;
