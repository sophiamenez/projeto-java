
-- =====================================================
-- PROJETO: MUSICSTORE
-- BANCO DE DADOS: MySQL
-- =====================================================

CREATE DATABASE IF NOT EXISTS lojaMusica
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE lojaMusica;

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL
) ENGINE = InnoDB;

CREATE TABLE pagamento (
    id_pagamento INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(45) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    status_pagamento VARCHAR(45) NOT NULL,

    CONSTRAINT chk_pagamento_valor
        CHECK (valor >= 0)
) ENGINE = InnoDB;

CREATE TABLE luthier (
    id_luthier INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    especialidade VARCHAR(100) NOT NULL,
    anos_experiencia INT NOT NULL DEFAULT 0,
    status VARCHAR(30) NOT NULL DEFAULT 'DISPONIVEL',

    CONSTRAINT chk_luthier_experiencia
        CHECK (anos_experiencia >= 0)
) ENGINE = InnoDB;

CREATE TABLE instrumento (
    id_instrumento INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    marca VARCHAR(60) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    qtd_estoque INT NOT NULL DEFAULT 0,
    tipo_instrumento VARCHAR(30) NOT NULL,

    CONSTRAINT chk_instrumento_preco
        CHECK (preco >= 0),

    CONSTRAINT chk_instrumento_estoque
        CHECK (qtd_estoque >= 0),

    CONSTRAINT chk_tipo_instrumento
        CHECK (tipo_instrumento IN (
            'VIOLAO',
            'GUITARRA',
            'CONTRABAIXO',
            'BATERIA'
        ))
) ENGINE = InnoDB;

CREATE TABLE violao (
    fk_instrumento INT PRIMARY KEY,
    tipo_corda VARCHAR(45) NOT NULL,
    numero_cordas INT NOT NULL,
    tipo_corpo VARCHAR(45) NOT NULL,
    eletroacustico BOOLEAN NOT NULL,

    CONSTRAINT chk_violao_cordas
        CHECK (numero_cordas > 0),

    CONSTRAINT fk_violao_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE guitarra (
    fk_instrumento INT PRIMARY KEY,
    tipo_captador VARCHAR(45) NOT NULL,
    configuracao_captador VARCHAR(45) NOT NULL,
    numero_cordas INT NOT NULL,
    tipo_ponte VARCHAR(45) NOT NULL,

    CONSTRAINT chk_guitarra_cordas
        CHECK (numero_cordas > 0),

    CONSTRAINT fk_guitarra_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE contrabaixo (
    fk_instrumento INT PRIMARY KEY,
    numero_cordas INT NOT NULL,
    tipo_captador VARCHAR(45) NOT NULL,
    configuracao_captador VARCHAR(45) NOT NULL,
    tipo_circuito VARCHAR(45) NOT NULL,
    numero_de_trastes INT NOT NULL,

    CONSTRAINT chk_contrabaixo_cordas
        CHECK (numero_cordas > 0),

    CONSTRAINT chk_contrabaixo_trastes
        CHECK (numero_de_trastes > 0),

    CONSTRAINT fk_contrabaixo_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE bateria (
    fk_instrumento INT PRIMARY KEY,
    tipo_bateria VARCHAR(45) NOT NULL,
    numero_pecas INT NOT NULL,
    material_casco VARCHAR(45),
    tipo_pratos VARCHAR(45),

    CONSTRAINT chk_bateria_pecas
        CHECK (numero_pecas > 0),

    CONSTRAINT fk_bateria_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE compra (
    id_compra INT AUTO_INCREMENT PRIMARY KEY,
    fk_usuario INT NOT NULL,
    data_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    valor_total DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    fk_pagamento INT UNIQUE,

    CONSTRAINT chk_compra_valor
        CHECK (valor_total >= 0),

    CONSTRAINT fk_compra_usuario
        FOREIGN KEY (fk_usuario)
        REFERENCES usuario(id_usuario),

    CONSTRAINT fk_compra_pagamento
        FOREIGN KEY (fk_pagamento)
        REFERENCES pagamento(id_pagamento)
        ON DELETE SET NULL
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE item_compra (
    id_item_compra INT AUTO_INCREMENT PRIMARY KEY,
    fk_instrumento INT NOT NULL,
    fk_compra INT NOT NULL,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_item_quantidade
        CHECK (quantidade > 0),

    CONSTRAINT chk_item_preco
        CHECK (preco_unitario >= 0),

    CONSTRAINT fk_item_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento),

    CONSTRAINT fk_item_compra
        FOREIGN KEY (fk_compra)
        REFERENCES compra(id_compra)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE chamado (
    id_chamado INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    tipo_servico VARCHAR(45) NOT NULL,
    data_emissao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_agendamento DATETIME,
    status VARCHAR(45) NOT NULL DEFAULT 'ABERTO',
    fk_usuario INT NOT NULL,
    fk_instrumento INT NOT NULL,
    fk_luthier INT,

    CONSTRAINT fk_chamado_usuario
        FOREIGN KEY (fk_usuario)
        REFERENCES usuario(id_usuario),

    CONSTRAINT fk_chamado_instrumento
        FOREIGN KEY (fk_instrumento)
        REFERENCES instrumento(id_instrumento),

    CONSTRAINT fk_chamado_luthier
        FOREIGN KEY (fk_luthier)
        REFERENCES luthier(id_luthier)
        ON DELETE SET NULL
        ON UPDATE CASCADE
) ENGINE = InnoDB;
