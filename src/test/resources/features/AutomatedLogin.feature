# language: pt
Funcionalidade: Login na página The Internet
  Como um usuário
  Quero fazer login na aplicação
  Para acessar funcionalidades restritas

  Cenário: Usuário realiza login com sucesso
    Dado que o usuário está na página de login
    Quando ele preencher o campo "username" com "tomsmith"
    E ele preencher o campo "password" com "SuperSecretPassword!"
    E clicar no botão de login
    Então ele deve ser redirecionado para a página segura