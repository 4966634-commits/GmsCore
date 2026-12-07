package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.collection.SimpleArrayMap;
import com.google.common.base.Optional;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class cqr {

    public static class a {
        public static volatile Optional<kqr> a;

        public static Optional<kqr> a(Context context) {
            Optional<kqr> optional;
            Optional<kqr> optionalA;
            Optional<kqr> optional2 = a;
            if (optional2 != null) {
                return optional2;
            }
            synchronized (a.class) {
                try {
                    optional = a;
                    if (optional == null) {
                        new cqr();
                        if (yqr.c(Build.TYPE, Build.TAGS)) {
                            if (hnr.a() && !context.isDeviceProtectedStorage()) {
                                context = context.createDeviceProtectedStorageContext();
                            }
                            optionalA = cqr.a(context);
                        } else {
                            optionalA = Optional.absent();
                        }
                        optional = optionalA;
                        a = optional;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return optional;
        }
    }

    @VisibleForTesting
    public static Optional<kqr> a(Context context) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            Optional<File> optionalD = d(context);
            Optional<kqr> optionalOf = optionalD.isPresent() ? Optional.of(b(context, optionalD.get())) : Optional.absent();
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return optionalOf;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public static kqr b(Context context, File file) throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            try {
                SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
                HashMap map = new HashMap();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        Log.w("HermeticFileOverrides", "Parsed " + String.valueOf(file) + " for Android package " + context.getPackageName());
                        nor norVar = new nor(simpleArrayMap);
                        bufferedReader.close();
                        return norVar;
                    }
                    String[] strArrSplit = line.split(" ", 3);
                    if (strArrSplit.length != 3) {
                        Log.e("HermeticFileOverrides", "Invalid: " + line);
                    } else {
                        String strC = c(strArrSplit[0]);
                        String strDecode = Uri.decode(c(strArrSplit[1]));
                        String strDecode2 = (String) map.get(strArrSplit[2]);
                        if (strDecode2 == null) {
                            String strC2 = c(strArrSplit[2]);
                            strDecode2 = Uri.decode(strC2);
                            if (strDecode2.length() < 1024 || strDecode2 == strC2) {
                                map.put(strC2, strDecode2);
                            }
                        }
                        SimpleArrayMap simpleArrayMap2 = (SimpleArrayMap) simpleArrayMap.get(strC);
                        if (simpleArrayMap2 == null) {
                            simpleArrayMap2 = new SimpleArrayMap();
                            simpleArrayMap.put(strC, simpleArrayMap2);
                        }
                        simpleArrayMap2.put(strDecode, strDecode2);
                    }
                }
            } finally {
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static final String c(String str) {
        return new String(str);
    }

    public static Optional<File> d(Context context) {
        try {
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? Optional.of(file) : Optional.absent();
        } catch (RuntimeException e) {
            Log.e("HermeticFileOverrides", "no data dir", e);
            return Optional.absent();
        }
    }
}
