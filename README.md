# Warehouse Management System

A Java project exploring warehouse inventory organisation, stock lookup and order tracking using SQLite and JDBC.

## Technologies

- Java 17+
- SQLite
- JDBC
- Object-oriented programming

## Project structure

The project models parts, stock batches and warehouse locations using Java classes and a grid-based warehouse representation. Database access routines cover warehouse records, purchase orders and deliveries.

## Project status

Work in progress. Grid population, parts loading and several order-processing routines remain incomplete.

## Local setup

Use JDK 17 or later and the [SQLite JDBC driver](https://github.com/xerial/sqlite-jdbc). Database-backed operations require a compatible local SQLite database named `warehousedata.sqlite`. No database or customer records are included.

## Privacy

Databases, generated reports, compiled files and local IDE settings are excluded. Source files are subject to redistribution permission.
