🇧🇷:

Este projeto foi desenvolvido pelo aluno, Rafael Santos Bernardes (eu <#), com o objetivo de criar uma API utilizando o framework Spring e o Spring Data JPA.  O alicerce para essa atividade é uma atividade facultativa professor Yuri, da instituição de ensino onde estudo. A partir dessa atividade, com fins educacionais, busquei aprimorar e testar meus conhecimentos em desenvolvimento de software, especialmente na criação de pequenas aplicações e APIs

-----
🇦🇷: 

Este proyecto fue desarrollado por el estudiante Rafael Santos Bernardes, con el objetivo de crear una API utilizando el framework Spring y Spring Data JPA.
La base de esta iniciativa fue una actividad optativa propuesta por el profesor Yuri, de la institución educativa en la que estudio. A partir de esta consigna, y con fines educativos, busqué ampliar y poner a prueba mis conocimientos en desarrollo de software, especialmente en la creación de pequeñas aplicaciones y APIs.

---

🇺🇸:

This project was developed by student Rafael Santos Bernardes, with the goal of creating an API using the Spring framework and Spring Data JPA.
The foundation for this project was an optional assignment proposed by Professor Yuri at the educational institution where I study. Through this activity, for educational purposes, I aimed to improve and test my software development skills, especially in building small applications and APIs.

---

Documentación del proyecto:
https://drive.google.com/drive/folders/1-6WJQYG1RG8BruilelHHOQEEYOh3kiCL?usp=drive_link

## Modelo de dados

Foi usado os seguintes atributos:

| Campo | Tipo | Descrição |
|---|---|---|
| codigo | Long | Identificador único, gerado automaticamente |
| nome | String | Nome do livro |
| autor | String | Nome do autor |
| anoPublicacao | Integer | Ano de publicação |

---



## Endpoints da API

Todos os endpoints utilizam:

`http://localhost:8080/api/livros`

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| GET | `/api/livros` | Lista todos os livros cadastrados |
| GET | `/api/livros/{codigo}` | Busca um livro pelo código |
| POST | `/api/livros` | Cadastra um novo livro |
| PUT | `/api/livros/{codigo}` | Atualiza os dados de um livro |
| DELETE | `/api/livros/{codigo}` | Exclui um livro pelo código |