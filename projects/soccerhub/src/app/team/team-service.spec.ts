import { TestBed } from '@angular/core/testing';

import { TeamService } from './team-service';
import { teams } from './team.model';

describe('TeamService', () => {
  let service: TeamService;

  beforeEach(() => {
    jasmine.clock().install();
    TestBed.configureTestingModule({});
    service = TestBed.inject(TeamService);
  });

  afterEach(() => {
    jasmine.clock().uninstall();
  });

  it('starts loading and becomes loaded after 3s', () => {
    service.loadTeams(false);
    expect(service.status()).toBe('loading');

    jasmine.clock().tick(2999);
    expect(service.status()).toBe('loading');

    jasmine.clock().tick(1);
    expect(service.status()).toBe('loaded');
  });

  it('reports an error when the load fails', () => {
    service.loadTeams(true);
    jasmine.clock().tick(3000);
    expect(service.status()).toBe('error');
  });

  it('cancels the previous load when a new one starts', () => {
    service.loadTeams(true);
    jasmine.clock().tick(2000);
    service.loadTeams(false);

    jasmine.clock().tick(1000); // first load would have finished here
    expect(service.status()).toBe('loading');

    jasmine.clock().tick(2000);
    expect(service.status()).toBe('loaded');
  });

  it('appends a team after 1s', () => {
    service.addTeam({ id: 999, name: 'Fulham' });
    expect(service.teams().length).toBe(teams.length);

    jasmine.clock().tick(1000);
    expect(service.teams().at(-1)).toEqual({ id: 999, name: 'Fulham' });
  });

  it('clears pending timers when it is destroyed', () => {
    service.loadTeams(false);
    service.addTeam({ id: 999, name: 'Fulham' });

    TestBed.resetTestingModule(); // destroys the root injector, running onDestroy cleanups

    jasmine.clock().tick(5000);
    expect(service.status()).toBe('loading');
    expect(service.teams().length).toBe(teams.length);
  });
});
