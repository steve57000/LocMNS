import { TestBed } from '@angular/core/testing';

import { DashboardNotificationService } from './dashboard-notification.service';

describe('DashboardNotificationService', () => {
  let service: DashboardNotificationService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DashboardNotificationService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
