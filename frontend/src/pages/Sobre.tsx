import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import {
  ArrowLeft,
  ExternalLink,
  GraduationCap,
  Trees,
  Users,
  Landmark,
  MapPin,
  Heart,
  ShieldCheck,
  Compass,
  Globe,
  FileText
} from 'lucide-react';
import { api } from '../services/api';
import { Conteudo } from '../types';
import { TextoFormatado } from '../components/TextoFormatado';

export const Sobre: React.FC = () => {
  const [conteudo, setConteudo] = useState<Conteudo | null>(null);

  useEffect(() => {
    api.obterConteudo('sobre')
      .then((data) => setConteudo(data))
      .catch((err) => console.warn('Conteúdo dinâmico sobre não carregado:', err));
  }, []);

  const pilares = [
    {
      titulo: 'Educação Ambiental',
      descricao:
        'Inspirar novas gerações a cuidar da natureza, despertando a consciência ambiental na comunidade do Cabo de Santo Agostinho.',
      icone: <GraduationCap className="w-8 h-8 text-emerald-600" />,
      bgCor: 'bg-emerald-50 text-emerald-900 border-emerald-100',
    },
    {
      titulo: 'Projetos de Reflorestamento',
      descricao:
        'Reconstruir a Mata Atlântica com a participação da comunidade, plantando árvores nativas, como na 1ª Ação Ambiental do Setor IV de Enseada dos Corais.',
      icone: <Trees className="w-8 h-8 text-green-600" />,
      bgCor: 'bg-green-50 text-green-900 border-green-100',
    },
    {
      titulo: 'Inclusão Social',
      descricao:
        'Promover oportunidades, dignidade e participação das pessoas nas causas ambientais, com ações nos bairros como o Vet nos Bairros em Enseada dos Corais.',
      icone: <Users className="w-8 h-8 text-sky-600" />,
      bgCor: 'bg-sky-50 text-sky-900 border-sky-100',
    },
    {
      titulo: 'Defesa de Políticas Públicas',
      descricao:
        'Fortalecer políticas que protejam a terra, a água e as pessoas do Cabo, com participação em espaços como o Comitê Comunitário da RNEST.',
      icone: <Landmark className="w-8 h-8 text-amber-600" />,
      bgCor: 'bg-amber-50 text-amber-900 border-amber-100',
    },
  ];

  return (
    <div className="min-h-screen bg-slate-50 pb-20">
      {/* Hero Banner com Imagem de Enseada dos Corais / Cabo de Santo Agostinho */}
      <section className="relative bg-slate-900 text-white overflow-hidden">
        <div className="absolute inset-0 z-0">
          <img
            src="https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1600&q=80"
            alt="Litoral da Enseada dos Corais e Cabo de Santo Agostinho"
            className="w-full h-full object-cover opacity-35"
          />
          <div className="absolute inset-0 bg-gradient-to-t from-slate-950 via-slate-950/60 to-transparent" />
        </div>

        <div className="relative z-10 max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-20 sm:py-28">
          <Link
            to="/"
            className="inline-flex items-center gap-2 text-sm text-emerald-300 hover:text-white transition mb-6"
          >
            <ArrowLeft className="w-4 h-4" /> Voltar ao Início
          </Link>

          <div className="max-w-3xl space-y-4">
            <span className="inline-flex items-center gap-1.5 bg-emerald-500/20 text-emerald-300 border border-emerald-400/30 text-xs font-bold uppercase tracking-wider px-3.5 py-1.5 rounded-full backdrop-blur-sm">
              <Compass className="w-3.5 h-3.5" /> Instituto Socioambiental
            </span>
            <h1 className="text-3xl sm:text-5xl font-extrabold tracking-tight text-white leading-tight">
              Instituto Social e Ambiental do Cabo (ISAC)
            </h1>
            <p className="text-lg sm:text-xl text-slate-200 leading-relaxed font-light">
              Organização sem fins lucrativos que atua na defesa do meio ambiente e na promoção de direitos sociais no Cabo de Santo Agostinho (PE).
            </p>

            <div className="pt-4 flex flex-wrap gap-4 items-center">
              <a
                href="https://www.isac-instituto.org.br/"
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex items-center gap-2.5 bg-emerald-600 hover:bg-emerald-500 text-white font-bold px-6 py-3.5 rounded-xl shadow-lg shadow-emerald-950/40 transition active:scale-95 text-sm sm:text-base"
              >
                Conheça o site oficial do Instituto
                <ExternalLink className="w-4 h-4" />
              </a>

              <Link
                to="/vitrine"
                className="inline-flex items-center gap-2 bg-white/10 hover:bg-white/20 text-white font-semibold px-5 py-3.5 rounded-xl backdrop-blur-sm border border-white/20 transition text-sm sm:text-base"
              >
                Explorar Vitrine Comunitária
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* Conteúdo Institucional e Missão */}
      <main className="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 -mt-8 relative z-20 space-y-12">
        {/* Bloco de Missão e Visão */}
        <div className="bg-white rounded-2xl shadow-sm border border-slate-200 p-8 sm:p-12 space-y-6">
          <div className="flex items-center gap-2 text-emerald-700 text-xs font-bold uppercase tracking-wider">
            <ShieldCheck className="w-4 h-4" />
            Nossa História & Propósito
          </div>

          <h2 className="text-2xl sm:text-3xl font-bold text-slate-900">
            Compromisso vivo com as pessoas e a natureza de Pernambuco
          </h2>

          {conteudo?.corpoMarkdown ? (
            <TextoFormatado texto={conteudo.corpoMarkdown} className="text-base sm:text-lg" />
          ) : (
            <div className="space-y-4 text-slate-700 leading-relaxed text-base sm:text-lg">
              <p>
                O <strong>ISAC (Instituto Social e Ambiental do Cabo)</strong> é uma organização sem fins lucrativos que atua na <strong>defesa do meio ambiente</strong> e na <strong>promoção de direitos sociais</strong>, com foco em sustentabilidade, educação ambiental e cidadania ativa no <strong>Cabo de Santo Agostinho (PE)</strong>. A sede fica no Setor IV de <strong>Enseada dos Corais</strong>.
              </p>
              <p>
                O <strong>ISAC Marketplace</strong> nasce para somar a esse trabalho: uma vitrine comunitária, no site e no WhatsApp, que dá visibilidade a quem produz e vende na região e aproxima esses vendedores dos moradores e visitantes.</p>
            </div>
          )}
        </div>

        {/* 4 Cards de Pilares de Atuação */}
        <section className="space-y-6">
          <div className="text-center max-w-2xl mx-auto space-y-2">
            <h2 className="text-2xl sm:text-3xl font-extrabold text-slate-900">
              Pilares de Atuação do ISAC
            </h2>
            <p className="text-sm sm:text-base text-slate-600">
              Ações concretas e continuadas que constroem um futuro mais sustentável para nossa região.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
            {pilares.map((pilar, idx) => (
              <div
                key={idx}
                className="bg-white rounded-2xl border border-slate-200 p-8 shadow-sm hover:shadow-md transition duration-200 flex flex-col justify-between space-y-4 group"
              >
                <div className="space-y-3">
                  <div className={`w-14 h-14 rounded-xl border flex items-center justify-center ${pilar.bgCor}`}>
                    {pilar.icone}
                  </div>
                  <h3 className="text-xl font-bold text-slate-900 group-hover:text-emerald-700 transition">
                    {pilar.titulo}
                  </h3>
                  <p className="text-sm sm:text-base text-slate-600 leading-relaxed">
                    {pilar.descricao}
                  </p>
                </div>
              </div>
            ))}
          </div>
        </section>

        {/* Card Destaque: Endereço Oficial e Contato */}
        <section className="bg-gradient-to-br from-emerald-900 via-slate-900 to-sky-950 text-white rounded-3xl p-8 sm:p-12 shadow-xl border border-emerald-800/40 relative overflow-hidden">
          <div className="relative z-10 grid grid-cols-1 lg:grid-cols-2 gap-8 items-center">
            <div className="space-y-4">
              <span className="inline-flex items-center gap-1.5 bg-emerald-500/20 text-emerald-300 text-xs font-bold uppercase tracking-wider px-3 py-1 rounded-full border border-emerald-500/30">
                <MapPin className="w-3.5 h-3.5" /> Sede Oficial
              </span>
              <h3 className="text-2xl sm:text-3xl font-extrabold text-white">
                Venha nos visitar em Enseada dos Corais
              </h3>
              <p className="text-slate-300 text-sm sm:text-base leading-relaxed">
                Nossa sede comunitária está de portas abertas para receber voluntários, moradores e parceiros que queiram somar esforços com as iniciativas socioambientais do Instituto.
              </p>

              <div className="pt-2 space-y-2 text-sm text-slate-200">
                <div className="flex items-start gap-3">
                  <MapPin className="w-5 h-5 text-emerald-400 flex-shrink-0 mt-0.5" />
                  <span className="font-medium">
                    Rua VT 2 (Av. das Sereias), 135 - Setor IV, Enseada dos Corais, Cabo de Santo Agostinho/PE - CEP 54590-000
                  </span>
                </div>
                <div className="flex items-center gap-3">
                  <Globe className="w-5 h-5 text-emerald-400 flex-shrink-0" />
                  <span>isac-instituto.org.br</span>
                </div>
                <div className="flex items-center gap-3">
                  <FileText className="w-5 h-5 text-emerald-400 flex-shrink-0" />
                  <span>CNPJ 52.857.013/0001-85</span>
                </div>
              </div>
            </div>

            <div className="flex flex-col sm:flex-row lg:flex-col gap-4 justify-center items-stretch lg:items-end">
              <a
                href="https://www.isac-instituto.org.br/"
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex items-center justify-center gap-2 bg-emerald-500 hover:bg-emerald-400 text-slate-950 font-bold px-6 py-4 rounded-xl shadow-lg transition active:scale-95 text-center"
              >
                Conheça o site oficial do Instituto
                <ExternalLink className="w-4 h-4" />
              </a>

              <a
                href="https://www.isac-instituto.org.br/blog/"
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex items-center justify-center gap-2 bg-white/10 hover:bg-white/20 text-white font-semibold px-6 py-3.5 rounded-xl border border-white/20 transition text-center"
              >
                Ver notícias e ações do ISAC
                <ExternalLink className="w-4 h-4" />
              </a>
            </div>
          </div>
        </section>
      </main>
    </div>
  );
};

export default Sobre;
