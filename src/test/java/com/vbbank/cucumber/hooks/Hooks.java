package com.vbbank.cucumber.hooks;

import com.vbbank.core.Config;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    public static final ThreadLocal<TestContext> CTX = ThreadLocal.withInitial(TestContext::new);

    @Before
    public void beforeScenario() throws Exception {
        CTX.get().start();
        CTX.get().driver.get(Config.baseUrl());
    }

    @After
    public void afterScenario() {
        CTX.get().stop();
        CTX.remove();
    }
}
