import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import AppUser from './app-user';
import Billing from './billing';
import Task from './task';
import Tenant from './tenant';
import Usage from './usage';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="/task/*" element={<Task />} />
        <Route path="/app-user/*" element={<AppUser />} />
        <Route path="/tenant/*" element={<Tenant />} />
        <Route path="/usage/*" element={<Usage />} />
        <Route path="/billing/*" element={<Billing />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
      </ErrorBoundaryRoutes>
    </div>
  );
};
