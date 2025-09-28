package com.firstconnect.ems.service;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Component;

@Component
public class TempCodeGenerator {
    public String generate() {
        return "TMP-" + RandomStringUtils.randomAlphanumeric(8).toUpperCase();
    }
}
