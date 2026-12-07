package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.b74;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.vca;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class a {
    public final Executor a;
    public final Map<Pair<String, String>, nkm<vca>> b = new ArrayMap();

    /* renamed from: com.google.firebase.iid.a$a, reason: collision with other inner class name */
    public interface InterfaceC0250a {
        nkm<vca> start();
    }

    public a(Executor executor) {
        this.a = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized nkm<vca> a(String str, String str2, InterfaceC0250a interfaceC0250a) {
        final Pair pair = new Pair(str, str2);
        nkm<vca> nkmVar = this.b.get(pair);
        if (nkmVar != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return nkmVar;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        nkm nkmVarJ = interfaceC0250a.start().j(this.a, new b74(this, pair) { // from class: com.oplus.aiunit.vision.oyg
            public final com.google.firebase.iid.a a;
            public final Pair b;

            {
                this.a = this;
                this.b = pair;
            }

            @Override // com.oplus.aiunit.vision.b74
            public Object a(nkm nkmVar2) throws Exception {
                this.a.b(this.b, nkmVar2);
                return nkmVar2;
            }
        });
        this.b.put(pair, nkmVarJ);
        return nkmVarJ;
    }

    public final /* synthetic */ nkm b(Pair pair, nkm nkmVar) throws Exception {
        synchronized (this) {
            this.b.remove(pair);
        }
        return nkmVar;
    }
}
