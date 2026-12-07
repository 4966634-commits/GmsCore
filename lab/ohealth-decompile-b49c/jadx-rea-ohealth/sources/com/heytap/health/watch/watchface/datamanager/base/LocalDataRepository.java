package com.heytap.health.watch.watchface.datamanager.base;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.response.BulletinDto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.iya;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.sq9;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.x0p;
import com.oplus.aiunit.vision.y0p;
import com.oplus.aiunit.vision.zqa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class LocalDataRepository implements sq9 {
    public x0p a;

    public LocalDataRepository(x0p x0pVar) {
        this.a = x0pVar;
    }

    public static /* synthetic */ void k(add addVar) {
        new WatchFaceHomeInfoResp();
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<WatchFaceHomeInfoResp> e(int i, int i2) {
        return i > 0 ? ocd.q(new odd() { // from class: com.oplus.aiunit.vision.aya
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                LocalDataRepository.k(addVar);
            }
        }) : ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bya
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.u(addVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<BulletinDto> f() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<y0p> g(String str, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dya
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.v(str2, addVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.sq9
    public ocd<ProductItemListDto> h(final List<AppImpInfo> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cya
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.t(list, addVar);
            }
        });
    }

    public final void m(List<WatchFaceHomeCard> list) {
        if (bwa.a(list)) {
            return;
        }
        for (WatchFaceHomeCard watchFaceHomeCard : list) {
            if (!TextUtils.isEmpty(watchFaceHomeCard.getTitle())) {
                watchFaceHomeCard.setTitle(zqa.e(watchFaceHomeCard.getTitle()));
            }
            if (!TextUtils.isEmpty(watchFaceHomeCard.getSubTitle())) {
                watchFaceHomeCard.setSubTitle(zqa.e(watchFaceHomeCard.getSubTitle()));
            }
            if (!TextUtils.isEmpty(watchFaceHomeCard.getDesc())) {
                watchFaceHomeCard.setDesc(zqa.e(watchFaceHomeCard.getDesc()));
            }
            if (watchFaceHomeCard.getItems() != null) {
                for (WatchFaceHomeCard.Item item : watchFaceHomeCard.getItems()) {
                    item.setAppName(n(item.getAppName()));
                }
            }
        }
    }

    public String n(String str) {
        return zqa.e(str);
    }

    public abstract String o();

    public final String p() {
        return ufl.d + "/resource/watchface/";
    }

    public final String q() {
        return String.format("file:///android_asset/resource/%s/id/id.png", o());
    }

    public final String r() {
        return p() + String.format("%s/json/watch_face_home_config.json", o());
    }

    public final String s(String str) {
        return p() + String.format("%s/watchfaces/%s_2_0.png", o(), str);
    }

    public final /* synthetic */ void t(List list, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            AppImpInfo appImpInfo = (AppImpInfo) list.get(i);
            ThemewProductItemDto themewProductItemDto = new ThemewProductItemDto();
            themewProductItemDto.setPkgName(appImpInfo.getPkgName());
            themewProductItemDto.setAppName(n(String.format("watch_face_home_wf_%s", appImpInfo.getPkgName())));
            String strS = s(appImpInfo.getPkgName());
            ArrayList arrayList2 = new ArrayList();
            ThemewPicDto themewPicDto = new ThemewPicDto();
            themewPicDto.setUrl(strS);
            arrayList2.add(themewPicDto);
            themewProductItemDto.setPreviewPic(arrayList2);
            themewProductItemDto.setThumbnailPic(strS);
            arrayList.add(themewProductItemDto);
        }
        ProductItemListDto productItemListDto = new ProductItemListDto();
        productItemListDto.setItems(arrayList);
        addVar.onNext(productItemListDto);
    }

    public final /* synthetic */ void u(add addVar) throws Throwable {
        List<WatchFaceHomeCard> list = (List) iya.a(r(), new TypeToken<List<WatchFaceHomeCard>>() { // from class: com.heytap.health.watch.watchface.datamanager.base.LocalDataRepository.1
        }.getType());
        m(list);
        WatchFaceHomeInfoResp watchFaceHomeInfoResp = new WatchFaceHomeInfoResp();
        watchFaceHomeInfoResp.setIsEnd(true);
        watchFaceHomeInfoResp.setCards(list);
        addVar.onNext(watchFaceHomeInfoResp);
    }

    public final /* synthetic */ void v(String str, add addVar) throws Throwable {
        y0p y0pVar = new y0p();
        y0pVar.g(str);
        y0pVar.d(q());
        this.a.c(y0pVar);
        addVar.onNext(y0pVar);
    }
}
