CREATE TABLE estacao (
 id UUID PRIMARY KEY, sigla VARCHAR(50) NOT NULL UNIQUE, nome VARCHAR(180) NOT NULL,
 tipo VARCHAR(30) NOT NULL CHECK (tipo IN ('AUTOMATICA','CONVENCIONAL','RADAR_METEOROLOGICO','BOIA_OCEANOGRAFICA')),
 capacidade INTEGER NOT NULL CHECK (capacidade > 0), latitude NUMERIC(9,6) NOT NULL CHECK(latitude BETWEEN -90 AND 90), longitude NUMERIC(9,6) NOT NULL CHECK(longitude BETWEEN -180 AND 180),
 rede_id UUID NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'DISPONIVEL' CHECK(status IN ('DISPONIVEL','INDISPONIVEL','INATIVA','MANUTENCAO')),
 descricao TEXT, criado_em TIMESTAMPTZ NOT NULL DEFAULT now(), atualizado_em TIMESTAMPTZ NOT NULL DEFAULT now(), motivo_inativacao TEXT);
CREATE TABLE historico_estacao(id UUID PRIMARY KEY, estacao_id UUID NOT NULL, evento VARCHAR(30) NOT NULL, descricao TEXT, ocorrido_em TIMESTAMPTZ NOT NULL DEFAULT now());
CREATE INDEX idx_estacao_rede ON estacao(rede_id); CREATE INDEX idx_hist_estacao ON historico_estacao(estacao_id);
