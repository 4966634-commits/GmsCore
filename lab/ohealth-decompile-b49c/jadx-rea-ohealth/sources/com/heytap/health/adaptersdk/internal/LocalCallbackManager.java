package com.heytap.health.adaptersdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import com.heytap.health.adaptersdk.IFileCallback;
import com.heytap.health.adaptersdk.IMessageCallback;
import com.heytap.health.adaptersdk.INodeCallback;
import com.heytap.health.adaptersdk.IOAFAdapterService;
import com.heytap.health.adaptersdk.IRunModeCallback;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.hfd;
import com.oplus.aiunit.vision.im8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o9d;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.u8h;
import com.oplus.aiunit.vision.yn7;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.a;
import com.oplus.wearable.linkservice.sdk.b;
import com.oplus.wearable.linkservice.sdk.c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public class LocalCallbackManager {
    public static final LocalCallbackManager i = new LocalCallbackManager();
    public static final Set<b.a> j = new CopyOnWriteArraySet();
    public static final Set<c.a> k = new CopyOnWriteArraySet();
    public static final Set<u8h> l = new CopyOnWriteArraySet();
    public b a;
    public BroadcastReceiver b = new a();
    public final INodeCallback c = new INodeCallback.Stub() { // from class: com.heytap.health.adaptersdk.internal.LocalCallbackManager.2
        @Override // com.heytap.health.adaptersdk.INodeCallback
        public void onPeerConnected(Node node) throws RemoteException {
            LocalCallbackManager.this.j(node);
        }

        @Override // com.heytap.health.adaptersdk.INodeCallback
        public void onPeerDisConnected(Node node) throws RemoteException {
            LocalCallbackManager.this.k(node);
        }
    };
    public final IMessageCallback d = new IMessageCallback.Stub() { // from class: com.heytap.health.adaptersdk.internal.LocalCallbackManager.3
        @Override // com.heytap.health.adaptersdk.IMessageCallback
        public void onMessageReceived(String str, MessageEvent messageEvent) throws RemoteException {
            LocalCallbackManager.this.o(str, messageEvent, messageEvent.getSequence());
        }
    };
    public final IRunModeCallback e = new IRunModeCallback.Stub() { // from class: com.heytap.health.adaptersdk.internal.LocalCallbackManager.4
        @Override // com.heytap.health.adaptersdk.IRunModeCallback
        public void onRunModeChanged(Node node, int i2, int i3) throws RemoteException {
            LocalCallbackManager.this.p(node, i2, i3);
        }
    };
    public final Map<String, Set<a.InterfaceC0602a>> f = new ConcurrentHashMap();
    public final Set<a.InterfaceC0602a> g = new HashSet();
    public final IFileCallback.Stub h = new IFileCallback.Stub() { // from class: com.heytap.health.adaptersdk.internal.LocalCallbackManager.5
        @Override // com.heytap.health.adaptersdk.IFileCallback
        public void onProgressChanged(String str, FileTransferTask fileTransferTask) throws RemoteException {
            LocalCallbackManager.this.m(str, fileTransferTask);
        }

        @Override // com.heytap.health.adaptersdk.IFileCallback
        public void onTransferCompleted(String str, FileTransferTask fileTransferTask) throws RemoteException {
            LocalCallbackManager.this.l(str, fileTransferTask);
        }

        @Override // com.heytap.health.adaptersdk.IFileCallback
        public void onTransferRequested(String str, FileTransferTask fileTransferTask) throws RemoteException {
            LocalCallbackManager.this.n(str, fileTransferTask);
        }
    };

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final LocalCallbackManager localCallbackManager = LocalCallbackManager.this;
            hfd.a(new Runnable() { // from class: com.oplus.aiunit.vision.zxa
                @Override // java.lang.Runnable
                public final void run() {
                    localCallbackManager.q();
                }
            });
        }
    }

    public interface b {
        IOAFAdapterService a();
    }

    public static LocalCallbackManager h() {
        return i;
    }

    public void f(IOAFAdapterService iOAFAdapterService, b.a aVar) {
        Set<b.a> set = j;
        synchronized (set) {
            set.add(aVar);
            if (iOAFAdapterService != null) {
                try {
                    iOAFAdapterService.addMessageListener(this.d);
                } catch (RemoteException e) {
                    r6p.b("LocalCallbackManager", "addMessageListener: ex " + e);
                }
            }
        }
    }

    public void g(IOAFAdapterService iOAFAdapterService, c.a aVar) {
        Set<c.a> set = k;
        synchronized (set) {
            set.add(aVar);
            if (iOAFAdapterService != null) {
                try {
                    iOAFAdapterService.addNodeListener(this.c);
                } catch (RemoteException e) {
                    r6p.b("LocalCallbackManager", "addNodeListener: ex " + e);
                }
            }
        }
    }

    public void i(Context context, b bVar) {
        this.a = bVar;
        Context applicationContext = context.getApplicationContext();
        orf.a(applicationContext, this.b, new IntentFilter(o9d.a(applicationContext)), 2);
    }

    public void j(Node node) {
        HashSet hashSet;
        r6p.a("LocalCallbackManager", "notifyConnected: node " + node);
        if (node == null) {
            r6p.b("LocalCallbackManager", "notifyConnected: node is null");
            return;
        }
        Set<c.a> set = k;
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c.a) it.next()).onPeerConnected(node);
        }
    }

    public void k(Node node) {
        HashSet hashSet;
        r6p.a("LocalCallbackManager", "notifyDisConnected: node " + node);
        if (node == null) {
            r6p.b("LocalCallbackManager", "notifyConnected: node is null");
            return;
        }
        Set<c.a> set = k;
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((c.a) it.next()).onPeerDisconnected(node);
        }
    }

    public final void l(String str, FileTransferTask fileTransferTask) {
        yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
        String strI = fileTaskInfo.i();
        r6p.a("LocalCallbackManager", "notifyListenerTaskInfoCompleted: uri=" + strI + " taskId=" + fileTaskInfo.h());
        Set<a.InterfaceC0602a> set = this.f.get(strI);
        if (set != null) {
            Iterator<a.InterfaceC0602a> it = set.iterator();
            while (it.hasNext()) {
                it.next().b(str, fileTaskInfo);
            }
        }
        Iterator<a.InterfaceC0602a> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().b(str, fileTaskInfo);
        }
    }

    public final void m(String str, FileTransferTask fileTransferTask) {
        yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
        String strI = fileTaskInfo.i();
        r6p.a("LocalCallbackManager", "notifyListenerTaskInfoProgressChanged: uri=" + strI + " taskId=" + fileTaskInfo.h());
        Set<a.InterfaceC0602a> set = this.f.get(strI);
        if (set != null) {
            Iterator<a.InterfaceC0602a> it = set.iterator();
            while (it.hasNext()) {
                it.next().a(str, fileTaskInfo);
            }
        }
        Iterator<a.InterfaceC0602a> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(str, fileTaskInfo);
        }
    }

    public final void n(String str, FileTransferTask fileTransferTask) {
        yn7 fileTaskInfo = fileTransferTask.toFileTaskInfo();
        String strI = fileTaskInfo.i();
        r6p.a("LocalCallbackManager", "notifyListenerTransferRequested: uri=" + strI + " taskId=" + fileTaskInfo.h());
        Set<a.InterfaceC0602a> set = this.f.get(strI);
        if (set != null) {
            Iterator<a.InterfaceC0602a> it = set.iterator();
            while (it.hasNext()) {
                it.next().c(str, fileTaskInfo);
            }
        }
        Iterator<a.InterfaceC0602a> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().c(str, fileTaskInfo);
        }
    }

    public void o(String str, MessageEvent messageEvent, int i2) {
        HashSet hashSet;
        if (ml0.n()) {
            r6p.d("LocalCallbackManager", "onMessageReceived: rcvSeq=" + i2 + " to " + d7b.a(str) + " sid=" + messageEvent.getServiceId() + " cid=" + messageEvent.getCommandId() + " data=" + im8.a(messageEvent.getData()));
        } else {
            r6p.d("LocalCallbackManager", "onMessageReceived: rcvSeq=" + i2 + " to " + d7b.a(str) + " " + messageEvent);
        }
        Set<b.a> set = j;
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((b.a) it.next()).onMessageReceived(str, messageEvent);
        }
    }

    public final void p(Node node, int i2, int i3) {
        HashSet hashSet;
        Set<u8h> set = l;
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((u8h) it.next()).onRunModeChanged(node, i2, i3);
        }
    }

    public final void q() {
        r6p.a("LocalCallbackManager", "reAddRemoteListener: ");
        IOAFAdapterService iOAFAdapterServiceA = this.a.a();
        if (iOAFAdapterServiceA == null) {
            r6p.b("LocalCallbackManager", "reAddRemoteListener: apiSync is null");
            return;
        }
        Set<c.a> set = k;
        synchronized (set) {
            if (set.isEmpty()) {
                r6p.k("LocalCallbackManager", "reAddRemoteListener: mNodeCallbackHolder is empty");
            } else {
                try {
                    iOAFAdapterServiceA.addNodeListener(this.c);
                } catch (RemoteException e) {
                    r6p.b("LocalCallbackManager", "reAddRemoteListener: ex " + e);
                }
            }
        }
        Set<b.a> set2 = j;
        synchronized (set2) {
            if (set2.isEmpty()) {
                r6p.k("LocalCallbackManager", "reAddRemoteListener: mMessageCallbackHolder is empty");
            } else {
                try {
                    iOAFAdapterServiceA.addMessageListener(this.d);
                } catch (RemoteException e2) {
                    r6p.b("LocalCallbackManager", "reAddRemoteListener: ex " + e2);
                }
            }
        }
        synchronized (this.f) {
            if (this.f.isEmpty()) {
                r6p.k("LocalCallbackManager", "reAddRemoteListener: mFtListener is empty");
            } else {
                try {
                    iOAFAdapterServiceA.addFileListener(this.h);
                } catch (RemoteException e3) {
                    r6p.b("LocalCallbackManager", "reAddRemoteListener: ex " + e3);
                }
            }
        }
        Set<u8h> set3 = l;
        synchronized (set3) {
            if (set3.isEmpty()) {
                r6p.k("LocalCallbackManager", "reAddRemoteListener: mRunModeCallbackHolder is empty");
            } else {
                try {
                    iOAFAdapterServiceA.addRunModeListener(this.e);
                } catch (RemoteException e4) {
                    r6p.b("LocalCallbackManager", "reAddRemoteListener: ex " + e4);
                }
            }
        }
    }

    public void r(IOAFAdapterService iOAFAdapterService, b.a aVar) {
        Set<b.a> set = j;
        synchronized (set) {
            set.remove(aVar);
            if (set.isEmpty() && iOAFAdapterService != null) {
                try {
                    iOAFAdapterService.removeMessageListener(this.d);
                } catch (RemoteException e) {
                    r6p.b("LocalCallbackManager", "removeMessageListener: ex " + e);
                }
            }
        }
    }

    public void s(IOAFAdapterService iOAFAdapterService, c.a aVar) {
        Set<c.a> set = k;
        synchronized (set) {
            set.remove(aVar);
            if (set.isEmpty() && iOAFAdapterService != null) {
                try {
                    iOAFAdapterService.removeNodeListener(this.c);
                } catch (RemoteException e) {
                    r6p.b("LocalCallbackManager", "removeNodeListener: ex " + e);
                }
            }
        }
    }
}
