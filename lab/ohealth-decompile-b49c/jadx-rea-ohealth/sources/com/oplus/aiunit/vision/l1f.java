package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import okhttp3.internal.Util;

/* loaded from: classes8.dex */
public class l1f {
    public static Map<String, Properties> a = new HashMap();

    public static Properties a(Context context, String str) throws Throwable {
        Properties properties = a.get(str);
        if (properties != null) {
            return properties;
        }
        Properties propertiesB = b(context, str);
        if (propertiesB != null) {
            a.put(str, propertiesB);
        }
        return propertiesB;
    }

    public static Properties b(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        Properties properties = new Properties();
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
        } catch (Exception unused) {
            inputStreamOpen = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            properties.load(inputStreamOpen);
            if (inputStreamOpen != null) {
                Util.closeQuietly(inputStreamOpen);
            }
            return properties;
        } catch (Exception unused2) {
            if (inputStreamOpen != null) {
                Util.closeQuietly(inputStreamOpen);
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStreamOpen;
            if (inputStream != null) {
                Util.closeQuietly(inputStream);
            }
            throw th;
        }
    }
}
