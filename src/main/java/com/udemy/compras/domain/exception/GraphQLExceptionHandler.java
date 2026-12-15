package com.udemy.compras.domain.exception;

import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.web.bind.annotation.ControllerAdvice;


import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;

@ControllerAdvice
public class GraphQLExceptionHandler {
	

	@GraphQlExceptionHandler(BusinessException.class)
    public GraphQLError handleBusinessException(BusinessException ex, DataFetchingEnvironment env) {
        return GraphQLError.newError()
                .errorType(ErrorType.BAD_REQUEST)
                .message(ex.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }
	
	@GraphQlExceptionHandler(Exception.class)
    public GraphQLError handleGenericException(Exception ex, DataFetchingEnvironment env) {

		System.err.println("\n ERRO: " + ex.getMessage() + "\n ");

        return GraphQLError.newError()
                .errorType(ErrorType.INTERNAL_ERROR)
                .message("Ocorreu um erro interno ao processar a solicitação. Tente novamente mais tarde.")
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }
	
}
