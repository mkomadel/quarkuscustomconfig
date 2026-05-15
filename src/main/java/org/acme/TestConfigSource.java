/*
 * Copyright (c) 2000 - 2021 by Raiffeisen Software GmbH.
 * All rights reserved.
 *
 */
package org.acme;

import java.io.IOException;
import java.util.Properties;
import java.util.Set;

import org.eclipse.microprofile.config.spi.ConfigSource;


//@StaticInitSafe using StaticInitSafe works
public class TestConfigSource implements ConfigSource {

    Properties prop = new Properties();

    public TestConfigSource() throws IOException {
        prop.put("test.property", "testValue");
    }

    @Override
    public int getOrdinal() {
        return 10;
    }

    @Override
    public Set<String> getPropertyNames() {
        return prop.stringPropertyNames();
    }

    @Override
    public String getValue(final String propertyName) {
        return prop.getProperty(propertyName);
    }

    @Override
    public String getName() {
        return TestConfigSource.class.getSimpleName();
    }
}
