import { render, screen, waitFor } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { describe, it, expect, vi, beforeEach } from 'vitest';
import { AnunciosRelacionados } from '../AnunciosRelacionados';
import { Anuncio, PaginaAnuncios } from '../../types';

// A API é substituída por um MOCK; cada teste define a resposta (STUB)
vi.mock('../../services/api', () => ({
  api: { buscar: vi.fn() },
}));
import { api } from '../../services/api';

function anuncio(id: number, titulo: string, nomeCategoria = 'Alimentação'): Anuncio {
  return {
    id,
    titulo,
    nomeLoja: 'Loja da Enseada',
    nomeCategoria,
    bairro: 'Gaibu',
    preco: 10,
    destaque: false,
  } as Anuncio;
}

function pagina(lista: Anuncio[]): PaginaAnuncios {
  return { content: lista, totalPages: 1, totalElements: lista.length, number: 0 } as PaginaAnuncios;
}

function renderizar(atual: Anuncio) {
  return render(
    <MemoryRouter>
      <AnunciosRelacionados anuncioAtual={atual} />
    </MemoryRouter>
  );
}

beforeEach(() => {
  vi.mocked(api.buscar).mockReset();
});

describe('AnunciosRelacionados', () => {
  it('mostra outros anúncios da mesma categoria, sem repetir o anúncio aberto', async () => {
    const atual = anuncio(1, 'Tapioca de Queijo');
    vi.mocked(api.buscar).mockResolvedValue(
      pagina([atual, anuncio(2, 'Bolo de Rolo'), anuncio(3, 'Cuscuz com Carne de Sol')])
    );

    renderizar(atual);

    expect(await screen.findByText('Você também pode gostar')).toBeInTheDocument();
    expect(screen.getByText('Bolo de Rolo')).toBeInTheDocument();
    expect(screen.getByText('Cuscuz com Carne de Sol')).toBeInTheDocument();
    expect(screen.queryByText('Tapioca de Queijo')).not.toBeInTheDocument();
    expect(api.buscar).toHaveBeenCalledWith({ categoria: 'Alimentação', tamanho: 5 });
  });

  it('usa anúncios recentes da vitrine quando a categoria não tem outros itens', async () => {
    const atual = anuncio(1, 'Luminária de Conchas', 'Artesanato');
    vi.mocked(api.buscar)
      .mockResolvedValueOnce(pagina([atual]))
      .mockResolvedValueOnce(pagina([anuncio(7, 'Mel de Abelhas Nativas', 'Agroecologia')]));

    renderizar(atual);

    expect(await screen.findByText('Mel de Abelhas Nativas')).toBeInTheDocument();
    expect(screen.getByText('Outros anúncios da nossa comunidade.')).toBeInTheDocument();
  });

  it('não mostra a seção quando a API está fora do ar', async () => {
    vi.mocked(api.buscar).mockRejectedValue(new Error('API fora do ar'));

    const { container } = renderizar(anuncio(1, 'Tapioca de Queijo'));

    await waitFor(() => expect(api.buscar).toHaveBeenCalled());
    expect(container).toBeEmptyDOMElement();
  });
});
