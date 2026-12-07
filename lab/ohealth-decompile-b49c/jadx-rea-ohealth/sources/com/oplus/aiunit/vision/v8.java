package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.databaseengineservice.db.AppDatabase;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/* loaded from: classes8.dex */
public abstract class v8 implements b1m {
    public static final ExecutorService e = q42.common.d("SyncPush");
    public Context a;
    public String b;
    public u2m c;
    public AppDatabase d;

    public v8() {
        this.a = q42.common.c();
        this.b = qm.a.b();
        this.c = new u2m(m(), this.b);
        this.d = AppDatabase.M(this.a);
    }

    public static /* synthetic */ AtomicInteger g(String str) {
        return new AtomicInteger(0);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void a(long j, long j2) {
        if (j2 - j > 518400000) {
            j = j2 - 518400000;
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), zoneIdSystemDefault).toLocalDate().plusDays(1L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
        for (long epochMilli3 = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli(); epochMilli3 < epochMilli && epochMilli3 < epochMilli2; epochMilli3 += 86400000) {
            if (!this.c.c(epochMilli3)) {
                c(epochMilli3, 86399999 + epochMilli3);
            }
        }
    }

    public final long h(long j) {
        return Math.max(j, u());
    }

    public final long i(long j) {
        return Math.max(j, w());
    }

    public final void j(int i, int i2) {
        if (i < i2) {
            wm4.c("DP_SyncCloud", m() + ", count size:" + p25.d.size() + ", pushed:" + i);
            return;
        }
        wm4.c("DP_SyncCloud", "taskSyncEnd, " + m() + ", count size:" + p25.d.size() + ", pushed:" + i);
        p25.d.remove(this.b);
        if (Objects.equals(qm.a.b(), this.b)) {
            o2m.A(false);
        }
        wm4.c("DP_SyncCloud", "sync data end!");
        if (!o2m.i().q(this.b)) {
            if (p25.h.get() > 0) {
                if (p25.h.decrementAndGet() > 0) {
                    wm4.c("DP_SyncCloud", "cancelFreezeDelay stop, has other");
                    return;
                }
                q42.syncCloudEncrypt.k(p25.f);
                wm4.c("DP_SyncCloud", "cancelFreezeDelay id:" + p25.f[0]);
                return;
            }
            return;
        }
        o2m.i().H(this.b, false);
        if (p25.i.get() > 0) {
            if (p25.i.decrementAndGet() > 0) {
                wm4.c("DP_SyncCloud", "cancelBackgroundRunning stop, has other");
                return;
            }
            q42.syncCloudEncrypt.b(p25.g);
            wm4.c("DP_SyncCloud", "cancelBackgroundRunning id:" + p25.g[0]);
        }
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final synchronized void p(int i) {
        try {
            p25.d.computeIfAbsent(this.b, new Function() { // from class: com.oplus.aiunit.vision.s8
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return v8.g((String) obj);
                }
            }).incrementAndGet();
            AtomicInteger atomicInteger = p25.d.get(this.b);
            if (atomicInteger == null) {
                j(0, i);
            } else {
                j(atomicInteger.get(), i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(List<Long> list, CopyOnWriteArrayList<Long> copyOnWriteArrayList) {
        copyOnWriteArrayList.addAll(list);
        TreeSet treeSet = new TreeSet(Collections.reverseOrder());
        treeSet.addAll(copyOnWriteArrayList);
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(treeSet);
    }

    public abstract String m();

    public final CopyOnWriteArrayList<Long> n() {
        return new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public final /* synthetic */ void o() {
        p(Math.max(p25.e + 2, 3));
    }

    public final /* synthetic */ void q() {
        r();
        p(Math.max(p25.e + 2, 3));
    }

    public abstract void r();

    public void s() {
        p25.j.put(this.b + "_" + m(), Boolean.TRUE);
        e.execute(new Runnable() { // from class: com.oplus.aiunit.vision.u8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.o();
            }
        });
        o2m.A(false);
    }

    public void t(final int i) {
        e.execute(new Runnable() { // from class: com.oplus.aiunit.vision.t8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.p(i);
            }
        });
    }

    public final long u() {
        return h55.q(System.currentTimeMillis());
    }

    public final <T> List<List<T>> v(List<T> list, int i) {
        int size = list.size();
        wm4.c(m(), "push data list size:" + size);
        int i2 = size % i == 0 ? size / i : (size / i) + 1;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 * i;
            i3++;
            arrayList.add(list.subList(i4, Math.min(i3 * i, size)));
        }
        return arrayList;
    }

    public final long w() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void x() {
        p25.j.put(this.b + "_" + m(), Boolean.TRUE);
        if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.a()) {
            t(Math.max(p25.e + 2, 3));
        } else if (Objects.equals(qm.a.b(), this.b)) {
            e.execute(new Runnable() { // from class: com.oplus.aiunit.vision.r8
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.q();
                }
            });
        } else {
            t(r4m.INSTANCE.a().size() + 1);
        }
    }

    public v8(String str) {
        this.a = q42.common.c();
        if (TextUtils.isEmpty(str)) {
            this.b = qm.a.b();
        } else {
            this.b = str;
        }
        this.c = new u2m(m(), this.b);
        this.d = AppDatabase.M(this.a);
    }
}
