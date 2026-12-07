package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.base.WfEditResHelper;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class z91 extends m91 {
    public z91(u51 u51Var) {
        super(u51Var);
    }

    public static /* synthetic */ ProductItemListDto L(Object obj, ProductItemListDto productItemListDto, y0p y0pVar) {
        return productItemListDto;
    }

    @Override // com.oplus.aiunit.vision.m91
    public void B(String str, String str2) {
        super.B(str, str2);
        if (sz3.a.q(str2)) {
            eb4.a().delete(this.e, str2);
        }
    }

    public final void P(final List<BaseWatchFaceBean> list) {
        Arrays.asList(9, 10).forEach(new Consumer() { // from class: com.oplus.aiunit.vision.q91
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.i.S(list, (Integer) obj);
            }
        });
    }

    @NonNull
    public String Q(int i, String str, String str2) throws Throwable {
        String strN = this.a.n().n();
        String str3 = strN + "/default_" + i + "_preview.png";
        String str4 = strN + "/default_" + i + "_edit.png";
        if (!new File(str3).exists()) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(jf8.a().getResources(), com.heytap.health.watch.watchface.R$drawable.watch_face_v4round_starriver_album_default_style);
            in1.K(bitmapDecodeResource, str3);
            in1.K(bitmapDecodeResource, str4);
        }
        dc4 dc4Var = new dc4();
        dc4Var.a = this.e;
        dc4Var.d = str3;
        dc4Var.h = i;
        dc4Var.b = str;
        dc4Var.k = str2;
        dc4Var.i = GsonUtil.e(new AlbumInfoExtraData());
        dc4Var.g = eb4.a().k() - 1;
        eb4.a().o(dc4Var);
        return str3;
    }

    public final /* synthetic */ void R(Integer num, List list, dc4 dc4Var) {
        hnp.a("BaseGenV3SyncEventHelper", "removeOverage type " + num + " record " + dc4Var);
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setWfUnique(dc4Var.b);
        if (list.contains(baseWatchFaceBean)) {
            return;
        }
        sz3.a.t(this.e, dc4Var);
    }

    public final /* synthetic */ void S(final List list, final Integer num) {
        eb4.a().w(num.intValue(), this.e).forEach(new Consumer() { // from class: com.oplus.aiunit.vision.t91
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.i.R(num, list, (dc4) obj);
            }
        });
    }

    public final /* synthetic */ udd T(List list, ProductItemListDto productItemListDto) throws Throwable {
        X(list);
        return ocd.d0(productItemListDto);
    }

    public final /* synthetic */ void U(List list, boolean z) throws Throwable {
        BaseWatchFaceBean next;
        if (!z) {
            hnp.g("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> check widget resource download fail!");
            return;
        }
        String strB = p6b.b(this.b.getDeviceMac());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Proto.WfEditConfig wfEditConfig = (Proto.WfEditConfig) it.next();
            hnp.d("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> config: " + wfEditConfig.toString());
            Iterator<BaseWatchFaceBean> it2 = this.c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (TextUtils.equals(next.getWfUnique(), wfEditConfig.getWfUnique())) {
                        break;
                    }
                }
            }
            if (next == null) {
                hnp.g("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> not in favorites, continue");
            } else {
                hnp.a("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> watchFaceBean: " + next);
                long jH = enh.h(strB, wfEditConfig.getWfUnique());
                if (jH == wfEditConfig.getLastSyncTime()) {
                    hnp.d("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> same last sync timestamp " + i55.a(jH, "yyyy-MM-dd HH:mm:ss") + ", continue");
                } else {
                    int iC = bc4.c(next.getWfUnique(), next.getWfPkgName());
                    dc4 dc4VarL = eb4.a().l(iC, this.e, next.getWfUnique());
                    hnp.a("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg] creationWfType:" + iC + ",record: " + dc4VarL);
                    if (dc4VarL == null || TextUtils.isEmpty(dc4VarL.i)) {
                        hnp.d("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> record is null or empty remark, continue");
                    } else {
                        AlbumInfoExtraData albumInfoExtraData = (AlbumInfoExtraData) GsonUtil.a(dc4VarL.i, AlbumInfoExtraData.class);
                        if (albumInfoExtraData == null) {
                            hnp.d("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> extraData is null, continue");
                        } else {
                            List<ComplicationSummaryBean> complicationSummaryBean = albumInfoExtraData.getComplicationSummaryBean();
                            WfEditResHelper.g(this.a, wfEditConfig, complicationSummaryBean);
                            dc4VarL.i = GsonUtil.e(albumInfoExtraData);
                            String str = dc4VarL.d;
                            sz3 sz3Var = sz3.a;
                            File file = new File(sz3Var.f(str));
                            if (file.exists()) {
                                Bitmap bitmapD = WfEditResHelper.d(wfEditConfig, this.a.n(), this.b, file.getAbsolutePath(), complicationSummaryBean);
                                String strI = sz3Var.i(this.a.n().n(), next.getWfPkgName());
                                in1.K(bitmapD, strI);
                                file.renameTo(new File(sz3Var.f(strI)));
                                dc4VarL.d = strI;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(strI);
                                List<String> previewUrls = next.getPreviewUrls();
                                next.setPreviewUrls(arrayList);
                                cc4.a();
                                enh.v(strB, wfEditConfig.getWfUnique(), wfEditConfig.getLastSyncTime());
                                hnp.a("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg] updateRecord:" + dc4VarL);
                                eb4.a().m(dc4VarL);
                                if (previewUrls != null && !previewUrls.isEmpty()) {
                                    Iterator<String> it3 = previewUrls.iterator();
                                    while (it3.hasNext()) {
                                        lp7.j(it3.next());
                                    }
                                }
                            } else {
                                hnp.d("BaseGenV3SyncEventHelper", "edit file doesn't exits, return");
                            }
                        }
                    }
                }
            }
        }
    }

    public final /* synthetic */ void V(Proto.WatchFaceMessage watchFaceMessage, Boolean bool) throws Throwable {
        final List<Proto.WfEditConfig> editConfigListList = watchFaceMessage.getEnhanceBody().getEditConfigResponse().getEditConfigListList();
        if (editConfigListList.isEmpty()) {
            hnp.g("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> empty configs, do nothing");
        } else {
            WfEditResHelper.e(this.b.getDeviceMac(), new xgd() { // from class: com.oplus.aiunit.vision.o91
                @Override // com.oplus.aiunit.vision.xgd
                public final void onResult(boolean z) throws Throwable {
                    this.a.U(editConfigListList, z);
                }
            });
            WfEditResHelper.b(this.b, this.a.n());
        }
    }

    public abstract ocd<?> W(List<BaseWatchFaceBean> list);

    public void X(List<BaseWatchFaceBean> list) {
        hnp.a("BaseGenV3SyncEventHelper", "syncEditWfStatus " + list);
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (sz3.a.q(baseWatchFaceBean.getWfPkgName())) {
                hnp.a("BaseGenV3SyncEventHelper", "[syncEditWfStatus]--> " + baseWatchFaceBean);
                arrayList.add(baseWatchFaceBean.getWfUnique());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        hnp.a("BaseGenV3SyncEventHelper", "sync widgets ");
        iop.D().b(new a04() { // from class: com.oplus.aiunit.vision.u91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("BaseGenV3SyncEventHelper", "sendWidgetListMsg success");
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.v91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("BaseGenV3SyncEventHelper", "sendWidgetListMsg " + ((Throwable) obj));
            }
        });
        iop.C(arrayList).b(new a04() { // from class: com.oplus.aiunit.vision.w91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("BaseGenV3SyncEventHelper", "sendSyncEditWfMsg success");
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.x91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("BaseGenV3SyncEventHelper", "sendSyncEditWfMsg " + ((Throwable) obj));
            }
        });
    }

    @Override // com.oplus.aiunit.vision.m91
    public ocd<ProductItemListDto> g(final List<BaseWatchFaceBean> list) {
        hnp.a("BaseGenV3SyncEventHelper", "[startAssembleWfRes] favorites " + list);
        return ocd.X0(W(list), l(list), k(), new h98() { // from class: com.oplus.aiunit.vision.r91
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return z91.L(obj, (ProductItemListDto) obj2, (y0p) obj3);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.s91
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.T(list, (ProductItemListDto) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.m91
    public void n(ProductItemListDto productItemListDto, List<BaseWatchFaceBean> list) {
        hnp.a("BaseGenV3SyncEventHelper", "[handleNetResSuccess] watchFaceInfoResp = " + productItemListDto);
        Map<String, ThemewProductItemDto> mapJ = j(productItemListDto.getItems());
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            String wfUnique = baseWatchFaceBean.getWfUnique();
            String wfPkgName = baseWatchFaceBean.getWfPkgName();
            ThemewProductItemDto themewProductItemDto = mapJ.get(wfUnique);
            if (themewProductItemDto != null) {
                baseWatchFaceBean.setWfName(themewProductItemDto.getAppName());
                baseWatchFaceBean.setWfNameEn(themewProductItemDto.getAppName());
                baseWatchFaceBean.setMasterId(themewProductItemDto.getMasterId());
                baseWatchFaceBean.setVersionId(themewProductItemDto.getVersionId());
                baseWatchFaceBean.setSize(themewProductItemDto.getFileSize());
                baseWatchFaceBean.setJumpUrl(themewProductItemDto.getJumpUrl());
            }
            ArrayList arrayList = new ArrayList();
            if (bc4.f(this.a, wfUnique, wfPkgName)) {
                int iC = bc4.c(wfUnique, wfPkgName);
                List<dc4> listW = eb4.a().w(iC, this.e);
                hnp.a("BaseGenV3SyncEventHelper", "[handleResSuccess] creationWfType:" + iC + ",records " + listW);
                if (listW != null) {
                    if (iC == 4 || iC == 3) {
                        Iterator<dc4> it = listW.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().d);
                        }
                    } else if (iC != 9 && iC != 10 && iC != 12) {
                        Iterator<dc4> it2 = listW.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            dc4 next = it2.next();
                            if (TextUtils.equals(next.b, baseWatchFaceBean.getStyleUnique())) {
                                arrayList.add(next.d);
                                break;
                            }
                        }
                    } else {
                        baseWatchFaceBean.setWfName(sz3.a.e(wfPkgName));
                        Iterator<dc4> it3 = listW.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                dc4 next2 = it3.next();
                                if (TextUtils.equals(next2.b, wfUnique)) {
                                    arrayList.add(next2.d);
                                    break;
                                }
                            } else if (TextUtils.equals(wfPkgName, "com.heytap.wearable.enginewf.creation.album_1")) {
                                arrayList.add(Q(iC, wfUnique, wfPkgName));
                            }
                        }
                    }
                }
            } else {
                hnp.a("BaseGenV3SyncEventHelper", "[handleResSuccess] onlineBean:" + themewProductItemDto);
                if (themewProductItemDto != null) {
                    String thumbnailPic = themewProductItemDto.getThumbnailPic();
                    List<ThemewPicDto> previewPic = themewProductItemDto.getPreviewPic();
                    if (previewPic != null) {
                        Iterator<ThemewPicDto> it4 = previewPic.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(it4.next().getUrl());
                        }
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add(thumbnailPic);
                    }
                }
            }
            if (!arrayList.isEmpty() && (baseWatchFaceBean.getPreviewUrls() == null || baseWatchFaceBean.getPreviewUrls().isEmpty())) {
                baseWatchFaceBean.setPreviewUrls(arrayList);
            }
        }
        P(list);
        v(3);
    }

    @Override // com.oplus.aiunit.vision.m91
    /* renamed from: o */
    public void q(int i, String str, String str2, String str3, ProductItemListDto productItemListDto) {
        ThemewProductItemDto themewProductItemDto;
        hnp.a("BaseGenV3SyncEventHelper", "installOrUpdateWatchFace eventType " + i + " wfUnique " + str + " wfPkgName " + str2);
        synchronized (nto.class) {
            List<ThemewPicDto> previewPic = null;
            if (productItemListDto != null) {
                try {
                    themewProductItemDto = j(productItemListDto.getItems()).get(str);
                    if (themewProductItemDto != null) {
                        previewPic = themewProductItemDto.getPreviewPic();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                themewProductItemDto = null;
            }
            ArrayList arrayList = new ArrayList();
            if (i == 2) {
                BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.a, str);
                hnp.a("BaseGenV3SyncEventHelper", "[installOrUpdateWatchFace] find bean " + baseWatchFaceBeanA);
                if (baseWatchFaceBeanA == null) {
                    baseWatchFaceBeanA = new BaseWatchFaceBean();
                    baseWatchFaceBeanA.setWfUnique(str);
                }
                baseWatchFaceBeanA.setWfPkgName(str2);
                baseWatchFaceBeanA.setWfCategory(1);
                baseWatchFaceBeanA.setWfVersion(str3);
                if (themewProductItemDto != null) {
                    baseWatchFaceBeanA.setWfName(themewProductItemDto.getAppName());
                    baseWatchFaceBeanA.setWfNameEn(themewProductItemDto.getAppName());
                    baseWatchFaceBeanA.setMasterId(themewProductItemDto.getMasterId());
                    baseWatchFaceBeanA.setVersionId(themewProductItemDto.getVersionId());
                    baseWatchFaceBeanA.setSize(themewProductItemDto.getFileSize());
                    baseWatchFaceBeanA.setJumpUrl(themewProductItemDto.getJumpUrl());
                }
                baseWatchFaceBeanA.setCurrent(true);
                if (bc4.f(this.a, baseWatchFaceBeanA.getWfUnique(), str2)) {
                    int iC = bc4.c(str, str2);
                    List<dc4> listW = eb4.a().w(iC, this.e);
                    if (iC != 3 && iC != 4) {
                        if (iC != 9 && iC != 10 && iC != 12) {
                            Iterator<dc4> it = listW.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                dc4 next = it.next();
                                if (TextUtils.equals(next.b, baseWatchFaceBeanA.getStyleUnique())) {
                                    arrayList.add(next.d);
                                    break;
                                }
                            }
                        } else {
                            baseWatchFaceBeanA.setWfName(sz3.a.e(str2));
                            Iterator<dc4> it2 = listW.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                dc4 next2 = it2.next();
                                if (TextUtils.equals(next2.b, baseWatchFaceBeanA.getWfUnique())) {
                                    arrayList.add(next2.d);
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<dc4> it3 = listW.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(it3.next().d);
                        }
                    }
                    baseWatchFaceBeanA.setPreviewUrls(arrayList);
                    hnp.a("BaseGenV3SyncEventHelper", "[installOrUpdateWatchFace] bean " + baseWatchFaceBeanA);
                } else {
                    if (previewPic != null) {
                        Iterator<ThemewPicDto> it4 = previewPic.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(it4.next().getUrl());
                        }
                    }
                    baseWatchFaceBeanA.setPreviewUrls(arrayList);
                }
                baseWatchFaceBeanA.setUniversal(true);
                for (BaseWatchFaceBean baseWatchFaceBean : this.c) {
                    if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), str)) {
                        this.c.remove(baseWatchFaceBean);
                    } else {
                        baseWatchFaceBean.setCurrent(false);
                    }
                }
                this.c.add(0, baseWatchFaceBeanA);
                oop.b(this.a, str, baseWatchFaceBeanA.getCurrentStyleIndex());
            } else {
                BaseWatchFaceBean baseWatchFaceBeanA2 = nto.a(this.a, str);
                if (baseWatchFaceBeanA2 != null) {
                    baseWatchFaceBeanA2.setWfVersion(str3);
                    if (previewPic != null) {
                        Iterator<ThemewPicDto> it5 = previewPic.iterator();
                        while (it5.hasNext()) {
                            arrayList.add(it5.next().getUrl());
                        }
                        baseWatchFaceBeanA2.setPreviewUrls(arrayList);
                    }
                }
            }
            v(4);
        }
    }

    @Override // com.oplus.aiunit.vision.m91
    public void w(int i, String str, String str2, String str3) {
        hnp.a("BaseGenV3SyncEventHelper", "onAppChangeEvent eventType " + i + " wfUnique" + str + " wfPkgName " + str2 + " wfVersion " + str3);
        if (i == 2 || i == 3) {
            sz3 sz3Var = sz3.a;
            if (sz3Var.q(str2) && !sz3Var.s(str2)) {
                hnp.g("BaseGenV3SyncEventHelper", "installOrUpdateWatchFace is creationV2 and update info");
                BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.a, str);
                if (baseWatchFaceBeanA != null) {
                    baseWatchFaceBeanA.setWfPkgName(str2);
                    baseWatchFaceBeanA.setWfVersion(str3);
                    baseWatchFaceBeanA.setWfCategory(1);
                    baseWatchFaceBeanA.setWfName(sz3Var.e(str2));
                }
                v(4);
                return;
            }
        }
        super.w(i, str, str2, str3);
    }

    @Override // com.oplus.aiunit.vision.m91
    public void x(final Proto.WatchFaceMessage watchFaceMessage) {
        ocd.d0(Boolean.TRUE).D0(pz8.a()).h0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.y91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.V(watchFaceMessage, (Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.p91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("BaseGenV3SyncEventHelper", "[onGetEditConfigMsg]--> error: " + ((Throwable) obj).getMessage());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.m91
    public void y(Proto.WatchFaceMessage watchFaceMessage) {
    }
}
