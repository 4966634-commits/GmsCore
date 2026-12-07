package com.heytap.health.oaf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.protobuf.ByteString;
import com.heytap.health.adaptersdk.IFileCallback;
import com.heytap.health.adaptersdk.IMessageCallback;
import com.heytap.health.adaptersdk.INodeCallback;
import com.heytap.health.adaptersdk.IOAFAdapterService;
import com.heytap.health.adaptersdk.IResult;
import com.heytap.health.adaptersdk.IRunModeCallback;
import com.heytap.health.oaf.impl.ConnectHandler;
import com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecorde;
import com.oplus.aiunit.vision.bcd;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e9d;
import com.oplus.aiunit.vision.ey9;
import com.oplus.aiunit.vision.h46;
import com.oplus.aiunit.vision.hp2;
import com.oplus.aiunit.vision.hx3;
import com.oplus.aiunit.vision.i5c;
import com.oplus.aiunit.vision.i6l;
import com.oplus.aiunit.vision.i7a;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.j07;
import com.oplus.aiunit.vision.jad;
import com.oplus.aiunit.vision.k3b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o9d;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.u9d;
import com.oplus.aiunit.vision.y6h;
import com.oplus.aiunit.vision.ym7;
import com.oplus.aiunit.vision.yx1;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class OafHost {
    public static volatile OafHost l;
    public final String a;
    public final Context b;
    public ConnectHandler e;
    public i5c f;
    public ym7 g;
    public k3b h;
    public boolean i;
    public boolean c = false;
    public boolean d = false;
    public final i7a.b j = new a();
    public final IOAFAdapterService.Stub k = new AnonymousClass2();

    /* renamed from: com.heytap.health.oaf.OafHost$2, reason: invalid class name */
    public class AnonymousClass2 extends IOAFAdapterService.Stub {
        private final Executor connectExecutor = iw8.e("OafConnect");

        public AnonymousClass2() {
        }

        private void connectNodeInner(Node node, boolean z, boolean z2, byte[] bArr, String str) {
            Module mainModule = node.getMainModule();
            if (mainModule == null) {
                r6p.b(OafHost.this.a, "connectNode: error node callerPid=" + Binder.getCallingPid() + " oaf=" + OafHost.this.d + " " + node);
                return;
            }
            String macAddress = mainModule.getMacAddress();
            if (OafHost.this.i) {
                r6p.k(OafHost.this.a, "connectNode: ShieldConnect");
                hp2.m().y(macAddress, node, "ShieldConnect", 3);
                return;
            }
            r6p.d(OafHost.this.a, "connectNode: callerPid=" + Binder.getCallingPid() + " oaf=" + OafHost.this.d + " " + node + " auto=" + z);
            String str2 = OafHost.this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("connectNode: initInfo=");
            sb.append(i6l.a.a());
            r6p.d(str2, sb.toString());
            j07.g(OafHost.this.b).c(macAddress, z2);
            j07.g(OafHost.this.b).d(macAddress, "dev-conn");
            String strL = hp2.m().l(node);
            OafRecorder$OAFKscRecorde oafRecorder$OAFKscRecordeB = (!z2 || strL == null) ? null : bcd.b(strL);
            if (z2 && oafRecorder$OAFKscRecordeB != null && bArr != null) {
                oafRecorder$OAFKscRecordeB = bcd.b(new String(bArr));
            }
            if (hx3.b(mainModule.getConnectionType())) {
                oafRecorder$OAFKscRecordeB = OafRecorder$OAFKscRecorde.newBuilder().setRemoteDeviceId(ByteString.copyFrom(u9d.j)).setKscAlias(ByteString.copyFrom(u9d.h)).setKsc(ByteString.copyFrom(u9d.i)).build();
                r6p.b(OafHost.this.a, "connectNode: device no ksc set default");
                z2 = true;
            }
            try {
                e9d.a.u(macAddress, str);
                if (!z2) {
                    OafHost.this.e.connect(macAddress, z2, z, true);
                    return;
                }
                h46.h().m(node.getNodeId());
                if (oafRecorder$OAFKscRecordeB == null) {
                    OafHost.this.e.createBound(macAddress, node);
                } else {
                    OafHost.this.e.createBond(macAddress, node, oafRecorder$OAFKscRecordeB, z);
                }
            } catch (Exception e) {
                r6p.b(OafHost.this.a, "connectNode: ex " + e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$connectNode$0(Node node, boolean z, String str, boolean z2, byte[] bArr) {
            r6p.a(OafHost.this.a, "connectNode: node=" + d7b.a(node.getNodeId()) + " bundle=" + node.getExtra());
            yx1 yx1Var = yx1.a;
            if (!yx1Var.l()) {
                r6p.b(OafHost.this.a, "connectNode: no bt permission ");
                return;
            }
            if (!yx1Var.o()) {
                r6p.k(OafHost.this.a, "connectNode: BlueTooth No Enable ");
                return;
            }
            jad.a.c(node);
            if (node.getMainModule().getConnectionType() == 9) {
                ey9.i.n(node, z, str);
            } else {
                connectNodeInner(node, z2, z, bArr, str);
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void addFileListener(IFileCallback iFileCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "addFileListener: " + Binder.getCallingPid() + " " + iFileCallback.asBinder());
            hp2.m().h(iFileCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void addMessageListener(IMessageCallback iMessageCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "addMessageListener: " + Binder.getCallingPid() + " " + iMessageCallback.asBinder());
            hp2.m().i(iMessageCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void addNodeListener(INodeCallback iNodeCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "addNodeListener:  " + Binder.getCallingPid() + " " + iNodeCallback.asBinder());
            hp2.m().j(iNodeCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void addRunModeListener(IRunModeCallback iRunModeCallback) throws RemoteException {
            hp2.m().k(iRunModeCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void cancelFile(String str) throws RemoteException {
            r6p.d(OafHost.this.a, "cancelFile: " + str);
            try {
                OafHost.this.g.j(str);
            } catch (Exception e) {
                r6p.c(OafHost.this.a, "cancelFile: ", e);
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void connectNode(final Node node, final boolean z, final boolean z2, final byte[] bArr, final String str) throws RemoteException {
            this.connectExecutor.execute(new Runnable() { // from class: com.heytap.health.oaf.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.lambda$connectNode$0(node, z2, str, z, bArr);
                }
            });
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void disconnectNode(Node node, boolean z, String str) throws RemoteException {
            if (node.getMainModule().getConnectionType() == 9) {
                ey9.i.o(node, z, str);
                return;
            }
            String nodeId = node.getNodeId();
            if (OafHost.this.i) {
                r6p.k(OafHost.this.a, "connectNode: ShieldConnect");
                hp2.m().y(nodeId, node, "ShieldConnect", 3);
                return;
            }
            r6p.d(OafHost.this.a, "disconnectNode: " + Binder.getCallingPid() + " oaf=" + OafHost.this.d + " " + d7b.a(nodeId));
            String str2 = OafHost.this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("disconnectNode: initInfo=");
            sb.append(i6l.a.a());
            r6p.d(str2, sb.toString());
            if (!yx1.a.l()) {
                r6p.b(OafHost.this.a, "disconnectNode: no bt permission ");
                return;
            }
            j07.g(OafHost.this.b).e(nodeId, z);
            j07.g(OafHost.this.b).f(nodeId, "dev-dis");
            e9d.a.F(nodeId, str);
            if (z) {
                OafHost.this.e.removeBond(OafHost.this.b, nodeId);
            } else {
                OafHost.this.e.disconnect(OafHost.this.b, nodeId);
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public List<Node> getBondedNodes() throws RemoteException {
            try {
                return OafHost.this.e.getBoundedPeerAccessory();
            } catch (Exception e) {
                r6p.b(OafHost.this.a, "getBondedNodes: e " + e);
                return null;
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public List<Node> getConnectedNodes() throws RemoteException {
            try {
                return OafHost.this.e.getConnectedNode();
            } catch (Exception e) {
                r6p.b(OafHost.this.a, "getBondedNodes: e " + e);
                return null;
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public int getRunMode(String str) throws RemoteException {
            return OafHost.this.e.getRunMode(str);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public boolean isOafConnect(String str) throws RemoteException {
            return OafHost.this.e.isOafConnect(str);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public boolean receiveFile(String str, String str2) throws RemoteException {
            r6p.a(OafHost.this.a, "receiveFile: taskId=" + str + " path=" + str2);
            return OafHost.this.g.q(str, str2);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void rejectFile(String str) throws RemoteException {
            OafHost.this.g.r(str);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void removeFileListener(IFileCallback iFileCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "removeFileListener: " + Binder.getCallingPid() + " " + iFileCallback.asBinder());
            hp2.m().K(iFileCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void removeMessageListener(IMessageCallback iMessageCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "removeMessageListener: " + Binder.getCallingPid() + " " + iMessageCallback.asBinder());
            hp2.m().L(iMessageCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void removeNodeListener(INodeCallback iNodeCallback) throws RemoteException {
            r6p.d(OafHost.this.a, "removeNodeListener: " + Binder.getCallingPid() + " " + iNodeCallback.asBinder());
            hp2.m().M(iNodeCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void removeRunModeListener(IRunModeCallback iRunModeCallback) throws RemoteException {
            hp2.m().N(iRunModeCallback);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public String sendFile(String str, String str2, int i, String str3, Uri uri) throws RemoteException {
            return OafHost.this.g.u(str, str2, i, str3, uri);
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public boolean sendMessage(String str, MessageEvent messageEvent, IResult iResult) throws RemoteException {
            i5c i5cVar;
            try {
                synchronized (OafHost.class) {
                    i5cVar = OafHost.this.f;
                }
                return i5cVar.j(str, messageEvent, iResult);
            } catch (Exception e) {
                r6p.d(OafHost.this.a, "sendMessage:" + e);
                return false;
            }
        }

        @Override // com.heytap.health.adaptersdk.IOAFAdapterService
        public void setOafModelId(String str, String str2) throws RemoteException {
            OafHost.this.e.setOafModelId(str, str2);
        }
    }

    public class a implements i7a.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.i7a.b
        public void a(String str, String str2) {
            OafHost.this.e.connectForInnerRetry(str, str2, true);
        }

        @Override // com.oplus.aiunit.vision.i7a.b
        public void b(String str) {
            OafHost.this.e.triggerAllDeviceOnce(str);
        }
    }

    public OafHost(Context context) {
        this.b = context;
        String str = "OafHost@" + Integer.toHexString(hashCode());
        this.a = str;
        r6p.d(str, "create: ");
    }

    public static OafHost k(Context context) {
        if (l == null) {
            synchronized (OafHost.class) {
                try {
                    if (l == null) {
                        l = new OafHost(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public void h(@NotNull String str, @NotNull String str2) {
        this.e.associateWearOSNodeId(str, str2);
    }

    public void i(PrintWriter printWriter, String[] strArr) {
        if (!ml0.n()) {
            printWriter.println("release app not support");
            return;
        }
        if (strArr.length > 0) {
            if (TextUtils.equals("shieldAutoConnect", strArr[0])) {
                boolean zEquals = strArr.length == 2 ? TextUtils.equals("true", strArr[1]) : false;
                k(this.b).n(printWriter, zEquals);
                printWriter.println("shieldAutoConnect -> " + zEquals);
            }
        }
        y6h.d().a(printWriter, strArr);
    }

    public ConnectHandler j() {
        return this.e;
    }

    public IOAFAdapterService.Stub l() {
        if (!this.c) {
            r6p.k(this.a, "getOafBinder: not init");
            q();
        }
        return this.k;
    }

    public final void m() {
        r6p.a(this.a, "notifyRebind: ");
        Intent intent = new Intent(o9d.a(this.b));
        intent.setPackage(this.b.getPackageName());
        this.b.sendBroadcast(intent, "com.heytap.wearable.linkservice.international.permission.WEARABLE");
    }

    public void n(PrintWriter printWriter, boolean z) {
        r6p.b(this.a, "shieldAutoConnect: shield=" + z);
        this.i = z;
        this.e.shieldAutoConnect(printWriter, z);
    }

    public void o(String str) {
        r6p.k(this.a, "tryConnectWithOafNotify: remoteDeviceId " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.connectForOaf(str, true);
    }

    public void p() {
        r6p.d(this.a, "tryDestroy: mInitialized=" + this.c);
        synchronized (OafHost.class) {
            i7a.b().g(this.b);
            this.h.c();
            this.g.s();
            this.e.release();
            this.f.h();
            this.c = false;
        }
    }

    public void q() {
        boolean zN = ml0.n();
        r6p.d(this.a, "tryInit: mInitialized=" + this.c + " logFull=" + zN);
        synchronized (OafHost.class) {
            try {
                if (this.c) {
                    return;
                }
                this.d = OAF.setup(this.b.getApplicationContext(), zN);
                hp2.m().n(this.b);
                ConnectHandler connectHandler = new ConnectHandler();
                this.e = connectHandler;
                connectHandler.init(this.b);
                i5c i5cVar = new i5c(this.e);
                this.f = i5cVar;
                i5cVar.f(this.b);
                ym7 ym7Var = new ym7(this.e);
                this.g = ym7Var;
                ym7Var.l(this.b);
                k3b k3bVar = new k3b(this.e, this.f, this.g);
                this.h = k3bVar;
                k3bVar.b(this.b);
                i7a.b().d().c().e().f(this.b, this.j);
                this.c = true;
                r6p.d(this.a, "tryInit: init mUseSystemOaf=" + this.d + " logFull=" + zN);
                m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
