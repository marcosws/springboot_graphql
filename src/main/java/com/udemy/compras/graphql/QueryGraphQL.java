package com.udemy.compras.graphql;



import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;


@Controller
public class QueryGraphQL{
	

	@QueryMapping
    public String hello() {
        return "Hello GraphQL";
    }

    @QueryMapping
    public int soma(@Argument Integer a, @Argument Integer b) {
        int primeiro = (a != null) ? a : 0;
        int segundo = (b != null) ? b : 0;
        return primeiro + segundo;
    }

}
