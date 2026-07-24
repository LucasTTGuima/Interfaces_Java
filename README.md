# Interfaces Java
Exercício resolvido que simula uma locadora de carros. 

## Funcionamento
O programa solicita um modelo de carro, uma data de retirada, uma data de retorno, o valor da locação por hora e por dia. 
Após apresentados os dados, o programa retorna uma Fatura, contendo o Pagamento básico, o valor do Imposto e o Pagamento total.

## Versões
Na primeira versão, o programa não possui Interfaces, com isso caso a operação "BrazilTaxService", precise ser alterada, a manutenção deverá ser feita em diversos pontos do programa, sendo essa versão mais limitada. 

Já na segunda versão, uma Interface chamada "TaxService" é implementada, funcionando como uma classe genérica, assim, numa necessidade de alteração de serviço de imposto, a manutenção só deverá ser feita em dois locais: no programa principal e na classe que calcula o imposto do país. Além disso, podem ser implementadas diversas classes de impostos de outros países, sendo implementadas pela interface "TaxService".

### Tecnologias
-JAVA
-Spring/Eclipse
