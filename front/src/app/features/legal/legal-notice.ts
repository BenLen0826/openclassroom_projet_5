import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { BackLink } from '../../shared/components/back-link';

/**
 * Page « Mentions légales », publique. Les coordonnées de l'éditeur et de l'hébergeur sont à
 * compléter par ORION avant une ouverture au public (voir JUSTIFICATION_CHOIX_TECHNIQUES.md, §3.4).
 */
@Component({
  selector: 'app-legal-notice',
  imports: [BackLink, RouterLink],
  templateUrl: './legal-notice.html',
  styleUrl: './legal-page.scss',
})
export class LegalNotice {}
