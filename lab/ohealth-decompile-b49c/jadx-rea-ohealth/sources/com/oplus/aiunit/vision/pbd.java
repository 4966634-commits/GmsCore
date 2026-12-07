package com.oplus.aiunit.vision;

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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class pbd extends k1e {
    public u51 f;
    public Proto.DeviceInfo g;
    public List<BaseWatchFaceBean> h;
    public ConfigHolder i;

    public pbd(u51 u51Var) {
        super(u51Var);
        this.f = u51Var;
        this.g = u51Var.h();
        this.i = u51Var.e();
        this.h = u51Var.k();
    }

    public static /* synthetic */ List F(Object[] objArr) {
        return new ArrayList();
    }

    public static /* synthetic */ ProductItemListDto I(List list, ProductItemListDto productItemListDto) {
        return productItemListDto;
    }

    public final synchronized void A(boolean z, List<Proto.WfEntity> list) {
        try {
            hnp.a("OBandV2SyncEventHelper", "[preConvertWfData] isUniversalWfMsg = " + z + " , facesList " + list);
            if (z) {
                this.h.clear();
            }
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (Proto.WfEntity wfEntity : list) {
                    String wfUnique = wfEntity.getWfUnique();
                    String wfVersion = wfEntity.getWfVersion();
                    if (TextUtils.isEmpty(wfUnique) || TextUtils.isEmpty(wfVersion)) {
                        hnp.g("OBandV2SyncEventHelper", "[preConvertWfData] wfUnique = null || wfVersion = 0");
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                        baseWatchFaceBean.setWfCategory(1);
                        baseWatchFaceBean.setWfUnique(wfUnique);
                        baseWatchFaceBean.setWfName(upl.b(wfEntity.getWfName()));
                        baseWatchFaceBean.setWfVersion(wfVersion);
                        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                        baseWatchFaceBean.setCurrent(wfEntity.getIsCurrent());
                        baseWatchFaceBean.setUniversal(z);
                        baseWatchFaceBean.setStyleUnique(wfEntity.getStyleUnique());
                        if (!arrayList.contains(baseWatchFaceBean)) {
                            arrayList.add(baseWatchFaceBean);
                        }
                    }
                }
                if (arrayList.size() != 0) {
                    this.h.addAll(arrayList);
                }
                return;
            }
            hnp.a("OBandV2SyncEventHelper", "[preConvertWfData] facesList = null) || (facesList.size() = 0");
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void B(final List<BaseWatchFaceBean> list) {
        hnp.a("OBandV2SyncEventHelper", "[startAssembleWfRes] favorites " + list);
        this.g.getDeviceMac();
        ocd.W0(x(list), Q(list), new mk1() { // from class: com.oplus.aiunit.vision.ibd
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return pbd.I((List) obj, (ProductItemListDto) obj2);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.jbd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.d0((ProductItemListDto) obj);
            }
        }).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.kbd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v(list, (ProductItemListDto) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.lbd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.w(list, (Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.k1e
    public void D(String str) {
        int size = this.h.size();
        int i = size - 1;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            BaseWatchFaceBean baseWatchFaceBean = this.h.get(i3);
            if (baseWatchFaceBean.isCurrent() && TextUtils.equals(baseWatchFaceBean.getWfUnique(), str)) {
                i2 = i3;
                z = true;
            }
            if (!baseWatchFaceBean.isUniversal() && !z2) {
                i = i3;
                z2 = true;
            }
        }
        hnp.a("OBandV2SyncEventHelper", "[onGetDeleteWatchFaces] currentIndex " + i2 + ",firstHistoryIndex " + i);
        if (z) {
            if (i2 == this.h.size() - 1) {
                List<BaseWatchFaceBean> list = this.h;
                list.get(list.size() - 1).setCurrent(true);
            } else {
                BaseWatchFaceBean baseWatchFaceBean2 = this.h.get(i2 + 1);
                if (baseWatchFaceBean2.isUniversal()) {
                    baseWatchFaceBean2.setCurrent(true);
                }
            }
        }
        Iterator<BaseWatchFaceBean> it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), str)) {
                this.h.remove(next);
                break;
            }
        }
        h7l.a(-1, 4);
        cxe.e().h();
    }

    @Override // com.oplus.aiunit.vision.k1e
    public void E(boolean z, Proto.WatchFaceMessage watchFaceMessage) {
        List<Proto.WfEntity> listL = l(watchFaceMessage);
        Proto.SyncEventMessage syncEventMsg = watchFaceMessage.getEnhanceBody().getSyncEventMsg();
        if (z) {
            this.i.setAlbumWfUnique(syncEventMsg.getAlbumWfUnique());
            this.i.setOutfitWfUnique(syncEventMsg.getOutfitWfUnique());
            this.i.setHandPaintWfUnique(syncEventMsg.getHandPaintWfUnique());
            this.i.setMaxCount(syncEventMsg.getMaxCount());
            this.i.setWallpaperWfUnique(syncEventMsg.getWallpaperWfUnique());
            this.i.setClassicWfUnique(syncEventMsg.getClassicWfUnique());
            this.i.setAodWfUnique(syncEventMsg.getAodWfUnique());
        } else {
            this.i.setMaxHistoryCount(syncEventMsg.getMaxCount());
        }
        A(z, listL);
        if (z) {
            return;
        }
        B(this.h);
    }

    public AppImpInfo N(String str, String str2) {
        AppImpInfo appImpInfo = new AppImpInfo();
        if (this.f.p()) {
            appImpInfo.setPkgName(str);
        } else {
            appImpInfo.setPkgNameMd5(str);
        }
        appImpInfo.setVersionCode(Integer.valueOf(str2).intValue());
        return appImpInfo;
    }

    public final List<ocd<Boolean>> O(String str, List<BaseWatchFaceBean> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? super h6> it = P().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().e(str, list));
        }
        return arrayList;
    }

    public List<? super h6> P() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u00());
        arrayList.add(new ctd());
        arrayList.add(new p5e());
        return arrayList;
    }

    public final ocd<ProductItemListDto> Q(List<BaseWatchFaceBean> list) {
        List<AppImpInfo> listM = m(list);
        hnp.a("OBandV2SyncEventHelper", "[startAssembleWfRes] netRequestParams " + listM);
        return this.f.g().h(listM);
    }

    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void T(int i, String str, String str2, ProductItemListDto productItemListDto) {
        ThemewProductItemDto themewProductItemDto = n(productItemListDto.getItems()).get(str);
        if (themewProductItemDto == null) {
            hnp.a("OBandV2SyncEventHelper", "[installOrUpdateWatchFace] request watchface resource error.");
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
        if (i != 2) {
            BaseWatchFaceBean baseWatchFaceBeanB = nto.b(str);
            baseWatchFaceBeanB.setWfVersion(str2);
            if (previewPic != null) {
                Iterator<ThemewPicDto> it = previewPic.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getUrl());
                }
            }
            baseWatchFaceBeanB.setPreviewUrls(arrayList);
            for (BaseWatchFaceBean baseWatchFaceBean : this.h) {
                baseWatchFaceBean.setCurrent(TextUtils.equals(baseWatchFaceBean.getWfUnique(), str));
            }
            h7l.a(-1, 4);
            cxe.e().h();
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanB2 = nto.b(str);
        if (baseWatchFaceBeanB2 == null) {
            baseWatchFaceBeanB2 = new BaseWatchFaceBean();
            baseWatchFaceBeanB2.setWfUnique(str);
        }
        baseWatchFaceBeanB2.setWfCategory(1);
        baseWatchFaceBeanB2.setWfVersion(str2);
        String appName = themewProductItemDto.getAppName();
        baseWatchFaceBeanB2.setWfName(appName);
        baseWatchFaceBeanB2.setWfNameEn(appName);
        baseWatchFaceBeanB2.setCurrent(true);
        if (nto.g(baseWatchFaceBeanB2.getWfUnique())) {
            Iterator<dc4> it2 = CreationDatabase.g().f().w(nto.d(str), this.g.getDeviceMac()).iterator();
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
        for (BaseWatchFaceBean baseWatchFaceBean2 : this.h) {
            if (TextUtils.equals(baseWatchFaceBean2.getWfUnique(), str)) {
                this.h.remove(baseWatchFaceBean2);
            } else {
                baseWatchFaceBean2.setCurrent(false);
            }
        }
        this.h.add(0, baseWatchFaceBeanB2);
        god.a(this.h, this.i);
        h7l.a(-1, 4);
        cxe.e().h();
    }

    public final /* synthetic */ udd S(String str, List list, Boolean bool) throws Throwable {
        return ocd.c1(O(str, list), new g98() { // from class: com.oplus.aiunit.vision.hbd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return pbd.F((Object[]) obj);
            }
        }).h0(mqh.d()).D0(mqh.d());
    }

    @Nullable
    public final List<Proto.WfEntity> l(Proto.WatchFaceMessage watchFaceMessage) {
        jf8.a();
        Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
        if (enhanceBody == null) {
            hnp.g("OBandV2SyncEventHelper", "[onGetSyncMsg] --> enhanceBody==null");
            h7l.a(2, 3);
            return null;
        }
        Proto.SyncEventMessage syncEventMsg = enhanceBody.getSyncEventMsg();
        if (syncEventMsg == null) {
            hnp.g("OBandV2SyncEventHelper", "[onGetSyncMsg] --> syncEventMsg==null");
            h7l.a(2, 3);
            return null;
        }
        List<Proto.WfEntity> watchFacesList = syncEventMsg.getWatchFacesList();
        if (watchFacesList != null) {
            return watchFacesList;
        }
        hnp.g("OBandV2SyncEventHelper", "[onGetSyncMsg] --> facesList==null");
        h7l.a(2, 3);
        return null;
    }

    public final List<AppImpInfo> m(List<BaseWatchFaceBean> list) {
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            arrayList.add(N(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfVersion()));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.k1e
    public Map<String, ThemewProductItemDto> n(List<ThemewProductItemDto> list) {
        HashMap map = new HashMap();
        for (ThemewProductItemDto themewProductItemDto : list) {
            map.put(this.f.p() ? themewProductItemDto.getPkgName() : themewProductItemDto.getPkgNameMd5(), themewProductItemDto);
        }
        return map;
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void w(Throwable th, List<BaseWatchFaceBean> list) {
        hnp.g("OBandV2SyncEventHelper", "[handleNetResException] throwable = " + th.getMessage());
        h7l.a(1, 3);
    }

    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void v(ProductItemListDto productItemListDto, List<BaseWatchFaceBean> list) {
        hnp.a("OBandV2SyncEventHelper", "[handleNetResSuccess] watchFaceInfoResp = " + productItemListDto);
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
                String styleUnique = baseWatchFaceBean.getStyleUnique();
                int iD = nto.d(wfUnique);
                List<dc4> listW = CreationDatabase.g().f().w(iD, fvo.a());
                hnp.a("OBandV2SyncEventHelper", "[handleResSuccess] creationWfType:" + iD + ",records " + listW);
                if (listW != null) {
                    if (nto.f(wfUnique)) {
                        Iterator<dc4> it = listW.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().d);
                        }
                    } else {
                        Iterator<dc4> it2 = listW.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                dc4 next = it2.next();
                                if (TextUtils.equals(next.b, styleUnique)) {
                                    arrayList.add(next.d);
                                    break;
                                }
                            }
                        }
                    }
                }
            } else if (themewProductItemDto != null) {
                String thumbnailPic = themewProductItemDto.getThumbnailPic();
                List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
                if (previewPic != null) {
                    Iterator<ThemewPicDto> it3 = previewPic.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(it3.next().getUrl());
                    }
                }
                if (arrayList.size() == 0) {
                    arrayList.add(thumbnailPic);
                }
            }
            baseWatchFaceBean.setPreviewUrls(arrayList);
        }
        this.f.D(bra.e());
        h7l.a(-1, 3);
        cxe.e().h();
    }

    public final ocd<List<ocd<Boolean>>> x(final List<BaseWatchFaceBean> list) {
        final String deviceMac = this.g.getDeviceMac();
        return this.f.g().b().N(new g98() { // from class: com.oplus.aiunit.vision.obd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.S(deviceMac, list, (Boolean) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.k1e
    public void y(final int i, final String str, final String str2) {
        if (i == 2 || i == 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(N(str, str2));
            this.f.g().h(arrayList).b(new a04() { // from class: com.oplus.aiunit.vision.mbd
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.T(i, str, str2, (ProductItemListDto) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.nbd
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    hnp.g("OBandV2SyncEventHelper", "[onAppChangeEvent] --> throwable" + ((Throwable) obj));
                }
            });
        } else if (i == 1) {
            D(str);
        }
    }
}
