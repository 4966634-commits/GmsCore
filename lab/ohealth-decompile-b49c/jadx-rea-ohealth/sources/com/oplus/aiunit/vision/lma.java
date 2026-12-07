package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteCallbackList;
import com.heytap.health.connect.rawapi.IHRunModeListener;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/lma;", "Lcom/oplus/aiunit/vision/jma;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/connect/rawapi/IHRunModeListener;", "listener", "", "d", "(Lcom/heytap/health/connect/rawapi/IHRunModeListener;)V", "g", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "preMode", "currentMode", "e", "(Lcom/oplus/wearable/linkservice/sdk/Node;II)V", "Landroid/os/RemoteCallbackList;", "Landroid/os/RemoteCallbackList;", "mRunModeCbHolder", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class lma extends jma {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<IHRunModeListener> mRunModeCbHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lma(@NotNull Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mRunModeCbHolder = new RemoteCallbackList<>();
    }

    public static final void f(lma lmaVar, Node node, int i, int i2) {
        int iBeginBroadcast = lmaVar.mRunModeCbHolder.beginBroadcast();
        for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
            try {
                ((IHRunModeListener) lmaVar.mRunModeCbHolder.getBroadcastItem(i3)).onRunModeChanged(node, i, i2);
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notifyRunModeChanged: ex " + e);
            }
        }
        lmaVar.mRunModeCbHolder.finishBroadcast();
    }

    public final void d(@NotNull IHRunModeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "addRunModeListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mRunModeCbHolder.register(listener);
    }

    public final void e(@NotNull final Node node, final int preMode, final int currentMode) {
        Intrinsics.checkNotNullParameter(node, "node");
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.kma
            @Override // java.lang.Runnable
            public final void run() {
                lma.f(this.i, node, preMode, currentMode);
            }
        });
    }

    public final void g(@NotNull IHRunModeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "removeRunModeListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mRunModeCbHolder.unregister(listener);
    }
}
