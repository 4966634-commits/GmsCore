package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public class bri {
    public static List<Object> a = new CopyOnWriteArrayList();
    public static Application b;

    public static void a(Context context) {
        if (context instanceof Application) {
            b = (Application) context;
        } else {
            b = (Application) context.getApplicationContext();
        }
        b();
    }

    public static void b() {
        a.add(new ms());
        a.add(new w3e());
        a.add(new yyc());
        a.add(new jup());
        a.add(new dsp());
        a.add(new iup());
    }
}
