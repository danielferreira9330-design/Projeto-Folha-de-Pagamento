# Simulador de folha de pagamento em Java

Projeto acadêmico de terminal para cadastrar colaboradores e calcular remuneração em três modalidades: salário-base, comissão sobre vendas e bônus por produção. Usa herança e sobrescrita de métodos para especializar o cálculo por tipo de colaborador.

> Simulação para estudo. Não contempla impostos, encargos ou regras trabalhistas reais.

## Executar

Requer JDK instalado. Na pasta do repositório:

```sh
javac -d out *.java
java -cp out FolhadePagamento.Main
```

No menu, cadastre colaboradores nas opções 1 a 3 e escolha 4 para gerar a folha. Os dados são mantidos apenas durante a execução.

Exemplo com dados fictícios: escolha `1`, informe `Ana` e matrícula `001`; depois escolha `4`. O salário total exibido será `R$ 2000.0`.

## Estrutura

- `Colaborador.java`: dados comuns e salário-base.
- `Padrao.java`, `Comissionado.java`, `Producao.java`: modalidades de cálculo.
- `Main.java`: menu e entrada de dados via `Scanner`.
