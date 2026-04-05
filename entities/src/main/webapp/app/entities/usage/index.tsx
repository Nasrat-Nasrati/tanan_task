import React from 'react';
import { Route } from 'react-router';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Usage from './usage';
import UsageDeleteDialog from './usage-delete-dialog';
import UsageDetail from './usage-detail';
import UsageUpdate from './usage-update';

const UsageRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Usage />} />
    <Route path="new" element={<UsageUpdate />} />
    <Route path=":id">
      <Route index element={<UsageDetail />} />
      <Route path="edit" element={<UsageUpdate />} />
      <Route path="delete" element={<UsageDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default UsageRoutes;
