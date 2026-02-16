package com.traditional.runner;

import com.traditional.repo.CustomerRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

/*
 * Copyright (c) 2026 Ayshi Shannidhya Panda. All rights reserved.
 *
 * This source code is confidential and intended solely for internal use.
 * Unauthorized copying, modification, distribution, or disclosure of this
 * file, via any medium, is strictly prohibited.
 *
 * Project: reactive-vs-traditional
 * Author: Ayshi Shannidhya Panda
 * Created on: 16-02-2026
 */

@Service
@ConditionalOnProperty(value = "efficiency.test", havingValue = "true")
public class EfficiencyTestRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(EfficiencyTestRunner.class);

    @Autowired
    private CustomerRepo repository;

    @Autowired
    private ApplicationContext applicationContext;

    @Override
    public void run(String... args) {
        log.info("starting");
        var list = this.repository.findAll();
        log.info("list size: {}", list.size());
        log.info("completed");
        System.exit(SpringApplication.exit(applicationContext, () -> 0));
    }

}
