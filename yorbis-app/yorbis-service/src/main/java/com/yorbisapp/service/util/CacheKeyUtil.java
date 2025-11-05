package com.yorbisapp.service.util;


public final class CacheKeyUtil {
    private CacheKeyUtil() {}

    public static String key(String prefix, String... parts) {
        if (parts == null || parts.length == 0) return prefix;
        return prefix + ":" + String.join(":", parts);
    }
}
