-- =====================================================
-- Banco de dados: lojaMusica (MySQL 8.0.16+)
-- =====================================================

CREATE DATABASE IF NOT EXISTS lojaMusica
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE lojaMusica;

-- -----------------------------------------------------
-- Usuario
-- senha: guardar o HASH (SHA-256 em hexadecimal = 64 caracteres)
-- cpf: somente números (11 dígitos), normalizar no Java
-- -----------------------------------------------------
CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(64) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL,

    CONSTRAINT chk_usuario_cpf
        CHECK (cpf REGEXP '^[0-9]{11}$')
) ENGINE = InnoDB;

-- -----------------------------------------------------
-- Luthier
-- -----------------------------------------------------
CREATE TABLE luthier (
    id_luthier INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE,
    especialidade VARCHAR(30) NOT NULL,
    anos_experiencia INT NOT NULL DEFAULT 0,
    status VARCHAR(30) NOT NULL DEFAULT 'DISPONIVEL',

    CONSTRAINT chk_luthier_cpf
        CHECK (cpf REGEXP '^[0-9]{11}$'),
    CONSTRAINT chk_luthier_experiencia
        CHECK (anos_experiencia >= 0),
    CONSTRAINT chk_luthier_especialidade
        CHECK (especialidade IN ('VIOLAO', 'GUITARRA', 'CONTRABAIXO', 'BATERIA')),
    CONSTRAINT chk_luthier_status
        CHECK (status IN ('DISPONIVEL', 'OCUPADO', 'AFASTADO'))
) ENGINE = InnoDB;

-- -----------------------------------------------------
-- Instrumento (tabela-mãe)
-- -----------------------------------------------------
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
        CHECK (tipo_instrumento IN ('VIOLAO', 'GUITARRA', 'CONTRABAIXO', 'BATERIA'))
) ENGINE = InnoDB;

-- -----------------------------------------------------
-- Subclasses de Instrumento
-- -----------------------------------------------------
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
    numero_trastes INT NOT NULL,

    CONSTRAINT chk_contrabaixo_cordas
        CHECK (numero_cordas > 0),
    CONSTRAINT chk_contrabaixo_trastes
        CHECK (numero_trastes > 0),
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

-- -----------------------------------------------------
-- Compra, Pagamento e Item da compra
-- -----------------------------------------------------
CREATE TABLE compra (
    id_compra INT AUTO_INCREMENT PRIMARY KEY,
    fk_usuario INT NOT NULL,
    data_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    valor_total DECIMAL(10,2) NOT NULL DEFAULT 0.00,

    CONSTRAINT chk_compra_valor
        CHECK (valor_total >= 0),
    CONSTRAINT fk_compra_usuario
        FOREIGN KEY (fk_usuario)
        REFERENCES usuario(id_usuario)
) ENGINE = InnoDB;

CREATE TABLE pagamento (
    id_pagamento INT AUTO_INCREMENT PRIMARY KEY,
    fk_compra INT NOT NULL UNIQUE,
    tipo VARCHAR(45) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    status_pagamento VARCHAR(45) NOT NULL DEFAULT 'PENDENTE',

    CONSTRAINT chk_pagamento_valor
        CHECK (valor >= 0),
    CONSTRAINT chk_pagamento_tipo
        CHECK (tipo IN ('PIX', 'CARTAO_CREDITO', 'CARTAO_DEBITO', 'BOLETO')),
    CONSTRAINT chk_pagamento_status
        CHECK (status_pagamento IN ('PENDENTE', 'APROVADO', 'RECUSADO', 'ESTORNADO')),
    CONSTRAINT fk_pagamento_compra
        FOREIGN KEY (fk_compra)
        REFERENCES compra(id_compra)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE = InnoDB;

CREATE TABLE item_compra (
    id_item_compra INT AUTO_INCREMENT PRIMARY KEY,
    fk_instrumento INT NOT NULL,
    fk_compra INT NOT NULL,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,

    CONSTRAINT uq_item_compra_instrumento
        UNIQUE (fk_compra, fk_instrumento),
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

-- -----------------------------------------------------
-- Chamado (agendamento com luthier)
-- Um luthier não pode ter dois chamados no mesmo horário.
-- (NULL em data_agendamento não conflita: chamado ainda sem horário)
-- -----------------------------------------------------
CREATE TABLE chamado (
    id_chamado INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    tipo_servico VARCHAR(45) NOT NULL,
    data_emissao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_agendamento DATETIME,
    status VARCHAR(45) NOT NULL DEFAULT 'ABERTO',
    valor DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    instrumento_cliente VARCHAR(100),
    fk_usuario INT NOT NULL,
    fk_instrumento INT,
    fk_luthier INT,

    CONSTRAINT uq_chamado_luthier_horario
        UNIQUE (fk_luthier, data_agendamento),
    CONSTRAINT chk_chamado_valor
        CHECK (valor >= 0),
    CONSTRAINT chk_chamado_tipo_servico
        CHECK (tipo_servico IN ('TROCA_CORDAS', 'MANUTENCAO', 'AVALIACAO', 'REGULAGEM')),
    CONSTRAINT chk_chamado_status
        CHECK (status IN ('ABERTO', 'AGENDADO', 'EM_ANDAMENTO', 'CONCLUIDO', 'CANCELADO')),
    CONSTRAINT chk_chamado_instrumento_informado
        CHECK (fk_instrumento IS NOT NULL OR instrumento_cliente IS NOT NULL),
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
