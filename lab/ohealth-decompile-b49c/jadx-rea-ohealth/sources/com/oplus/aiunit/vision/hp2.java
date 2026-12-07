package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.heytap.health.adaptersdk.IFileCallback;
import com.heytap.health.adaptersdk.IMessageCallback;
import com.heytap.health.adaptersdk.INodeCallback;
import com.heytap.health.adaptersdk.IRunModeCallback;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public class hp2 {
    public static final hp2 g = new hp2();
    public final RemoteCallbackList<INodeCallback> a = new RemoteCallbackList<>();
    public final RemoteCallbackList<IMessageCallback> b = new RemoteCallbackList<>();
    public final RemoteCallbackList<IFileCallback> c = new RemoteCallbackList<>();
    public final RemoteCallbackList<IRunModeCallback> d = new RemoteCallbackList<>();
    public ExecutorService e;
    public Context f;

    public static hp2 m() {
        return g;
    }

    public void A(final String str, final MessageEvent messageEvent, final int i) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.cp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q(str, messageEvent, i);
            }
        });
    }

    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final void q(String str, MessageEvent messageEvent, int i) {
        int iBeginBroadcast = this.b.beginBroadcast();
        messageEvent.setSequence(i);
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            try {
                try {
                    ((IMessageCallback) this.b.getBroadcastItem(i2)).onMessageReceived(str, messageEvent);
                } catch (RemoteException e) {
                    r6p.k("CbManage", "notifyMessageReceive: " + e);
                }
            } finally {
                this.b.finishBroadcast();
            }
        }
    }

    public void C(final String str, final FileTransferTask fileTransferTask) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.dp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.r(str, fileTransferTask);
            }
        });
    }

    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void r(String str, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = this.c.beginBroadcast();
        r6p.d("CbManage", "notifyOnProgressChanged: " + iBeginBroadcast);
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                try {
                    ((IFileCallback) this.c.getBroadcastItem(i)).onProgressChanged(str, fileTransferTask);
                } catch (RemoteException e) {
                    r6p.k("CbManage", "notifyOnProgressChanged: " + e);
                }
            } finally {
                this.c.finishBroadcast();
            }
        }
    }

    public void E(final String str, final FileTransferTask fileTransferTask) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.gp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.s(str, fileTransferTask);
            }
        });
    }

    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void s(String str, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = this.c.beginBroadcast();
        r6p.d("CbManage", "notifyOnTransferCompleted: " + iBeginBroadcast);
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                try {
                    ((IFileCallback) this.c.getBroadcastItem(i)).onTransferCompleted(str, fileTransferTask);
                } catch (RemoteException e) {
                    r6p.k("CbManage", "notifyOnTransferCompleted: " + e);
                }
            } finally {
                this.c.finishBroadcast();
            }
        }
    }

    public void G(final String str, final FileTransferTask fileTransferTask) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.fp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.t(str, fileTransferTask);
            }
        });
    }

    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void t(String str, FileTransferTask fileTransferTask) {
        int iBeginBroadcast = this.c.beginBroadcast();
        r6p.d("CbManage", "notifyOnTransferRequested: " + iBeginBroadcast);
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                try {
                    ((IFileCallback) this.c.getBroadcastItem(i)).onTransferRequested(str, fileTransferTask);
                } catch (RemoteException e) {
                    r6p.k("CbManage", "notifyOnTransferRequested: " + e);
                }
            } finally {
                this.c.finishBroadcast();
            }
        }
    }

    public void I(final String str, final Node node, final int i, final int i2) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ep2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u(str, node, i, i2);
            }
        });
    }

    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void u(String str, Node node, int i, int i2) {
        int iBeginBroadcast = this.d.beginBroadcast();
        for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
            try {
                try {
                    ((IRunModeCallback) this.d.getBroadcastItem(i3)).onRunModeChanged(node, i, i2);
                } catch (RemoteException e) {
                    r6p.k("CbManage", "notifyRunModeChanged: " + e);
                }
            } finally {
                this.d.finishBroadcast();
            }
        }
    }

    public void K(IFileCallback iFileCallback) {
        this.c.unregister(iFileCallback);
    }

    public void L(IMessageCallback iMessageCallback) {
        this.b.unregister(iMessageCallback);
    }

    public void M(INodeCallback iNodeCallback) {
        this.a.unregister(iNodeCallback);
    }

    public void N(IRunModeCallback iRunModeCallback) {
        this.d.unregister(iRunModeCallback);
    }

    public void h(IFileCallback iFileCallback) {
        this.c.register(iFileCallback);
    }

    public void i(IMessageCallback iMessageCallback) {
        this.b.register(iMessageCallback);
    }

    public void j(INodeCallback iNodeCallback) {
        this.a.register(iNodeCallback);
    }

    public void k(IRunModeCallback iRunModeCallback) {
        this.d.register(iRunModeCallback);
    }

    public String l(Node node) {
        return hnh.m("preference_device_manager").t("dm_ble_secret_meta_data_" + node.getNodeId());
    }

    public void n(Context context) {
        this.f = context.getApplicationContext();
        this.e = iw8.e("oaf-dispatch");
    }

    public void v(final String str, final Node node, final int i, final int i2, final String str2) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.bp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.o(str, node, i, i2, str2);
            }
        });
    }

    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final void o(String str, Node node, int i, int i2, String str2) {
        h46.h().l(str);
        if (j07.g(this.f).j(str, i, i2, str2)) {
            int iBeginBroadcast = this.a.beginBroadcast();
            for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                try {
                    try {
                        ((INodeCallback) this.a.getBroadcastItem(i3)).onPeerConnected(node);
                    } catch (RemoteException e) {
                        r6p.k("CbManage", "notifyConnected: " + e);
                    }
                } finally {
                    this.a.finishBroadcast();
                }
            }
        }
    }

    public void x(Node node, String str) {
        hnh.m("preference_device_manager").B("dm_ble_secret_meta_data_" + node.getNodeId(), str);
    }

    public void y(final String str, final Node node, final String str2, final int i) {
        this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ap2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.p(str, node, str2, i);
            }
        });
    }

    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final void p(String str, Node node, String str2, int i) {
        h46.h().m(str);
        if (j07.g(this.f).i(str, str2, i)) {
            int iBeginBroadcast = this.a.beginBroadcast();
            for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                try {
                    try {
                        ((INodeCallback) this.a.getBroadcastItem(i2)).onPeerDisConnected(node);
                    } catch (RemoteException e) {
                        r6p.k("CbManage", "onPeerDisconnected: " + e);
                    }
                } finally {
                    this.a.finishBroadcast();
                }
            }
        }
    }
}
