INSERT INTO role (nome, criado_em)
SELECT 'ROLE_ADMIN', NOW()
WHERE NOT EXISTS (SELECT 1 FROM role WHERE nome = 'ROLE_ADMIN');

INSERT INTO role (nome, criado_em)
SELECT 'ROLE_PROFESSOR', NOW()
WHERE NOT EXISTS (SELECT 1 FROM role WHERE nome = 'ROLE_PROFESSOR');

INSERT INTO role (nome, criado_em)
SELECT 'ROLE_RECEPCIONISTA', NOW()
WHERE NOT EXISTS (SELECT 1 FROM role WHERE nome = 'ROLE_RECEPCIONISTA');

INSERT INTO usuario (nome, email, senha, criado_em)
SELECT 'Administrador', 'admin@academia.com', '$2a$10$S5ASZxSjqRaTfw01Jp6H8uz82ITy5/2RZ38Noxq0NIAxiiLBwJkPq', NOW()
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'admin@academia.com');

INSERT INTO usuario (nome, email, senha, criado_em)
SELECT 'Professor Gigante', 'professor@academia.com', '$2a$10$sl50QEurDXLnm1aje.llL.HUU6EoFQJIL406pZym0/o02ra5.j2ci', NOW()
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'professor@academia.com');

INSERT INTO usuario (nome, email, senha, criado_em)
SELECT 'Recepcionista Cleide', 'recepcao@academia.com', '$2a$10$6RxfzsAl1Wlqvtv6jG.89OItTrze31IoOvWxOLEO4.mqXoOymxAG2', NOW()
WHERE NOT EXISTS (SELECT 1 FROM usuario WHERE email = 'recepcao@academia.com');

INSERT INTO usuario_role (id_usuario, id_role)
SELECT u.id, r.id
FROM usuario u, role r
WHERE u.email = 'admin@academia.com'
  AND r.nome = 'ROLE_ADMIN'
  AND NOT EXISTS (
      SELECT 1 FROM usuario_role ur
      WHERE ur.id_usuario = u.id AND ur.id_role = r.id
  );

INSERT INTO usuario_role (id_usuario, id_role)
SELECT u.id, r.id
FROM usuario u, role r
WHERE u.email = 'professor@academia.com'
  AND r.nome = 'ROLE_PROFESSOR'
  AND NOT EXISTS (
      SELECT 1 FROM usuario_role ur
      WHERE ur.id_usuario = u.id AND ur.id_role = r.id
  );

INSERT INTO usuario_role (id_usuario, id_role)
SELECT u.id, r.id
FROM usuario u, role r
WHERE u.email = 'recepcao@academia.com'
  AND r.nome = 'ROLE_RECEPCIONISTA'
  AND NOT EXISTS (
      SELECT 1 FROM usuario_role ur
      WHERE ur.id_usuario = u.id AND ur.id_role = r.id
  );

INSERT INTO aluno (nome, cpf, email, telefone, data_nascimento, status, data_cadastro)
SELECT 'Patrick Costa', '12345678909', 'patrick@email.com', '(37) 99999-0001', '2000-05-20', 'ATIVO', NOW()
WHERE NOT EXISTS (SELECT 1 FROM aluno WHERE cpf = '12345678909');

INSERT INTO aluno (nome, cpf, email, telefone, data_nascimento, status, data_cadastro)
SELECT 'Kauan Edu', '98765432100', 'kauan@email.com', '(37) 99999-0002', '1998-08-15', 'ATIVO', NOW()
WHERE NOT EXISTS (SELECT 1 FROM aluno WHERE cpf = '98765432100');

INSERT INTO plano (nome, descricao, valor_mensal, duracao_meses, status, criado_em)
SELECT 'Plano Mensal', 'Acesso livre por 30 dias', 99.90, 1, 'ATIVO', NOW()
WHERE NOT EXISTS (SELECT 1 FROM plano WHERE nome = 'Plano Mensal');

INSERT INTO plano (nome, descricao, valor_mensal, duracao_meses, status, criado_em)
SELECT 'Plano Trimestral', 'Acesso livre por 3 meses', 269.90, 3, 'ATIVO', NOW()
WHERE NOT EXISTS (SELECT 1 FROM plano WHERE nome = 'Plano Trimestral');

INSERT INTO matricula (id_aluno, id_plano, data_inicio, data_fim, status, criado_em)
SELECT a.id, p.id, CURRENT_DATE, CURRENT_DATE + INTERVAL '1' MONTH, 'ATIVA', NOW()
FROM aluno a, plano p
WHERE a.cpf = '12345678909'
  AND p.nome = 'Plano Mensal'
  AND NOT EXISTS (
      SELECT 1 FROM matricula m
      WHERE m.id_aluno = a.id
  );

INSERT INTO treino (id_aluno, id_professor, nome, objetivo, data_criacao, status)
SELECT a.id, u.id, 'Hipertrofia iniciante', 'Ganho de massa muscular com seguranca', NOW(), 'ATIVO'
FROM aluno a, usuario u
WHERE a.cpf = '12345678909'
  AND u.email = 'professor@academia.com'
  AND NOT EXISTS (
      SELECT 1 FROM treino t
      WHERE t.id_aluno = a.id AND t.nome = 'Hipertrofia iniciante'
  );

INSERT INTO exercicio (id_treino, nome, grupo_muscular, series, repeticoes, carga, observacoes, criado_em)
SELECT t.id, 'Supino reto', 'Peitoral', 4, 12, 30.0, 'Manter controle na descida', NOW()
FROM treino t
WHERE t.nome = 'Hipertrofia iniciante'
  AND NOT EXISTS (
      SELECT 1 FROM exercicio e
      WHERE e.id_treino = t.id AND e.nome = 'Supino reto'
  );

INSERT INTO exercicio (id_treino, nome, grupo_muscular, series, repeticoes, carga, observacoes, criado_em)
SELECT t.id, 'Agachamento livre', 'Pernas', 4, 10, 40.0, 'Atencao a postura', NOW()
FROM treino t
WHERE t.nome = 'Hipertrofia iniciante'
  AND NOT EXISTS (
      SELECT 1 FROM exercicio e
      WHERE e.id_treino = t.id AND e.nome = 'Agachamento livre'
  );

INSERT INTO exercicio (id_treino, nome, grupo_muscular, series, repeticoes, carga, observacoes, criado_em)
SELECT t.id, 'Puxada alta', 'Costas', 3, 12, 35.0, 'Contrair escapulas', NOW()
FROM treino t
WHERE t.nome = 'Hipertrofia iniciante'
  AND NOT EXISTS (
      SELECT 1 FROM exercicio e
      WHERE e.id_treino = t.id AND e.nome = 'Puxada alta'
  );
