package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class fod extends f41 {

    public class a implements eli<Boolean> {
        public final /* synthetic */ bed i;

        public a(bed bedVar) {
            this.i = bedVar;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            this.i.onNext("");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public fod(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.f41
    public void c(boolean z) {
        super.c(z);
        iop.w(onp.l().f().getAlbumWfUnique(), 0).m(jfh.c()).c();
    }

    @Override // com.oplus.aiunit.vision.f41
    public void d(List<String> list, boolean z, bed<String> bedVar, boolean z2) {
        iop.t(list, z).e(jfh.d()).a(new a(bedVar));
    }

    @Override // com.oplus.aiunit.vision.f41
    public void e(eli eliVar) {
        iop.u().e(jfh.d()).a(eliVar);
    }
}
