package com.julia.helpdesk;

import org.bson.Document;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoHealthCheck {

    @Bean
    CommandLineRunner testarConexao(MongoTemplate mongoTemplate) {
        return args -> {
            try {
                // Envia um comando "ping" direto para o banco
                Document resultado = mongoTemplate.executeCommand("{ ping: 1 }");
                System.out.println("✅ Conexão com MongoDB estabelecida! Resposta: " + resultado.toJson());
            } catch (Exception e) {
                System.err.println("❌ Falha ao conectar no MongoDB: " + e.getMessage());
            }
        };
    }
}
