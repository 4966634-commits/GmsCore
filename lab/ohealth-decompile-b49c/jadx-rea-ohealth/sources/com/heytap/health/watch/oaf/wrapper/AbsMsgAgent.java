package com.heytap.health.watch.oaf.wrapper;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.core.util.Function;
import androidx.core.util.Supplier;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.health.adaptersdk.IResult;
import com.heytap.health.adaptersdk.a;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.et9;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.s1b;
import com.oplus.aiunit.vision.tt9;
import com.oplus.aiunit.vision.tv9;
import com.oplus.aiunit.vision.ut9;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class AbsMsgAgent extends BaseJobAgent {
    public static final AtomicInteger E = new AtomicInteger(0);
    public static Function<String, String> F = new Function() { // from class: com.oplus.aiunit.vision.v6
        @Override // androidx.core.util.Function
        public final Object apply(Object obj) {
            return AbsMsgAgent.f((String) obj);
        }
    };
    public static Supplier<String> G = new Supplier() { // from class: com.oplus.aiunit.vision.w6
        @Override // androidx.core.util.Supplier
        public final Object get() {
            return AbsMsgAgent.e();
        }
    };
    public String A;
    public String B;
    public int C;
    public boolean D;
    public final String t;
    public final Map<String, Set<ServiceConnection>> u;
    public final Map<tt9, ut9> v;
    public final Context w;
    public final ExecutorService x;
    public et9 y;
    public CountDownLatch z;

    public class ServiceConnection extends BaseSocket {
        public ServiceConnection() {
            super(ServiceConnection.class.getName());
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onError(int i, String str, int i2) {
            r6p.d(AbsMsgAgent.this.t, "onError: channelId=" + i + ", errMsg=" + str + ", errCode=" + i2);
            onServiceConnectionLost((long) i, i2);
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onReceive(long j, int i, byte[] bArr) throws IllegalArgumentException {
            Set<ServiceConnection> set;
            int andIncrement = AbsMsgAgent.E.getAndIncrement();
            r6p.i("OAF", "OAF R --> ", bArr);
            String strValueOf = String.valueOf(j);
            String address = getConnectedPeerAgent().getAccessory().getAddress();
            synchronized (AbsMsgAgent.this.u) {
                set = (Set) AbsMsgAgent.this.u.get(address);
            }
            ServiceConnection serviceConnection = null;
            if (set != null) {
                synchronized (set) {
                    try {
                        for (ServiceConnection serviceConnection2 : set) {
                            if (TextUtils.equals(serviceConnection2.getConnectionId(), strValueOf)) {
                                serviceConnection = serviceConnection2;
                            }
                        }
                    } finally {
                    }
                }
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, bArr.length);
            int i2 = bArr[0] & 255;
            r6p.d(AbsMsgAgent.this.t, "onReceive:  channelId=" + i + " cid=" + i2 + " rcvSeq=" + andIncrement);
            if (serviceConnection == null) {
                r6p.b(AbsMsgAgent.this.t, "onReceive: not find connection for rcvSeq=" + andIncrement + " conn=" + j);
                return;
            }
            String name = AbsMsgAgent.this.getClass().getName();
            ut9 ut9Var = AbsMsgAgent.this.v.get(tt9.a(name, AbsMsgAgent.this.m(), String.valueOf(i2), 0));
            if (ut9Var == null) {
                ut9Var = AbsMsgAgent.this.v.get(tt9.a(name, AbsMsgAgent.this.m(), "?", 0));
            }
            if (ut9Var != null) {
                int i3 = ut9Var.a;
                int iB = ut9Var.b(i2);
                if (AbsMsgAgent.this.y != null) {
                    AbsMsgAgent.this.y.b(AbsMsgAgent.G.get(), i3, iB, andIncrement, bArrCopyOfRange);
                    return;
                }
                return;
            }
            r6p.b(AbsMsgAgent.this.t, "onReceive: not find report route for rcvSeq=" + andIncrement + " " + name + "#" + i2);
        }

        @Override // com.heytap.accessory.BaseSocket
        public void onServiceConnectionLost(long j, int i) {
            Set set;
            r6p.d(AbsMsgAgent.this.t, "onServiceConnectionLost: for " + j);
            String address = getConnectedPeerAgent().getAccessory().getAddress();
            synchronized (AbsMsgAgent.this.u) {
                set = (Set) AbsMsgAgent.this.u.get(address);
            }
            if (set != null) {
                synchronized (set) {
                    try {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (TextUtils.equals(((ServiceConnection) it.next()).getConnectionId(), String.valueOf(j))) {
                                r6p.d(AbsMsgAgent.this.t, "onServiceConnectionLost: remove connection " + j);
                                it.remove();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public AbsMsgAgent(String str, Context context) {
        super(str, context, ServiceConnection.class);
        this.u = new HashMap();
        this.v = new HashMap();
        this.D = false;
        this.t = str + "#" + Integer.toHexString(hashCode());
        this.w = context;
        this.x = iw8.e(str);
    }

    public static /* synthetic */ String e() {
        return "";
    }

    public static /* synthetic */ String f(String str) {
        return str;
    }

    private synchronized int k(String str) {
        String str2;
        String str3;
        Set<ServiceConnection> setL;
        boolean z = true;
        Set set = null;
        try {
            try {
                setL = l(str);
            } catch (Exception e) {
                r6p.b(this.t, "blockFindPeerAgents: error " + e);
                if (0 == 0 || set.isEmpty()) {
                    z = false;
                }
                str2 = this.t;
                str3 = "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - 0) + " success=" + z;
            }
            if (!setL.isEmpty()) {
                r6p.d(this.t, "blockFindPeerAgents: connected");
                boolean z2 = !setL.isEmpty();
                r6p.d(this.t, "blockFindPeerAgents: delay=" + System.currentTimeMillis() + " success=" + z2);
                return 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            r6p.d(this.t, "blockFindPeerAgents: start=" + jCurrentTimeMillis);
            this.z = new CountDownLatch(1);
            this.A = str;
            findPeerAgents();
            try {
                this.z.await(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                r6p.b(this.t, "blockFindPeerAgents: inter " + e2);
            }
            Set<ServiceConnection> setL2 = l(str);
            if (setL2 == null || setL2.isEmpty()) {
                z = false;
            }
            str2 = this.t;
            str3 = "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - jCurrentTimeMillis) + " success=" + z;
            r6p.d(str2, str3);
            return this.C;
        } catch (Throwable th) {
            if (0 == 0 || set.isEmpty()) {
                z = false;
            }
            r6p.d(this.t, "blockFindPeerAgents: delay=" + (System.currentTimeMillis() - 0) + " success=" + z);
            throw th;
        }
    }

    private boolean s(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        if (peerAgent == null) {
            r6p.b(this.t, "onSvrConnRes: agent is null");
            return false;
        }
        String address = peerAgent.getAccessory().getAddress();
        if (baseSocket == null) {
            r6p.b(this.t, "onSvrConnRes: socket is null");
            return TextUtils.equals(this.A, address);
        }
        String connectionId = baseSocket.getConnectionId();
        r6p.d(this.t, "onSvrConnRes: mac=" + d7b.a(address) + " connectionId=" + connectionId);
        if (i == 0) {
            r6p.d(this.t, "saveConnection: find success");
        } else if (i == 10005) {
            x(this.t + " CONNECTION_ALREADY_EXIST ");
        } else if (i == 10009) {
            x(this.t + " CONNECTION_DUPLICATE_REQUEST");
        } else {
            x("failed " + i);
        }
        if (i == 0) {
            ServiceConnection serviceConnection = (ServiceConnection) baseSocket;
            synchronized (this.u) {
                try {
                    Set<ServiceConnection> linkedHashSet = this.u.get(address);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet<>();
                        this.u.put(address, linkedHashSet);
                    }
                    Iterator<ServiceConnection> it = linkedHashSet.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            boolean zAdd = linkedHashSet.add(serviceConnection);
                            r6p.d(this.t, "saveConnection: add connection " + connectionId + " addResult:" + zAdd);
                            break;
                        }
                        if (TextUtils.equals(it.next().getConnectionId(), serviceConnection.getConnectionId())) {
                            r6p.b(this.t, "saveConnection: connection " + connectionId + " already exist");
                            break;
                        }
                    }
                } finally {
                }
            }
        }
        return TextUtils.equals(address, this.A);
    }

    private void x(String str) {
        s1b.c(this.w, this.t, str);
    }

    public final Set<ServiceConnection> l(String str) {
        Set<ServiceConnection> set;
        synchronized (this.u) {
            set = this.u.get(str);
        }
        if (set == null) {
            return new LinkedHashSet();
        }
        synchronized (set) {
            try {
                Iterator<ServiceConnection> it = set.iterator();
                while (it.hasNext()) {
                    ServiceConnection next = it.next();
                    if (!next.isConnected()) {
                        r6p.k(this.t, "getConnection: not connected " + next);
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public abstract String m();

    public final /* synthetic */ void n(String str) {
        r6p.d(this.t, "requestLongConnection: ");
        this.D = true;
        k(str);
    }

    public final /* synthetic */ void o(String str, int i, int i2, byte[] bArr, IResult iResult) throws Throwable {
        AbsMsgAgent absMsgAgent;
        IResult iResult2;
        try {
            this.B = str;
            absMsgAgent = this;
            iResult2 = iResult;
        } catch (Exception e) {
            e = e;
            absMsgAgent = this;
            iResult2 = iResult;
        }
        try {
            absMsgAgent.u(F.apply(str), i, i2, bArr, false, iResult2);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            r6p.c(absMsgAgent.t, "sendMessage: exception " + exc, exc);
            tv9.a(iResult2, false, -1, "exception=" + exc);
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
            r6p.a(this.t, "onFindPeerAgentsResponse: result=" + i + " longConn=" + this.D + " peerAgents=null");
        } else {
            for (int i3 = 0; i3 < peerAgentArr.length; i3++) {
                r6p.a(this.t, "onFindPeerAgentsResponse: result=" + i + " longConn=" + this.D + " peerAgents@" + i3 + zzfjs.zzaO + peerAgentArr[i3]);
            }
        }
        if (i == 0 && peerAgentArr != null) {
            int i4 = 0;
            for (PeerAgent peerAgent : peerAgentArr) {
                PeerAccessory accessory = peerAgent.getAccessory();
                if (accessory == null || !accessory.supportMessage()) {
                    r6p.k(this.t, "onFindPeerAgentsResponse: not support message " + accessory);
                } else {
                    String address = accessory.getAddress();
                    try {
                        String str = G.get();
                        zK = BluetoothAdapter.checkBluetoothAddress(str) ? a.i().k(address) : ByteUtils.byteToString(accessory.getDeviceId()).equalsIgnoreCase(str);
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
            x(this.t + " device not connected");
        } else if (i == 10002) {
            x(this.t + " PeerAgent not found");
        } else {
            x(this.t + " PeerAgent error " + i);
        }
        this.C = i;
        if (i2 != 0 || (countDownLatch = this.z) == null) {
            return;
        }
        countDownLatch.countDown();
    }

    @Override // com.heytap.accessory.BaseJobAgent
    public void onPeerAgentsUpdated(PeerAgent[] peerAgentArr, int i) {
        if (peerAgentArr == null || peerAgentArr.length == 0) {
            r6p.a(this.t, "onPeerAgentsUpdated: result=" + i + " peerAgents=null");
        } else {
            for (int i2 = 0; i2 < peerAgentArr.length; i2++) {
                r6p.a(this.t, "onPeerAgentsUpdated: result=" + i + " peerAgents@" + i2 + zzfjs.zzaO + peerAgentArr[i2]);
            }
            PeerAccessory accessory = peerAgentArr[0].getAccessory();
            if (accessory != null) {
                this.y.a(accessory.getAddress());
            }
        }
        if (i == 1) {
            x("PEER_AGENT_AVAILABLE");
        } else {
            x("PEER_AGENT_UNAVAILABLE");
        }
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
            String str = G.get();
            zK = BluetoothAdapter.checkBluetoothAddress(str) ? a.i().k(address) : ByteUtils.byteToString(accessory.getDeviceId()).equalsIgnoreCase(str);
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
            if (s(peerAgent, baseSocket, i)) {
                this.C = i;
                CountDownLatch countDownLatch = this.z;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }
        } finally {
            r6p.d(this.t, "onSvrConnRes: no need");
        }
    }

    public final /* synthetic */ void p(String str, int i, int i2, byte[] bArr, IResult iResult) throws Throwable {
        AbsMsgAgent absMsgAgent;
        IResult iResult2;
        try {
            absMsgAgent = this;
            iResult2 = iResult;
        } catch (Exception e) {
            e = e;
            absMsgAgent = this;
            iResult2 = iResult;
        }
        try {
            absMsgAgent.u(F.apply(str), i, i2, bArr, true, iResult2);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            r6p.b(absMsgAgent.t, "sendSecureMessage: exception " + exc);
            tv9.a(iResult2, false, -1, "exception=" + exc);
        }
    }

    public final /* synthetic */ void q() {
        r6p.d(this.t, "stopLongConnection: ");
        this.D = false;
    }

    public void r(final String str) {
        this.x.submit(new Runnable() { // from class: com.oplus.aiunit.vision.u6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.n(str);
            }
        });
    }

    public void t(final String str, final int i, final int i2, final byte[] bArr, final IResult iResult) {
        this.x.submit(new Runnable() { // from class: com.oplus.aiunit.vision.x6
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.i.o(str, i, i2, bArr, iResult);
            }
        });
    }

    public final void u(String str, int i, int i2, byte[] bArr, boolean z, IResult iResult) throws Throwable {
        Set<ServiceConnection> setL = l(str);
        if (setL.isEmpty()) {
            r6p.k(this.t, "sendMessage: connection is invalid,try find peer " + setL + " seq=" + i2);
            k(str);
        }
        Set<ServiceConnection> setL2 = l(str);
        if (setL2.isEmpty()) {
            tv9.a(iResult, false, -1, "blockFindPeerAgents not find " + setL2 + " seq=" + i2);
            return;
        }
        int length = bArr != null ? bArr.length + 1 : 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) i;
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        }
        int i3 = 0;
        int i4 = 0;
        for (ServiceConnection serviceConnection : setL2) {
            r6p.d(this.t, "sendMessage: seq=" + i2 + " " + i + " len=" + length + " secure=" + z + " conn=" + serviceConnection.getConnectionId());
            if (z) {
                try {
                    r6p.i("OAF", "s W --> ", bArr2);
                    serviceConnection.secureSend(1, bArr2);
                } catch (IOException e) {
                    r6p.c(this.t, "sendMessage: error ", e);
                    i4++;
                }
            } else {
                r6p.i("OAF", "W --> ", bArr2);
                serviceConnection.send(1, bArr2);
            }
            i3++;
        }
        String str2 = "success=" + i3 + " failed=" + i4 + " seq=" + i2;
        r6p.d(this.t, "send cid=" + i + " " + str2);
        if (i3 != 0) {
            tv9.a(iResult, true, 0, str2);
        } else {
            tv9.a(iResult, false, -1, str2);
        }
    }

    public void v(final String str, final int i, final int i2, final byte[] bArr, final IResult iResult) {
        this.x.submit(new Runnable() { // from class: com.oplus.aiunit.vision.y6
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.i.p(str, i, i2, bArr, iResult);
            }
        });
    }

    public void w(et9 et9Var) {
        this.y = et9Var;
    }

    public void y(String str) {
        this.x.submit(new Runnable() { // from class: com.oplus.aiunit.vision.t6
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q();
            }
        });
    }
}
