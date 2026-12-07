package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class s6 implements h6c {
    public kq3 a;
    public Proto.WatchFaceMessage b;
    public io.reactivex.rxjava3.disposables.a c;
    public int d;

    public class a extends hc6 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            e6c.b().d(s6.this.b, -3);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(Object obj) {
            e6c.b().d(s6.this.b, -3);
        }
    }

    public class b extends hc6 {
        public final /* synthetic */ Proto.WatchFaceMessage j;

        public b(Proto.WatchFaceMessage watchFaceMessage) {
            this.j = watchFaceMessage;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            e6c.b().d(this.j, -3);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(Object obj) {
            e6c.b().d(this.j, -3);
        }
    }

    public s6(Proto.WatchFaceMessage watchFaceMessage) {
        this.d = 10;
        this.b = watchFaceMessage;
        if (this.a == null) {
            this.a = new kq3();
        }
        a aVar = new a();
        this.a.a(aVar);
        ocd.N0(10L, TimeUnit.SECONDS).D0(mqh.d()).h0(mqh.d()).subscribe(aVar);
    }

    public void f() {
        kq3 kq3Var = this.a;
        if (kq3Var != null) {
            kq3Var.dispose();
        }
    }

    public Proto.WatchFaceMessage g() {
        return this.b;
    }

    public final /* synthetic */ void h(Long l) throws Throwable {
        e6c.b().d(this.b, 4);
    }

    public final /* synthetic */ void i(Throwable th) throws Throwable {
        e6c.b().d(this.b, 4);
    }

    public void j() {
        this.c = ocd.N0(this.d, TimeUnit.SECONDS).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.p6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h((Long) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.q6
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.i((Throwable) obj);
            }
        });
    }

    public s6(Proto.WatchFaceMessage watchFaceMessage, boolean z) {
        this(10, watchFaceMessage, z);
    }

    public s6(int i, Proto.WatchFaceMessage watchFaceMessage, boolean z) {
        this.b = watchFaceMessage;
        this.d = i;
        if (z) {
            return;
        }
        j();
    }

    public s6(int i, Proto.WatchFaceMessage watchFaceMessage) {
        this.d = 10;
        this.b = watchFaceMessage;
        if (this.a == null) {
            this.a = new kq3();
        }
        b bVar = new b(watchFaceMessage);
        this.a.a(bVar);
        ocd.N0(i, TimeUnit.SECONDS).D0(mqh.d()).h0(mqh.d()).subscribe(bVar);
    }
}
