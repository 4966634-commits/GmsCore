package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;

/* loaded from: classes2.dex */
public class gbd extends LocalDataRepository {
    public gbd(x0p x0pVar) {
        super(x0pVar);
    }

    public static /* synthetic */ void x(add addVar, Float f) {
        hnp.a("Ob2LocalDataRepository", "[preloadResource] process " + f);
        h7l.b(new qop(6, 3, f.intValue()));
        if (f.floatValue() == 100.0f) {
            addVar.onNext(Boolean.TRUE);
        }
    }

    public final /* synthetic */ void A(final add addVar) throws Throwable {
        t20.c.f(ufl.d, o(), new a04() { // from class: com.oplus.aiunit.vision.cbd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                gbd.x(addVar, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.dbd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                addVar.onError((Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<az> a(Proto.DeviceInfo deviceInfo) {
        final az azVar = new az();
        azVar.d(String.format("resource/%s/outfitsRes/com.heytap.wearable.watchface.res", o()));
        azVar.c("fd65b5ec5383cfa2ecf74d9c2cdd02e6 ");
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ebd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(azVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<Boolean> b() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.fbd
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
    public String n(String str) {
        return zqa.d(str);
    }

    @Override // com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository
    public String o() {
        return "ob2";
    }
}
