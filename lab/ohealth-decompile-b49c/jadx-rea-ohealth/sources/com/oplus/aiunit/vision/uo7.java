package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.watch.colorconnect.client.file.bean.FileListTaskProcess;
import io.reactivex.rxjava3.core.BackpressureStrategy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public class uo7 {
    public final yo7 a;

    public class a implements bed<ao7> {
        public final /* synthetic */ add i;

        public a(add addVar) {
            this.i = addVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(ao7 ao7Var) {
            hnp.a("FileTransmitClient", "[sendFile] onNext " + ao7Var);
            this.i.onNext(ao7Var);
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

    public class c implements bed<ao7> {
        public String i;
        public final /* synthetic */ j28 j;
        public final /* synthetic */ qn7 k;
        public final /* synthetic */ int[] l;
        public final /* synthetic */ int m;
        public final /* synthetic */ CountDownLatch n;

        public c(j28 j28Var, qn7 qn7Var, int[] iArr, int i, CountDownLatch countDownLatch) {
            this.j = j28Var;
            this.k = qn7Var;
            this.l = iArr;
            this.m = i;
            this.n = countDownLatch;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(ao7 ao7Var) {
            hnp.a("FileTransmitClient", "[sendFiles] from transmit onNext " + ao7Var);
            if (!TextUtils.equals(this.i, ao7Var.c())) {
                this.i = ao7Var.c();
            }
            this.j.onNext(FileListTaskProcess.f(this.i, ao7Var.a(), ao7Var.b()));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit onComplete ");
            this.j.onNext(FileListTaskProcess.e(this.i, this.k.b()));
            uo7.this.s(this.l, this.j, this.m);
            this.n.countDown();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit onError " + th);
            this.j.onNext(FileListTaskProcess.d(this.i, this.k.b(), th.getMessage()));
            uo7.this.s(this.l, this.j, this.m);
            this.n.countDown();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public static class d {
        public static final uo7 a = new uo7();
    }

    public static /* synthetic */ qn7 b(String str, String str2) {
        return new qn7(str2, str2, str);
    }

    public static uo7 i() {
        return d.a;
    }

    public ocd<String> g(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.so7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.k(str, addVar);
            }
        });
    }

    public void h(String str, bed<String> bedVar) {
        this.a.l(str, bedVar);
    }

    public boolean j(String str) {
        Iterator<f0i> it = this.a.p().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().b(), str)) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void k(String str, add addVar) throws Throwable {
        h(str, new b(addVar));
    }

    public final /* synthetic */ void l(String str, String str2, add addVar) throws Throwable {
        q(str, str2, new a(addVar));
    }

    public final /* synthetic */ void m(qn7 qn7Var, int[] iArr, int i, j28 j28Var) throws Throwable {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        q(qn7Var.c(), qn7Var.a(), new c(j28Var, qn7Var, iArr, i, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            hnp.g("FileTransmitClient", "[sendFiles] from transmit InterruptedException e " + e);
        }
    }

    public final /* synthetic */ j4f n(final int[] iArr, final int i, final qn7 qn7Var) throws Throwable {
        return f28.b(new q28() { // from class: com.oplus.aiunit.vision.oo7
            @Override // com.oplus.aiunit.vision.q28
            public final void a(j28 j28Var) throws Throwable {
                this.a.m(qn7Var, iArr, i, j28Var);
            }
        }, BackpressureStrategy.BUFFER);
    }

    public void o(String str, egd egdVar) {
        this.a.z(str, egdVar);
    }

    public ocd<ao7> p(final String str, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.qo7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.l(str, str2, addVar);
            }
        });
    }

    public void q(String str, String str2, bed<ao7> bedVar) throws Throwable {
        this.a.k(str, str2, bedVar);
    }

    public f28<FileListTaskProcess> r(@NonNull final String str, @NonNull List<String> list, g98<qn7, qn7> g98Var) {
        final int size = list.size();
        final int[] iArr = new int[1];
        return f28.k(list).m(new g98() { // from class: com.oplus.aiunit.vision.ko7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return uo7.b(str, (String) obj);
            }
        }).m(g98Var).g(new g98() { // from class: com.oplus.aiunit.vision.mo7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.n(iArr, size, (qn7) obj);
            }
        });
    }

    public final void s(int[] iArr, j28<FileListTaskProcess> j28Var, int i) {
        int i2 = iArr[0] + 1;
        iArr[0] = i2;
        if (i2 == i) {
            j28Var.onComplete();
        }
    }

    public uo7() {
        this.a = yo7.n();
    }
}
