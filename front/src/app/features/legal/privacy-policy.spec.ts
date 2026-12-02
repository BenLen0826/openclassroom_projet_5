import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { PrivacyPolicy } from './privacy-policy';

describe('PrivacyPolicy', () => {
  async function render(): Promise<HTMLElement> {
    TestBed.configureTestingModule({ imports: [PrivacyPolicy], providers: [provideRouter([])] });
    const fixture = TestBed.createComponent(PrivacyPolicy);
    await fixture.whenStable();
    return fixture.nativeElement as HTMLElement;
  }

  it('has a title and a back link to the home page', async () => {
    const page = await render();

    expect(page.querySelector('h1')?.textContent?.trim()).toBe('Politique de confidentialité');
    expect(page.querySelector('a[aria-label="Retour"]')?.getAttribute('href')).toBe('/');
  });

  it('gives the information required by the GDPR', async () => {
    const page = await render();

    const sections = [...page.querySelectorAll('h2')].map((h) => h.textContent?.trim());
    expect(sections).toEqual([
      'Responsable du traitement',
      'Données collectées',
      'Finalité et base légale',
      'Destinataires',
      'Stockage dans le navigateur',
      'Durée de conservation',
      'Sécurité',
      'Vos droits',
    ]);
  });

  it('explains that only the login token is stored in the browser, without tracking', async () => {
    const page = await render();

    expect(page.textContent).toContain('localStorage');
    expect(page.textContent).toContain("Aucun cookie publicitaire ni outil de mesure d'audience");
  });
});
