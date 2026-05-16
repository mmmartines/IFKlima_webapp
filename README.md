# Estação Meteorológica - Projeto Integrador

Este projeto é um Sistema Web para monitoramento de dados coletados por uma Estação Meteorológica baseada em Arduino. Ele permite a visualização em tempo real, geração de gráficos, relatórios em PDF e planilhas (Excel/ODS) dos dados climáticos.

## 🚀 Tecnologias Utilizadas

### Backend
- **Java (Servlets & JSP)**: Linguagem principal do servidor.
- **Hibernate**: Framework ORM para persistência de dados.
- **PostgreSQL**: Banco de dados relacional.
- **Apache POI**: Geração de planilhas Excel.
- **iText**: Geração de documentos PDF.
- **JFreeChart**: Geração de gráficos no lado do servidor.
- **Apache Commons Email**: Envio de notificações por e-mail.

### Frontend
- **HTML5 & CSS3**
- **JavaScript & jQuery**
- **Bootstrap**: Framework CSS para design responsivo.
- **Chart.js**: Visualização de dados em gráficos dinâmicos.
- **DataTables**: Manipulação avançada de tabelas.
- **Font Awesome**: Ícones vetoriais.

### Hardware (Integração)
- **Arduino**: Captura de dados dos sensores.
- **Sensores suportados**:
    - DHT11 (Temperatura e Umidade)
    - BMP180 (Pressão Atmosférica e Temperatura)
    - Biruta (Direção do Vento)
    - Anemômetro (Velocidade do Vento)
    - Pluviômetro (Volume de Chuva)
    - LDR (Luminosidade)
    - LM35 (Temperatura da Estação)
    - Sensores de Umidade de Solo e Ultravioleta (UVM30A)

## 📋 Funcionalidades
- Monitoramento de variáveis climáticas (Temperatura, Umidade, Pressão, Vento, Chuva, etc.).
- Cálculo de Ponto de Orvalho e Pressão Relativa.
- Visualização de gráficos históricos.
- Geração de relatórios e planilhas de dados.
- Gestão de usuários e estações.
- Verificação de índices de saúde relacionados ao clima.

## 🛠️ Configuração do Ambiente

1. **Banco de Dados**: Configure uma instância do PostgreSQL e execute o script SQL de criação das tabelas (se disponível).
2. **IDE**: Importe o projeto no Eclipse IDE (com suporte a Web Tools Platform - WTP).
3. **Servidor**: Utilize o Apache Tomcat 8 ou superior para rodar a aplicação.
4. **Dependências**: As bibliotecas necessárias encontram-se em `WebContent/WEB-INF/lib`.

---
*Projeto Integrador - Entrega Final*
