import { Component, input } from '@angular/core';
import type { Team } from './team.model';

@Component({
  selector: 'app-team-card',
  templateUrl: './team-card.html',
})
export class TeamCard {
  readonly team = input.required<Team>();
}
