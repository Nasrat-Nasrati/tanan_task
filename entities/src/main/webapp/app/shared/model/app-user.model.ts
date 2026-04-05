import dayjs from 'dayjs';

import { UserRole } from 'app/shared/model/enumerations/user-role.model';
import { ITenant } from 'app/shared/model/tenant.model';

export interface IAppUser {
  id?: number;
  email?: string;
  passwordHash?: string;
  fullName?: string;
  role?: keyof typeof UserRole;
  isActive?: boolean;
  lastLogin?: dayjs.Dayjs | null;
  createdBy?: string | null;
  createdDate?: dayjs.Dayjs | null;
  lastModifiedBy?: string | null;
  lastModifiedDate?: dayjs.Dayjs | null;
  tenant?: ITenant | null;
}

export const defaultValue: Readonly<IAppUser> = {
  isActive: false,
};
