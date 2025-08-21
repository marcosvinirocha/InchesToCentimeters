# InchesToCentimeters

Aplicativo Android simples para converter polegadas em centímetros.

## Descrição

Este aplicativo permite ao usuário inserir um valor em polegadas e converter esse valor para centímetros. A conversão é feita usando a fórmula padrão onde 1 polegada equivale a 2,54 centímetros.

## Funcionalidades

- Interface intuitiva com campo para inserção de valor
- Botão para realizar a conversão
- Exibição do resultado em centímetros
- Tratamento de erro para campos vazios

## Tecnologias Utilizadas

- Kotlin
- Android SDK
- AndroidX
- ConstraintLayout

## Como Usar

1. Digite um valor numérico no campo de texto
2. Clique no botão "Convert"
3. O resultado em centímetros será exibido abaixo do botão



## Estrutura do Projeto

```
app/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/marcosudia/inchestocentimeters/
│   │   │       └── MainActivity.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml
│   │   │   ├── values/
│   │   │   │   ├── strings.xml
│   │   │   │   ├── colors.xml
│   │   │   │   └── themes.xml
│   │   │   └── drawable/
│   │   └── AndroidManifest.xml
```

## Como Executar

1. Clone este repositório
2. Abra o projeto no Android Studio
3. Construa o projeto usando `Build > Make Project`
4. Execute o aplicativo em um dispositivo ou emulador

## Desenvolvimento

Este projeto foi criado como um exemplo simples de aplicativo Android para conversão de unidades. O código segue as práticas recomendadas do Android com:
- Uso do padrão de arquitetura recomendado
- Componentes do AndroidX
- Interface responsiva usando ConstraintLayout

## Contribuição

Para contribuir com este projeto:
1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)
4. Push para a branch (`git push origin feature/nova-feature`)
5. Abra um Pull Request

## Licença

Este projeto é um exemplo educacional e não possui uma licença específica.