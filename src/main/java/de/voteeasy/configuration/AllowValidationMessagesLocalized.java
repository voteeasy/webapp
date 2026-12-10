package de.voteeasy.configuration;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

@Configuration
public class AllowValidationMessagesLocalized {

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:voteeasy");
        messageSource.setDefaultEncoding("UTF-8"); // albeit IDE encodes as ISO-8859-1 and does not apply native2ascii conversion
        return messageSource;
    }

    // inject our own message source into the validation factory of Hibernate
    @Bean
    public LocalValidatorFactoryBean validator(final MessageSource messageSource) {
        LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
        bean.setValidationMessageSource(messageSource);
        return bean;
    }

}