package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes11.dex */
public class k1f {
    public static final String a = "k1f";
    public static Map<String, Properties> b = new HashMap();

    public static Properties a(Context context, String str) throws IOException {
        Properties properties = b.get(str);
        if (properties != null) {
            return properties;
        }
        Properties propertiesB = b(context, str);
        if (propertiesB != null) {
            b.put(str, propertiesB);
        }
        return propertiesB;
    }

    public static Properties b(Context context, String str) throws IOException {
        Properties properties = new Properties();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                properties.load(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return properties;
            } finally {
            }
        } catch (Exception e) {
            f2b.g(a, e.getMessage());
            return null;
        }
    }
}
