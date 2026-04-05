import dayjs from 'dayjs';

import { SubscriptionTier } from 'app/shared/model/enumerations/subscription-tier.model';

export interface ITenant {
  id?: number;
  name?: string;
  subdomain?: string;
  createdAt?: dayjs.Dayjs;
  updatedAt?: dayjs.Dayjs | null;
  isActive?: boolean;
  subscriptionTier?: keyof typeof SubscriptionTier;
}

export const defaultValue: Readonly<ITenant> = {
  isActive: false,
};
