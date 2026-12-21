import { TestBed } from '@angular/core/testing';
import { HttpClient, provideHttpClient, withInterceptors } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { authInterceptor } from 'src/app/core/interceptors/auth.interceptor';
import { TokenStorageService } from 'src/app/core/services/token-storage.service';

describe('authInterceptor', () => {
  let http: HttpClient;
  let httpMock: HttpTestingController;
  let tokenStorageMock: { obtenerToken: ReturnType<typeof vi.fn> };

  beforeEach(() => {
    tokenStorageMock = { obtenerToken: vi.fn() };
    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(withInterceptors([authInterceptor])),
        provideHttpClientTesting(),
        { provide: TokenStorageService, useValue: tokenStorageMock },
      ],
    });
    http = TestBed.inject(HttpClient);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpMock.verify());

  it('adjunta Authorization Bearer cuando existe JWT', () => {
    tokenStorageMock.obtenerToken.mockReturnValue('jwt-123');
    http.get('/api/clientes/all').subscribe();

    const req = httpMock.expectOne('/api/clientes/all');
    expect(req.request.headers.get('Authorization')).toBe('Bearer jwt-123');
    req.flush([]);
  });

  it('no adjunta Authorization en /api/auth/login', () => {
    tokenStorageMock.obtenerToken.mockReturnValue('jwt-123');
    http.post('/api/auth/login', { username: 'emp01', password: '123' }).subscribe();

    const req = httpMock.expectOne('/api/auth/login');
    expect(req.request.headers.has('Authorization')).toBe(false);
    req.flush({});
  });

  it('no adjunta Authorization cuando no hay token', () => {
    tokenStorageMock.obtenerToken.mockReturnValue(null);
    http.get('/api/productos/all').subscribe();

    const req = httpMock.expectOne('/api/productos/all');
    expect(req.request.headers.has('Authorization')).toBe(false);
    req.flush([]);
  });
});
