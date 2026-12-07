package com.heytap.health.appInitializer.store;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.ch0;
import com.oplus.aiunit.vision.e7a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.y6a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class a implements e7a {
    public final Context a;
    public final ch0 b;

    public a(Context context, ch0 ch0Var) {
        this.a = context;
        this.b = ch0Var;
    }

    @Override // com.oplus.aiunit.vision.e7a
    @NonNull
    public List<y6a> a() throws ClassNotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Configuration> listB = b.b(this.a, d());
        b(listB);
        List<y6a> listE = e(listB);
        f2b.c("ConfigurationFilesInitializerStore", "initializers: cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis) + " list size is " + listE.size());
        return listE;
    }

    public final void b(List<Configuration> list) {
        if (ml0.j()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            f2b.c("ConfigurationFilesInitializerStore", "checkDuplicateIfNeed | size is " + list.size() + ", configurationSet size is " + arrayList.size());
            for (Configuration configuration : list) {
                if (arrayList.contains(configuration)) {
                    arrayList2.add(configuration);
                } else {
                    arrayList.add(configuration);
                }
            }
            f2b.c("ConfigurationFilesInitializerStore", "checkDuplicateIfNeed | duplicate " + arrayList2);
            if (bwa.a(arrayList2)) {
                return;
            }
            throw new RuntimeException("配置了重复的初始化器，请排查 initializers.json ：" + arrayList2);
        }
    }

    @Nullable
    public final y6a c(Configuration configuration) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(configuration.getClassName());
            if (y6a.class.isAssignableFrom(cls)) {
                return (y6a) cls.newInstance();
            }
            f2b.g("ConfigurationFilesInitializerStore", "configuration2Initializer: clazz:" + configuration.getClassName() + " is not extend Initializer.class!!");
            return null;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            f2b.h("ConfigurationFilesInitializerStore", "configuration2Initializer: exception " + e.getClass(), e);
            return null;
        }
    }

    public final String d() {
        return this.b.b() == 4 ? "initializers_sport_daemon.json" : "initializers.json";
    }

    public final List<y6a> e(List<Configuration> list) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Configuration> it = list.iterator();
            while (it.hasNext()) {
                y6a y6aVarC = c(it.next());
                if (y6aVarC != null) {
                    arrayList.add(y6aVarC);
                }
            }
        }
        return arrayList;
    }
}
