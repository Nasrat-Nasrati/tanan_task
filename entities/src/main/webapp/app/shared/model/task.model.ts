import dayjs from 'dayjs';

import { IAppUser } from 'app/shared/model/app-user.model';
import { TaskPriority } from 'app/shared/model/enumerations/task-priority.model';
import { TaskStatus } from 'app/shared/model/enumerations/task-status.model';
import { ITenant } from 'app/shared/model/tenant.model';

export interface ITask {
  id?: number;
  title?: string;
  description?: string | null;
  dueDate?: dayjs.Dayjs | null;
  priority?: keyof typeof TaskPriority | null;
  status?: keyof typeof TaskStatus;
  completedAt?: dayjs.Dayjs | null;
  createdAt?: dayjs.Dayjs;
  updatedAt?: dayjs.Dayjs | null;
  tenant?: ITenant | null;
  appUser?: IAppUser | null;
}

export const defaultValue: Readonly<ITask> = {};
