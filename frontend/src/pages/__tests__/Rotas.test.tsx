import { act, render, screen, cleanup } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { afterEach, beforeEach, describe, expect, it, vi } from 'vitest';
import { AppRoutes } from '../../App';

/**
 * Teste de "fumaça" das rotas: abre cada endereço do site e confere
 * que a tela aparece (com menu e rodapé) sem quebrar.
 *
 * O fetch é um STUB que sempre falha, simulando o back-end fora do ar
 * (situação do site no Vercel enquanto a API não está hospedada).
 * Assim garantimos que as telas usam os dados de fallback e não ficam em branco.
 */

const rotasPublicas = [
  '/',
  '/vitrine',
  '/anuncios/1',
  '/eventos',
  '/sobre',
  '/institucional/sobre',
  '/institucional/agricultura',
  '/institucional/como-anunciar',
  '/como-anunciar',
  '/login',
  '/cadastro-loja',
];

const rotasProtegidas = [
  '/loja',
  '/loja/anuncios',
  '/loja/dados',
  '/admin',
  '/admin/lojas',
  '/admin/anuncios',
  '/admin/categorias',
  '/admin/eventos',
  '/admin/conteudos',
];

function abrir(rota: string) {
  return render(
    <MemoryRouter initialEntries={[rota]}>
      <AppRoutes />
    </MemoryRouter>
  );
}

beforeEach(() => {
  localStorage.clear();
  vi.spyOn(globalThis, 'fetch').mockRejectedValue(new Error('API fora do ar'));
  vi.spyOn(console, 'error').mockImplementation(() => {});
  vi.spyOn(console, 'warn').mockImplementation(() => {});
});

afterEach(() => {
  cleanup();
  vi.restoreAllMocks();
});

describe('Rotas públicas', () => {
  it.each(rotasPublicas)('abre %s sem erro', async (rota) => {
    const { container } = abrir(rota);
    // espera as chamadas à API (que falham) terminarem e a tela reagir ao erro
    await act(async () => {
      await new Promise((r) => setTimeout(r, 30));
    });
    // menu e rodapé sempre presentes = a página montou sem quebrar
    expect(container.querySelector('nav')).toBeInTheDocument();
    expect(container.querySelector('footer')).toBeInTheDocument();
    // a área principal não pode ficar vazia
    expect(container.querySelector('main')?.textContent?.trim().length).toBeGreaterThan(0);
  });
});

describe('Rotas protegidas', () => {
  it.each(rotasProtegidas)('%s manda para o login quando não há usuário logado', async (rota) => {
    abrir(rota);
    expect(await screen.findByRole('button', { name: /entrar/i })).toBeInTheDocument();
  });
});

describe('Rota inexistente', () => {
  it('mostra a página "não encontrada" em vez de tela em branco', () => {
    abrir('/pagina-que-nao-existe');
    expect(screen.getByText(/página não encontrada/i)).toBeInTheDocument();
  });
});
