/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class BuildProperties {
    private static final Map<String, String> MAP;

    private BuildProperties() {
        throw new IllegalStateException("No instances");
    }

    public static Map<String, String> getBuildProperties() {
        return MAP;
    }

    static {
        LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
        map.put("project.version", "2.7.0");
        map.put("git.build.version", "2.7.0");
        map.put("git.commit.id.abbrev", "981f1c2");
        map.put("git.commit.id.describe", "981f1c2");
        map.put("git.commit.id.full", "981f1c2bfb70eaf83e7e0ad24820760e5f43814e");
        map.put("git.commit.time", "2023-08-04T13:45:30+02:00");
        map.put("git.dirty", "false");
        MAP = Collections.unmodifiableMap(map);
    }
}

