
package com.example;

import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

public class HoenApplication extends Application<HoenConfiguration> {
    public static void main(String[] args) throws Exception {
        new HoenApplication().run(args);
    }

    @Override
    public void run(HoenConfiguration configuration, Environment environment) {
        environment.jersey().register(new HoenResource());
    }
}
