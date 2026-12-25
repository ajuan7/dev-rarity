import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { App } from './app';

describe('App', () => {
  it('shows topics from the API', async () => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    const fixture = TestBed.createComponent(App);

    TestBed.inject(HttpTestingController)
      .expectOne('/api/topics')
      .flush([{ id: 1, name: 'Zig' }]);
    await fixture.whenStable();

    expect(fixture.nativeElement.textContent).toContain('Zig');
  });
});