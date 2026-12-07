package com.oplus.aiunit.vision;

import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class tim {
    public HashMap<Integer, String> a = new HashMap<>();
    public String b;

    public tim(String str) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        this.b = str;
        a();
    }

    public final void a() throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            Class<?> cls = Class.forName(this.b + "$Stub");
            for (Field field : cls.getDeclaredFields()) {
                if (field.getName().startsWith("TRANSACTION_")) {
                    field.setAccessible(true);
                    this.a.put(Integer.valueOf(field.getInt(cls)), field.getName().replaceFirst("TRANSACTION_", ""));
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException unused) {
        }
    }
}
