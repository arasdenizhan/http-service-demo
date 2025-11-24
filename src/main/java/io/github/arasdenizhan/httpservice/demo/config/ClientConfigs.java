package io.github.arasdenizhan.httpservice.demo.config;

import io.github.arasdenizhan.httpservice.demo.client.CurrencyHttpClient;
import io.github.arasdenizhan.httpservice.demo.config.properties.CurrencyApiProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ClientConfigs {
    private final CurrencyApiProperties apiProperties;

    public ClientConfigs(CurrencyApiProperties apiProperties) {
        this.apiProperties = apiProperties;
    }

    @Bean
    public RestClient restClient(){
        return RestClient.create(apiProperties.getUrl());
    }

    @Bean
    public WebClient webClient(){
        return WebClient.builder().baseUrl(apiProperties.getUrl()).build();
    }

    @Bean
    public CurrencyHttpClient currencyHttpClient(WebClient webClient){
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(
                WebClientAdapter.create(webClient)
        ).build();
        return factory.createClient(CurrencyHttpClient.class);
    }
}
