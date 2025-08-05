package com.learn.spel.evaluationcontext.test;

import com.learn.spel.evaluationcontext.Simple;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.SimpleEvaluationContext;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;

@Component
@Slf4j
public class StandardEvaluationContextTest {
    private final ExpressionParser parser = new SpelExpressionParser();
    @PostConstruct
    public void init() {
        log.info("StandardEvaluationContext Test");
        Simple simple = new Simple();
        simple.booleanList.add(true);
        StandardEvaluationContext standardEvaluationContext = new StandardEvaluationContext(simple);
        Object value = parser.parseExpression("'hello world'").getValue(standardEvaluationContext);
        String result = ObjectUtils.nullSafeToString(value);
        log.info(result);
        log.info("------------------------");

    }
}
