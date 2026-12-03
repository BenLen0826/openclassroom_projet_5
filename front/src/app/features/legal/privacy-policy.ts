import { Component } from '@angular/core';
import { BackLink } from '../../shared/components/back-link';

/**
 * Page « Politique de confidentialité », publique : les informations dues aux utilisateurs
 * (article 13 du RGPD), reprises du tableau du §3.4 de JUSTIFICATION_CHOIX_TECHNIQUES.md.
 */
@Component({
  selector: 'app-privacy-policy',
  imports: [BackLink],
  templateUrl: './privacy-policy.html',
  styleUrl: './legal-page.scss',
})
export class PrivacyPolicy {}
