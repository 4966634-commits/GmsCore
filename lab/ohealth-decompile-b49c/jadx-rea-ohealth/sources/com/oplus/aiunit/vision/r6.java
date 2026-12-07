package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class r6 implements g6c {
    public kq3 a;
    public Proto.WatchFaceMessage b;

    public class a extends hc6 {
        public final /* synthetic */ Proto.WatchFaceMessage j;

        public a(Proto.WatchFaceMessage watchFaceMessage) {
            this.j = watchFaceMessage;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            f6c.b().d(this.j, -3);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(Object obj) {
            f6c.b().d(this.j, -3);
        }
    }

    public r6(Proto.WatchFaceMessage watchFaceMessage) {
        this(10, watchFaceMessage);
    }

    public void c() {
        kq3 kq3Var = this.a;
        if (kq3Var != null) {
            kq3Var.dispose();
        }
    }

    public Proto.WatchFaceMessage d() {
        return this.b;
    }

    public r6(int i, Proto.WatchFaceMessage watchFaceMessage) {
        this.b = watchFaceMessage;
        if (this.a == null) {
            this.a = new kq3();
        }
        a aVar = new a(watchFaceMessage);
        this.a.a(aVar);
        ocd.N0(i, TimeUnit.SECONDS).D0(mqh.d()).h0(mqh.d()).subscribe(aVar);
    }
}
