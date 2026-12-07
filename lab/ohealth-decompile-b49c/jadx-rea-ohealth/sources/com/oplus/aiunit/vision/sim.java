package com.oplus.aiunit.vision;

import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class sim implements gx9 {
    public HashMap<Integer, String> a = new HashMap<>();
    public String b;

    public sim(String str) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        this.b = str;
        b();
    }

    @Override // com.oplus.aiunit.vision.gx9
    public String a(int i) {
        if (this.a.containsKey(Integer.valueOf(i))) {
            return this.a.get(Integer.valueOf(i));
        }
        return null;
    }

    public final void b() throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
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

    @Override // com.oplus.aiunit.vision.gx9
    public String getServiceName() {
        return this.b;
    }
}
