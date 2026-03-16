package com.bench.recetas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@Configuration
public class DynamoDbConfig {

    @Value("${aws.region}")
    private String region;

    // Opcionales: si no se definen en properties, el SDK buscará en ~/.aws/credentials o variables de entorno
    @Value("${aws.accessKeyId:#{null}}")
    private String accessKey;

    @Value("${aws.secretAccessKey:#{null}}")
    private String secretKey;

    @Bean
    public DynamoDbClient dynamoDbClient() {

        software.amazon.awssdk.services.dynamodb.DynamoDbClientBuilder builder = DynamoDbClient.builder()
                .region(Region.of(region));

        // Si se proporcionan claves en properties, usamos StaticCredentialsProvider
        if (accessKey != null && secretKey != null) {
            AwsBasicCredentials awsCreds = AwsBasicCredentials.create(accessKey, secretKey);
            builder.credentialsProvider(StaticCredentialsProvider.create(awsCreds));
        }
        // Si no, el SDK buscará automáticamente en ~/.aws/credentials o variables de entorno

        return builder.build();
    }

    @Bean
    public DynamoDbEnhancedClient enhancedClient(DynamoDbClient dynamoDbClient) {
        return DynamoDbEnhancedClient.builder()
                .dynamoDbClient(dynamoDbClient)
                .build();
    }
}