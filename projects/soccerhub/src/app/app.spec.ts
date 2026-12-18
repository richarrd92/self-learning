import { TestBed } from '@angular/core/testing';
import { App } from './app';
import { teams } from './team/team.model';

describe('App', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [App],
    }).compileComponents();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(App);
    const app = fixture.componentInstance;
    expect(app).toBeTruthy();
  });

  it('should render title', () => {
    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h1')?.textContent).toContain('Soccerhub');
  });

  it('should render a card per visible team', () => {
    jasmine.clock().install();
    try {
      const fixture = TestBed.createComponent(App);
      const compiled = fixture.nativeElement as HTMLElement;
      const cards = () => compiled.querySelectorAll('app-team-card');

      fixture.detectChanges();
      expect(cards().length).toBe(0);

      jasmine.clock().tick(3000);
      fixture.detectChanges();
      expect(cards().length).toBe(teams.length);

      const search = compiled.querySelector<HTMLInputElement>('#searchTeamName')!;
      search.value = 'arsenal';
      search.dispatchEvent(new Event('input'));
      fixture.detectChanges();
      expect(cards().length).toBe(1);
      expect(cards()[0].textContent?.trim()).toBe('Arsenal');
    } finally {
      jasmine.clock().uninstall();
    }
  });
});
