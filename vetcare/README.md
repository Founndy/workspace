# VetCare

Sistema de gestão para uma clínica veterinária, escrito em **Java** como trabalho final da disciplina de **Programação Orientada a Objetos**. É uma aplicação de console, sem banco de dados: os dados vivem em memória enquanto o programa roda.

O VetCare cadastra **tutores** e **veterinários**, liga **cães e gatos** aos seus tutores, agenda e realiza **atendimentos** (consulta, vacinação e cirurgia, cada um com sua regra de preço), mantém o **prontuário** de cada animal, registra **vendas de produtos** e calcula o **faturamento** total e do dia. O `Main` roda uma demonstração que passa por tudo isso, do cadastro ao faturamento.

## Como compilar e rodar

Desenvolvido com o **JDK 21**; compila a partir do JDK 17. Da pasta `vetcare`:

**Windows (PowerShell ou cmd)**

```bat
chcp 65001
javac -encoding UTF-8 -d out -sourcepath src src/vetcare/app/Main.java
java -cp out vetcare.app.Main
```

O `chcp 65001` só é necessário se os acentos aparecerem quebrados no terminal.

**Linux / macOS**

```bash
javac -encoding UTF-8 -d out -sourcepath src src/vetcare/app/Main.java
java -cp out vetcare.app.Main
```

Trecho da saída:

```
=== 5. Agenda de amanhã (02/12/2026) ===
#1 Consulta | Rex | Luís Lima | 02/12/2026 14:00 | R$ 150,00 | REALIZADO
#2 Vacinação | Mia | Luís Lima | 02/12/2026 15:00 | R$ 150,00 | REALIZADO
#3 Consulta (retorno) | Rex | Luís Lima | 02/12/2026 16:00 | R$ 0,00 | REALIZADO
...
Faturamento (atendimentos realizados + vendas): R$ 390,00
Faturamento de amanhã: R$ 300,00
Faturamento de hoje: R$ 90,00
```

As datas da demonstração são relativas ao dia em que ela roda (`LocalDate.now().plusDays(1)`), então nunca ficam no passado.

## Estrutura

```
vetcare/
├── README.md
├── docs/
│   ├── uml-vetcare.mmd          diagrama de classes (Mermaid)
│   ├── uml-vetcare.puml         o mesmo diagrama em PlantUML, com a Clinica no centro
│   ├── uml-vetcare.png          imagem do diagrama
│   ├── roteiro-apresentacao.md  roteiro da apresentação e perguntas prováveis
│   └── ajustes-nos-slides.md    o que mudou da proposta para a apresentação final
└── src/vetcare/
    ├── app/        Main (demonstração)
    ├── contrato/   Pagavel, Agendavel
    ├── excecao/    DadoInvalidoException, OperacaoInvalidaException
    ├── modelo/     Pessoa, Tutor, Veterinario, Animal, Cachorro, Gato, Prontuario,
    │               Atendimento, Consulta, Vacinacao, Cirurgia, StatusAtendimento, VendaProduto
    ├── servico/    Clinica
    └── util/       Formatador
```

## Diagrama de classes

A `Clinica` é a classe central: ela agrega tutores, veterinários, atendimentos e vendas, e usa animais, prontuários e o contrato `Pagavel`.

![Diagrama de classes do VetCare](docs/uml-vetcare.png)

Legenda: `+` public, `#` protected, `~` de pacote, `-` private; sublinhado é `static`; itálico é abstrato.

<details>
<summary>Versão em Mermaid (o GitHub desenha o diagrama)</summary>

```mermaid
classDiagram
direction TB
class Pagavel {
  <<interface>>
  +calcularValor() double
}
class Agendavel {
  <<interface>>
  +agendar(LocalDateTime dataHora) void
  +cancelar() void
}
class Comparable {
  <<interface>>
  +compareTo(Atendimento outro) int
}
class Clinica {
  -String nome
  -ArrayList~Tutor~ tutores
  -ArrayList~Veterinario~ veterinarios
  -ArrayList~Atendimento~ atendimentos
  -ArrayList~VendaProduto~ vendas
  +cadastrar(Tutor tutor) void
  +cadastrar(Veterinario veterinario) void
  +registrar(Atendimento atendimento) void
  +realizarAtendimento(Atendimento atendimento, String observacao) void
  +agendaDoDia(LocalDate dia) List~Atendimento~
  +faturamentoTotal() double
  +faturamentoDoDia(LocalDate dia) double
  +imprimirResumo() void
  +imprimirProntuario(Animal animal) void
}
class Pessoa {
  <<abstract>>
  -String nome
  -String cpf
  -String telefone
  +getDescricao()* String
}
class Tutor {
  -List~Animal~ animais
  +adicionarAnimal(Animal animal) void
  +getAnimais() List~Animal~
}
class Veterinario {
  -String crmv
  -String especialidade
}
class Animal {
  <<abstract>>
  -String nome
  -double peso
  #Prontuario prontuario
  +getEspecie()* String
}
class Cachorro {
  -String raca
}
class Gato {
  -boolean castrado
}
class Prontuario {
  -List~String~ registros
  -LocalDate abertura
  ~Prontuario()
  +registrar(String anotacao) void
}
class Atendimento {
  <<abstract>>
  -int proximoId$
  -int id
  #Animal animal
  #Veterinario veterinario
  #LocalDateTime dataHora
  -StatusAtendimento status
  +agendar(LocalDateTime dataHora) void
  +agendar(LocalDate dia, LocalTime hora) void
  +getTipo()* String
  +calcularValor()* double
}
class Consulta {
  -boolean retorno
}
class Vacinacao {
  -double precoVacina
}
class Cirurgia {
  -int horas
  +agendar(LocalDateTime dataHora) void
}
class StatusAtendimento {
  <<enumeration>>
  PENDENTE
  AGENDADO
  REALIZADO
  CANCELADO
}
class VendaProduto {
  -String descricao
  -double precoUnitario
  -int quantidade
}
Clinica "1" o-- "0..*" Tutor : cadastra
Clinica "1" o-- "0..*" Veterinario : cadastra
Clinica "1" o-- "0..*" Atendimento : registra
Clinica "1" o-- "0..*" VendaProduto : registra
Clinica ..> Animal : usa
Clinica ..> Prontuario : usa
Clinica ..> Pagavel : usa
Pessoa <|-- Tutor
Pessoa <|-- Veterinario
Animal <|-- Cachorro
Animal <|-- Gato
Atendimento <|-- Consulta
Atendimento <|-- Vacinacao
Atendimento <|-- Cirurgia
Pagavel <|.. Atendimento
Agendavel <|.. Atendimento
Comparable <|.. Atendimento
Pagavel <|.. VendaProduto
Tutor "1" o-- "0..*" Animal : possui
Animal "1" *-- "1" Prontuario : tem
Atendimento "0..*" --> "1" Animal : atende
Atendimento "0..*" --> "1" Veterinario : realizado por
Atendimento --> "1" StatusAtendimento : status
```

Esta versão resume os membros para caber na tela. O diagrama completo, com todos os atributos e métodos, está em [`docs/uml-vetcare.mmd`](docs/uml-vetcare.mmd) e na imagem acima.

</details>

## Conteúdo da disciplina no código

| Conteúdo | Onde está |
|---|---|
| **Classes, objetos, atributos, métodos e construtores** | Todas as classes de `modelo`; os objetos da demonstração são criados no `Main` (`new Tutor(...)`, `new Cachorro(...)`, `new Consulta(...)`) |
| **Encapsulamento** | Atributos `private` em todas as classes; `Pessoa` sem `setCpf`; `Tutor.getAnimais()` e `Prontuario.getRegistros()` devolvem `List.copyOf(...)`; validações em `Pessoa.validarNome`, `Pessoa.normalizarCpf`, `Animal.validarPeso` |
| **Modificadores de acesso** | `public`: os métodos usados por outras classes. `private`: atributos e auxiliares como `normalizarCpf` e `cpfJaCadastrado`. `protected`: `Animal.prontuario` e `Atendimento.animal`, `veterinario`, `dataHora`. De pacote (sem modificador): o construtor `Prontuario()` |
| **Herança (`extends`, `super`)** | `Pessoa` → `Tutor`, `Veterinario`; `Animal` → `Cachorro`, `Gato`; `Atendimento` → `Consulta`, `Vacinacao`, `Cirurgia`; `RuntimeException` → as duas exceções. `super(...)` em todos os construtores das filhas; `super.toString()` em `Cachorro`; `super.agendar(...)` em `Cirurgia` |
| **Polimorfismo e sobrescrita (`@Override`)** | `getDescricao`, `getEspecie`, `getTipo`, `calcularValor`, `toString`, `compareTo` e o `agendar` da `Cirurgia`. `Pessoa.toString()` chama o `getDescricao()` da subclasse; `Clinica.faturamentoTotal()` soma uma `List<Pagavel>` sem saber o tipo de cada item |
| **Sobrecarga** | Construtores com `this(...)`: `Pessoa`, `Tutor`, `Veterinario`, `Gato`, `Consulta`, `Vacinacao`. Métodos: `Atendimento.agendar(LocalDateTime)` × `agendar(LocalDate, LocalTime)`; `Clinica.cadastrar(Tutor)` × `cadastrar(Veterinario)` |
| **Classes e métodos abstratos** | `Pessoa` (`getDescricao`), `Animal` (`getEspecie`), `Atendimento` (`getTipo`, e `calcularValor` herdado de `Pagavel` sem implementação) |
| **Interfaces** | `Pagavel` e `Agendavel` (pacote `contrato`); `Atendimento implements Pagavel, Agendavel, Comparable<Atendimento>`; `VendaProduto implements Pagavel` |
| **Associação, agregação e composição** | Associação: `Atendimento` → `Animal`, `Veterinario`, `StatusAtendimento`. Agregação: `Tutor` ◇ `Animal`; `Clinica` ◇ tutores, veterinários, atendimentos e vendas. Composição: `Animal` ◆ `Prontuario`, criado no construtor do `Animal` |
| **UML** | [`docs/uml-vetcare.png`](docs/uml-vetcare.png), [`.mmd`](docs/uml-vetcare.mmd) e [`.puml`](docs/uml-vetcare.puml) |

Recursos além do conteúdo: `enum` (`StatusAtendimento`), membros `static` (o contador `proximoId`, as constantes de preço e o `Formatador`), exceções próprias e `Comparable` com `Collections.sort` na agenda do dia.

## Decisões de projeto

- **CPF sem setter:** o CPF identifica a pessoa e não muda depois do cadastro; por isso é `final` e só tem getter.
- **Construtor de `Prontuario` de pacote:** só classes do pacote `modelo` (na prática, o `Animal`) conseguem criar um prontuário, o que garante a composição: não existe prontuário solto, sem animal.
- **Exceções unchecked:** `DadoInvalidoException` (o dado é ruim, como um CPF com 10 dígitos) e `OperacaoInvalidaException` (o dado é bom, mas a regra foi quebrada, como cancelar algo já realizado) herdam de `RuntimeException`, deixando as regras sem `try/catch` em toda parte; só a demonstração captura e mostra a mensagem.
- **`List.copyOf` nos getters de lista:** quem chama recebe uma cópia que não pode ser alterada; ninguém adiciona um animal ao tutor sem passar pelas validações de `adicionarAnimal`.
- **Agregação Tutor → Animal unidirecional:** o tutor conhece seus animais, mas o animal não guarda o tutor. Para saber se um animal tem tutor, a `Clinica` percorre os tutores (`animalEncontrado`), evitando manter duas referências que precisariam estar sempre sincronizadas.
- **Faturamento só de realizados:** um atendimento pendente, só agendado ou cancelado não foi feito e não é cobrado.
- **`Comparable` na agenda:** o `compareTo` ordena por data e hora (sem data vai para o fim; empate desempata pelo id), e a agenda do dia usa `Collections.sort`.
- **`agendar` sobrescrito na `Cirurgia`:** a cirurgia exige 24 horas de antecedência, faz só essa checagem e repassa o resto ao `super.agendar`. Como o `agendar(dia, hora)` chama o `agendar(LocalDateTime)`, a regra vale também nessa versão.

## Evoluções em relação à proposta

1. **UML corrigido:** a `Clinica` passou a ser a classe central, ligada a tutores, veterinários, atendimentos, vendas, animais, prontuários e `Pagavel`; entraram a associação `Atendimento` → `Veterinario`, os triângulos vazados na herança, atributos, métodos, visibilidade e multiplicidades.
2. **Demonstração corrigida:** o tutor e o veterinário agora são cadastrados na clínica, todos os atendimentos são agendados antes de entrar no faturamento e as datas são relativas ao dia da execução.
3. **Faturamento de qualquer `Pagavel`:** a clínica soma atendimentos e vendas na mesma `List<Pagavel>`, então a `VendaProduto` entra de fato no faturamento.
4. **Cancelamento com efeito:** atendimentos cancelados, pendentes ou só agendados não entram no faturamento.
5. **Prontuário em uso:** `realizarAtendimento` escreve no prontuário do animal, que pode ser consultado e impresso.
6. **Abstratas completas:** `Pessoa` e `Animal` ganharam métodos abstratos (`getDescricao` e `getEspecie`).
7. **Telefone:** a `Pessoa` recebe o telefone num dos construtores; no outro, ele fica como "não informado".
8. **Classes definidas:** `Gato` e o construtor de `Cirurgia` foram implementados.
9. **Nomes alinhados:** `faturamentoTotal()`, `faturamentoDoDia()` e `imprimirResumo()` existem, cada um com papel próprio.
10. **Validação com exceções:** construtores e setters recusam dados inválidos com exceções próprias, em vez de ignorar em silêncio.
11. **Composição reforçada:** o construtor de `Prontuario` é de pacote, e só o `Animal` cria prontuários.

### Decisões tomadas durante a implementação

1. `Animal` ganhou `setNome`, com a mesma validação do construtor.
2. `VendaProduto` aceita preço unitário zero, para produtos dados como brinde.
3. `registrarVenda` recusa a mesma venda registrada duas vezes. Duas vendas iguais de clientes diferentes continuam válidas, porque são objetos diferentes.
4. A aplicação é só a demonstração automática, sem menu interativo.
5. `Clinica` ganhou `imprimirProntuario`, ao lado do `imprimirResumo`.
6. `cadastrar(Tutor)` recusa um tutor que traga um animal que já pertence a outro tutor cadastrado.
7. `realizarAtendimento` exige uma observação, conferida antes de mudar o status, para o prontuário nunca receber uma anotação vazia.

## Limitações conhecidas

- Sem persistência: os dados se perdem quando o programa termina.
- O conflito de horário de um veterinário só é verificado no `registrar`; reagendar um atendimento já registrado não passa por essa checagem.
- O conflito compara só o horário de início: a duração não é considerada. Uma cirurgia de 2 horas às 9h não impede uma consulta às 10h com o mesmo veterinário, porque só a cirurgia tem duração no sistema.
- A clínica confere se um animal já tem tutor apenas no cadastro do tutor. Um animal adicionado depois a um segundo tutor (`tutor.adicionarAnimal`) não é barrado, porque o animal não guarda quem é o seu tutor.
- O CPF é validado pela quantidade de dígitos e por não ter todos os dígitos iguais; os dígitos verificadores não são conferidos.
- Na demonstração, os atendimentos marcados para amanhã são "realizados" hoje, só para simular o dia completo.
