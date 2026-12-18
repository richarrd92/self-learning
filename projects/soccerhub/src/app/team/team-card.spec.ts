import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TeamCard } from './team-card';

describe('TeamCard', () => {
  let fixture: ComponentFixture<TeamCard>;
  let link: HTMLAnchorElement;

  beforeEach(() => {
    fixture = TestBed.createComponent(TeamCard);
    fixture.componentRef.setInput('team', { id: 1, name: 'Arsenal' });
    fixture.detectChanges();
    link = fixture.nativeElement.querySelector('a.pill');
  });

  it('renders the team name in a pill link', () => {
    expect(link.textContent?.trim()).toBe('Arsenal');
    expect(link.getAttribute('href')).toBe('#');
  });

  it('updates when the team changes', () => {
    fixture.componentRef.setInput('team', { id: 2, name: 'Chelsea' });
    fixture.detectChanges();
    expect(link.textContent?.trim()).toBe('Chelsea');
  });
});
