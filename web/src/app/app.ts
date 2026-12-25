import { HttpClient } from '@angular/common/http';
import { Component, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';

interface Topic { id: number; name: string; }

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App {
  topics = toSignal(inject(HttpClient).get<Topic[]>('/api/topics'), {
    initialValue: [],
  });
}