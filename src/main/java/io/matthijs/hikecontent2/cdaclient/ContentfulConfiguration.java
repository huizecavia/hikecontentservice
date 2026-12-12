package io.matthijs.hikecontent2.cdaclient;

import com.contentful.java.cda.CDAClient;
import com.contentful.java.cda.CDAEntry;


@Configuration
public class ContentfulConfiguration {

    @Bean
    public CDAClient cdaClient(
            @Value("${contentful.space-id}") String spaceId,
            @Value("${contentful.token}") String token) {

        return CDAClient.builder()
                .setSpace(spaceId)
                .setToken(token)
                .build();
    }
}