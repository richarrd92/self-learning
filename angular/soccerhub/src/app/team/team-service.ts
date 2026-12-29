import { DestroyRef, inject, Injectable, signal } from '@angular/core';
import type { Team } from './team.model';
import { teams } from './team.model';

export type LoadingState = 'loading' | 'loaded' | 'error';

@Injectable({
  providedIn: 'root',
})
export class TeamService {
  private readonly destroyRef = inject(DestroyRef);

  private readonly _teams = signal<Team[]>(teams);
  private readonly _status = signal<LoadingState>('loading');

  readonly teams = this._teams.asReadonly();
  readonly status = this._status.asReadonly();

  private cancelLoad: (() => void) | undefined;

  addTeam(team: Team): void {
    // Simulated server round-trip
    this.schedule(() => this._teams.update((current) => [...current, team]), 1000);
  }

  // Load teams from the server (simulated with a timeout)
  loadTeams(shouldFail: boolean): void {
    this.cancelLoad?.();
    this._status.set('loading');
    this.cancelLoad = this.schedule(() => {
      this.cancelLoad = undefined;
      this._status.set(shouldFail ? 'error' : 'loaded');
    }, 3000);
  }

  /**
   * Starts a timer and registers its teardown in the same place, so it can't outlive the service.
   * Returns a function that cancels the timer early.
   */
  private schedule(fn: () => void, ms: number): () => void {
    const id = setTimeout(() => {
      unregister();
      fn();
    }, ms);
    const unregister = this.destroyRef.onDestroy(() => clearTimeout(id));
    return () => {
      clearTimeout(id);
      unregister();
    };
  }
}
