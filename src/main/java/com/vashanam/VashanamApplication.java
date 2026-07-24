package com.vashanam;

import com.vashanam.ui.VashanamUI;
import javafx.application.Application;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public class VashanamApplication {

    public static ConfigurableApplicationContext context;

    public static void main(String[] args) {

        context = new SpringApplicationBuilder(VashanamConfig.class)
                .headless(false)
                .run(args);

        Application.launch(VashanamUI.class, args);

    }

}