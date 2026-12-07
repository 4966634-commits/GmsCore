package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class db6 {
    public static volatile db6 c;
    public Map<String, IBinder> a = new ConcurrentHashMap();
    public Map<String, List<String>> b = new ConcurrentHashMap();

    public static db6 c() {
        if (c == null) {
            synchronized (db6.class) {
                try {
                    if (c == null) {
                        c = new db6();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public IBinder b(String str) {
        return this.a.get(str);
    }

    public boolean d(final String str, IBinder iBinder, String str2) {
        boolean zContainsKey;
        boolean z = true;
        try {
            try {
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.cb6
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        this.a.a.remove(str);
                    }
                }, 0);
            } catch (RemoteException e) {
                o2b.f("Dispatcher", e.toString(), new Object[0]);
                if (!this.a.containsKey(str)) {
                }
            }
            if (zContainsKey) {
                z = false;
            }
            o2b.b("Dispatcher", "registerRemoteTransfer: registerSuccess:" + z, new Object[0]);
            return z;
        } finally {
            if (!this.a.containsKey(str)) {
                this.a.put(str, iBinder);
                f(str, str2);
            }
        }
    }

    public String e() {
        return this.b.toString();
    }

    public final void f(String str, String str2) {
        List<String> arrayList = this.b.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(str2, arrayList);
        }
        arrayList.add(str);
    }
}
