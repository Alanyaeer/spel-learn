package com.learn.spel.evaluationcontext.test;

import com.learn.spel.evaluationcontext.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.context.expression.BeanFactoryResolver;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.SimpleEvaluationContext;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import javax.annotation.PostConstruct;

@Component
@Slf4j
public class FunctionEvaluationParserTest implements BeanFactoryAware {
    private BeanFactory beanFactory;
    private StandardEvaluationContext evaluationContext = new StandardEvaluationContext();

    @PostConstruct
    public void init () throws NoSuchMethodException {
        ExpressionParser parser = new SpelExpressionParser();

        EvaluationContext context = SimpleEvaluationContext.forReadOnlyDataBinding().build();
        context.setVariable("reverseString",
                StringUtils.class.getMethod("reverseString", String.class));

        // evaluates to "olleh"
        String helloWorldReversed = parser.parseExpression(
                "#reverseString('hello')").getValue(context, String.class);

        log.info("Function parser helloWorldReversed: {}", helloWorldReversed);


        log.info("测试Bean Expression");
        // 注意这里的@xxx， xxx必须是beanName， 如果没有特殊指定必须是类名的开头换成小写
        String express = "@parserConfigurationTest.testPrint()";
        Object value = new SpelExpressionParser().parseExpression(express).getValue(evaluationContext);

        String s = ObjectUtils.nullSafeToString(value);
        log.info("拿到的值为: {}", s);

        log.info("------------------------");
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
        this.evaluationContext.setBeanResolver(new BeanFactoryResolver(beanFactory));
    }
}
