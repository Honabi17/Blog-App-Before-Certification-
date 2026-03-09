\# 📘 Blog Management System

Aplicação completa para gestão de posts, categorias, comentários e estatísticas de utilizador.

Inclui autenticação JWT, permissões, dashboard administrativo e interface moderna em React.

---

\## 🚀 Funcionalidades

\### 👤 Utilizadores

\- Login e autenticação via JWT

\- Decodificação de token no frontend

\- Permissões para editar posts e categorias

\### 📝 Posts

\- Criar, editar, apagar e visualizar posts

\- Pesquisa de posts

\- Visualização detalhada com comentários

\### 🗂️ Categorias

\- Criar, editar e apagar categorias

\- Atribuir permissões de edição a utilizadores

\### 💬 Comentários

\- Criar e apagar comentários

\### 📊 Estatísticas

\- Estatísticas pessoais (posts criados, categorias criadas, comentários feitos)

\- Posts por categoria

---

\## 🛠️ Tecnologias Utilizadas

\### \*\*Frontend\*\*

\- React + TypeScript

\- React Router

\- Axios

\- CSS modularizado

\- Componentes reutilizáveis (PostForm, CommentForm, Sidebar, Header, etc.)

\### \*\*Backend\*\*

\*(com base no que o teu frontend consome)\*

\- Node.js / Express

\- PostgreSQL

\- JWT Authentication

---

&nbsp; 🗄️ Backend

\## 📦 Instalação

\### 1️⃣ Instalar dependências

&nbsp; cd backend

&nbsp; npm install

\### 2️⃣ Iniciar servidor

&nbsp; npm run dev

    **Backend disponível em: http://localhost:8080**

&nbsp;

&nbsp; 💻 Frontend

\### 3️⃣ Instalar dependências

&nbsp; cd frontend

&nbsp; npm install

\### 4️⃣ Iniciar aplicação

&nbsp; npm run dev

&nbsp; Frontend disponível em: http://localhost:5173

📁 Estrutura do Projeto (Backend)

main/
└── java/com/example/demo
├── BlogApplication.java
│
├── config/
│ ├── CorsConfig.java
│ ├── JWTAuthenticationFilter.java
│ ├── JWTUtil.java
│ ├── SecurityConfig.java
│ └── UserDetailsServiceImpl.java
│
├── controllers/
│ ├── AuthController.java
│ ├── CategoryController.java
│ ├── CommentController.java
│ ├── PersonController.java
│ ├── PostController.java
│ ├── StatsController.java
│ ├── UserController.java
│ └── UserPermissionController.java
│
├── dto/
│ ├── CategoryDTO.java
│ ├── CommentDTO.java
│ ├── LoginRequest.java
│ ├── LoginResponse.java
│ ├── PersonDTO.java
│ ├── PostDTO.java
│ ├── RegisterRequest.java
│ ├── UpdateCommentDTO.java
│ ├── UserDTO.java
│ └── UserPermissionDTO.java
│
├── entity/
│ ├── Category.java
│ ├── Comment.java
│ ├── Person.java
│ ├── Post.java
│ ├── User.java
│ ├── baseEntity/BaseEntity.java
│ └── enums/Role.java
│
├── exceptions/
│ ├── ApiException.java
│ ├── BadRequestException.java
│ ├── ConflictException.java
│ ├── ErrorResponse.java
│ ├── GlobalExceptionHandler.java
│ ├── ResourceNotFoundException.java
│ └── UnauthorizedException.java
│
├── mapper/
│ ├── CategoryMapper.java
│ ├── CommentMapper.java
│ ├── PersonMapper.java
│ ├── PostMapper.java
│ └── UserMapper.java
│
├── repositories/
│ ├── CategoryRepository.java
│ ├── CommentRepository.java
│ ├── PersonRepository.java
│ ├── PostRepository.java
│ └── UserRepository.java
│
└── services/
├── CategoryService.java
├── CommentService.java
├── PersonService.java
├── PostService.java
├── StatsService.java
├── UserPermissionService.java
├── UserService.java
└── impl/
├── CategoryServiceImpl.java
├── CommentServiceImpl.java
├── PersonServiceImpl.java
├── PostServiceImpl.java
├── StatsServiceImpl.java
├── UserPermissionServiceImpl.java
└── UserServiceImpl.java

resources/
├── application.properties
├── static/
└── templates/

test/
└── java/com/example/demo
├── BlogApplicationTests.java
├── fakes/
├── repositories/
└── services/

📁 Estrutura do Projeto (Frontend)

src/
components/
form/
PostForm.tsx
CommentForm.tsx
CommentsList.tsx
layout/
Sidebar.tsx
Header.tsx

pages/
ManagePosts/
MyStats/
StatsActivity/
StatsPosts/
CreatePost/
EditPost/
ViewPost/

services/
PostService.ts
CommentsService.ts
StatsServices.ts

hooks/
useAuth.ts

css/
\*.css

📚 Scripts úteis

BackEnd

- npm run dev
- npm run build
- npm run start

FrontEnd

- npm run dev
- npm run build
- npm run preview
