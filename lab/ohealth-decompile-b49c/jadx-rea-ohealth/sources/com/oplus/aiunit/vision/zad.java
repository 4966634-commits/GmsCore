package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.request.CommonParam;
import com.heytap.theme.watch.domain.dto.request.DownloadParam;
import com.heytap.theme.watch.domain.dto.request.PageBaseParam;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import java.util.List;

/* loaded from: classes2.dex */
public class zad implements sq9 {
    public x0p a;

    public zad(x0p x0pVar) {
        this.a = x0pVar;
    }

    private String l() {
        return "ob2";
    }

    private String m() {
        return String.format("file:///android_asset/resource/%s/id/id.png", l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(String str, add addVar) throws Throwable {
        y0p y0pVar = new y0p();
        y0pVar.g(str);
        y0pVar.d(m());
        this.a.c(y0pVar);
        addVar.onNext(y0pVar);
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<az> a(Proto.DeviceInfo deviceInfo) {
        final az azVar = new az();
        azVar.d(String.format("resource/%s/outfitsRes/com.heytap.wearable.watchface.res", l()));
        azVar.c("37bb406667157b61bf278667d7f1ec64");
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wad
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(azVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<Boolean> b() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.yad
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onNext(Boolean.TRUE);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<ResponsesBody<DownloadDto>> c(long j, String str) {
        DownloadParam downloadParam = new DownloadParam();
        downloadParam.setIsTrail(false);
        downloadParam.setIsUpdate(false);
        downloadParam.setType(1);
        downloadParam.setKey(str);
        downloadParam.setToken(bm.a().a());
        downloadParam.setVersionId(j);
        return ((top) wop.b(top.class)).m(downloadParam).D0(pz8.a()).U0(pz8.a()).h0(pz8.a());
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<WatchFaceHomeInfoResp> d(int i, int i2) {
        PageBaseParam pageBaseParam = new PageBaseParam();
        pageBaseParam.setOffset(0);
        pageBaseParam.setSize(i2);
        pageBaseParam.setStart(i);
        return ((top) wop.b(top.class)).i(pageBaseParam).D0(mqh.d()).U0(mqh.d()).h0(oc0.b());
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<WatchFaceHomeInfoResp> e(int i, int i2) {
        hnp.a("CloudDataRepository", "[getUserInfo]  start " + i);
        ruo ruoVar = new ruo();
        ruoVar.c(i);
        ruoVar.a(i2);
        ruoVar.b(i2);
        return ((top) wop.b(top.class)).h(ruoVar).D0(mqh.d()).U0(mqh.d()).h0(oc0.b());
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<BulletinDto> f() {
        hnp.a("CloudDataRepository", "[getConfigInfo]");
        return ((top) wop.b(top.class)).j(new CommonParam()).D0(mqh.d()).U0(mqh.d()).h0(oc0.b());
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<y0p> g(String str, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.xad
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.n(str2, addVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<ProductItemListDto> h(List<AppImpInfo> list) {
        hnp.a("CloudDataRepository", "[getUserInfo]  appImpInfos " + list);
        avo avoVar = new avo();
        avoVar.b(1);
        avoVar.a(list);
        return ((top) wop.b(top.class)).f(avoVar).D0(mqh.d()).U0(mqh.d()).h0(mqh.d());
    }
}
