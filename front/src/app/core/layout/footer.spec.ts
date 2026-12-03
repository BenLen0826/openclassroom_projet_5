import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { Footer } from './footer';

describe('Footer', () => {
  it('links to the legal notice and the privacy policy', async () => {
    // Arrange
    TestBed.configureTestingModule({ imports: [Footer], providers: [provideRouter([])] });
    const fixture = TestBed.createComponent(Footer);

    // Act
    await fixture.whenStable();

    // Assert
    const links = [...(fixture.nativeElement as HTMLElement).querySelectorAll('footer a')];
    expect(links.map((a) => [a.textContent?.trim(), a.getAttribute('href')])).toEqual([
      ['Mentions légales', '/legal-notice'],
      ['Politique de confidentialité', '/privacy-policy'],
    ]);
  });
});
