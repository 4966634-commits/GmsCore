package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.db.LinkServiceDB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class xua {
    public static volatile xua c;
    public LinkServiceDB a;
    public final Object b = new Object();

    public static xua c() {
        if (c == null) {
            synchronized (xua.class) {
                try {
                    if (c == null) {
                        c = new xua();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a() {
        List<sx5> listB;
        synchronized (this.b) {
            listB = this.a.f().b();
        }
        if (listB.isEmpty()) {
            return;
        }
        Iterator<sx5> it = listB.iterator();
        while (it.hasNext()) {
            try {
                sx5 sx5VarB = ux5.b(it.next());
                String strE = sx5VarB.e();
                e(sx5VarB);
                synchronized (this.b) {
                    this.a.f().delete(strE);
                }
            } catch (IllegalAccessException unused) {
                Log.e("LinkDBManager", "convertNotEncodeDb: getDecryptAbandoned failed");
            }
        }
        listB.clear();
    }

    public int b(@NonNull String str) {
        int iDelete;
        String strB = v.b(str);
        synchronized (this.b) {
            iDelete = this.a.f().delete(strB);
        }
        return iDelete;
    }

    public void d(Context context) {
        Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
        synchronized (this.b) {
            this.a = LinkServiceDB.d(contextCreateDeviceProtectedStorageContext);
        }
    }

    public long e(@NonNull sx5 sx5Var) {
        long jC;
        sx5 sx5VarC = ux5.c(sx5Var);
        synchronized (this.b) {
            jC = this.a.f().c(sx5VarC);
        }
        return jC;
    }

    public List<sx5> f() {
        List<sx5> listB;
        synchronized (this.b) {
            listB = this.a.f().b();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<sx5> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(ux5.a(it.next()));
        }
        listB.clear();
        return arrayList;
    }

    public sx5 g(@NonNull String str) {
        sx5 sx5VarD;
        String strB = v.b(str);
        synchronized (this.b) {
            sx5VarD = this.a.f().d(strB);
        }
        return ux5.a(sx5VarD);
    }
}
