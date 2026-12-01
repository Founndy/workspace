# Ajustes da proposta para a apresentação final

A proposta aprovada tinha 16 slides. A apresentação final foi refeita do zero, mas tudo o que a proposta mostrava continua presente. Esta lista diz onde cada parte foi parar e o que mudou.

| Proposta | O que mudou | Na apresentação final |
|---|---|---|
| 1–2: clínica veterinária, Java, console, sem banco | sem mudança | Slide 1 |
| 3: as seis funcionalidades | sem mudança; todas existem no código | Slide 2 |
| 4: mapa conteúdo → código | virou a tabela do README | README |
| 5: diagrama de classes | **UML novo**, com a `Clinica` no centro, multiplicidades, visibilidade e setas corretas | Slide 3 |
| 6: `Prontuario` | o construtor agora é **de pacote**, e só o `Animal` cria prontuários | Slide 6 |
| 7: `Animal`, modificadores, CPF sem setter | o `setPeso` agora **lança exceção** em vez de ignorar o valor; entrou o `normalizarCpf` | Slide 5 |
| 8: as três hierarquias | `Pessoa` e `Animal` ganharam métodos abstratos; `Gato` e `Cirurgia` foram definidos | Slide 4 |
| 9: `Atendimento` abstrata | ganhou status (`StatusAtendimento`), id `static` e `Comparable` | Slides 4 e 10 |
| 10: interfaces e `VendaProduto` | a `VendaProduto` foi **implementada** e entra no faturamento | Slide 9 |
| 11: regras de preço e `faturamentoTotal` | preços em **constantes** e faturamento **só de realizados** | Slide 9 |
| 12: sobrecarga | sem mudança; somou o `cadastrar` da `Clinica` | Slide 7 |
| 13: associação, agregação, composição | sem mudança | Slides 3 e 6 |
| 14: demonstração no `main` | **demo corrigida**: cadastros na clínica, todos os atendimentos agendados, datas relativas | Slide 12 |
| 15: pacotes e próximos passos | entraram os pacotes **`excecao`** e **`util`**; exceções e ordenação, que eram próximos passos, já estão feitas; persistência continua como próximo passo | Slides 11, 10 e 14 |
| 16: conclusão | substituída pelos erros encontrados e pela evolução da proposta | Slides 13 e 14 |

Slide novo, sem equivalente na proposta: **8, A cirurgia tem uma regra a mais** (sobrescrita do `agendar` e polimorfismo).
