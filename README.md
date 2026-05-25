# Progetto JDBC con tools
Credenziali PostgreSQL 
User: postgres

Password: admin



Database Principale (Main)
Nome del DB da creare: gestione_utenti

Query di creazione tabella:


CREATE TABLE utenti (
    matricola INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cognome VARCHAR(100) NOT NULL,
    timbrature INT DEFAULT 0
);



Database di Test (JUnit)
Nome del DB da creare: gestione_utenti_test

Query di creazione tabella:

CREATE TABLE utenti (
    matricola INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cognome VARCHAR(100) NOT NULL,
    timbrature INT DEFAULT 0
);