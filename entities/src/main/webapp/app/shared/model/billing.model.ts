import dayjs from 'dayjs';

import { BillingStatus } from 'app/shared/model/enumerations/billing-status.model';
import { ITenant } from 'app/shared/model/tenant.model';

export interface IBilling {
  id?: number;
  periodStart?: dayjs.Dayjs;
  periodEnd?: dayjs.Dayjs;
  apiCalls?: number;
  activeUsers?: number;
  totalTasks?: number;
  creditsUsed?: number;
  estimatedCost?: number;
  status?: keyof typeof BillingStatus;
  dueDate?: dayjs.Dayjs;
  paidAt?: dayjs.Dayjs | null;
  tenant?: ITenant | null;
}

export const defaultValue: Readonly<IBilling> = {};
