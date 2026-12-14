package com.udemy.compras.graphql.config;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

import graphql.GraphQLContext;
import graphql.execution.CoercedVariables;
import graphql.language.StringValue;
import graphql.language.Value;
import graphql.schema.Coercing;
import graphql.schema.CoercingParseLiteralException;
import graphql.schema.CoercingParseValueException;
import graphql.schema.CoercingSerializeException;
import graphql.schema.GraphQLScalarType;

@Configuration
public class GraphQLScalarConfig {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer() {
        GraphQLScalarType dateScalar = GraphQLScalarType.newScalar()
                .name("Date")
                .description("Custom Date scalar for java.util.Date")
                .coercing(new Coercing<Date, String>() {

                    @Override
                    public String serialize(Object dataFetcherResult, GraphQLContext graphQLContext, Locale locale)
                            throws CoercingSerializeException {
                        if (dataFetcherResult instanceof Date date) {
                            return new SimpleDateFormat(DATE_PATTERN).format(date);
                        }
                        throw new CoercingSerializeException("Expected a Date object.");
                    }

                    @Override
                    public Date parseValue(Object input, GraphQLContext graphQLContext, Locale locale)
                            throws CoercingParseValueException {
                        if (input instanceof String dateStr) {
                            return parseDate(dateStr);
                        }
                        throw new CoercingParseValueException("Expected a String for Date.");
                    }

                    @Override
                    public Date parseLiteral(Value<?> input, CoercedVariables variables,
                            GraphQLContext graphQLContext, Locale locale) throws CoercingParseLiteralException {
                        if (input instanceof StringValue stringValue) {
                            try {
                                return parseDate(stringValue.getValue());
                            } catch (CoercingParseValueException e) {
                                throw new CoercingParseLiteralException(e.getMessage());
                            }
                        }
                        throw new CoercingParseLiteralException("Expected a StringValue for Date.");
                    }

                    private Date parseDate(String dateStr) {
                        try {
                            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
                            sdf.setLenient(false);
                            return sdf.parse(dateStr);
                        } catch (ParseException e) {
                            throw new CoercingParseValueException(
                                    "Invalid date format: '" + dateStr + "'. Expected " + DATE_PATTERN);
                        }
                    }
                })
                .build();

        return wiringBuilder -> wiringBuilder.scalar(dateScalar);
    }
}
