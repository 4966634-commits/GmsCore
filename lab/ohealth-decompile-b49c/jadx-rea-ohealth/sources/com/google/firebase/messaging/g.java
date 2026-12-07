package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.h;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.wc5;

/* loaded from: classes4.dex */
public class g extends Binder {
    public final a i;

    public interface a {
        nkm<Void> a(Intent intent);
    }

    public g(a aVar) {
        this.i = aVar;
    }

    public void b(final h.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.i.a(aVar.a).c(new wc5(), new lfd() { // from class: com.oplus.aiunit.vision.qup
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                aVar.d();
            }
        });
    }
}
