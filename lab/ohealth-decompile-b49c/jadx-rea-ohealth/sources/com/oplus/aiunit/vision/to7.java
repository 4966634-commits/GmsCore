package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.watch0.colorconnect.transfer.bean.FileListTaskProcess;
import io.reactivex.rxjava3.core.BackpressureStrategy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public class to7 {
    public Map<String, List<String>> a;
    public final xo7 b;

    public class a implements bed<zn7> {
        public final /* synthetic */ add i;

        public a(add addVar) {
            this.i = addVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(zn7 zn7Var) {
            hnp.a("FileTransmitClient", "[sendFile] onNext " + zn7Var);
            this.i.onNext(zn7Var);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.g("FileTransmitClient", "[sendFile] onComplete ");
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.g("FileTransmitClient", "[sendFile] onError " + th);
            add addVar = this.i;
            if (addVar == null || addVar.isDisposed()) {
                return;
            }
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b implements bed<String> {
        public final /* synthetic */ add i;

        public b(add addVar) {
            this.i = addVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String str) {
            this.i.onNext(str);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class c implements bed<zn7> {
        public String i;
        public final /* synthetic */ j28 j;
        public final /* synthetic */ pn7 k;
        public final /* synthetic */ String l;
        public final /* synthetic */ int[] m;
        public final /* synthetic */ int n;
        public final /* synthetic */ CountDownLatch o;

        public c(j28 j28Var, pn7 pn7Var, String str, int[] iArr, int i, CountDownLatch countDownLatch) {
            this.j = j28Var;
            this.k = pn7Var;
            this.l = str;
            this.m = iArr;
            this.n = i;
            this.o = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(zn7 zn7Var) {
            hnp.a("FileTransmitClient", "[sendFiles] from transmit onNext " + zn7Var);
            if (!TextUtils.equals(this.i, zn7Var.c())) {
                this.i = zn7Var.c();
            }
            this.j.onNext(FileListTaskProcess.f(this.i, zn7Var.a(), zn7Var.b()));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit onComplete ");
            this.j.onNext(FileListTaskProcess.e(this.i, this.k.b()));
            to7.this.r(this.l, this.m, this.j, this.n);
            this.o.countDown();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit onError " + th);
            this.j.onNext(FileListTaskProcess.d(this.i, this.k.b(), th.getMessage()));
            to7.this.r(this.l, this.m, this.j, this.n);
            this.o.countDown();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static class d {
        public static final to7 a = new to7();
    }

    public static /* synthetic */ pn7 b(String str, String str2) {
        return new pn7(str2, str2, str);
    }

    public static to7 i() {
        return d.a;
    }

    public ocd<String> g(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.lo7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.k(str, addVar);
            }
        });
    }

    public void h(String str, bed<String> bedVar) {
        this.b.l(str, bedVar);
    }

    public boolean j(String str) {
        Iterator<e0i> it = this.b.p().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().b(), str)) {
                return true;
            }
        }
        return this.a.containsKey(str);
    }

    public final /* synthetic */ void k(String str, add addVar) throws Throwable {
        h(str, new b(addVar));
    }

    public final /* synthetic */ void l(String str, String str2, add addVar) throws Throwable {
        p(str, str2, new a(addVar));
    }

    public final /* synthetic */ void m(pn7 pn7Var, String str, int[] iArr, int i, j28 j28Var) throws Throwable {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        p(pn7Var.c(), pn7Var.a(), new c(j28Var, pn7Var, str, iArr, i, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit InterruptedException e " + e);
        }
    }

    public final /* synthetic */ j4f n(final String str, final int[] iArr, final int i, final pn7 pn7Var) throws Throwable {
        return f28.b(new q28() { // from class: com.oplus.aiunit.vision.ro7
            @Override // com.oplus.aiunit.vision.q28
            public final void a(j28 j28Var) throws Throwable {
                this.a.m(pn7Var, str, iArr, i, j28Var);
            }
        }, BackpressureStrategy.BUFFER);
    }

    public ocd<zn7> o(final String str, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jo7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.l(str, str2, addVar);
            }
        });
    }

    public void p(String str, String str2, bed<zn7> bedVar) throws Throwable {
        this.b.k(str, str2, bedVar);
    }

    public f28<FileListTaskProcess> q(@NonNull final String str, @NonNull List<String> list, g98<pn7, pn7> g98Var) {
        final int size = list.size();
        final int[] iArr = new int[1];
        this.a.put(str, list);
        return f28.k(list).m(new g98() { // from class: com.oplus.aiunit.vision.no7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return to7.b(str, (String) obj);
            }
        }).m(g98Var).g(new g98() { // from class: com.oplus.aiunit.vision.po7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n(str, iArr, size, (pn7) obj);
            }
        });
    }

    public final void r(@NonNull String str, int[] iArr, j28<FileListTaskProcess> j28Var, int i) {
        int i2 = iArr[0] + 1;
        iArr[0] = i2;
        if (i2 == i) {
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
            j28Var.onComplete();
        }
    }

    public to7() {
        this.a = new HashMap();
        this.b = xo7.n();
    }
}
