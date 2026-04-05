import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { Link, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './app-user.reducer';

export const AppUserDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const appUserEntity = useAppSelector(state => state.appUser.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="appUserDetailsHeading">
          <Translate contentKey="tananTaskApp.appUser.detail.title">AppUser</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.id}</dd>
          <dt>
            <span id="email">
              <Translate contentKey="tananTaskApp.appUser.email">Email</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.email}</dd>
          <dt>
            <span id="passwordHash">
              <Translate contentKey="tananTaskApp.appUser.passwordHash">Password Hash</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.passwordHash}</dd>
          <dt>
            <span id="fullName">
              <Translate contentKey="tananTaskApp.appUser.fullName">Full Name</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.fullName}</dd>
          <dt>
            <span id="role">
              <Translate contentKey="tananTaskApp.appUser.role">Role</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.role}</dd>
          <dt>
            <span id="isActive">
              <Translate contentKey="tananTaskApp.appUser.isActive">Is Active</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.isActive ? 'true' : 'false'}</dd>
          <dt>
            <span id="lastLogin">
              <Translate contentKey="tananTaskApp.appUser.lastLogin">Last Login</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.lastLogin ? <TextFormat value={appUserEntity.lastLogin} type="date" format={APP_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="createdBy">
              <Translate contentKey="tananTaskApp.appUser.createdBy">Created By</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.createdBy}</dd>
          <dt>
            <span id="createdDate">
              <Translate contentKey="tananTaskApp.appUser.createdDate">Created Date</Translate>
            </span>
          </dt>
          <dd>
            {appUserEntity.createdDate ? <TextFormat value={appUserEntity.createdDate} type="date" format={APP_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <span id="lastModifiedBy">
              <Translate contentKey="tananTaskApp.appUser.lastModifiedBy">Last Modified By</Translate>
            </span>
          </dt>
          <dd>{appUserEntity.lastModifiedBy}</dd>
          <dt>
            <span id="lastModifiedDate">
              <Translate contentKey="tananTaskApp.appUser.lastModifiedDate">Last Modified Date</Translate>
            </span>
          </dt>
          <dd>
            {appUserEntity.lastModifiedDate ? (
              <TextFormat value={appUserEntity.lastModifiedDate} type="date" format={APP_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <Translate contentKey="tananTaskApp.appUser.tenant">Tenant</Translate>
          </dt>
          <dd>{appUserEntity.tenant ? appUserEntity.tenant.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/app-user" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/app-user/${appUserEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default AppUserDetail;
