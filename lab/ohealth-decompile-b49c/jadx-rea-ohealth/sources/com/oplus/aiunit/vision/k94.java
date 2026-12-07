package com.oplus.aiunit.vision;

import android.util.Pair;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class k94 {

    public interface a {
        Pair<String, String> a(String str);
    }

    public static /* synthetic */ Pair a(String str) {
        String[] strArrSplit = str.split(":", 2);
        if (strArrSplit.length < 2) {
            return null;
        }
        return new Pair(strArrSplit[0].trim(), strArrSplit[1].trim());
    }

    public static Map<String, String> b() {
        try {
            return c(new FileInputStream("/proc/cpuinfo"), new a() { // from class: com.oplus.aiunit.vision.j94
                @Override // com.oplus.aiunit.vision.k94.a
                public final Pair a(String str) {
                    return k94.a(str);
                }
            });
        } catch (IOException e) {
            x1b.b(e.toString());
            return null;
        }
    }

    public static Map<String, String> c(InputStream inputStream, a aVar) throws Throwable {
        HashMap map = new HashMap();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                bufferedReader2.close();
                                return map;
                            }
                            Pair<String, String> pairA = aVar.a(line);
                            if (pairA != null) {
                                map.put((String) pairA.first, (String) pairA.second);
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            x1b.b(e.toString());
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return map;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e2) {
                                    x1b.b(e2.toString());
                                }
                            }
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            x1b.b(e4.toString());
        }
    }
}
