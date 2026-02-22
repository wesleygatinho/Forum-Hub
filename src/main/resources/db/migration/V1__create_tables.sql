-- ========================================
-- TABELA CURSOS
-- ========================================
CREATE TABLE CURSOS (
                        ID BIGINT NOT NULL AUTO_INCREMENT,
                        NOME VARCHAR(100) NOT NULL,
                        CATEGORIA VARCHAR(100) NOT NULL,
                        PRIMARY KEY (ID)
) ENGINE=InnoDB;


-- ========================================
-- TABELA PERFIS
-- ========================================
CREATE TABLE PERFIS (
                        ID BIGINT NOT NULL AUTO_INCREMENT,
                        NOME VARCHAR(50) NOT NULL,
                        PRIMARY KEY (ID),
                        UNIQUE KEY UK_PERFIL_NOME (NOME)
) ENGINE=InnoDB;


-- ========================================
-- TABELA USUARIOS
-- ========================================
CREATE TABLE USUARIOS (
                          ID BIGINT NOT NULL AUTO_INCREMENT,
                          NOME VARCHAR(100) NOT NULL,
                          EMAIL VARCHAR(150) NOT NULL,
                          SENHA VARCHAR(255) NOT NULL,
                          PRIMARY KEY (ID),
                          UNIQUE KEY UK_USUARIO_EMAIL (EMAIL)
) ENGINE=InnoDB;


-- ========================================
-- TABELA TOPICOS
-- ========================================
CREATE TABLE TOPICOS (
                         ID BIGINT NOT NULL AUTO_INCREMENT,
                         TITULO VARCHAR(200) NOT NULL,
                         MENSAGEM TEXT NOT NULL,
                         DATA_CRIACAO DATETIME NOT NULL,
                         STATUS VARCHAR(50) NOT NULL,
                         AUTOR_ID BIGINT NOT NULL,
                         CURSO_ID BIGINT NOT NULL,

                         PRIMARY KEY (ID),

                         CONSTRAINT FK_TOPICO_AUTOR
                             FOREIGN KEY (AUTOR_ID)
                                 REFERENCES USUARIOS(ID)
                                 ON DELETE RESTRICT,

                         CONSTRAINT FK_TOPICO_CURSO
                             FOREIGN KEY (CURSO_ID)
                                 REFERENCES CURSOS(ID)
                                 ON DELETE RESTRICT,

                         INDEX IDX_TOPICO_AUTOR (AUTOR_ID),
                         INDEX IDX_TOPICO_CURSO (CURSO_ID)
) ENGINE=InnoDB;


-- ========================================
-- TABELA RESPOSTAS
-- ========================================
CREATE TABLE RESPOSTAS (
                           ID BIGINT NOT NULL AUTO_INCREMENT,
                           MENSAGEM TEXT NOT NULL,
                           DATA_CRIACAO DATETIME NOT NULL,
                           SOLUCAO BOOLEAN NOT NULL DEFAULT FALSE,
                           TOPICO_ID BIGINT NOT NULL,
                           AUTOR_ID BIGINT NOT NULL,

                           PRIMARY KEY (ID),

                           CONSTRAINT FK_RESPOSTA_TOPICO
                               FOREIGN KEY (TOPICO_ID)
                                   REFERENCES TOPICOS(ID)
                                   ON DELETE CASCADE,

                           CONSTRAINT FK_RESPOSTA_AUTOR
                               FOREIGN KEY (AUTOR_ID)
                                   REFERENCES USUARIOS(ID)
                                   ON DELETE RESTRICT,

                           INDEX IDX_RESPOSTA_TOPICO (TOPICO_ID),
                           INDEX IDX_RESPOSTA_AUTOR (AUTOR_ID)
) ENGINE=InnoDB;


-- ========================================
-- TABELA INTERMEDIÁRIA USUARIOS_PERFIS
-- ========================================
CREATE TABLE USUARIOS_PERFIS (
                                 USUARIO_ID BIGINT NOT NULL,
                                 PERFIL_ID BIGINT NOT NULL,

                                 PRIMARY KEY (USUARIO_ID, PERFIL_ID),

                                 CONSTRAINT FK_USUARIO_PERFIL_USUARIO
                                     FOREIGN KEY (USUARIO_ID)
                                         REFERENCES USUARIOS(ID)
                                         ON DELETE CASCADE,

                                 CONSTRAINT FK_USUARIO_PERFIL_PERFIL
                                     FOREIGN KEY (PERFIL_ID)
                                         REFERENCES PERFIS(ID)
                                         ON DELETE CASCADE
) ENGINE=InnoDB;