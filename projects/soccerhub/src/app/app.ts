import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { TeamCard } from './team/team-card';
import { TeamService } from './team/team-service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, TeamCard],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App implements OnInit {
  protected readonly title = signal('Soccerhub');

  private readonly teamService = inject(TeamService);
  protected readonly teams = this.teamService.teams;
  protected readonly status = this.teamService.status;

  // Stored state: the things we can't work out from anything else
  protected readonly userInput = signal(''); // raw text, exactly as typed
  private readonly inputEntered = signal(false); // has the user touched the box since the last reset?
  protected readonly searchText = signal('');

  // Derived state: never set by hand
  protected readonly isLoading = computed(() => this.status() === 'loading');
  protected readonly isBlank = computed(() => this.userInput().trim() === '');
  protected readonly showBlankError = computed(() => this.inputEntered() && this.isBlank());
  protected readonly canAdd = computed(() => !this.isLoading() && !this.isBlank());

  protected readonly visibleTeams = computed(() => {
    const query = this.searchText().trim().toLowerCase();
    return this.teams().filter((team) => team.name.toLowerCase().includes(query));
  });

  ngOnInit(): void {
    this.teamService.loadTeams(false); // load teams on startup, and succeed
  }

  reloadWithOppositeOutcome(): void {
    // toggle the failure state and load teams with the new state
    this.teamService.loadTeams(this.status() === 'loaded');
  }

  onTeamNameInput(value: string): void {
    this.userInput.set(value);
    this.inputEntered.set(true);
  }

  onSearchTeamNameInput(value: string): void {
    this.searchText.set(value);
  }

  addTeam(): void {
    const teamName = this.userInput().trim();
    if (!teamName) return;
    this.teamService.addTeam({ id: Date.now(), name: teamName });

    // The input's [value] is bound to userInput, so resetting the signals clears the form
    this.userInput.set('');
    this.inputEntered.set(false);
  }
}
