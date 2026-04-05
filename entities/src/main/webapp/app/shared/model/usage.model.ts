import dayjs from 'dayjs';

import { ITenant } from 'app/shared/model/tenant.model';

export interface IUsage {
  id?: number;
  date?: dayjs.Dayjs;
  apiCalls?: number;
  tasksCreated?: number;
  tasksCompleted?: number;
  uniqueUsers?: number | null;
  createdAt?: dayjs.Dayjs;
  tenant?: ITenant | null;
}

export const defaultValue: Readonly<IUsage> = {};
