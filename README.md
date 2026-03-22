# Catálogo de Filmes

Sistema de busca e catalogação de filmes desenvolvido em Java, consumindo a API do OMDB.

## O que o sistema faz

- Busca filmes pelo título em inglês usando a API do OMDB
- Exibe título, ano de lançamento e descrição de cada filme
- Salva os filmes buscados em uma lista
- Ordena a lista por ano de lançamento ao final
- Valida a entrada do usuário no menu

## Tecnologias utilizadas

- **HttpClient** — requisições HTTP para a API
- **Gson** — desserialização do JSON retornado pela API
- **Records** — `Filme` e `FilmeOmdb` para representar os dados
- **ArrayList + Collections.sort** — armazenamento e ordenação dos filmes
- **Comparable** — critério de ordenação por ano de lançamento

## Como executar

1. Clone o repositório
2. Adicione sua chave da API do OMDB em `ApiService.java`
    - Crie sua chave gratuitamente em [omdbapi.com](https://www.omdbapi.com/)
3. Execute a classe `Main.java`

## Exemplo de uso
```
Digite o filme que está buscando (em inglês):
Inception

Título: Inception
Ano: 2010
Descrição: A thief who steals corporate secrets...

Deseja buscar outro filme? 1 - Sim / 0 - Sair
```

## Aprendizados

- Consumo de API REST com `HttpClient`
- Conversão de JSON para objetos Java com `Gson`
- Uso de `Records` para modelagem de dados
- Ordenação de objetos com `Comparable` e `Collections.sort`
- Validação de entrada do usuário