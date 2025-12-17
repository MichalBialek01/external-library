package com.example.libaryexample;

import com.example.libaryexample.api.BookRestClient;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@AutoConfiguration //Oznaczenie, że to jest klasa auto-konfiguracji spring (wraz z spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports)
@ConditionalOnClass(BookRestClient.class) // Warunek, że konfiguracja zadziała, jeżeli w classpath jest zdefinowana klasa (BookRestClient)
@ConditionalOnProperty(prefix="library", name="enabled", havingValue="true", matchIfMissing=false) // Warunek oparty o konfigurację. Aktualnie w projekcie docelowym w konfiguracji musi być library.enabled = true. Jeżeli nie ma to, nie będzie działało
public class LibraryConfiguration {

    @Bean
    @ConditionalOnMissingBean // Stwórz beana, tylko wtedy, kiedy nie ma takiego (jeżeli jest, to nie będzie nadpisany, i ten nie zostanie utwrzony)
    public BookRestClient bookRestClient() {
        return new BookRestClient();
    }

}
