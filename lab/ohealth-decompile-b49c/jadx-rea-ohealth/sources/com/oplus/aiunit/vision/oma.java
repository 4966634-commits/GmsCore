package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteCallbackList;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.IHNodeStatusChanged;
import com.oplus.aiunit.vision.mvc;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/oma;", "Lcom/oplus/aiunit/vision/lma;", "Landroid/content/Context;", "mContext", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/health/connect/rawapi/IHNodeStatusChanged;", "listener", "", "j", "(Lcom/heytap/health/connect/rawapi/IHNodeStatusChanged;)V", "t", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "n", "r", CmcdData.STREAMING_FORMAT_SS, "", IDeviceEvent.FLAG_MAC, "k", "(Ljava/lang/String;)V", "tag", "Lcom/oplus/aiunit/vision/mvc;", "status", "o", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/os/RemoteCallbackList;", "e", "Landroid/os/RemoteCallbackList;", "mNodeCbHolder", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public class oma extends lma {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<IHNodeStatusChanged> mNodeCbHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(@NotNull Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mNodeCbHolder = new RemoteCallbackList<>();
    }

    public static final void l(oma omaVar, String str) {
        int iBeginBroadcast = omaVar.mNodeCbHolder.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                r6p.d(k13.i.getTAG(), "notifyActiveDeviceChanged: " + d7b.a(str));
                ((IHNodeStatusChanged) omaVar.mNodeCbHolder.getBroadcastItem(i)).notifyActiveDeviceChanged(str);
            } catch (Exception e) {
                r6p.d(k13.i.getTAG(), "notifyActiveDeviceChanged: failed " + e);
            }
        }
        omaVar.mNodeCbHolder.finishBroadcast();
    }

    public static final void p(mvc mvcVar, String str, Node node, oma omaVar) {
        mvc preState = mvcVar.getPreState();
        if (preState != null) {
            q(omaVar, str, node, preState);
        }
        q(omaVar, str, node, mvcVar);
    }

    public static final void q(oma omaVar, String str, Node node, mvc mvcVar) {
        int iBeginBroadcast = omaVar.mNodeCbHolder.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                r6p.d(k13.i.getTAG(), "notify:" + str + " " + mvcVar + " " + node);
                ((IHNodeStatusChanged) omaVar.mNodeCbHolder.getBroadcastItem(i)).onStatusChange(node, mvcVar.getStatus());
            } catch (Exception e) {
                r6p.k(k13.i.getTAG(), "notify:" + str + " " + mvcVar + " ex " + e);
            }
        }
        omaVar.mNodeCbHolder.finishBroadcast();
    }

    public final void j(@NotNull IHNodeStatusChanged listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "monitorStatus: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mNodeCbHolder.register(listener);
    }

    public final void k(@Nullable final String mac) {
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.nma
            @Override // java.lang.Runnable
            public final void run() {
                oma.l(this.i, mac);
            }
        });
    }

    public final void m(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        r6p.d(k13.i.getTAG(), "notifyLowLevelConnected: " + node);
        ConnectManager.a.s(node);
    }

    public final void n(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        r6p.d(k13.i.getTAG(), "notifyLowLevelDisconnected: " + node);
        ConnectManager.a.x(node);
    }

    public final void o(@NotNull final String tag, @NotNull final Node node, @NotNull final mvc status) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(status, "status");
        getMDispatch().submit(new Runnable() { // from class: com.oplus.aiunit.vision.mma
            @Override // java.lang.Runnable
            public final void run() {
                oma.p(status, tag, node, this);
            }
        });
    }

    public final void r(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        o("connect", node, mvc.e.e);
    }

    public final void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (!z9d.INSTANCE.a().i()) {
            o("oafoff", node, mvc.i.e);
        }
        o("disconnect", node, mvc.f.e);
        z4c.a.d();
    }

    public final void t(@NotNull IHNodeStatusChanged listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        r6p.d(getTAG(), "unMonitorStatus: " + Binder.getCallingPid() + " " + listener.asBinder());
        this.mNodeCbHolder.unregister(listener);
    }
}
