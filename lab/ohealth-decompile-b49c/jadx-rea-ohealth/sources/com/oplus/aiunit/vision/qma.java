package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteCallbackList;
import com.heytap.health.connect.rawapi.IHMessageListener;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/qma;", "Lcom/oplus/aiunit/vision/oma;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/connect/rawapi/IHMessageListener;", "listener", "", "v", "(Lcom/heytap/health/connect/rawapi/IHMessageListener;)V", "z", "", "macAddress", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "", "saveCache", "w", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Z)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "f", "Ljava/util/concurrent/atomic/AtomicInteger;", "mReceiveSequence", "Landroid/os/RemoteCallbackList;", "g", "Landroid/os/RemoteCallbackList;", "mMessageCbHolder", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class qma extends oma {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger mReceiveSequence;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<IHMessageListener> mMessageCbHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qma(@NotNull Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mReceiveSequence = new AtomicInteger(0);
        this.mMessageCbHolder = new RemoteCallbackList<>();
    }

    public static /* synthetic */ void x(qma qmaVar, String str, MessageEvent messageEvent, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyMessageEvent");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        qmaVar.w(str, messageEvent, z);
    }

    public static final void y(boolean z, String str, MessageEvent messageEvent, qma qmaVar) {
        if (z) {
            z4c.a.f(str, messageEvent);
        }
        int iBeginBroadcast = qmaVar.mMessageCbHolder.beginBroadcast();
        r6p.d(k13.i.getTAG(), "notifyMessageEvent: notify:" + iBeginBroadcast + " " + messageEvent);
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                ((IHMessageListener) qmaVar.mMessageCbHolder.getBroadcastItem(i)).onMessageEvent(str, messageEvent);
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notifyMessageEvent: failed " + e);
            }
        }
        qmaVar.mMessageCbHolder.finishBroadcast();
    }

    public final void v(@NotNull IHMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "addMessageListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mMessageCbHolder.register(listener);
    }

    public final void w(@NotNull final String macAddress, @NotNull final MessageEvent messageEvent, final boolean saveCache) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent.getSequence() == 0) {
            messageEvent.setSequence(this.mReceiveSequence.incrementAndGet());
        }
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.pma
            @Override // java.lang.Runnable
            public final void run() {
                qma.y(saveCache, macAddress, messageEvent, this);
            }
        });
    }

    public final void z(@NotNull IHMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "removeMessageListener: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mMessageCbHolder.unregister(listener);
    }
}
