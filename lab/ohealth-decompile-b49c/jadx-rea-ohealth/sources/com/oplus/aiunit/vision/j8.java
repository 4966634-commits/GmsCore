package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.AppDatabase;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class j8<T> implements li3 {
    public String a;
    public Context b;
    public AppDatabase c;
    public final Class<T> d;

    public j8(Class<T> cls) {
        Context contextC = q42.common.c();
        this.b = contextC;
        this.c = AppDatabase.M(contextC);
        this.d = cls;
    }

    @Override // com.oplus.aiunit.vision.li3
    public boolean a(List<? extends SportHealthData> list) {
        if (l80.b(list)) {
            wm4.d("AbstractMerge", "dbList is null or empty!!");
            return true;
        }
        List<T> listB = b(list);
        wm4.a("AbstractMerge", "dbList: " + listB);
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        atomicBoolean.set(c(listB));
        return atomicBoolean.get();
    }

    public final List<T> b(List<? extends SportHealthData> list) {
        return nk8.d(nk8.g(list), this.d);
    }

    public abstract boolean c(List<T> list);

    public boolean d(List<T> list) {
        if (!l80.b(list)) {
            return c(list);
        }
        wm4.d("AbstractMerge", "insertSyncData is null or empty!!");
        return true;
    }
}
