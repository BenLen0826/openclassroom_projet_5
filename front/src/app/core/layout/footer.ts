import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

/**
 * Pied de page présent sur toutes les pages : liens vers les mentions légales et la politique
 * de confidentialité, accessibles avec ou sans connexion (absents des maquettes, voir §3.4).
 */
@Component({
  selector: 'app-footer',
  imports: [RouterLink],
  templateUrl: './footer.html',
  styleUrl: './footer.scss',
})
export class Footer {}
