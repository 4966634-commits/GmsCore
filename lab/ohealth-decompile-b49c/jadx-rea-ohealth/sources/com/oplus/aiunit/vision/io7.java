package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class io7 {
    public static volatile io7 b;
    public Map<String, Map<String, yn7>> a = new ConcurrentHashMap();

    public static io7 a() {
        if (b == null) {
            synchronized (io7.class) {
                try {
                    if (b == null) {
                        b = new io7();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void b(String str, yn7 yn7Var) {
        if (yn7Var == null) {
            return;
        }
        r6p.a("FTTaskManager", "put: taskInfo taskId=" + yn7Var.h());
        Map<String, yn7> concurrentHashMap = this.a.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.a.put(str, concurrentHashMap);
        }
        concurrentHashMap.put(yn7Var.h(), yn7Var);
    }

    public void c(String str, String str2) {
        r6p.a("FTTaskManager", "put: taskInfo taskId=" + str2);
        Map<String, yn7> map = this.a.get(str);
        if (map != null) {
            map.remove(str2);
            if (map.size() == 0) {
                this.a.remove(str);
            }
        }
    }

    public void d(String str, yn7 yn7Var) {
        if (yn7Var == null) {
            return;
        }
        r6p.a("FTTaskManager", "update: taskInfo taskId=" + yn7Var.h());
        b(str, yn7Var);
    }
}
