package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.RemoteException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class eb6 implements om6 {
    public static volatile eb6 c;
    public final Map<String, IBinder> a = new ConcurrentHashMap();
    public final Map<String, List<String>> b = new ConcurrentHashMap();

    public static /* synthetic */ void b(eb6 eb6Var, String str, String str2) {
        eb6Var.i(str, str2);
        s2b.d("Epona->Dispatcher", "unregister cached binder: " + str, new Object[0]);
    }

    public static eb6 d() {
        if (c == null) {
            synchronized (eb6.class) {
                try {
                    if (c == null) {
                        c = new eb6();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    @Override // com.oplus.aiunit.vision.om6
    public void a(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("--- dump package register components info ---");
        for (Map.Entry<String, List<String>> entry : this.b.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                printWriter.println(key);
                f(printWriter, entry.getValue());
            }
        }
        printWriter.println("------------------- end ---------------------");
    }

    public IBinder c(String str) {
        return this.a.get(str);
    }

    public final boolean e(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public final void f(PrintWriter printWriter, List<String> list) {
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (e(str)) {
                printWriter.println("    -> " + str);
            }
        }
    }

    public boolean g(final String str, IBinder iBinder, final String str2) {
        boolean zContainsKey;
        boolean z = true;
        try {
            try {
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.bb6
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        eb6.b(this.a, str, str2);
                    }
                }, 0);
            } catch (RemoteException e) {
                s2b.i("Epona->Dispatcher", e.toString(), new Object[0]);
                if (!this.a.containsKey(str)) {
                }
            }
            if (zContainsKey) {
                z = false;
            }
            s2b.c("Epona->Dispatcher", "register RemoteTransfer Success: " + z, new Object[0]);
            return z;
        } finally {
            if (!this.a.containsKey(str)) {
                this.a.put(str, iBinder);
                k(str, str2);
            }
        }
    }

    public final void h(String str, String str2) {
        List<String> list = this.b.get(str2);
        if (list != null) {
            list.remove(str);
        }
    }

    public final void i(String str, String str2) {
        this.a.remove(str);
        this.b.remove(str2);
    }

    public boolean j(String str, String str2) {
        boolean z;
        if (this.a.containsKey(str)) {
            this.a.remove(str);
            h(str, str2);
            z = true;
        } else {
            z = false;
        }
        s2b.c("Epona->Dispatcher", "packageName:" + str2 + "unRegister RemoteTransfer component:" + str + "unRegister Success:" + z, new Object[0]);
        return z;
    }

    public final void k(String str, String str2) {
        List<String> arrayList = this.b.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(str2, arrayList);
        }
        arrayList.add(str);
    }

    @Override // com.oplus.aiunit.vision.om6
    public String key() {
        return "oplus_epona";
    }
}
