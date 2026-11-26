# vetcare

Trabalho final da disciplina de POO: **VetCare**, sistema de gestão de clínica veterinária em Java 17, de console, sem banco de dados. A proposta (apresentação de 16 slides) já foi aprovada.

**A especificação completa está em [`ESPECIFICACAO.md`](ESPECIFICACAO.md). Ler inteira antes de começar.** Ela descreve as classes, os relacionamentos, o UML corrigido, a demonstração, os testes, a documentação e o checklist final, e já corrige os erros que a apresentação da proposta tinha.

## Situação

- 13/11: pasta criada com a especificação; etapa 1 começada (ver "Andamento").
- O trabalho segue as **etapas da seção 9** da especificação, parando ao fim de cada uma até ele dizer "pode seguir".

## Modo de trabalho (decidido por ele em 13/11)

**Modo aprendizado**, como nos outros projetos: ele escreve o código, o Claude guia, explica e revisa (regras do `CLAUDE.md` da raiz). As etapas da seção 9 da especificação servem de roteiro, uma por vez; o Claude não implementa as etapas por ele.

**Regra da especificação que ele RETIROU (13/11) — não cobrar:** comentários marcados `// [POO] ...` (seção 2). Vale também para o checklist da seção 12 e para o README.

**Javadoc: VALE** (ele chegou a retirar e voltou atrás no mesmo dia, depois de ver o que é). Javadoc curto em classes e métodos públicos, como a seção 2 pede.

## Andamento

- **Etapa 1 CONCLUÍDA (13/11):** `StatusAtendimento` (enum), `DadoInvalidoException` e `OperacaoInvalidaException` (herdam de `RuntimeException`), interfaces `Pagavel` e `Agendavel`, `Formatador` (construtor `private`, métodos `static`; `moeda` → "R$ 150,00", `dataHora` → "dd/MM/yyyy HH:mm", `data` → "dd/MM/yyyy", nulo → "sem data"). Compila e foi testado. **Próximo: etapa 2 (Pessoa, Tutor, Veterinario).**
- **Etapa 2 CONCLUÍDA (18/11):** `Pessoa` (abstrata; validarNome null/trim/vazio; normalizarCpf junta os dígitos e recusa != 11 e os 10 pares iguais; construtor de 2 parâmetros com `this(nome, cpf, "não informado")`; `getDescricao()` abstrato; `toString()` devolve `getDescricao()`), `Tutor` (dois construtores com `super`; `List<Animal> animais` final; `adicionarAnimal` com null → DadoInvalido e `contains` → OperacaoInvalida; `removerAnimal` devolve o boolean do `remove`; `getAnimais()` com `List.copyOf`; descrição "Tutor: Ana Souza (2 animais)") e `Veterinario` (`crmv` final validado por `validarCrmv`; construtor de 3 parâmetros com `this(..., "Clínico geral")`; getters e `setEspecialidade`; descrição "Veterinário(a): Luís Lima - CRMV 1234 (Clínico geral)", com hífen no lugar do travessão (escolha dele)). Compila. Conceitos revistos: herança (`extends`, `super(...)` só com valores, filha não acessa `private` da mãe), `this(...)` × `super(...)`, método abstrato, `toString` herdado de `Object` e `@Override`, os 4 modificadores. **Próximo: etapa 3 (Animal, Cachorro, Gato, Prontuario).** IntelliJ: se não sublinhar erros, o módulo `vetcare` pode não estar no `.idea/modules.xml` daquela máquina (pasta ignorada pelo git).
- **Etapa 3 CONCLUÍDA (19/11):** `Prontuario` pronto (construtor de pacote, sem modificador: só o pacote `modelo` cria — composição; métodos `public`; `getRegistros()` com `List.copyOf`). `Animal` pronto (`protected final Prontuario` criado no construtor; `validarPeso` recusa peso <= 0; `getEspecie()` abstrato; `toString()` "Rex (Cachorro, 12,5 kg)" com `String.format(Locale pt-BR, "%.1f", peso)`; ganhou `setNome`, ver "Mudanças no UML"). `Cachorro` pronto (raça em branco → "SRD"; `toString()` = `super.toString() + " - " + raca`). Conceitos: `super(...)` × `super.metodo()`, recursão infinita se `getEspecie` chamar `toString`, sobrescrita não pode diminuir a visibilidade. `Gato` pronto (dois construtores com `this(nome, peso, false)`, `isCastrado()`, não sobrescreve `toString`). Testado: "Rex (Cachorro, 12,5 kg) - Labrador", "Mia (Gato, 4,2 kg)", raça em branco → SRD, prontuários separados por animal, peso 0 recusado. **Próximo: etapa 4 (Atendimento, Consulta, Vacinacao, Cirurgia, VendaProduto).**
- **Etapa 4 em andamento (19/11):** `Atendimento` parte 1 pronta (cabeçalho com `implements Pagavel, Agendavel, Comparable<Atendimento>`; `static proximoId` + `id = proximoId++`; atributos `protected`; construtor `(Animal, Veterinario)` com null → DadoInvalido; status começa PENDENTE; getters; `getTipo()` abstrato). Parte 2: `agendar(LocalDateTime)` pronto (null → DadoInvalido; REALIZADO/CANCELADO → OperacaoInvalida; `isBefore(LocalDateTime.now())` → "Não é possível agendar no passado."; guarda a data e status AGENDADO). Ele achou esta parte difícil: ir por pedaços pequenos. Parte 2 completa (20/11): sobrecarga `agendar(LocalDate dia, LocalTime hora)` com `agendar(LocalDateTime.of(dia, hora))` (tabela LocalDate × LocalTime × LocalDateTime explicada); `cancelar()` com dois `if` (REALIZADO com a mensagem da especificação; CANCELADO) e status CANCELADO; `realizar()` com `status != AGENDADO` → exceção (sugerida mensagem mais clara que "Status Invalido!", opcional). Parte 3 completa (21/11): `compareTo` (três `if` para os nulos — os dois sem data → ids; só este → 1; só o outro → -1 — e depois a data com desempate por id; ele entendeu por que a ordem dos `if` importa) e `toString()` "#1 Consulta | Rex | Luís Lima | data | R$ | STATUS" (com `Formatador`; o `getTipo()` e o `calcularValor()` abstratos chamados por polimorfismo). **`Atendimento` CONCLUÍDO.**
- **Etapa 4 CONCLUÍDA (23/11):** `Consulta` (constante `static final`; `this(a, v, false)`; retorno = 0; "Consulta (retorno)"), `Vacinacao` (`TAXA_APLICACAO` 60 + preço; atalho com "Não informada" no meio dos parâmetros; preço >= 0), `Cirurgia` (horas > 0; sobrescreve `agendar` com `dataHora != null && isBefore(now().plusHours(24))` → "Cirurgias exigem 24 horas de antecedência." e depois `super.agendar`), `VendaProduto` (só `implements Pagavel`; preço >= 0 por causa do brinde; "Ração 1kg x2 | R$ 90,00"). Testado: valores 150/150/0/740, cirurgia em 2 h recusada também pelo `agendar(dia, hora)` (polimorfismo), null → DadoInvalido do super, ordenação 14h → 15h → cirurgia → sem data. Erro recorrente dele: `if`/`else` invertido na validação — molde combinado: testa o erro e lança, depois guarda. **Próximo: etapa 5 (`Clinica`).** Conceitos vistos: `static` (máquina de senhas), várias interfaces num `implements`, classe abstrata não precisa implementar o método da interface, enum com `==`, objetos não usam `<` (datas usam `isBefore`), `LocalDate` × `LocalDateTime`.
- **Etapa 5 EM ANDAMENTO (25/11) — `Clinica` (pacote `vetcare.servico`). O código commitado NÃO COMPILA.** Dividida em 4 partes (ele prefere pedaços pequenos): (1) estrutura, os dois `cadastrar` e as buscas; (2) `registrar` e `registrarVenda`; (3) `realizarAtendimento`, `cancelarAtendimento`, `consultarProntuario`; (4) `agendaDoDia`, `faturamentoTotal`, `faturamentoDoDia`, `imprimirResumo`. Já explicados na parte 1: sobrecarga de **método** (`imprimir(int)` × `imprimir(String)`), comparar texto com `equals`, o molde do estacionamento para as buscas (`return` ao achar, `return null` depois do loop), loop dentro de loop + `equalsIgnoreCase` no `buscarAnimaisPorNome`.
  Escrito por ele: atributos, construtor e os dois `cadastrar`. **Revisão de 25/11, a corrigir:**
  1. **Não compila:** `veterinario.isBlank()` / `tutor.isBlank()`. `isBlank` é método de `String`; um `Tutor` não é texto. Basta a guarda de `null` (o nome já foi validado no construtor da `Pessoa`).
  2. **Listas sem tipo:** `private final ArrayList tutores = new ArrayList<Tutor>();` — o `<Tutor>` está do lado errado; a variável fica "crua" e aceita qualquer objeto (é o aviso "unchecked or unsafe operations"). Forma certa, igual à lista de animais do `Tutor`: `private final List<Tutor> tutores = new ArrayList<>();`. Vale para as 4 listas.
  3. **Duplicidade pelo objeto, não pelo CPF:** `contains(tutor)` só pega o **mesmo objeto**; outro `Tutor` com o mesmo CPF passa. A regra é CPF repetido em tutores **ou** veterinários (método auxiliar `private boolean` percorrendo as duas listas, comparando `getCpf()` com `equals`). Falta também o CRMV repetido no `cadastrar(Veterinario)`.
  4. **Exceção errada na duplicidade:** cadastro repetido é regra de negócio → `OperacaoInvalidaException`, não `DadoInvalidoException` (precisa do `import`).
  5. Pequeno: `nome` deveria ser `final` (a especificação pede `private final String nome`).
  Ainda não escritos: as buscas (`buscarTutorPorCpf`, `buscarVeterinarioPorCrmv`, `buscarAtendimentoPorId`, `buscarAnimaisPorNome`) e as partes 2 a 4.
  **Decisão pendente dele no `buscarTutorPorCpf`:** a especificação manda normalizar o CPF antes de comparar, mas `normalizarCpf` é `private` na `Pessoa`. Opções a apresentar: repetir um laço simples na `Clinica`, ou transformar a normalização num método `static` acessível (ex.: na própria `Pessoa`, de pacote não serve porque `Clinica` está em outro pacote).
- Conceitos já explicados na etapa 1: pacote (`package` + pasta) e `import`; por que as exceções são *unchecked* (quem chama não é obrigado a `try/catch`; só o `Main`/menu captura); como escrever uma interface (métodos sem corpo, já `public` e abstratos; quem implementa usa `implements` + `@Override`, e esquecer um método não compila); `static` (método da classe, chamado sem objeto) e construtor `private` em classe utilitária; `NumberFormat`/`Locale`; `DateTimeFormatter` e as armadilhas `MM` × `mm` e `dd` × `DD` (dia do ano: 317); `throw` precisa de `new`; texto entre aspas × código (`pt-BR` sem aspas virou subtração).
- **Bug escondido para a etapa 7 (testes):** o `NumberFormat` pt-BR põe um espaço inquebrável (caractere 160) depois do `R$`. Comparar com `"R$ 150,00"` digitado dá `false`. Já avisado a ele.
- Ambiente: módulo `vetcare.iml` com `src` como fonte. O pacote foi criado por engano como `vercare` e corrigido para `vetcare`.

## Mudanças no UML em relação à especificação

Citar no README e na apresentação como mudanças feitas no UML durante a implementação:

1. **`Animal` ganhou `+setNome(String nome) void`** (19/11, decisão dele), com a mesma validação do construtor. Já acrescentado no bloco Mermaid e na seção 5 da `ESPECIFICACAO.md`.
2. **`VendaProduto` aceita preço unitário 0** (23/11, decisão dele: produto dado como brinde). A especificação pedia > 0; a seção 5 da `ESPECIFICACAO.md` já foi ajustada. É mudança de regra, não de diagrama.

## Estrutura prevista (seção 4)

```
vetcare/
├── README.md
├── docs/            UML (.mmd, .puml, .png), roteiro e ajustes nos slides
└── src/vetcare/
    ├── app/         Main, MenuConsole, TestesVetCare
    ├── contrato/    Pagavel, Agendavel
    ├── excecao/     DadoInvalidoException, OperacaoInvalidaException
    ├── modelo/      Pessoa, Tutor, Veterinario, Animal, Cachorro, Gato, Prontuario,
    │                Atendimento, Consulta, Vacinacao, Cirurgia, StatusAtendimento, VendaProduto
    ├── servico/     Clinica
    └── util/        Formatador
```

## Como compilar (da pasta `vetcare`)

```
javac -encoding UTF-8 -d out -sourcepath src src/vetcare/app/Main.java src/vetcare/app/TestesVetCare.java
java -cp out vetcare.app.Main
java -cp out vetcare.app.TestesVetCare
```
