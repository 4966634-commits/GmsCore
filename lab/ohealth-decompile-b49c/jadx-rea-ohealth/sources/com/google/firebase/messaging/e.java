package com.google.firebase.messaging;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.b74;
import com.oplus.aiunit.vision.nkm;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class e {
    public final Executor a;

    @GuardedBy("this")
    public final Map<String, nkm<String>> b = new ArrayMap();

    public interface a {
        nkm<String> start();
    }

    public e(Executor executor) {
        this.a = executor;
    }

    public static /* synthetic */ nkm a(e eVar, String str, nkm nkmVar) {
        synchronized (eVar) {
            eVar.b.remove(str);
        }
        return nkmVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized nkm<String> b(final String str, a aVar) {
        nkm<String> nkmVar = this.b.get(str);
        if (nkmVar != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return nkmVar;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        nkm nkmVarJ = aVar.start().j(this.a, new b74() { // from class: com.oplus.aiunit.vision.nyg
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar2) {
                return com.google.firebase.messaging.e.a(this.a, str, nkmVar2);
            }
        });
        this.b.put(str, nkmVarJ);
        return nkmVarJ;
    }
}
