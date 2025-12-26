package com.example.openfeature.config;

import dev.openfeature.contrib.providers.flagd.Config;
import dev.openfeature.contrib.providers.flagd.FlagdOptions;
import dev.openfeature.contrib.providers.flagd.FlagdProvider;
import dev.openfeature.sdk.OpenFeatureAPI;
import dev.openfeature.sdk.ProviderEvent;
import dev.openfeature.sdk.exceptions.OpenFeatureError;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;

import java.time.Duration;

@Configuration
public class OpenFeatureConfig {

    @Bean
    public OpenFeatureAPI openFeatureAPI() {
        final OpenFeatureAPI openFeatureAPI = OpenFeatureAPI.getInstance();
        try {
            FlagdProvider provider = new FlagdProvider(
                    FlagdOptions.builder()
                            /*.resolverType(Config.Resolver.FILE)
                            .offlineFlagSourcePath("C:/Users/Dell/Desktop/flags.flagd.json") // Path to your JSON file*/
                            .resolverType(Config.Resolver.IN_PROCESS)
                            .host("127.0.0.1")
                            .port(8015)
                            .deadline(1000)
                            .build()
            );
            openFeatureAPI.setProviderAndWait(provider);
        } catch (OpenFeatureError e) {
            throw new RuntimeException("Failed to set OpenFeature provider", e);
        }

        return openFeatureAPI;
    }
//    @EventListener
//    public void onProviderEvent(ProviderEvent event) {
//        if (event.compareTo(ProviderEvent.PROVIDER_CONFIGURATION_CHANGED)==0) {
//            openFeatureAPI().getClient().  // Manual invalidation
//        }
//    }


}