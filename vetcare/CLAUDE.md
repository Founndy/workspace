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
- **Etapa 5 EM ANDAMENTO — `Clinica` (pacote `vetcare.servico`). Parte 1 CONCLUÍDA em 30/11 (compila e foi testada); próximo: parte 2.** Dividida em 4 partes (ele prefere pedaços pequenos): (1) estrutura, os dois `cadastrar` e as buscas; (2) `registrar` e `registrarVenda`; (3) `realizarAtendimento`, `cancelarAtendimento`, `consultarProntuario`; (4) `agendaDoDia`, `faturamentoTotal`, `faturamentoDoDia`, `imprimirResumo`. Já explicados na parte 1: sobrecarga de **método** (`imprimir(int)` × `imprimir(String)`), comparar texto com `equals`, o molde do estacionamento para as buscas (`return` ao achar, `return null` depois do loop), loop dentro de loop + `equalsIgnoreCase` no `buscarAnimaisPorNome`.
  **Parte 1 pronta:** listas `ArrayList<Tipo>` finais; dois `cadastrar` (null → DadoInvalido; CPF repetido em tutores **ou** veterinários → OperacaoInvalida, via `private boolean cpfJaCadastrado(String)` com dois for-each; CRMV repetido → OperacaoInvalida); `buscarVeterinarioPorCrmv` (null → DadoInvalido), `buscarAtendimentoPorId` (`==` em `int`), `buscarTutorPorCpf` (normaliza com `private String normalizaCpfClinica(String)`, laço `charAt` + `isDigit` igual ao da `Pessoa` — decisão dele: repetir o laço em vez de mexer na `Pessoa`), `buscarAnimaisPorNome` (for-each dentro de for-each, `equalsIgnoreCase`, devolve lista nova, vazia se ninguém bater). Testado: CPF com e sem pontos, dois "Rex" de tutores diferentes, lista vazia no for-each.
  Erros dele nesta parte, já corrigidos (bons exemplos para a apresentação): `contains` comparando o objeto e não o CPF; `if` faltando (o `equals` calculado e descartado, `throw` sempre executado → recusava todo 2º veterinário); `==` em `String` (busca nunca achava); `int == null` (primitivo nunca é nulo); busca de animais com `return` dentro do loop (devolvia só o primeiro) e depois devolvendo `null` em vez da lista. Conceitos explicados: `DadoInvalido` (o dado é ruim) × `OperacaoInvalida` (dado bom, regra quebrada); método sem modificador é de pacote e o `Main` (em `vetcare.app`) não enxergaria; primitivo × objeto; por que devolver lista vazia e não `null` (o for-each quebraria com `NullPointerException`); como percorrer lista (`for` com `size()`/`get(i)` × for-each).
  Lembrete: quando o Claude edita a `Clinica` com ela aberta no IntelliJ, ele salva por cima — já aconteceu com o renome para `buscarAnimaisPorNome`. Pedir para recarregar.
  Opcional apontado: `Tutor.getDescricao()` mostra "(1 animais)" para um animal.
  **Parte 2 EM ANDAMENTO (30/11) — `registrar(Atendimento)`. Compila, mas está incompleto e com 2 bugs apontados (ele achou difícil; ir devagar).** Guardas explicadas, na ordem: (1) nulo → DadoInvalido; (2) já registrado → OperacaoInvalida (aqui `contains` está CERTO: cada atendimento é um objeto único, sem "documento" — contraste com o CPF do cadastro); (3) veterinário não cadastrado nesta clínica → OperacaoInvalida; (4) animal sem tutor cadastrado → OperacaoInvalida, via `private boolean` reaproveitável no `consultarProntuario` da parte 3; (5) status só PENDENTE ou AGENDADO (`!=` com `&&`); (6) se AGENDADO, conflito: mesmo veterinário + outro AGENDADO + mesmo `dataHora` (comparar `LocalDateTime` com `equals`) → OperacaoInvalida "Conflito de horário..."; depois `add`. `registrarVenda`: nulo → DadoInvalido, depois `add`.
  Feito por ele: guardas 1 e 2 certas. **A corrigir:**
  - Guarda 3 confere `getVeterinario() == null` (nunca acontece: o construtor do `Atendimento` já recusa). Deve ser `!veterinarios.contains(atendimento.getVeterinario())`.
  - Guarda 4: a flag `animalEncontrado` é declarada e testada **dentro** do for-each dos tutores → com 2+ tutores, o primeiro que não tem o animal já lança. Testado: Ana (dona do Rex) + Beto → "Animal não encontrado!" para a consulta do Rex. Solução combinada: `private boolean animalTemTutorCadastrado(Animal)` no molde do `cpfJaCadastrado` (`return true` dentro do `if`, `return false` depois do loop) e a guarda virar `if (!animalTemTutorCadastrado(...))`. Exceção deve ser OperacaoInvalida (está DadoInvalido).
  - Faltam: guardas 5 e 6, o `add`, e o `registrarVenda`.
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
