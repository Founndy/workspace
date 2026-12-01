# Roteiro da apresentação

Duração prevista: **9 a 10 minutos**, mais as perguntas. São 15 slides. O tempo de cada um é uma referência; a demonstração ao vivo é opcional e pode substituir o slide 13.

| # | Slide | Tempo |
|---|---|---|
| 1 | Capa | 20 s |
| 2 | O que o VetCare faz | 40 s |
| 3 | O diagrama da proposta | 45 s |
| 4 | O mapa: a Clínica no centro | 60 s |
| 5 | Três famílias de classes | 45 s |
| 6 | O CPF não muda | 45 s |
| 7 | O prontuário nasce com o animal | 45 s |
| 8 | Um nome, vários jeitos de chamar | 40 s |
| 9 | A cirurgia tem uma regra a mais | 50 s |
| 10 | A clínica soma tudo o que é cobrável | 50 s |
| 11 | A agenda se ordena sozinha | 40 s |
| 12 | Dado ruim × regra quebrada | 35 s |
| 13 | A demonstração | 50 s |
| 14 | Os erros que encontramos | 45 s |
| 15 | Da proposta ao código | 30 s |

## O que falar em cada parte

**1. Capa.** O VetCare é um sistema de gestão de uma clínica veterinária, em Java, de console e sem banco de dados. A apresentação segue um dia da clínica, do cadastro ao faturamento.

**2. O que o VetCare faz.** As seis funcionalidades da proposta: cadastro de tutores e veterinários, cadastro de cães e gatos ligados ao tutor, atendimentos com regra de preço, agenda, prontuário e faturamento. Todas existem no código e aparecem na demonstração.

**3. O diagrama da proposta.** Mostrar o UML que foi aprovado e o que estava errado nele: a `Clinica` isolada, ligada só à `Pessoa`; faltava a ligação `Atendimento` → `Veterinario`; a herança usava seta cheia em vez do triângulo vazado; não havia atributos, métodos, visibilidade nem multiplicidades; e `VendaProduto`, `StatusAtendimento` e `Comparable` não apareciam.

**4. O mapa.** Começar pela `Clinica`, no centro: ela agrega tutores, veterinários, atendimentos e vendas, e usa animais, prontuários e o contrato `Pagavel`. É a correção principal em relação ao diagrama do slide anterior. Mostrar as três famílias em volta (pessoas à esquerda, atendimentos à direita, animais embaixo) e as interfaces em cima.

**5. Três famílias.** `Pessoa`, `Animal` e `Atendimento` são abstratas: não existe "uma pessoa" solta, só um tutor ou um veterinário. Cada uma tem um método abstrato (`getDescricao`, `getEspecie`, `getTipo`) que obriga as filhas a se descreverem. As filhas chamam o construtor da mãe com `super(...)`.

**6. O CPF não muda.** Encapsulamento: os atributos são `private`, o CPF é `final` e não tem setter. O `normalizarCpf` guarda só os dígitos e recusa CPF com tamanho errado ou com todos os dígitos iguais. O `getAnimais()` devolve uma cópia que não pode ser alterada. Citar os quatro modificadores e onde cada um aparece.

**7. O prontuário nasce com o animal.** Composição: o `Animal` cria o `Prontuario` no próprio construtor, e o construtor do prontuário é de pacote, então ninguém fora do `modelo` cria um prontuário solto. Comparar com a agregação do `Tutor`: os animais existem sem o tutor.

**8. Um nome, vários jeitos de chamar.** Sobrecarga: construtores que repassam com `this(...)` (o telefone vira "não informado", a especialidade vira "Clínico geral") e os métodos `agendar` e `cadastrar`, com o mesmo nome e parâmetros diferentes.

**9. A cirurgia tem uma regra a mais.** Sobrescrita: a `Cirurgia` exige 24 horas de antecedência, faz só essa checagem e repassa o resto para o `super.agendar`. Polimorfismo: o `agendar(dia, hora)` do `Atendimento` nem sabe que a cirurgia existe, mas a regra vale nele também, porque quem decide qual versão roda é o objeto.

**10. A clínica soma tudo o que é cobrável.** O ponto alto: o `faturamentoTotal` monta uma `List<Pagavel>` com os atendimentos realizados e as vendas, e soma com um único `for`. Cada objeto calcula o próprio valor. A venda de ração não é um atendimento, mas entra porque é `Pagavel`. A cirurgia cancelada fica de fora. Total: R$ 390,00.

**11. A agenda se ordena sozinha.** O `Atendimento` implementa `Comparable`. Registramos fora de ordem (retorno, consulta, vacinação), e o `Collections.sort` usa o nosso `compareTo` para mostrar 14h, 15h e 16h. Quem não tem data vai para o fim.

**12. Dado ruim × regra quebrada.** Duas exceções próprias: `DadoInvalidoException` quando o dado é ruim (CPF curto, peso negativo) e `OperacaoInvalidaException` quando o dado é bom mas a regra foi quebrada (CPF repetido, cancelar o que já foi realizado). São unchecked: a demonstração captura e mostra a mensagem.

**13. A demonstração.** Mostrar a saída (ou rodar ao vivo): a cirurgia recusada com 2 horas de antecedência, a agenda ordenada, os prontuários e os três números: R$ 390,00 no total, R$ 300,00 amanhã e R$ 90,00 hoje.

**14. Os erros que encontramos.** Erros reais da implementação que o compilador não avisou: `||` no lugar de `&&`, `if`/`else` invertido na validação, `contains` comparando o objeto em vez do CPF, `==` em `String` e `return` dentro do laço. Todos apareceram testando casos fora do caminho feliz.

**15. Da proposta ao código.** O que evoluiu: a `Clinica` no centro, o cancelamento com efeito, o prontuário em uso, a `VendaProduto` implementada e as exceções. Agradecer e abrir para perguntas.

## Perguntas prováveis do professor

**1. Qual a diferença entre agregação e composição no projeto?**
Na agregação, a parte vive sem o todo: o `Tutor` agrupa animais que foram criados fora dele e continuam existindo se forem removidos. Na composição, a parte nasce e morre com o todo: o `Animal` cria o próprio `Prontuario` no construtor, e não existe prontuário sem animal.

**2. Por que `Atendimento` é uma classe abstrata e não uma interface?**
Porque ele tem estado e comportamento comuns: id, animal, veterinário, data, status e as regras de `agendar`, `cancelar` e `realizar`. Uma interface só define o contrato. O que é contrato puro (`Pagavel`, `Agendavel`) ficou em interface.

**3. Qual a diferença entre sobrecarga e sobrescrita?**
Sobrecarga é o mesmo nome com parâmetros diferentes, na mesma classe: os dois `agendar` do `Atendimento` e os dois `cadastrar` da `Clinica`. Sobrescrita é a filha trocar a versão da mãe, com a mesma assinatura: o `agendar(LocalDateTime)` da `Cirurgia`, o `calcularValor` de cada atendimento.

**4. Por que os atributos do `Atendimento` são `protected`?**
Para que as subclasses possam usá-los diretamente, sem que classes de fora mexam neles. É o meio-termo entre `private` e `public`, e veio da proposta. Hoje as filhas não precisam acessá-los, mas um tipo novo de atendimento poderia, por exemplo, calcular o preço pelo peso do `animal`.

**5. Por que o construtor de `Prontuario` é de pacote?**
Para reforçar a composição: só classes do pacote `modelo`, na prática o `Animal`, conseguem criar um prontuário. A `Clinica` e o `Main` usam o prontuário, mas não criam um solto.

**6. O que acontece se chamar `agendar(dia, hora)` numa `Cirurgia`?**
A regra das 24 horas vale. O `agendar(dia, hora)` é do `Atendimento` e chama `agendar(LocalDateTime.of(dia, hora))`; como o objeto é uma `Cirurgia`, roda a versão sobrescrita dela. É polimorfismo.

**7. Por que o contador de id é `static`?**
Porque ele precisa ser um só para a classe inteira, compartilhado por todos os atendimentos, como a máquina de senhas de um banco. Se fosse um atributo comum, cada atendimento teria o seu contador e todos teriam id 1.

**8. Por que criar exceções próprias?**
Para separar os dois tipos de erro: dado inválido e regra de negócio quebrada. O nome da exceção já diz o que aconteceu, e a mensagem vai em português para quem usa o sistema.

**9. Como o `faturamentoTotal()` soma objetos de tipos diferentes?**
Todos são `Pagavel`. A clínica monta uma `List<Pagavel>` e chama `calcularValor()` em cada item sem saber o tipo; cada objeto usa a sua própria versão. É polimorfismo por interface.

**10. O que muda para criar um novo tipo de atendimento, como `BanhoETosa`?**
Só uma classe nova, `BanhoETosa extends Atendimento`, implementando `getTipo()` e `calcularValor()`. A `Clinica`, a agenda e o faturamento não mudam, porque trabalham com `Atendimento` e `Pagavel`.

**11. Por que o tutor conhece o animal, mas o animal não conhece o tutor?**
Para não manter duas referências que precisariam ficar sempre sincronizadas. Quando é preciso saber se um animal tem tutor, a `Clinica` percorre os tutores cadastrados.

**12. Por que a `Clinica` é a classe central?**
Porque é ela que aplica as regras que envolvem várias classes ao mesmo tempo: CPF repetido entre tutores e veterinários, atendimento de animal sem tutor, conflito de horário do veterinário, escrita no prontuário e faturamento. As outras classes cuidam só de si mesmas.
