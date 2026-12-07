package com.heytap.health.watch.oaf.wrapper;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import androidx.core.util.Function;
import androidx.core.util.Supplier;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.connectivity.constant.ConnectConstant;
import com.heytap.accessory.file.FTInitializer;
import com.heytap.accessory.file.FileTransfer;
import com.heytap.accessory.file.model.FileDescription;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.health.watch.oaf.wrapper.AbsFtAgent;
import com.oplus.aiunit.vision.cd7;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.dd7;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.s1b;
import com.oplus.aiunit.vision.vr9;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class AbsFtAgent extends BaseJobAgent {
    public static Function<String, String> I = new Function() { // from class: com.oplus.aiunit.vision.l6
        @Override // androidx.core.util.Function
        public final Object apply(Object obj) {
            return AbsFtAgent.e((String) obj);
        }
    };
    public static Supplier<String> J = new Supplier() { // from class: com.oplus.aiunit.vision.m6
        @Override // androidx.core.util.Supplier
        public final Object get() {
            return AbsFtAgent.d();
        }
    };
    public FileTransfer A;
    public CountDownLatch B;
    public String C;
    public vr9 D;
    public boolean E;
    public int F;
    public final Map<cd7, dd7> G;
    public final FileTransfer.EventListener H;
    public final String t;
    public final String u;
    public final Context v;
    public final Map<String, ServiceConnection> w;
    public final Map<String, List<PeerAgent>> x;
    public final Map<Integer, PeerAgent> y;
    public final ExecutorService z;

    public class ServiceConnection extends BaseSocket {
        public ServiceConnection() {
            super(ServiceConnection.class.getName());
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onError(int i, String str, int i2) {
            r6p.b(AbsFtAgent.this.t, "Connection is not alive ERROR: " + str + "  " + i2);
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onReceive(long j, int i, byte[] bArr) {
            r6p.d(AbsFtAgent.this.t, "onReceive: channelId" + i + "data: " + new String(bArr, StandardCharsets.UTF_8));
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onServiceConnectionLost(long j, int i) {
            ServiceConnection serviceConnection;
            r6p.b(AbsFtAgent.this.t, "onServiceConnectionLost: reason=" + i);
            Iterator it = AbsFtAgent.this.y.keySet().iterator();
            while (it.hasNext()) {
                AbsFtAgent.this.H.onTransferCompleted(j, ((Integer) it.next()).intValue(), "connectLost", 0L, ConnectConstant.ERROR_DISCOVERY_DEVICE_ALREADY_DISCONNECTED);
            }
            synchronized (AbsFtAgent.this.w) {
                serviceConnection = (ServiceConnection) AbsFtAgent.this.w.remove(String.valueOf(j));
            }
            if (serviceConnection == null) {
                r6p.b(AbsFtAgent.this.t, "onServiceConnectionLost: not find accessory " + j);
                return;
            }
            PeerAgent connectedPeerAgent = serviceConnection.getConnectedPeerAgent();
            if (connectedPeerAgent == null) {
                r6p.b(AbsFtAgent.this.t, "onServiceConnectionLost: peerAgent is null");
                return;
            }
            PeerAccessory accessory = connectedPeerAgent.getAccessory();
            if (accessory == null) {
                r6p.b(AbsFtAgent.this.t, "onServiceConnectionLost: accessory is null");
                return;
            }
            String address = accessory.getAddress();
            synchronized (AbsFtAgent.this.x) {
                AbsFtAgent.this.x.remove(address);
            }
        }
    }

    public class a implements FileTransfer.EventListener {
        public a() {
        }

        @Override // com.heytap.accessory.file.FileTransfer.EventListener
        public void onCancelAllCompleted(int i, int i2) {
            r6p.d(AbsFtAgent.this.t, "onCancelAllCompleted: transactionId = " + i + ", errorCode = " + i2);
            if (AbsFtAgent.this.D != null) {
                AbsFtAgent.this.D.c(i, i2);
            }
            AbsFtAgent.this.y.remove(Integer.valueOf(i));
        }

        @Override // com.heytap.accessory.file.FileTransfer.EventListener
        public void onProgressChanged(long j, int i, int i2) {
            r6p.d(AbsFtAgent.this.t, "onProgressChanged: connectionId = " + j + ", transactionId = " + i + ", progress = " + i2);
            PeerAgent peerAgent = (PeerAgent) AbsFtAgent.this.y.get(Integer.valueOf(i));
            if (peerAgent == null) {
                r6p.b(AbsFtAgent.this.t, "onProgressChanged: peerAgent is null");
                return;
            }
            PeerAccessory accessory = peerAgent.getAccessory();
            if (accessory == null) {
                r6p.b(AbsFtAgent.this.t, "onProgressChanged: accessory is null");
                return;
            }
            String address = accessory.getAddress();
            if (address == null) {
                r6p.b(AbsFtAgent.this.t, "onProgressChanged: not find mac");
            } else if (AbsFtAgent.this.D != null) {
                AbsFtAgent.this.D.d(address, i, i2);
            }
        }

        @Override // com.heytap.accessory.file.FileTransfer.EventListener
        public void onTransferCompleted(long j, int i, String str, long j2, int i2) {
            r6p.d(AbsFtAgent.this.t, "onTransferCompleted: connectionId = " + j + ", transactionId = " + i + ", fileName = " + str + ", errorCode = " + i2);
            PeerAgent peerAgent = (PeerAgent) AbsFtAgent.this.y.remove(Integer.valueOf(i));
            if (peerAgent == null) {
                r6p.b(AbsFtAgent.this.t, "onTransferCompleted: peerAgent is null");
                return;
            }
            PeerAccessory accessory = peerAgent.getAccessory();
            if (accessory == null) {
                r6p.b(AbsFtAgent.this.t, "onTransferCompleted: accessory is null");
                return;
            }
            String address = accessory.getAddress();
            if (address == null) {
                r6p.b(AbsFtAgent.this.t, "onTransferCompleted: not find mac");
            } else if (AbsFtAgent.this.D != null) {
                AbsFtAgent.this.D.b(address, i, i2);
            }
        }

        @Override // com.heytap.accessory.file.FileTransfer.EventListener
        public void onTransferRequested(long j, int i, int i2, FileDescription fileDescription) {
            String customFileInfo = fileDescription.getCustomFileInfo();
            String fileName = fileDescription.getFileName();
            int fileSize = (int) fileDescription.getFileSize();
            r6p.d(AbsFtAgent.this.t, "onTransferRequested: connectionId = " + j + ", peerAgentId = " + i + ", transactionId = " + i2 + ", fileInfo = " + customFileInfo + ", fileName = " + fileName + " fileSize=" + fileSize);
            synchronized (AbsFtAgent.this.x) {
                try {
                    Iterator it = AbsFtAgent.this.x.values().iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            peerAgent = null;
                            break;
                        }
                        for (PeerAgent peerAgent : (List) it.next()) {
                            if (TextUtils.equals(peerAgent.getAgentId(), String.valueOf(i))) {
                                break loop0;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (peerAgent == null) {
                r6p.b(AbsFtAgent.this.t, "onTransferCompleted: peerAgent is null");
                return;
            }
            PeerAccessory accessory = peerAgent.getAccessory();
            if (accessory == null) {
                r6p.b(AbsFtAgent.this.t, "onTransferCompleted: accessory is null");
                return;
            }
            String address = accessory.getAddress();
            if (address == null) {
                r6p.b(AbsFtAgent.this.t, "onProgressChanged: not find mac");
                return;
            }
            AbsFtAgent.this.y.put(Integer.valueOf(i2), peerAgent);
            FileTransferTask fileTransferTask = new FileTransferTask();
            fileTransferTask.setReceiveTask(true);
            fileTransferTask.setFileName(fileName);
            fileTransferTask.setFileSize(fileSize);
            fileTransferTask.setNodeId(address);
            fileTransferTask.getExtra().put("connectionId", Long.valueOf(j));
            fileTransferTask.getExtra().put("FileTransferAgent", AbsFtAgent.this);
            fileTransferTask.getExtra().put("transactionId", Integer.valueOf(i2));
            fileTransferTask.getExtra().put(IDeviceEvent.FLAG_MAC, address);
            String name = AbsFtAgent.this.getClass().getName();
            dd7 dd7VarP = AbsFtAgent.this.p();
            if (!TextUtils.isEmpty(customFileInfo) || dd7VarP == null) {
                dd7VarP = null;
            }
            if (dd7VarP == null) {
                dd7VarP = AbsFtAgent.this.G.get(cd7.a(name, AbsFtAgent.this.q(), customFileInfo, 0));
                if (dd7VarP == null) {
                    dd7VarP = AbsFtAgent.this.G.get(cd7.a(name, AbsFtAgent.this.q(), null, 0));
                }
            }
            if (dd7VarP != null) {
                String strB = dd7VarP.b(customFileInfo);
                int i3 = dd7VarP.a;
                if (AbsFtAgent.this.D != null) {
                    AbsFtAgent.this.D.e(AbsFtAgent.this, address, i2, i3, strB, fileTransferTask);
                    return;
                }
                return;
            }
            r6p.b(AbsFtAgent.this.t, "onTransferRequested: no route , agentName=" + name + " remoteUri=" + customFileInfo + " mRoutes=" + AbsFtAgent.this.G);
        }
    }

    public AbsFtAgent(String str, Context context) {
        super(str, context, ServiceConnection.class);
        this.w = new HashMap();
        this.x = new HashMap();
        this.y = new ConcurrentHashMap();
        this.E = false;
        this.G = new HashMap();
        this.H = new a();
        this.t = str;
        this.v = context;
        this.z = iw8.e(str);
        this.u = context.getPackageName() + ".fileprovider";
        r();
    }

    public static /* synthetic */ String d() {
        return "";
    }

    public static /* synthetic */ String e(String str) {
        return str;
    }

    public final boolean A(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        if (peerAgent == null) {
            r6p.b(this.t, "onSvrConnRes: agent is null");
            return false;
        }
        PeerAccessory accessory = peerAgent.getAccessory();
        if (accessory == null) {
            r6p.k(this.t, "onSvrConnRes: agent accessory is null");
            return false;
        }
        String address = accessory.getAddress();
        if (baseSocket == null) {
            r6p.b(this.t, "onSvrConnRes: socket is null");
            return TextUtils.equals(this.C, address);
        }
        String connectionId = baseSocket.getConnectionId();
        r6p.d(this.t, "onSvrConnRes: mac=" + d7b.a(address) + " connectionId=" + connectionId);
        synchronized (this.x) {
            try {
                List<PeerAgent> arrayList = this.x.get(address);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.x.put(address, arrayList);
                }
                r6p.d(this.t, "onSvrConnRes: add mac=" + d7b.a(address) + " agent=" + peerAgent);
                arrayList.add(peerAgent);
            } finally {
            }
        }
        if (i == 0) {
            r6p.d(this.t, "saveConnection: find success");
        } else if (i == 10005) {
            E(this.t + " CONNECTION_ALREADY_EXIST ");
        } else if (i == 10009) {
            E(this.t + " CONNECTION_DUPLICATE_REQUEST");
        } else {
            E("failed " + i);
        }
        if (i == 0) {
            synchronized (this.w) {
                try {
                    if (!this.w.containsKey(baseSocket.getConnectionId())) {
                        r6p.d(this.t, "saveConnection: add connection " + baseSocket.getConnectionId());
                        this.w.put(String.valueOf(baseSocket.getConnectionId()), (ServiceConnection) baseSocket);
                    }
                } finally {
                }
            }
        }
        return TextUtils.equals(this.C, address);
    }

    public int B(final String str, final String str2, final String str3, final FileTransferTask fileTransferTask, final Uri uri) {
        try {
            return ((Integer) this.z.submit(new Callable() { // from class: com.oplus.aiunit.vision.n6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.i.v(str, str2, str3, fileTransferTask, uri);
                }
            }).get(40L, TimeUnit.SECONDS)).intValue();
        } catch (Exception e) {
            r6p.b(this.t, "sendFile: exception " + e);
            return -1;
        }
    }

    public final int C(String str, String str2, String str3, FileTransferTask fileTransferTask, Uri uri) {
        List<PeerAgent> list;
        List<PeerAgent> list2;
        r6p.d(this.t, "sendFile: macAddress = " + d7b.a(str) + ", filePath = " + str2 + ", taskInfo = " + fileTransferTask);
        synchronized (this.x) {
            list = this.x.get(str);
        }
        if (list == null || list.isEmpty()) {
            r6p.d(this.t, "sendFile Peer could not found. Try again.");
            n(str);
        }
        synchronized (this.x) {
            list2 = this.x.get(str);
        }
        if (list2 == null || list2.isEmpty()) {
            E("sendFile Peer could not found. returned.");
            findPeerAgents();
            return -1;
        }
        if (list2.size() > 1) {
            r6p.b(this.t, "sendFile: peer has more than one agent!!!");
        }
        PeerAgent peerAgent = list2.get(0);
        r6p.a(this.t, "sendFile start send olinKUri=" + str3 + " filePath=" + str2);
        if (uri == null) {
            try {
                r6p.a(this.t, "sendFile: sendFileAndroidUri is null");
                uri = FileProvider.getUriForFile(this.v, this.u, new File(str2));
            } catch (Exception e) {
                E("send exception");
                r6p.d(this.t, "sendFile: send exception " + e.getMessage());
                return -1;
            }
        }
        int iSend = this.A.send(peerAgent, uri, str3);
        this.y.put(Integer.valueOf(iSend), peerAgent);
        r6p.a(this.t, "sendFile end send " + str3);
        r6p.d(this.t, "sendFile: txId=" + iSend + " filePath=" + str2);
        return iSend;
    }

    public void D(vr9 vr9Var) {
        this.D = vr9Var;
    }

    public void E(String str) {
        s1b.c(this.v, this.t, str);
    }

    public void F(String str) {
        this.z.submit(new Runnable() { // from class: com.oplus.aiunit.vision.j6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.w();
            }
        });
    }

    public final synchronized int n(String str) {
        String str2;
        String str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                r6p.d(this.t, "blockFindPeerAgents: start=" + jCurrentTimeMillis);
                this.B = new CountDownLatch(1);
                this.C = str;
                findPeerAgents();
                try {
                    this.B.await(20L, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    r6p.d(this.t, "blockFindPeerAgents: error:" + e);
                }
                this.B = null;
                str2 = this.t;
                str3 = "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - jCurrentTimeMillis);
            } catch (Exception e2) {
                r6p.b(this.t, "blockFindPeerAgents: error " + e2);
                str2 = this.t;
                str3 = "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - jCurrentTimeMillis);
            }
            r6p.d(str2, str3);
        } catch (Throwable th) {
            r6p.d(this.t, "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            throw th;
        }
        return this.F;
    }

    public void o(long j, int i) {
        r6p.d(this.t, "cancel file : transactionId: " + i);
        if (this.A == null) {
            r6p.b(this.t, "cancel: mFileTransfer is null");
        } else {
            r6p.d(this.t, "cancelFile: called");
            this.A.cancel(j, i);
        }
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onError(PeerAgent peerAgent, String str, int i) {
        super.onError(peerAgent, str, i);
        r6p.b(this.t, "onError: errorCode=" + i + " errorMessage=" + str + " peerAgent=" + peerAgent);
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        CountDownLatch countDownLatch;
        boolean zK;
        int i2 = 0;
        if (peerAgentArr == null || peerAgentArr.length == 0) {
            r6p.a(this.t, "onFindPeerAgentsResponse: result=" + i + " peerAgents=null");
        } else {
            for (int i3 = 0; i3 < peerAgentArr.length; i3++) {
                r6p.a(this.t, "onFindPeerAgentsResponse: result=" + i + " peerAgents@" + i3 + zzfjs.zzaO + peerAgentArr[i3]);
            }
        }
        if (i == 0 && peerAgentArr != null) {
            int i4 = 0;
            for (PeerAgent peerAgent : peerAgentArr) {
                PeerAccessory accessory = peerAgent.getAccessory();
                if (accessory == null || !accessory.supportFile()) {
                    r6p.k(this.t, "onFindPeerAgentsResponse: not support file " + accessory);
                } else {
                    String address = accessory.getAddress();
                    try {
                        String str = J.get();
                        zK = BluetoothAdapter.checkBluetoothAddress(str) ? com.heytap.health.adaptersdk.a.i().k(address) : ByteUtils.byteToString(accessory.getDeviceId()).equalsIgnoreCase(str);
                    } catch (RemoteException e) {
                        r6p.k(this.t, "onFindPeerAgentsResponse: isOafConnect e=" + e);
                        zK = false;
                    }
                    if (zK) {
                        requestServiceConnection(peerAgent);
                        i4++;
                    } else {
                        r6p.k(this.t, "onFindPeerAgentsResponse: not self device " + accessory);
                    }
                }
            }
            i2 = i4;
        } else if (i == 10001) {
            E(this.t + " device not connected");
        }
        this.F = i;
        if (i2 != 0 || (countDownLatch = this.B) == null) {
            return;
        }
        countDownLatch.countDown();
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onPeerAgentsUpdated(PeerAgent[] peerAgentArr, int i) {
        PeerAccessory accessory;
        super.onPeerAgentsUpdated(peerAgentArr, i);
        if (this.D == null || peerAgentArr == null || peerAgentArr.length <= 0 || (accessory = peerAgentArr[0].getAccessory()) == null) {
            return;
        }
        this.D.a(accessory.getAddress());
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onServiceConnectionRequested(PeerAgent peerAgent) {
        PeerAccessory accessory;
        boolean zK;
        r6p.d(this.t, "onServiceConnectionRequested: " + peerAgent);
        if (peerAgent == null || (accessory = peerAgent.getAccessory()) == null) {
            return;
        }
        String address = accessory.getAddress();
        try {
            String str = J.get();
            zK = BluetoothAdapter.checkBluetoothAddress(str) ? com.heytap.health.adaptersdk.a.i().k(address) : ByteUtils.byteToString(accessory.getDeviceId()).equalsIgnoreCase(str);
        } catch (RemoteException e) {
            r6p.k(this.t, "onServiceConnectionRequested: isOafConnect e=" + e);
            zK = false;
        }
        if (zK) {
            acceptServiceConnectionRequest(peerAgent);
            return;
        }
        r6p.k(this.t, "onServiceConnectionRequested: not self device " + accessory);
        rejectServiceConnectionRequest(peerAgent);
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onServiceConnectionResponse(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        r6p.d(this.t, "onSvrConnRes: result=" + i + " peerAgent=" + peerAgent + " socket=" + baseSocket);
        try {
            if (A(peerAgent, baseSocket, i)) {
                this.F = i;
                CountDownLatch countDownLatch = this.B;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        } finally {
            r6p.d(this.t, "onSvrConnRes: no need");
        }
    }

    public abstract dd7 p();

    public abstract String q();

    public void r() {
        r6p.d(this.t, "init: ");
        t(this.v);
        FileTransfer fileTransferS = s(this);
        this.A = fileTransferS;
        if (fileTransferS == null) {
            r6p.b(this.t, "onCreate: init oaf file failed ");
        }
    }

    public FileTransfer s(BaseJobAgent baseJobAgent) {
        try {
            return new FileTransfer(baseJobAgent, this.H);
        } catch (SdkUnsupportedException e) {
            if (e.getType() == 1) {
                r6p.b(this.t, "initFileTransfer: Cannot initialize, DEVICE_NOT_SUPPORTED");
                return null;
            }
            if (e.getType() == 2) {
                r6p.b(this.t, "initFileTransfer: Cannot initialize, LIBRARY_NOT_INSTALLED.");
                return null;
            }
            r6p.b(this.t, "initFileTransfer: Cannot initialize, UNKNOWN." + e.getMessage());
            return null;
        } catch (Exception e2) {
            r6p.b(this.t, "initFileTransfer: unknown exception " + e2.getMessage());
            return null;
        }
    }

    public void t(Context context) {
        try {
            FTInitializer.init(context);
        } catch (SdkUnsupportedException e) {
            if (e.getType() == 1) {
                r6p.b(this.t, "initOafFileApis: Cannot initialize, DEVICE_NOT_SUPPORTED");
                return;
            }
            if (e.getType() == 2) {
                r6p.b(this.t, "initOafFileApis: Cannot initialize, LIBRARY_NOT_INSTALLED.");
                return;
            }
            r6p.b(this.t, "initOafFileApis: Cannot initialize, UNKNOWN." + e.getMessage());
        } catch (Exception e2) {
            r6p.b(this.t, "initOafFileApis: unknown exception " + e2.getMessage());
        }
    }

    public final /* synthetic */ void u(String str) {
        r6p.d(this.t, "requestLongConnection: ");
        this.E = true;
        n(str);
    }

    public final /* synthetic */ Integer v(String str, String str2, String str3, FileTransferTask fileTransferTask, Uri uri) throws Exception {
        return Integer.valueOf(C(I.apply(str), str2, str3, fileTransferTask, uri));
    }

    public final /* synthetic */ void w() {
        r6p.d(this.t, "stopLongConnection: ");
        this.E = false;
    }

    public boolean x(long j, int i, String str) {
        r6p.a(this.t, "receiving file : transactionId: " + i + " filePath:" + str);
        if (this.A != null) {
            this.A.receive(j, i, (str == null || !str.startsWith("content://")) ? FileProvider.getUriForFile(this.v, this.u, new File(Objects.toString(str, ""))) : Uri.parse(str));
            return true;
        }
        r6p.b(this.t, "receiveFile: mFileTransfer is null");
        return false;
    }

    public void y(long j, int i) {
        r6p.a(this.t, "reject file : transactionId: " + i);
        FileTransfer fileTransfer = this.A;
        if (fileTransfer != null) {
            fileTransfer.reject(j, i);
        } else {
            r6p.b(this.t, "reject: mFileTransfer is null");
        }
    }

    public void z(final String str) {
        this.z.submit(new Runnable() { // from class: com.oplus.aiunit.vision.k6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u(str);
            }
        });
    }
}
