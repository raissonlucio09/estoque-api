-- =========================================================
-- Sistema de Controle de Estoque - Modelagem MySQL Workbench
-- =========================================================

CREATE DATABASE IF NOT EXISTS estoque_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE estoque_db;

-- Tabela de produtos
CREATE TABLE IF NOT EXISTS produtos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(30) NOT NULL UNIQUE,
    nome VARCHAR(150) NOT NULL,
    descricao VARCHAR(500),
    categoria VARCHAR(60),
    quantidade INT NOT NULL DEFAULT 0,
    estoque_minimo INT NOT NULL DEFAULT 0,
    preco_unitario DECIMAL(10,2) NOT NULL,
    data_cadastro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_quantidade_nao_negativa CHECK (quantidade >= 0)
) ENGINE=InnoDB;

-- Tabela de movimentacoes (entradas e saidas)
CREATE TABLE IF NOT EXISTS movimentacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    produto_id BIGINT NOT NULL,
    tipo ENUM('ENTRADA', 'SAIDA') NOT NULL,
    quantidade INT NOT NULL,
    saldo_anterior INT NOT NULL,
    saldo_atual INT NOT NULL,
    observacao VARCHAR(255),
    data_movimentacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_movimentacao_produto FOREIGN KEY (produto_id)
        REFERENCES produtos(id) ON DELETE CASCADE,
    CONSTRAINT chk_quantidade_movimentacao_positiva CHECK (quantidade > 0)
) ENGINE=InnoDB;

CREATE INDEX idx_movimentacoes_produto ON movimentacoes(produto_id);
CREATE INDEX idx_movimentacoes_data ON movimentacoes(data_movimentacao);

-- =========================================================
-- Dados de exemplo
-- =========================================================
INSERT INTO produtos (codigo, nome, descricao, categoria, quantidade, estoque_minimo, preco_unitario) VALUES
('PRD001', 'Teclado Mecanico ABNT2', 'Teclado mecanico com switches azuis', 'Perifericos', 25, 10, 189.90),
('PRD002', 'Mouse Optico USB', 'Mouse optico 1600 DPI', 'Perifericos', 8, 15, 39.90),
('PRD003', 'Monitor 24" Full HD', 'Monitor LED IPS 24 polegadas', 'Monitores', 12, 5, 749.00),
('PRD004', 'Cabo HDMI 2m', 'Cabo HDMI 2.0, 2 metros', 'Acessorios', 3, 20, 24.90);

INSERT INTO movimentacoes (produto_id, tipo, quantidade, saldo_anterior, saldo_atual, observacao) VALUES
(1, 'ENTRADA', 25, 0, 25, 'Estoque inicial'),
(2, 'ENTRADA', 20, 0, 20, 'Estoque inicial'),
(2, 'SAIDA', 12, 20, 8, 'Venda balcao'),
(3, 'ENTRADA', 12, 0, 12, 'Estoque inicial'),
(4, 'ENTRADA', 30, 0, 30, 'Estoque inicial'),
(4, 'SAIDA', 27, 30, 3, 'Venda para revenda');

-- =========================================================
-- Consultas de exemplo (modelagem/consultas usadas no projeto)
-- =========================================================

-- Produtos que atingiram o estoque minimo (alerta)
SELECT codigo, nome, quantidade, estoque_minimo
FROM produtos
WHERE quantidade <= estoque_minimo;

-- Valor total do estoque por categoria
SELECT categoria, SUM(quantidade * preco_unitario) AS valor_total_estoque
FROM produtos
GROUP BY categoria
ORDER BY valor_total_estoque DESC;

-- Historico de movimentacoes de um produto, com nome do produto (JOIN)
SELECT p.nome, m.tipo, m.quantidade, m.saldo_anterior, m.saldo_atual, m.data_movimentacao
FROM movimentacoes m
JOIN produtos p ON p.id = m.produto_id
WHERE p.codigo = 'PRD002'
ORDER BY m.data_movimentacao DESC;

-- Total de saidas por produto (ex.: relatorio de consumo)
SELECT p.nome, SUM(m.quantidade) AS total_saidas
FROM movimentacoes m
JOIN produtos p ON p.id = m.produto_id
WHERE m.tipo = 'SAIDA'
GROUP BY p.nome
ORDER BY total_saidas DESC;
