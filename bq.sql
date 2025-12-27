create database rev_bank;
use rev_bank;

create table Mouvement(
    id int primary key auto_increment,
    numeroCompte int,
    daty date,
    typemvt varchar(7),
    montant float
);

create table Cheque(
    id int primary key auto_increment,
    numeroCheque int,
    numeroCompte int,
    datevalidite date
);

ALTER TABLE Cheque
MODIFY numeroCheque DECIMAL(16,0);


create table etatCheque(
    id int primary key auto_increment,
    etat varchar(7)
);

create table chequeEtat(
    id int primary key auto_increment,
    idCheque int,
    idEtat int ,
    daty date,
    beneficiaire varchar(50)
);

insert into Cheque  (numeroCheque , numeroCompte, datevalidite)values
(67676773, 1, '2012-01-01' ),
(67676769, 1 ,'2022-06-12' ),
(67676770, 1, '2026-01-01' ),
( 67676771, 1, '2026-04-05'),
( 67676772, 1, '2002-03-04');

insert into etatCheque (etat) values ("ok"), ("ko");

insert into chequeEtat (idCheque, idEtat, daty, beneficiaire) values
(1, 1, '2022-09-09', "Jean"),
(1, 2, '2023-12-07', ""),
(7, 1, '2025-09-01', "Noah");

insert into chequeEtat (idCheque, idEtat, daty, beneficiaire) values
(8, 1, '2019-12-25', 'Fitiavana'),
(8, 2, '2021-01-19', ''),
(9, 1, '2025-05-12', 'Noah'),
(10, 1, '2025-05-12', 'Noah'),
(11, 1, '2025-05-12', 'Noah');


insert into Mouvement  (numeroCompte, daty, typemvt, montant) values
(1 , '2022-02-02', 'credit', 50000),
(1 , '2023-12-04', 'credit', 7800),
(1 , '2023-09-01', 'debit', 4500),
(1 , '2023-09-02', 'debit', 35000),
(1 , '2025-05-03', 'credit', 12000),
(2, '2025-11-25', 'credit', 10900);