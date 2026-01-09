Aplikacja do Głosowania – Spring Boot
 
Opis projektu

Celem projektu jest stworzenie prostej aplikacji backendowej w Spring Boot, umożliwiającej rejestrację i obsługę głosów w wielu niezależnych instancjach wyborów.
System pozwala zarządzać wyborcami, definiować wybory wraz z opcjami głosowania oraz kontrolować proces oddawania głosów.

Aplikacja udostępnia REST API, a wszystkie dane są przechowywane w relacyjnej bazie danych (np. PostgreSQL).

Zakres funkcjonalny 

Zarządzanie wyborcami

Dodawanie nowych wyborców

Blokowanie i odblokowywanie wyborców (np. w przypadku nadużyć)

Zarządzanie wyborami

Każde wybory są osobną instancją
(np. „Wybory na Wójta w 2025”)

Możliwość definiowania opcji wyboru
(np. listy kandydatów przypisanych do konkretnych wyborów)

Głosowanie

Wyborca może oddać tylko jeden głos w ramach danej instancji wyborów

Każde wybory posiadają własny zestaw opcji głosowania

System uniemożliwia głosowanie wyborcom zablokowanym

API REST

Aplikacja udostępnia REST API do:

zarządzania wyborcami

zarządzania wyborami i opcjami głosowania

oddawania głosów

Dane zapisywane są w relacyjnej bazie danych
(np. PostgreSQL, H2 na potrzeby testów)

Architektura aplikacji

Projekt został zrealizowany w oparciu o architekturę warstwową, obejmującą m.in.:

Controller – obsługa żądań HTTP (REST API)

Service – logika biznesowa

Repository – dostęp do bazy danych

Model / Entity – struktura danych

Dlaczego architektura warstwowa?

Z uwagi na niewielką i średnią skalę projektu, architektura warstwowa zapewnia:

prostotę,

czytelność kodu,

łatwość rozwoju i utrzymania.

Zastosowanie bardziej złożonych podejść, takich jak DDD (Domain-Driven Design), w tym przypadku byłoby przerostem formy nad treścią i wprowadzałoby niepotrzebną złożoność bez realnych korzyści biznesowych.

Technologie

Java

Spring Boot

Spring Web (REST)

Spring Data JPA

Relacyjna baza danych (np. PostgreSQL)

Hibernate
