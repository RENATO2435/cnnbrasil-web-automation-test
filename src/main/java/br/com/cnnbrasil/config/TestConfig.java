
package br.com.cnnbrasil.config;

import org.aeonbits.owner.Config;

@Config.Sources({
        "classpath:config/${env}.properties",
        "classpath:config/default.properties"
})
public interface TestConfig extends Config {
    @Key("baseUrl") String baseUrl();
    @Key("browser") @DefaultValue("chrome") String browser();
    @Key("headless") @DefaultValue("false") boolean headless();
    @Key("timeout") @DefaultValue("10") int timeout();
}
