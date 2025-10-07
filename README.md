# Sistema de Cadastro de Funcionários

Aplicação  feita com **JavaFX**, com arquivo de dados em **CSV** e geração de relatórios. Aplicação para matéria de POO3

---

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── poo3.funcionarios/
│   │       ├── Controller/
│   │       │   └── FuncionarioController.java
│   │       ├── Model/
│   │       │   ├── EnderecoModel.java
│   │       │   └── FuncionarioModel.java
│   │       ├── Repository/
│   │       │   └── FuncionarioRepository.java
│   │       ├── Util/
│   │       │   └── ValidadorUtil.java
│   │       └── Main.java
│   └── resources/
│       └── poo3.funcionarios.View/
│           └── FuncionarioView.fxml
├── funcionarios.csv
```

---

Funcionalidades

- Cadastro de funcionário com endereço completo
- Interface feita em JavaFX (FXML)
- Dados persistidos em arquivo `.csv`
- Filtro por cargo
- Filtro por cidade ou estado
- Filtro por faixa salarial
- Relatórios gerados com Stream API

---

Como Executar

1. Clone este repositório:

```bash
git clone link-do-repositorio
cd sistema-funcionarios-javafx
```

2. Abra com sua IDE (IntelliJ ou Eclipse com suporte a JavaFX)
3. Execute a classe `Main.java`