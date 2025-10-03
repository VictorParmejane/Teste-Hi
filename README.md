# Teste-Hi
Funcionalidades
Splash Screen (tela de carregamento inicial)
Lista de pedidos mostrando:
ID
Nome do cliente
Data de entrega
Status (Pendente, Entregue ou Cancelado)
Filtro de pedidos por nome
Tela de detalhes:
Editar nome do cliente
Editar data de entrega
Alterar status via Spinner
Alterações persistidas no Room (SQLite interno)
Criar novos pedidos dinamicamente (botão "Novo Pedido")
Tecnologias usadas
Java
Android SDK
RecyclerView
Room (SQLite para persistência local)
Material Design

Instalação do APK
Um APK compilado já está disponível no repositório, em:
app/build/outputs/apk/debug/app-debug.apk

Como instalar
Baixe o APK aqui
Copie para um celular Android ou rode no emulador.
No celular, abra e instale (é preciso permitir "instalar de fontes desconhecidas").
Este APK é debug: recomendado testar em emulador ou aparelho de desenvolvimento.

Estrutura do projeto
text
app/src/main/java/com/example/teste/
 ┣ model/           # Entidade Pedido
 ┣ db/              # Room (AppDatabase, PedidoDao)
 ┣ adapter/         # RecyclerView Adapter
 ┗ ui/              # Activities (Splash, Main, Detalhes)

app/src/main/res/layout/
 ┣ activity_splash.xml
 ┣ activity_main.xml
 ┣ activity_detalhes.xml
 ┗ item_pedido.xml

Como rodar o projeto
Clone este repositório:
bash
git clone https://github.com/VictorParmejane/Teste-Hi.git
Abra no Android Studio (versão recomendada: Arctic Fox ou superior).
Sincronize o Gradle (Sync Project with Gradle Files).
Rode em um emulador API 30+ ou em um dispositivo real (Android 7.0 ou superior).
Autor: Victor Gabriel P. Parmejane
