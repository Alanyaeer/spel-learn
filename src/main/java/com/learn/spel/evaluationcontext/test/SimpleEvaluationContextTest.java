package com.learn.spel.evaluationcontext.test;

import com.learn.spel.evaluationcontext.Simple;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.SimpleEvaluationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
@Slf4j
public class SimpleEvaluationContextTest {
    private final ExpressionParser parser = new SpelExpressionParser();
    @PostConstruct
    public void init() {
        log.info("Simple modify data");
        Simple simple = new Simple();
        simple.booleanList.add(true);
        EvaluationContext context = SimpleEvaluationContext.forReadOnlyDataBinding().build();
        parser.parseExpression("booleanList[0]").setValue(context, simple, "false");
        log.info(simple.booleanList.toString());
        log.info("------------------------");

    }

}
