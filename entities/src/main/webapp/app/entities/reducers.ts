import appUser from 'app/entities/app-user/app-user.reducer';
import billing from 'app/entities/billing/billing.reducer';
import task from 'app/entities/task/task.reducer';
import tenant from 'app/entities/tenant/tenant.reducer';
import usage from 'app/entities/usage/usage.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  task,
  appUser,
  tenant,
  usage,
  billing,
  /* jhipster-needle-add-reducer-combine - JHipster will add reducer here */
};

export default entitiesReducers;
