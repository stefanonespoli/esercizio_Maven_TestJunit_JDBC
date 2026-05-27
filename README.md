# Progetto JDBC con tools



Database Principale



Nome del DB da creare: gestione\_utenti

Query di create database:

CREATE DATABASE gestione\_utenti;



Credenziali 
User: app\_user

Password: app123








Query di creazione tabella:



CREATE TABLE utenti (
matricola INT PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
cognome VARCHAR(100) NOT NULL,
timbrature INT DEFAULT 0
);









Database di Test 



Nome del DB da creare: gestione\_utenti

Query di create database:

CREATE DATABASE gestione\_utenti\_test;



Credenziali
User: test\_user

Password: test123




Query di creazione tabella:

CREATE TABLE utenti (
matricola INT PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
cognome VARCHAR(100) NOT NULL,
timbrature INT DEFAULT 0
);

