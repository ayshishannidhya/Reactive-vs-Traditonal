package com.reactive.runner;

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

import com.reactive.repo.CustomerRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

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
        var atomicInteger = new AtomicInteger(0);
        log.info("starting");
        this.repository.findAll()
                .doOnNext(c -> {
                    // for every customer, increment
                    // print for every million
                    var count = atomicInteger.incrementAndGet();
                    if (count % 1_000_000 == 0) {
                        log.info("{}", count);
                    }
                })
                .then()
                .block(); // for demo
        log.info("done");
        System.exit(SpringApplication.exit(applicationContext, () -> 0));
    }

}
