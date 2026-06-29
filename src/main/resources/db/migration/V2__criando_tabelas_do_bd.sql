CREATE TABLE IF NOT EXISTS role (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(80) NOT NULL,
    criado_em DATETIME(6),
    atualizado_em DATETIME(6),
    PRIMARY KEY (id),
    CONSTRAINT uk_role_nome UNIQUE (nome)
);

CREATE TABLE IF NOT EXISTS usuario (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100),
    email VARCHAR(120) NOT NULL,
    senha VARCHAR(100),
    criado_em DATETIME,
    atualizado_em DATETIME,
    PRIMARY KEY (id),
    CONSTRAINT uk_usuario_email UNIQUE (email)
);

CREATE TABLE IF NOT EXISTS usuario_role (
    id_usuario BIGINT NOT NULL,
    id_role BIGINT NOT NULL,
    PRIMARY KEY (id_usuario, id_role),
    CONSTRAINT fk_usuario_role_usuario FOREIGN KEY (id_usuario) REFERENCES usuario (id),
    CONSTRAINT fk_usuario_role_role FOREIGN KEY (id_role) REFERENCES role (id)
);

CREATE TABLE IF NOT EXISTS aluno (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100),
    cpf VARCHAR(14) NOT NULL,
    email VARCHAR(120),
    telefone VARCHAR(30),
    data_nascimento DATE,
    status VARCHAR(20),
    data_cadastro DATETIME,
    atualizado_em DATETIME,
    PRIMARY KEY (id),
    CONSTRAINT uk_aluno_cpf UNIQUE (cpf)
);

CREATE TABLE IF NOT EXISTS plano (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100),
    descricao TEXT,
    valor_mensal DECIMAL(10, 2),
    duracao_meses INT,
    status VARCHAR(20),
    criado_em DATETIME,
    atualizado_em DATETIME,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS matricula (
    id BIGINT NOT NULL AUTO_INCREMENT,
    id_aluno BIGINT NOT NULL,
    id_plano BIGINT NOT NULL,
    data_inicio DATE,
    data_fim DATE,
    status VARCHAR(20),
    criado_em DATETIME,
    atualizado_em DATETIME,
    PRIMARY KEY (id),
    CONSTRAINT uk_matricula_aluno UNIQUE (id_aluno),
    CONSTRAINT fk_matricula_aluno FOREIGN KEY (id_aluno) REFERENCES aluno (id),
    CONSTRAINT fk_matricula_plano FOREIGN KEY (id_plano) REFERENCES plano (id)
);

CREATE TABLE IF NOT EXISTS treino (
    id BIGINT NOT NULL AUTO_INCREMENT,
    id_aluno BIGINT NOT NULL,
    id_professor BIGINT NOT NULL,
    nome VARCHAR(100),
    objetivo TEXT,
    data_criacao DATETIME,
    atualizado_em DATETIME,
    status VARCHAR(20),
    PRIMARY KEY (id),
    CONSTRAINT fk_treino_aluno FOREIGN KEY (id_aluno) REFERENCES aluno (id),
    CONSTRAINT fk_treino_professor FOREIGN KEY (id_professor) REFERENCES usuario (id)
);

CREATE TABLE IF NOT EXISTS exercicio (
    id BIGINT NOT NULL AUTO_INCREMENT,
    id_treino BIGINT NOT NULL,
    nome VARCHAR(100),
    grupo_muscular VARCHAR(80),
    series INT,
    repeticoes INT,
    carga DOUBLE,
    observacoes TEXT,
    criado_em DATETIME,
    atualizado_em DATETIME,
    PRIMARY KEY (id),
    CONSTRAINT fk_exercicio_treino FOREIGN KEY (id_treino) REFERENCES treino (id)
);
