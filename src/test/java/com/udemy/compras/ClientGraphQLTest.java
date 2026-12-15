package com.udemy.compras;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.graphql.test.autoconfigure.GraphQlTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.graphql.test.tester.GraphQlTester;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.udemy.compras.domain.Client;
import com.udemy.compras.domain.ClientService;
import com.udemy.compras.graphql.ClientGraphQL;
import com.udemy.compras.graphql.config.GraphQLScalarConfig;

@GraphQlTest(controllers = ClientGraphQL.class)
@Import({GraphQLScalarConfig.class, ClientGraphQLTest.TestCacheConfig.class})
public class ClientGraphQLTest {
	
	@TestConfiguration
    static class TestCacheConfig {
        @Bean
        CacheManager cacheManager() {
            return new ConcurrentMapCacheManager();
        }
    }

    @Autowired
    private GraphQlTester graphQlTester;

    @MockitoBean
    private ClientService clientService;

    @Test
    void shouldReturnClientById() {
        Client mockClient = new Client();
        mockClient.setId(1L);
        mockClient.setName("Marcos");
        mockClient.setEmail("marcos@exemplo.com");

        when(clientService.findById(1L)).thenReturn(mockClient);

        graphQlTester
        .documentName("client")
        .variable("id", 1)
        .execute()
        .path("client").hasValue()
        .path("client.id").entity(String.class).isEqualTo("1")
        .path("client.name").entity(String.class).isEqualTo("Marcos")
        .path("client.email").entity(String.class).isEqualTo("marcos@exemplo.com");
    }
}
