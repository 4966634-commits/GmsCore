package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.protocol.dm.DMProto$WearingStatus;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class x66 implements jp4.a {
    public final String i;
    public final Map<String, Integer> j;
    public final List<b7p> k;

    public static class a {
        public static x66 a = new x66();
    }

    public static x66 c() {
        return a.a;
    }

    public static void d() {
        c();
    }

    public void b(b7p b7pVar) {
        if (b7pVar != null) {
            synchronized (this.k) {
                try {
                    if (!this.k.contains(b7pVar)) {
                        this.k.add(b7pVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final /* synthetic */ void e(List list, CountDownLatch countDownLatch, jjc.a aVar) {
        if (aVar.e()) {
            try {
                DMProto$WearingStatus from = DMProto$WearingStatus.parseFrom(aVar.d().getData());
                h(aVar.b(), from.getState());
                synchronized (list) {
                    list.add(from);
                }
            } catch (InvalidProtocolBufferException e) {
                f2b.g("DeviceWearingStatus", "Parse wearing status fail=" + e);
            }
        } else {
            f2b.g("DeviceWearingStatus", "Watch2 not response wearing state, error=" + aVar.a());
        }
        countDownLatch.countDown();
    }

    @NonNull
    @WorkerThread
    public DMProto$WearingStatus f() throws InterruptedException {
        MessageEvent messageEvent = new MessageEvent(1, 56, null);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final ArrayList arrayList = new ArrayList(1);
        gz0.s().M(messageEvent, new jjc() { // from class: com.oplus.aiunit.vision.w66
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                this.i.e(arrayList, countDownLatch, aVar);
            }
        });
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            f2b.o("DeviceWearingStatus", "Wait wear state interrupted=" + e);
        }
        return !arrayList.isEmpty() ? (DMProto$WearingStatus) arrayList.get(0) : DMProto$WearingStatus.newBuilder().setState(2).build();
    }

    public void g(b7p b7pVar) {
        if (b7pVar != null) {
            synchronized (this.k) {
                this.k.remove(b7pVar);
            }
        }
    }

    public final void h(String str, int i) {
        Integer num = this.j.get(str);
        this.j.put(str, Integer.valueOf(i));
        if (num == null || num.intValue() != i) {
            synchronized (this.k) {
                try {
                    Iterator<b7p> it = this.k.iterator();
                    while (it.hasNext()) {
                        it.next().a(str, i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(String str, MessageEvent messageEvent) {
        try {
            DMProto$WearingStatus from = DMProto$WearingStatus.parseFrom(messageEvent.getData());
            f2b.o("DeviceWearingStatus", "Device wearing status=" + n1e.a(from));
            h(str, from.getState());
        } catch (InvalidProtocolBufferException e) {
            f2b.g("DeviceWearingStatus", "Parse wearing status msg fail=" + e);
        }
    }

    public x66() {
        this.i = "DeviceWearingStatus";
        this.j = new HashMap();
        this.k = new ArrayList();
        gz0.s().j(1, 56, this);
    }
}
