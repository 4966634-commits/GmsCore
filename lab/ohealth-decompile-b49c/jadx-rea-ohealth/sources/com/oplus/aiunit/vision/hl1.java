package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class hl1 {
    public static volatile hl1 b;
    public final Map<String, IBinder> a = new HashMap();

    public static /* synthetic */ void a(hl1 hl1Var, String str) {
        hl1Var.a.remove(str);
        s2b.d("Epona->BinderCache", "unregister cached binder： " + str, new Object[0]);
    }

    public static hl1 c() {
        if (b == null) {
            synchronized (hl1.class) {
                try {
                    if (b == null) {
                        b = new hl1();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public IBinder b(String str) {
        return this.a.get(str);
    }

    public void d(final String str, IBinder iBinder) throws RemoteException {
        this.a.put(str, iBinder);
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.gl1
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    hl1.a(this.a, str);
                }
            }, 0);
        } catch (RemoteException e) {
            s2b.i("Epona->BinderCache", e.toString(), new Object[0]);
        }
    }
}
