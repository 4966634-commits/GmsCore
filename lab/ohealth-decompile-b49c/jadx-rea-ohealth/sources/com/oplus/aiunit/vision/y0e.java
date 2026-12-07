package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;

/* loaded from: classes2.dex */
public class y0e extends LocalDataRepository {
    public y0e(x0p x0pVar) {
        super(x0pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final add addVar) throws Throwable {
        t20.c.f(ufl.d, o(), new a04() { // from class: com.oplus.aiunit.vision.u0e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                y0e.w(addVar, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.v0e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                addVar.onError((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ void w(add addVar, Float f) {
        hnp.a("OwFreeLocalDataRepository", "[preloadResource] process " + f);
        if (f.floatValue() == 100.0f) {
            addVar.onNext(Boolean.TRUE);
        }
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<az> a(Proto.DeviceInfo deviceInfo) {
        final az azVar = new az();
        azVar.d(String.format("resource/%s/outfitsRes/com.heytap.wearable.watchface.res", o()));
        azVar.c("37bb406667157b61bf278667d7f1ec64");
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.w0e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(azVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<Boolean> b() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.x0e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.A(addVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<ResponsesBody<DownloadDto>> c(long j, String str) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<WatchFaceHomeInfoResp> d(int i, int i2) {
        return null;
    }

    @Override // com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository
    public String o() {
        return "owFree";
    }
}
