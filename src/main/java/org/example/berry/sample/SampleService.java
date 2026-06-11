package org.example.berry.sample;

import org.example.berry.annotation.LogTime;

import java.util.logging.Logger;

public class SampleService {

    private static final Logger LOGGER = Logger.getLogger(SampleService.class.getName());

    @LogTime
    public void performTask() {
        LOGGER.info("Perform some task");
    }

}
