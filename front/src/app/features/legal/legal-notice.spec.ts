import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { LegalNotice } from './legal-notice';

describe('LegalNotice', () => {
  async function render(): Promise<HTMLElement> {
    TestBed.configureTestingModule({ imports: [LegalNotice], providers: [provideRouter([])] });
    const fixture = TestBed.createComponent(LegalNotice);
    await fixture.whenStable();
    return fixture.nativeElement as HTMLElement;
  }

  it('has a title and a back link to the home page', async () => {
    const page = await render();

    expect(page.querySelector('h1')?.textContent?.trim()).toBe('Mentions légales');
    expect(page.querySelector('a[aria-label="Retour"]')?.getAttribute('href')).toBe('/');
  });

  it('names the publisher and the host, and links to the privacy policy', async () => {
    const page = await render();

    const sections = [...page.querySelectorAll('h2')].map((h) => h.textContent?.trim());
    expect(sections).toEqual(['Éditeur', 'Hébergement', 'Données personnelles', 'Contact']);
    expect(page.querySelector('a[href="/privacy-policy"]')).not.toBeNull();
  });
});
