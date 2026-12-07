package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
/* loaded from: classes3.dex */
public class ita {
    public static final tg8 b = new tg8("LibraryVersion", "");
    public static final ita c = new ita();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    @VisibleForTesting
    public ita() {
    }

    @NonNull
    public static ita a() {
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b8  */
    @NonNull
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(@NonNull String str) throws Throwable {
        String str2;
        InputStream resourceAsStream;
        ise.g(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        InputStream inputStream = null;
        property = null;
        String property = null;
        inputStream = null;
        try {
            try {
                resourceAsStream = ita.class.getResourceAsStream(String.format("/%s.properties", str));
            } catch (IOException e) {
                e = e;
                str2 = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                property = properties.getProperty("version", null);
                tg8 tg8Var = b;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(property);
                tg8Var.e("LibraryVersion", sb.toString());
            } else {
                tg8 tg8Var2 = b;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43);
                sb2.append("Failed to get app version for libraryName: ");
                sb2.append(str);
                tg8Var2.f("LibraryVersion", sb2.toString());
            }
        } catch (IOException e2) {
            e = e2;
            str2 = property;
            inputStream = resourceAsStream;
            tg8 tg8Var3 = b;
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
            sb3.append("Failed to get app version for libraryName: ");
            sb3.append(str);
            tg8Var3.d("LibraryVersion", sb3.toString(), e);
            resourceAsStream = inputStream;
            property = str2;
            if (resourceAsStream != null) {
            }
            if (property == null) {
            }
            this.a.put(str, property);
            return property;
        } catch (Throwable th2) {
            th = th2;
            inputStream = resourceAsStream;
            if (inputStream != null) {
                st9.a(inputStream);
            }
            throw th;
        }
        if (resourceAsStream != null) {
            st9.a(resourceAsStream);
        }
        if (property == null) {
            b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            property = "UNKNOWN";
        }
        this.a.put(str, property);
        return property;
    }
}
