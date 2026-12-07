package com.heytap.health.connect.rawapi.impl.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap$mReAdd$1;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.swa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM0Heytap$mReAdd$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class LM0Heytap$mReAdd$1 extends BroadcastReceiver {
    public final /* synthetic */ LM0Heytap a;

    public LM0Heytap$mReAdd$1(LM0Heytap lM0Heytap) {
        this.a = lM0Heytap;
    }

    public static final void c(LM0Heytap lM0Heytap) {
        lM0Heytap.l("tryGetBinderOnServiceReCreate", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.dna
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM0Heytap$mReAdd$1.d((IHeytap) obj);
            }
        });
    }

    public static final Unit d(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        r6p.d("ListenerManager", "on Service process start, got binder " + iHeytap);
        return Unit.INSTANCE;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        swa swaVarH = this.a.getMClientExecutor();
        final LM0Heytap lM0Heytap = this.a;
        swaVarH.g(new Runnable() { // from class: com.oplus.aiunit.vision.cna
            @Override // java.lang.Runnable
            public final void run() {
                LM0Heytap$mReAdd$1.c(lM0Heytap);
            }
        });
    }
}
