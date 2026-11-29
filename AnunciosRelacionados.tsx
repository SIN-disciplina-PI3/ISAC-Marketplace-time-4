import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { Sparkles, ArrowRight } from 'lucide-react';
import { CardAnuncio } from './CardAnuncio';
import { Anuncio } from '../types';
import { api } from '../services/api';

interface AnunciosRelacionadosProps {
  /** Anúncio que está aberto na tela (ele não aparece na lista de sugestões) */
  anuncioAtual: Anuncio;
  /** Quantos anúncios sugerir (padrão: 4) */
  limite?: number;
}

/**
 * Seção "Você também pode gostar": mostra outros anúncios da mesma categoria
 * do anúncio aberto. Se a categoria não tiver outros itens, mostra anúncios
 * recentes da vitrine. Se a API estiver fora do ar, a seção simplesmente não aparece.
 */
export const AnunciosRelacionados: React.FC<AnunciosRelacionadosProps> = ({ anuncioAtual, limite = 4 }) => {
  const [sugestoes, setSugestoes] = useState<Anuncio[]>([]);
  const [mesmaCategoria, setMesmaCategoria] = useState(true);

  const categoria = anuncioAtual.nomeCategoria || anuncioAtual.categoria || '';

  useEffect(() => {
    let ativo = true;

    async function carregar() {
      try {
        // 1º: outros anúncios da mesma categoria
        let lista: Anuncio[] = [];
        if (categoria) {
          const pagina = await api.buscar({ categoria, tamanho: limite + 1 });
          lista = (pagina.content || []).filter((a) => a.id !== anuncioAtual.id);
        }

        // 2º: se não houver, anúncios recentes da vitrine
        let daMesmaCategoria = true;
        if (lista.length === 0) {
          const pagina = await api.buscar({ tamanho: limite + 1 });
          lista = (pagina.content || []).filter((a) => a.id !== anuncioAtual.id);
          daMesmaCategoria = false;
        }

        if (ativo) {
          setSugestoes(lista.slice(0, limite));
          setMesmaCategoria(daMesmaCategoria);
        }
      } catch {
        // Sem API, a seção não aparece (a tela do anúncio continua funcionando)
        if (ativo) setSugestoes([]);
      }
    }

    carregar();
    return () => {
      ativo = false;
    };
  }, [anuncioAtual.id, categoria, limite]);

  if (sugestoes.length === 0) return null;

  return (
    <section aria-labelledby="titulo-relacionados" className="space-y-4">
      <div className="flex flex-wrap items-end justify-between gap-2">
        <div>
          <h2 id="titulo-relacionados" className="text-xl font-extrabold text-slate-900 flex items-center gap-2">
            <Sparkles className="w-5 h-5 text-amber-500" />
            Você também pode gostar
          </h2>
          <p className="text-sm text-slate-500">
            {mesmaCategoria && categoria
              ? `Mais opções em ${categoria} na nossa comunidade.`
              : 'Outros anúncios da nossa comunidade.'}
          </p>
        </div>
        <Link
          to={mesmaCategoria && categoria ? `/vitrine?categoria=${encodeURIComponent(categoria)}` : '/vitrine'}
          className="inline-flex items-center gap-1 text-sm font-semibold text-emerald-700 hover:text-emerald-800"
        >
          Ver mais na vitrine <ArrowRight className="w-4 h-4" />
        </Link>
      </div>

      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
        {sugestoes.map((anuncio) => (
          <CardAnuncio key={anuncio.id} anuncio={anuncio} />
        ))}
      </div>
    </section>
  );
};

export default AnunciosRelacionados;
