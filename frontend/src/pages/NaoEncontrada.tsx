import React from 'react';
import { Link } from 'react-router-dom';
import { SearchX } from 'lucide-react';

/**
 * Página exibida quando o endereço digitado não corresponde a nenhuma rota do site.
 */
export const NaoEncontrada: React.FC = () => {
  return (
    <div className="max-w-2xl mx-auto py-16 px-4 text-center space-y-4">
      <SearchX className="w-12 h-12 text-emerald-600 mx-auto" aria-hidden="true" />
      <h2 className="text-xl font-bold text-slate-800">Página não encontrada</h2>
      <p className="text-slate-500 text-sm">
        O endereço que você tentou abrir não existe ou foi alterado.
      </p>
      <div className="flex flex-wrap justify-center gap-3">
        <Link
          to="/"
          className="inline-flex items-center gap-2 bg-emerald-600 text-white px-4 py-2 rounded-lg text-sm font-semibold hover:bg-emerald-700"
        >
          Voltar para o início
        </Link>
        <Link
          to="/vitrine"
          className="inline-flex items-center gap-2 border border-emerald-600 text-emerald-700 px-4 py-2 rounded-lg text-sm font-semibold hover:bg-emerald-50"
        >
          Ver a vitrine
        </Link>
      </div>
    </div>
  );
};

export default NaoEncontrada;
