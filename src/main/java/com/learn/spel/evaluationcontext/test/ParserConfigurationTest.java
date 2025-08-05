package com.learn.spel.evaluationcontext.test;

import com.learn.spel.evaluationcontext.Demo;
import com.learn.spel.evaluationcontext.MyMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.SpelCompilerMode;
import org.springframework.expression.spel.SpelParserConfiguration;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
@Slf4j
public class ParserConfigurationTest {
    private final ExpressionParser parser = new SpelExpressionParser();
    @PostConstruct
    public void init() {
        log.info("turn on the mode");
        // Turn on:
        // - auto null reference initialization
        // - auto collection growing
        // 我们可以修改 Parser的配置，来达成我们的一些想法

        // 切换为 compiler 模式提高性能
        SpelParserConfiguration config = new SpelParserConfiguration(true, true);

        ExpressionParser parser = new SpelExpressionParser(config);

        Expression expression = parser.parseExpression("list[3]");

        Demo demo = new Demo();

        Object o = expression.getValue(demo);
        log.info("当前Demo的list的长度为：{}", demo.getList().size());


        log.info("性能提高校验");

        SpelParserConfiguration config1 = new SpelParserConfiguration(SpelCompilerMode.IMMEDIATE,
                this.getClass().getClassLoader());

        SpelExpressionParser parser1 = new SpelExpressionParser(config1);

        Expression expr = parser1.parseExpression("payload");

        MyMessage message = new MyMessage("323432");

        Object payload = expr.getValue(message);
        log.info("输出的结果为：{}", payload);
        log.info("------------------------");

    }
    public String testPrint(){
        log.info("testPrint");
        return "testPrint";
    }
}
