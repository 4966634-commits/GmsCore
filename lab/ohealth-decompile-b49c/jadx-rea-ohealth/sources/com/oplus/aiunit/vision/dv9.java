package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.Builder;
import com.heytap.health.watch.contactsync.CMDMainIntentService;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.os9;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.ToLongFunction;

/* loaded from: classes2.dex */
public abstract class dv9<Remote extends GeneratedMessageLite, RemoteBuilder extends GeneratedMessageLite.Builder, Local extends os9> {
    public final Context a;
    public final ov9<RemoteBuilder> b;
    public final ps9<Local> c;
    public volatile boolean d = false;
    public volatile List<Integer> e = new LinkedList();
    public volatile List<Integer> f = new LinkedList();
    public volatile long g;
    public volatile CountDownLatch h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile long l;

    public dv9(Context context, ov9<RemoteBuilder> ov9Var, ps9<Local> ps9Var) {
        this.a = context;
        this.b = ov9Var;
        this.c = ps9Var;
    }

    public static /* synthetic */ void e(ContactSyncProto.ContactSyncResult contactSyncResult) {
    }

    public static /* synthetic */ void g(List list) {
    }

    public abstract void A(long j, List<Integer> list, List<Remote> list2);

    public abstract void B(boolean z, List<Integer> list, long j);

    public final void C(ContactSyncProto.ContactSyncResult contactSyncResult) {
        long syncTime = contactSyncResult.getSyncTime();
        if (contactSyncResult.getStatue() == ContactSyncProto.ContactSyncResultStatue.CONTACT_SYNC_ERROR) {
            q44.d(q(), "onSyncResult() error, modifyTime = %d, syncReason = %s", Long.valueOf(syncTime), contactSyncResult.getSyncReasonsList().toString());
            D(syncTime, true);
        } else {
            q44.d(q(), "onSyncResult() success, modifyTime = %d, syncReason = %s", Long.valueOf(syncTime), contactSyncResult.getSyncReasonsList().toString());
            if (!this.j) {
                this.c.c(syncTime);
            }
            D(syncTime, false);
        }
    }

    public final void D(long j, boolean z) {
        if (!this.k) {
            q44.f(q(), "releasePacketAck ignore inactive accept, syncTime = %d, failed = %s", Long.valueOf(j), Boolean.valueOf(z));
            return;
        }
        CountDownLatch countDownLatch = this.h;
        if (countDownLatch == null) {
            return;
        }
        long j2 = this.l;
        if (j2 != 0 && j != j2) {
            q44.f(q(), "releasePacketAck ignore mismatch syncTime = %d, pending = %d, failed = %s", Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
            return;
        }
        this.i = z;
        countDownLatch.countDown();
        if (this.h == countDownLatch) {
            this.h = null;
        }
    }

    public final boolean E() {
        w14 w14VarA;
        return Boolean.TRUE.equals(t()) && (w14VarA = y14.a(lo4.managerApi.getCurrentConnectId())) != null && w14VarA.L5();
    }

    @SuppressLint({"CheckResult"})
    public final void F() {
        if (this.f.contains(1)) {
            q44.d(q(), "sync(), clear local, queue = " + this.f, new Object[0]);
            this.c.clear();
        }
        this.g = 0L;
        this.b.b().k(new a04() { // from class: com.oplus.aiunit.vision.xu9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u((List) obj);
            }
        }).k(new a04() { // from class: com.oplus.aiunit.vision.yu9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v((List) obj);
            }
        }).i(new qr() { // from class: com.oplus.aiunit.vision.zu9
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.w();
            }
        }).y(pz8.b("ContactSync.sync")).b(new a04() { // from class: com.oplus.aiunit.vision.av9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                dv9.g((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.bv9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.x((Throwable) obj);
            }
        });
    }

    public final void G(int i) {
        synchronized (this) {
            try {
                if (this.d) {
                    q44.d(q(), "sync(), is busy syncReason = " + i, new Object[0]);
                    this.e.add(Integer.valueOf(i));
                    return;
                }
                this.f.add(Integer.valueOf(i));
                this.d = true;
                q44.d(q(), "sync(), syncReason = " + this.f, new Object[0]);
                F();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public void H(byte[] bArr) {
        ocd.d0(bArr).e0(new g98() { // from class: com.oplus.aiunit.vision.uu9
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ContactSyncProto.ContactSyncResult.parseFrom((byte[]) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.vu9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                this.i.C((ContactSyncProto.ContactSyncResult) obj);
            }
        }).D0(pz8.b("ContactSync.syncResult")).b(new a04() { // from class: com.oplus.aiunit.vision.wu9
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                dv9.e((ContactSyncProto.ContactSyncResult) obj);
            }
        }, new gh0());
    }

    public final void i(long j) {
        this.j = true;
        this.l = j;
        this.i = false;
        this.h = new CountDownLatch(1);
        this.k = true;
    }

    public final long j(long j) {
        try {
            CountDownLatch countDownLatch = this.h;
            if (countDownLatch == null) {
                q44.d(q(), "doSync(), ack already consumed, syncTime = " + j + ", failed = " + this.i, new Object[0]);
                if (this.i) {
                    j = 0;
                }
            } else {
                try {
                    boolean zAwait = countDownLatch.await(32L, TimeUnit.SECONDS);
                    q44.d(q(), "doSync(), waitAck syncTime = " + j + ", result = " + zAwait + ", failed = " + this.i, new Object[0]);
                    if (zAwait) {
                        if (this.i) {
                            j = 0;
                        }
                    } else if (countDownLatch.getCount() == 0) {
                        q44.d(q(), "doSync(), late ack after timeout, treat as done, failed = " + this.i, new Object[0]);
                        if (this.i) {
                            j = 0;
                        }
                    } else {
                        this.k = false;
                        if (this.h == countDownLatch) {
                            this.h = null;
                        }
                        if (countDownLatch.getCount() != 0) {
                            q44.f(q(), "doSync(), ack timeout, abort round, syncTime = " + j, new Object[0]);
                            return 0L;
                        }
                        q44.d(q(), "doSync(), late ack during invalidate, treat as done, failed = " + this.i, new Object[0]);
                        if (this.i) {
                            j = 0;
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException(e);
                }
            }
            return j;
        } finally {
            this.k = false;
            this.j = false;
            this.l = 0L;
            this.h = null;
        }
    }

    public final long k(long j, List<Integer> list, List<Remote> list2, List<Local> list3) {
        boolean zE = E();
        ArrayList arrayList = zE ? new ArrayList(list3) : null;
        if (zE) {
            i(j);
        } else {
            this.c.a(list3);
        }
        A(j, list, list2);
        q44.d(q(), "doSync(), modifyTime = " + j + " size = " + list2.size() + ", waitAck = " + zE, new Object[0]);
        list2.clear();
        list3.clear();
        if (!zE) {
            return j;
        }
        long j2 = j(j);
        if (j2 > 0) {
            this.c.a(arrayList);
            this.c.c(j2);
            return j2;
        }
        throw new RuntimeException("wait packet ack fail, syncTime = " + j);
    }

    public abstract dq9<RemoteBuilder, Local> l(String str, List<RemoteBuilder> list, List<Local> list2);

    public final int m(w14 w14Var) {
        if (w14Var == null) {
            return 4096;
        }
        return w14Var.C2();
    }

    public final Context n() {
        return this.a;
    }

    public abstract String o(Remote remote);

    public final ps9<Local> p() {
        return this.c;
    }

    public abstract String q();

    public abstract String r();

    public final ov9<RemoteBuilder> s() {
        return this.b;
    }

    public Boolean t() {
        return Boolean.FALSE;
    }

    public final /* synthetic */ void u(List list) throws Throwable {
        long j;
        long jCurrentTimeMillis;
        LinkedList linkedList;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        LinkedList linkedList5;
        w14 w14VarA = y14.a(lo4.managerApi.getCurrentConnectId());
        int iM = m(w14VarA);
        int i = 0;
        q44.d(q(), "sync(), maxSize = " + iM, new Object[0]);
        ArrayList arrayList = new ArrayList();
        if (w14VarA.c6() && t().booleanValue()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(Long.valueOf(((ContactSyncProto.ContactSyncContact.Builder) list.get(i2)).getContactId()));
            }
            list.sort(Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.cv9
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((ContactSyncProto.ContactSyncContact.Builder) ((GeneratedMessageLite.Builder) obj)).getContactId();
                }
            }));
        }
        List<Local> listB = this.c.b();
        dq9<RemoteBuilder, Local> dq9VarL = l(this.c.getMacAddress(), list, listB);
        q44.d(q(), "sync(), local size " + listB.size() + " remote size " + list.size(), new Object[0]);
        LinkedList linkedList6 = new LinkedList();
        LinkedList linkedList7 = new LinkedList();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (w14VarA.c6() && t().booleanValue()) {
            HashMap map = new HashMap();
            while (dq9VarL.hasNext()) {
                Pair<RemoteBuilder, Local> next = dq9VarL.next();
                GeneratedMessageLite generatedMessageLiteZ = z(next);
                if (generatedMessageLiteZ != null) {
                    if (generatedMessageLiteZ.getSerializedSize() > iM) {
                        q44.f(q(), "sync(), item(id = %s) is too large", o(generatedMessageLiteZ));
                    } else {
                        map.put(Long.valueOf(((ContactSyncProto.ContactSyncContact) generatedMessageLiteZ).getContactId()), new Pair(generatedMessageLiteZ, (os9) next.second));
                    }
                }
            }
            j = 0;
            ArrayList arrayList2 = new ArrayList();
            for (Pair pair : map.values()) {
                if (((ContactSyncProto.ContactSyncContact) pair.first).getSyncStatus() == ContactSyncProto.ContactSyncStatus.DELETE) {
                    arrayList2.add(pair);
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Long l = (Long) arrayList.get(i3);
                l.longValue();
                Pair pair2 = (Pair) map.get(l);
                if (pair2 != null) {
                    arrayList2.add(pair2);
                }
            }
            q44.f(q(), "sync(), sort end " + arrayList2.size(), new Object[0]);
            linkedList = linkedList6;
            jCurrentTimeMillis = jCurrentTimeMillis2;
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                Pair pair3 = (Pair) arrayList2.get(i4);
                if (pair3 == null) {
                    linkedList4 = linkedList7;
                    linkedList5 = linkedList;
                } else {
                    int serializedSize = ((GeneratedMessageLite) pair3.first).getSerializedSize();
                    int i5 = i + serializedSize;
                    if (i5 > iM) {
                        LinkedList linkedList8 = linkedList;
                        long jK = k(jCurrentTimeMillis, this.f, linkedList7, linkedList8);
                        linkedList4 = linkedList7;
                        linkedList5 = linkedList8;
                        if (jK > 0) {
                            this.g = jK;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        linkedList4 = linkedList7;
                        linkedList5 = linkedList;
                        serializedSize = i5;
                    }
                    ((os9) pair3.second).b(jCurrentTimeMillis);
                    linkedList5.add((os9) pair3.second);
                    linkedList4.add((GeneratedMessageLite) pair3.first);
                    i = serializedSize;
                }
                i4++;
                linkedList = linkedList5;
                linkedList7 = linkedList4;
            }
        } else {
            LinkedList linkedList9 = linkedList7;
            j = 0;
            LinkedList linkedList10 = linkedList6;
            jCurrentTimeMillis = jCurrentTimeMillis2;
            while (dq9VarL.hasNext()) {
                Pair<RemoteBuilder, Local> next2 = dq9VarL.next();
                GeneratedMessageLite generatedMessageLiteZ2 = z(next2);
                if (generatedMessageLiteZ2 != null) {
                    int serializedSize2 = generatedMessageLiteZ2.getSerializedSize();
                    if (serializedSize2 > iM) {
                        q44.f(q(), "sync(), item(id = %s) is too large", o(generatedMessageLiteZ2));
                    } else {
                        i += serializedSize2;
                        if (i > iM) {
                            LinkedList linkedList11 = linkedList10;
                            linkedList3 = linkedList9;
                            long jK2 = k(jCurrentTimeMillis, this.f, linkedList3, linkedList11);
                            linkedList2 = linkedList11;
                            if (jK2 > 0) {
                                this.g = jK2;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            i = serializedSize2;
                        } else {
                            linkedList2 = linkedList10;
                            linkedList3 = linkedList9;
                        }
                        ((os9) next2.second).b(jCurrentTimeMillis);
                        linkedList2.add((os9) next2.second);
                        linkedList3.add(generatedMessageLiteZ2);
                        linkedList9 = linkedList3;
                        linkedList10 = linkedList2;
                    }
                }
            }
            linkedList = linkedList10;
            linkedList7 = linkedList9;
        }
        if (i <= 0 || i > iM) {
            return;
        }
        long jK3 = k(jCurrentTimeMillis, this.f, linkedList7, linkedList);
        if (jK3 > j) {
            this.g = jK3;
        }
    }

    public final /* synthetic */ void v(List list) throws Throwable {
        q44.d(q(), "sync(), done success = true, syncReason = " + this.f, new Object[0]);
        B(true, this.f, this.g);
    }

    public final /* synthetic */ void w() throws Throwable {
        q44.d(q(), "sync(), finish syncReason = " + this.f, new Object[0]);
        synchronized (this) {
            try {
                this.f.clear();
                if (this.e.size() > 0) {
                    List<Integer> list = this.f;
                    this.f = this.e;
                    this.e = list;
                    q44.d(q(), "sync(), start queue = " + this.f, new Object[0]);
                    F();
                } else {
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void x(Throwable th) throws Throwable {
        q44.e(q(), "sync(), error syncReason = " + this.f, th);
        this.d = false;
        B(false, this.f, this.g);
    }

    public void y(boolean z) {
        q44.d(q(), "notifyOOBESyncFinish: " + this.f, new Object[0]);
        if (this.f.contains(1)) {
            CMDMainIntentService.a(this.a, r(), z);
        }
    }

    @Nullable
    public abstract Remote z(Pair<RemoteBuilder, Local> pair);
}
