CREATE TABLE IF NOT EXISTS autor (
    id uuid NOT NULL PRIMARY KEY,
    nome varchar(100) NOT NULL,
    data_nascimento date NOT NULL,
    nacionalidade varchar(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS livro (
    id uuid NOT NULL PRIMARY KEY,
    isbn varchar(20) NOT NULL,
    titulo varchar(150) NOT NULL,
    data_publicacao date NOT NULL,
    genero varchar(30) NOT NULL,
    preco numeric(18,2),
    id_autor uuid NOT NULL REFERENCES autor(id),
    CONSTRAINT chk_genero CHECK (genero IN ('FICCAO', 'FANTASIA', 'MISTERIO', 'ROMANCE', 'BIOGRAFIA', 'CIENCIA'))
);
