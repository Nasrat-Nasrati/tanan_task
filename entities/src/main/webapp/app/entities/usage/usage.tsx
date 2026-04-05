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

import { getEntities } from './usage.reducer';

export const Usage = () => {
  const dispatch = useAppDispatch();

  const pageLocation = useLocation();
  const navigate = useNavigate();

  const [sortState, setSortState] = useState(overrideSortStateWithQueryParams(getSortState(pageLocation, 'id'), pageLocation.search));

  const usageList = useAppSelector(state => state.usage.entities);
  const loading = useAppSelector(state => state.usage.loading);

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
      <h2 id="usage-heading" data-cy="UsageHeading">
        <Translate contentKey="tananTaskApp.usage.home.title">Usages</Translate>
        <div className="d-flex justify-content-end">
          <Button className="me-2" variant="info" onClick={handleSyncList} disabled={loading}>
            <FontAwesomeIcon icon="sync" spin={loading} />{' '}
            <Translate contentKey="tananTaskApp.usage.home.refreshListLabel">Refresh List</Translate>
          </Button>
          <Link to="/usage/new" className="btn btn-primary jh-create-entity" id="jh-create-entity" data-cy="entityCreateButton">
            <FontAwesomeIcon icon="plus" />
            &nbsp;
            <Translate contentKey="tananTaskApp.usage.home.createLabel">Create new Usage</Translate>
          </Link>
        </div>
      </h2>
      <div className="table-responsive">
        {usageList?.length > 0 ? (
          <Table responsive>
            <thead>
              <tr>
                <th className="hand" onClick={sort('id')}>
                  <Translate contentKey="tananTaskApp.usage.id">ID</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('id')} />
                </th>
                <th className="hand" onClick={sort('date')}>
                  <Translate contentKey="tananTaskApp.usage.date">Date</Translate> <FontAwesomeIcon icon={getSortIconByFieldName('date')} />
                </th>
                <th className="hand" onClick={sort('apiCalls')}>
                  <Translate contentKey="tananTaskApp.usage.apiCalls">Api Calls</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('apiCalls')} />
                </th>
                <th className="hand" onClick={sort('tasksCreated')}>
                  <Translate contentKey="tananTaskApp.usage.tasksCreated">Tasks Created</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('tasksCreated')} />
                </th>
                <th className="hand" onClick={sort('tasksCompleted')}>
                  <Translate contentKey="tananTaskApp.usage.tasksCompleted">Tasks Completed</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('tasksCompleted')} />
                </th>
                <th className="hand" onClick={sort('uniqueUsers')}>
                  <Translate contentKey="tananTaskApp.usage.uniqueUsers">Unique Users</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('uniqueUsers')} />
                </th>
                <th className="hand" onClick={sort('createdAt')}>
                  <Translate contentKey="tananTaskApp.usage.createdAt">Created At</Translate>{' '}
                  <FontAwesomeIcon icon={getSortIconByFieldName('createdAt')} />
                </th>
                <th>
                  <Translate contentKey="tananTaskApp.usage.tenant">Tenant</Translate> <FontAwesomeIcon icon="sort" />
                </th>
                <th />
              </tr>
            </thead>
            <tbody>
              {usageList.map(usage => (
                <tr key={`entity-${usage.id}`} data-cy="entityTable">
                  <td>
                    <Button as={Link as any} to={`/usage/${usage.id}`} variant="link" size="sm">
                      {usage.id}
                    </Button>
                  </td>
                  <td>{usage.date ? <TextFormat type="date" value={usage.date} format={APP_LOCAL_DATE_FORMAT} /> : null}</td>
                  <td>{usage.apiCalls}</td>
                  <td>{usage.tasksCreated}</td>
                  <td>{usage.tasksCompleted}</td>
                  <td>{usage.uniqueUsers}</td>
                  <td>{usage.createdAt ? <TextFormat type="date" value={usage.createdAt} format={APP_DATE_FORMAT} /> : null}</td>
                  <td>{usage.tenant ? <Link to={`/tenant/${usage.tenant.id}`}>{usage.tenant.id}</Link> : ''}</td>
                  <td className="text-end">
                    <div className="btn-group flex-btn-group-container">
                      <Button as={Link as any} to={`/usage/${usage.id}`} variant="info" size="sm" data-cy="entityDetailsButton">
                        <FontAwesomeIcon icon="eye" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.view">View</Translate>
                        </span>
                      </Button>
                      <Button as={Link as any} to={`/usage/${usage.id}/edit`} variant="primary" size="sm" data-cy="entityEditButton">
                        <FontAwesomeIcon icon="pencil-alt" />{' '}
                        <span className="d-none d-md-inline">
                          <Translate contentKey="entity.action.edit">Edit</Translate>
                        </span>
                      </Button>
                      <Button
                        onClick={() => (window.location.href = `/usage/${usage.id}/delete`)}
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
              <Translate contentKey="tananTaskApp.usage.home.notFound">No Usages found</Translate>
            </div>
          )
        )}
      </div>
    </div>
  );
};

export default Usage;
