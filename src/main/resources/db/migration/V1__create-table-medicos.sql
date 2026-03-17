create table if not exists medicos(
    id bigint not null auto_increment,
    nome varchar(100) not null,
    email varchar(100) not null unique,
    crm varchar(6) not null unique,
    especialidade varchar(100) not null,
    logradouro varchar(200) not null,
    bairro varchar(100) not null,
    cep varchar(9) not null,
    numero varchar(20) not null,
    complemento varchar(100),
    cidade varchar(100) not null,
    uf char(2) not null,
    telefone varchar(20) not null,
    primary key(id)
);

create table if not exists pacientes(
    id bigint not null auto_increment,
    nome varchar(100) not null,
    email varchar(100) not null unique,
    cpf varchar(14) not null unique,
    telefone varchar(20) not null,
    logradouro varchar(200) not null,
    bairro varchar(100) not null,
    cep varchar(9) not null,
    numero varchar(20) not null,
    complemento varchar(100),
    cidade varchar(100) not null,
    uf char(2) not null,
    primary key(id)
)