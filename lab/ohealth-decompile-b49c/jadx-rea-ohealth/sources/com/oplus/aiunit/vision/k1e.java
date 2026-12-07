package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class k1e {
    public u51 a;
    public Proto.DeviceInfo b;
    public List<BaseWatchFaceBean> c;
    public ConfigHolder d;
    public ufl e;

    public class a implements eli<Boolean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            hnp.d("BandV2SyncEventHelper", "[onSuccess] --> SyncCreationWf success");
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("BandV2SyncEventHelper", "[onError] --> " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.d("BandV2SyncEventHelper", "[onSuccess] --> SyncCreationWf start");
        }
    }

    public k1e(u51 u51Var) {
        this.a = u51Var;
        this.b = u51Var.h();
        this.d = u51Var.e();
        this.c = u51Var.k();
        this.e = u51Var.n();
    }

    private synchronized void A(boolean z, List<Proto.WfEntity> list) {
        try {
            hnp.a("BandV2SyncEventHelper", "[preConvertWfData] isUniversalWfMsg = " + z + " , facesList " + list);
            if (z) {
                this.c.clear();
            }
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (Proto.WfEntity wfEntity : list) {
                    String wfUnique = wfEntity.getWfUnique();
                    String wfVersion = wfEntity.getWfVersion();
                    if (TextUtils.isEmpty(wfUnique) || TextUtils.isEmpty(wfVersion)) {
                        hnp.g("BandV2SyncEventHelper", "[preConvertWfData] wfUnique = null || wfVersion = 0");
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                        baseWatchFaceBean.setWfCategory(1);
                        baseWatchFaceBean.setWfUnique(wfUnique);
                        baseWatchFaceBean.setWfName(upl.b(wfEntity.getWfName()));
                        baseWatchFaceBean.setWfVersion(wfVersion);
                        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                        baseWatchFaceBean.setCurrent(wfEntity.getIsCurrent());
                        baseWatchFaceBean.setUniversal(z);
                        if (!arrayList.contains(baseWatchFaceBean)) {
                            arrayList.add(baseWatchFaceBean);
                        }
                    }
                }
                if (arrayList.size() != 0) {
                    this.c.addAll(arrayList);
                }
                return;
            }
            hnp.a("BandV2SyncEventHelper", "[preConvertWfData] facesList = null) || (facesList.size() = 0");
        } catch (Throwable th) {
            throw th;
        }
    }

    private void B(final List<BaseWatchFaceBean> list) {
        hnp.a("BandV2SyncEventHelper", "[startAssembleWfRes] favorites " + list);
        this.b.getDeviceMac();
        ocd.W0(x(list), o(this.a.g(), list), new mk1() { // from class: com.oplus.aiunit.vision.b1e
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return k1e.k((List) obj, (ProductItemListDto) obj2);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.c1e
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.u((ProductItemListDto) obj);
            }
        }).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.d1e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v(list, (ProductItemListDto) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.e1e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.w(list, (Throwable) obj);
            }
        });
    }

    public static /* synthetic */ void a(Throwable th) {
    }

    public static /* synthetic */ List c(Object[] objArr) {
        return new ArrayList();
    }

    public static /* synthetic */ void e(Boolean bool) {
    }

    public static /* synthetic */ String h(String str, Long l) {
        return str;
    }

    public static /* synthetic */ ProductItemListDto k(List list, ProductItemListDto productItemListDto) {
        return productItemListDto;
    }

    @Nullable
    private List<Proto.WfEntity> l(Proto.WatchFaceMessage watchFaceMessage) {
        jf8.a();
        Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
        if (enhanceBody == null) {
            hnp.g("BandV2SyncEventHelper", "[onGetSyncMsg] --> enhanceBody==null");
            h7l.a(2, 3);
            return null;
        }
        Proto.SyncEventMessage syncEventMsg = enhanceBody.getSyncEventMsg();
        if (syncEventMsg == null) {
            hnp.g("BandV2SyncEventHelper", "[onGetSyncMsg] --> syncEventMsg==null");
            h7l.a(2, 3);
            return null;
        }
        List<Proto.WfEntity> watchFacesList = syncEventMsg.getWatchFacesList();
        if (watchFacesList != null) {
            return watchFacesList;
        }
        hnp.g("BandV2SyncEventHelper", "[onGetSyncMsg] --> facesList==null");
        h7l.a(2, 3);
        return null;
    }

    private List<AppImpInfo> m(List<BaseWatchFaceBean> list) {
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            AppImpInfo appImpInfo = new AppImpInfo();
            appImpInfo.setPkgName(baseWatchFaceBean.getWfUnique());
            appImpInfo.setVersionCode(Integer.valueOf(baseWatchFaceBean.getWfVersion()).intValue());
            arrayList.add(appImpInfo);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void w(Throwable th, List<BaseWatchFaceBean> list) {
        hnp.g("BandV2SyncEventHelper", "[handleNetResException] throwable = " + th.getMessage());
        h7l.a(1, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void v(ProductItemListDto productItemListDto, List<BaseWatchFaceBean> list) {
        hnp.a("BandV2SyncEventHelper", "[handleNetResSuccess] watchFaceInfoResp = " + productItemListDto);
        Map<String, ThemewProductItemDto> mapN = n(productItemListDto.getItems());
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            String wfUnique = baseWatchFaceBean.getWfUnique();
            ThemewProductItemDto themewProductItemDto = mapN.get(wfUnique);
            if (themewProductItemDto != null) {
                baseWatchFaceBean.setWfName(themewProductItemDto.getAppName());
                baseWatchFaceBean.setWfNameEn(themewProductItemDto.getAppName());
            }
            ArrayList arrayList = new ArrayList();
            if (nto.g(wfUnique)) {
                int iD = nto.d(wfUnique);
                List<dc4> listW = CreationDatabase.g().f().w(iD, fvo.a());
                hnp.a("BandV2SyncEventHelper", "[handleResSuccess] creationWfType:" + iD + ",records " + listW);
                if (listW != null) {
                    for (dc4 dc4Var : listW) {
                        arrayList.add(dc4Var.d);
                        hnp.a("BandV2SyncEventHelper", "[handleResSuccess] creationRecord.preview " + dc4Var.d);
                    }
                }
            } else if (themewProductItemDto != null) {
                String thumbnailPic = themewProductItemDto.getThumbnailPic();
                List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
                if (previewPic != null) {
                    Iterator<ThemewPicDto> it = previewPic.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getUrl());
                    }
                }
                if (arrayList.size() == 0) {
                    arrayList.add(thumbnailPic);
                }
            }
            baseWatchFaceBean.setPreviewUrls(arrayList);
        }
        this.a.D(bra.e());
        h7l.a(-1, 3);
        cxe.e().h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd u(ProductItemListDto productItemListDto) throws Throwable {
        C();
        return ocd.d0(productItemListDto);
    }

    private ocd<List<ocd<Boolean>>> x(List<BaseWatchFaceBean> list) {
        String deviceMac = this.b.getDeviceMac();
        ocd<Boolean> ocdVarE = g40.e(deviceMac);
        ocd<Boolean> ocdVarE2 = o5e.e(deviceMac);
        ocd<Boolean> ocdVarR = zrd.p().r(deviceMac);
        final ArrayList arrayList = new ArrayList();
        arrayList.add(ocdVarE);
        arrayList.add(ocdVarE2);
        arrayList.add(ocdVarR);
        return this.a.g().b().N(new g98() { // from class: com.oplus.aiunit.vision.f1e
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.c1(arrayList, new g98() { // from class: com.oplus.aiunit.vision.a1e
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj2) {
                        return k1e.c((Object[]) obj2);
                    }
                }).h0(mqh.d()).D0(mqh.d());
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void C() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.d.getOutfitWfUnique());
        arrayList.add(this.d.getHandPaintWfUnique());
        ocd.W0(ocd.X(arrayList), ocd.b0(1000L, TimeUnit.MILLISECONDS), new mk1() { // from class: com.oplus.aiunit.vision.g1e
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return k1e.h((String) obj, (Long) obj2);
            }
        }).h0(mqh.d()).D0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.h1e
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                iop.B((String) obj).b(new a04() { // from class: com.oplus.aiunit.vision.i1e
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj2) {
                        k1e.e((Boolean) obj2);
                    }
                }, new a04() { // from class: com.oplus.aiunit.vision.j1e
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj2) {
                        k1e.a((Throwable) obj2);
                    }
                });
            }
        });
    }

    public void D(String str) {
        int size = this.c.size();
        int i = size - 1;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            BaseWatchFaceBean baseWatchFaceBean = this.c.get(i3);
            if (baseWatchFaceBean.isCurrent() && TextUtils.equals(baseWatchFaceBean.getWfUnique(), str)) {
                i2 = i3;
                z = true;
            }
            if (!baseWatchFaceBean.isUniversal() && !z2) {
                i = i3;
                z2 = true;
            }
        }
        hnp.a("BandV2SyncEventHelper", "[onGetDeleteWatchFaces] currentIndex " + i2 + ",firstHistoryIndex " + i);
        if (z) {
            if (i2 == this.c.size() - 1) {
                List<BaseWatchFaceBean> list = this.c;
                list.get(list.size() - 1).setCurrent(true);
            } else {
                BaseWatchFaceBean baseWatchFaceBean2 = this.c.get(i2 + 1);
                if (baseWatchFaceBean2.isUniversal()) {
                    baseWatchFaceBean2.setCurrent(true);
                }
            }
        }
        Iterator<BaseWatchFaceBean> it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), str)) {
                this.c.remove(next);
                break;
            }
        }
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public void E(boolean z, Proto.WatchFaceMessage watchFaceMessage) {
        List<Proto.WfEntity> listL = l(watchFaceMessage);
        Proto.SyncEventMessage syncEventMsg = watchFaceMessage.getEnhanceBody().getSyncEventMsg();
        if (z) {
            this.d.setAlbumWfUnique(syncEventMsg.getAlbumWfUnique());
            this.d.setOutfitWfUnique(syncEventMsg.getOutfitWfUnique());
            this.d.setHandPaintWfUnique(syncEventMsg.getHandPaintWfUnique());
            this.d.setMaxCount(syncEventMsg.getMaxCount());
            this.d.setWallpaperWfUnique(syncEventMsg.getWallpaperWfUnique());
            this.d.setClassicWfUnique(syncEventMsg.getClassicWfUnique());
            this.d.setAodWfUnique(syncEventMsg.getAodWfUnique());
        } else {
            this.d.setMaxHistoryCount(syncEventMsg.getMaxCount());
        }
        A(z, listL);
        if (z) {
            return;
        }
        B(this.c);
    }

    public Map<String, ThemewProductItemDto> n(List<ThemewProductItemDto> list) {
        HashMap map = new HashMap();
        for (ThemewProductItemDto themewProductItemDto : list) {
            map.put(themewProductItemDto.getPkgName(), themewProductItemDto);
        }
        return map;
    }

    public final ocd<ProductItemListDto> o(sq9 sq9Var, List<BaseWatchFaceBean> list) {
        List<AppImpInfo> listM = m(list);
        hnp.a("BandV2SyncEventHelper", "[startAssembleWfRes] netRequestParams " + listM);
        return sq9Var.h(listM);
    }

    public void r(int i, String str, String str2, String str3, ProductItemListDto productItemListDto) {
        ThemewProductItemDto themewProductItemDto = n(productItemListDto.getItems()).get(str2);
        ArrayList arrayList = new ArrayList();
        List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
        if (i != 2) {
            BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str2);
            baseWatchFaceBeanB.setWfVersion(str3);
            if (previewPic != null) {
                Iterator<ThemewPicDto> it = previewPic.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getUrl());
                }
            }
            baseWatchFaceBeanB.setPreviewUrls(arrayList);
            for (BaseWatchFaceBean baseWatchFaceBean : this.c) {
                baseWatchFaceBean.setCurrent(TextUtils.equals(baseWatchFaceBean.getWfUnique(), str2));
            }
            h7l.a(-1, 4);
            cxe.e().h();
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanB2 = nto.b(str2);
        if (baseWatchFaceBeanB2 == null) {
            baseWatchFaceBeanB2 = new BaseWatchFaceBean();
            baseWatchFaceBeanB2.setWfUnique(str2);
        }
        baseWatchFaceBeanB2.setWfCategory(1);
        baseWatchFaceBeanB2.setWfVersion(str3);
        String appName = themewProductItemDto.getAppName();
        baseWatchFaceBeanB2.setWfNameEn(appName);
        baseWatchFaceBeanB2.setWfName(appName);
        baseWatchFaceBeanB2.setCurrent(true);
        if (nto.g(baseWatchFaceBeanB2.getWfUnique())) {
            Iterator<dc4> it2 = CreationDatabase.g().f().w(nto.d(str2), this.b.getDeviceMac()).iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().d);
            }
            baseWatchFaceBeanB2.setPreviewUrls(arrayList);
        } else {
            if (previewPic != null) {
                Iterator<ThemewPicDto> it3 = previewPic.iterator();
                while (it3.hasNext()) {
                    arrayList.add(it3.next().getUrl());
                }
            }
            baseWatchFaceBeanB2.setPreviewUrls(arrayList);
        }
        baseWatchFaceBeanB2.setUniversal(true);
        for (BaseWatchFaceBean baseWatchFaceBean2 : this.c) {
            if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), str2)) {
                this.c.remove(baseWatchFaceBean2);
            } else {
                baseWatchFaceBean2.setCurrent(false);
            }
        }
        this.c.add(0, baseWatchFaceBeanB2);
        god.a(this.c, this.d);
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public final boolean s(int i, String str) {
        if (i == 1) {
            return zrd.p().s(str);
        }
        if (i != 2) {
            return false;
        }
        return o5e.f(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void t(String str, db4 db4Var, int i, String str2, List list, vki vkiVar) throws Throwable {
        BaseWatchFaceBean next;
        boolean z;
        int i2;
        ArrayList arrayList = new ArrayList();
        Iterator<BaseWatchFaceBean> it = onp.l().i().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getWfUnique().equals(str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        List<dc4> listW = db4Var.w(i, str2);
        HashSet hashSet = new HashSet();
        Iterator<dc4> it2 = listW.iterator();
        boolean z2 = false;
        while (it2.hasNext()) {
            dc4 next2 = it2.next();
            if (list.contains(next2.b) || next2.h == 3) {
                hashSet.add(next2.b);
            } else {
                if (s(i, next2.b)) {
                    next2.j = true;
                    db4Var.m(next2);
                } else {
                    db4Var.p(next2);
                }
                if (next != null && TextUtils.equals(next.getCurrentPreviewUrl(), next2.b)) {
                    f2b.o("BandV2SyncEventHelper", "change current index to zero");
                    next.setCurrentStyleIndex(0);
                }
                it2.remove();
                z2 = true;
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            if (!hashSet.contains(str3)) {
                if (s(i, str3)) {
                    dc4 dc4VarV = db4Var.v(i, str2, str3);
                    if (dc4VarV != null) {
                        dc4VarV.j = false;
                        db4Var.m(dc4VarV);
                    }
                } else {
                    arrayList.add(str3);
                    if (next != null && TextUtils.equals(next.getCurrentPreviewUrl(), str3)) {
                        f2b.o("BandV2SyncEventHelper", "change current index to zero");
                        next.setCurrentStyleIndex(0);
                    }
                }
                z2 = true;
            }
        }
        if (list.size() == arrayList.size()) {
            List<dc4> listQ = db4Var.q(i, str2);
            for (dc4 dc4Var : listQ) {
                if (!s(i, dc4Var.b)) {
                    f2b.o("BandV2SyncEventHelper", "still have non-default styles");
                } else if (dc4Var.j) {
                    dc4Var.j = false;
                    db4Var.m(dc4Var);
                }
            }
            listQ.isEmpty();
            f2b.c("BandV2SyncEventHelper", "change current index to zero");
            if (next != null) {
                next.setCurrentStyleIndex(0);
            }
            z = true;
        } else {
            z = z2;
        }
        if (!arrayList.isEmpty()) {
            iop.s(str, arrayList).m(jfh.c()).c();
            if (i == 3) {
                i2 = 0;
                iop.w(str, 0).m(jfh.c()).c();
            } else {
                i2 = 0;
            }
        }
        if (next != null && z) {
            ArrayList arrayList2 = new ArrayList();
            List<dc4> listW2 = db4Var.w(i, str2);
            for (int i3 = i2; i3 < listW2.size(); i3++) {
                dc4 dc4Var2 = listW2.get(i3);
                if (next.getCurrentPreviewUrl().equals(dc4Var2.b)) {
                    i2 = i3;
                }
                arrayList2.add(dc4Var2.d);
            }
            next.setPreviewUrls(arrayList2);
            next.setCurrentStyleIndex(i2);
            cc4.a();
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public void y(int i, String str, String str2) {
    }

    public void z(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.CreationStyleSync styleSyncMsg = watchFaceMessage.getEnhanceBody().getStyleSyncMsg();
        final String wfUnique = styleSyncMsg.getWfUnique();
        final int iB = bc4.b(wfUnique);
        final String deviceMac = onp.l().h().getDeviceMac();
        final db4 db4VarF = CreationDatabase.g().f();
        final List<String> styleZipsList = styleSyncMsg.getStyleZipsList();
        if (styleZipsList != null && !styleZipsList.isEmpty()) {
            lki.f(new gli() { // from class: com.oplus.aiunit.vision.z0e
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) throws Throwable {
                    this.a.t(wfUnique, db4VarF, iB, deviceMac, styleZipsList, vkiVar);
                }
            }).y(mqh.d()).t(mqh.d()).a(new a());
            return;
        }
        hnp.d("BandV2SyncEventHelper", "[onGetSyncCreationWfMsg] --> remove this wf, unique=" + wfUnique);
        if (iB == 6 || iB == 3) {
            db4VarF.j(db4VarF.q(iB, deviceMac));
        }
        cc4.b(wfUnique);
    }
}
