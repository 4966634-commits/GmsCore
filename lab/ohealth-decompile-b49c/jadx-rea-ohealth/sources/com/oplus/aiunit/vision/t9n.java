package com.oplus.aiunit.vision;

import android.content.Context;
import com.platform.account.third.api.ThirdOauthType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

/* loaded from: classes12.dex */
public class t9n {
    public static volatile t9n d;
    public final Context a;
    public final EnumMap<ThirdOauthType, Class<jx9>> b;
    public final EnumMap<ThirdOauthType, jx9> c;

    public t9n(Context context) {
        EnumMap<ThirdOauthType, Class<jx9>> enumMap = new EnumMap<>(ThirdOauthType.class);
        this.b = enumMap;
        this.c = new EnumMap<>(ThirdOauthType.class);
        this.a = context.getApplicationContext();
        ag0.a(enumMap);
    }

    public static t9n a(Context context) {
        if (d == null) {
            synchronized (t9n.class) {
                try {
                    if (d == null) {
                        d = new t9n(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public jx9 b(ThirdOauthType thirdOauthType) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        jx9 jx9Var = this.c.get(thirdOauthType);
        if (jx9Var == null) {
            try {
                Class<jx9> cls = this.b.get(thirdOauthType);
                if (cls == null) {
                    return jx9Var;
                }
                jx9 jx9VarNewInstance = cls.getDeclaredConstructor(Context.class).newInstance(this.a);
                try {
                    this.c.put((EnumMap<ThirdOauthType, jx9>) thirdOauthType, (ThirdOauthType) jx9VarNewInstance);
                    return jx9VarNewInstance;
                } catch (Exception e) {
                    e = e;
                    jx9Var = jx9VarNewInstance;
                    e2b.a("getThirdOauthApi error msg: " + e.getMessage());
                    return jx9Var;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return jx9Var;
    }

    public void c(ThirdOauthType thirdOauthType) {
        this.c.remove(thirdOauthType);
    }

    public List<ThirdOauthType> d() {
        ArrayList arrayList = new ArrayList();
        for (K k : this.b.keySet()) {
            if (k.isApkAvailable(this.a)) {
                arrayList.add(k);
            }
        }
        return arrayList;
    }
}
