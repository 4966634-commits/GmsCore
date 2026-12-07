package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import com.oplus.aiunit.vision.xmp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public class f3o extends ab1<ProductItemListDto> {
    public Map<String, String> x = new HashMap();
    public boolean y = false;

    public static /* synthetic */ boolean N0(ThemewProductItemDto themewProductItemDto) {
        return themewProductItemDto.getStatus() == 0;
    }

    public static /* synthetic */ List O0(List list, List list2, Object[] objArr) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            DownloadDto downloadDto = (DownloadDto) ((ResponsesBody) objArr[i]).getBody();
            if (downloadDto != null) {
                arrayList.add(new Pair(downloadDto, list2.get(i)));
            }
        }
        return arrayList;
    }

    public static /* synthetic */ boolean S0(ka1 ka1Var) {
        return ((f7l) ka1Var).b().c() != 5;
    }

    private void f1(int i) {
        hnp.a("UpdateListPresenter", "removeItem " + i);
        List<ka1> listO0 = o0();
        if (listO0 == null || listO0.size() <= i) {
            return;
        }
        listO0.remove(listO0.get(i));
        A0(i);
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void B0(WfStatusBean wfStatusBean) {
        super.B0(wfStatusBean);
        X0();
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void F0(int i, int i2, f7l f7lVar) {
        hnp.a("UpdateListPresenter", "updateAppliedStatus currentPos " + i2 + " position " + i + " info " + f7lVar);
        if (f7lVar.b().c() == 4) {
            f1(i);
        }
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void G0(f7l f7lVar, WfStatusBean wfStatusBean, int i, int i2) {
        hnp.a("UpdateListPresenter", "updateItemStatus currentPos " + i + " position " + i2 + " wfStatusBean " + wfStatusBean + " info " + f7lVar);
        k22 k22VarB = f7lVar.b();
        int status = wfStatusBean.getStatus();
        k22VarB.h(wfStatusBean.getProcess());
        if (status == 6 || status == 7) {
            f1(i2);
            X0();
            W0();
        } else {
            super.G0(f7lVar, wfStatusBean, i, i2);
        }
        if (f7lVar.b().c() != 5 || this.y) {
            return;
        }
        T0(true);
    }

    @Override // com.oplus.aiunit.vision.ab1, com.oplus.aiunit.vision.ia1
    public void R() {
        if (this.y) {
            d1();
        } else {
            e1();
        }
    }

    public final void T0(boolean z) {
        this.y = z;
        final int i = z ? com.heytap.health.watch.watchface.R$string.watch_face_update_cancle : com.heytap.health.watch.watchface.R$string.watch_face_all_update;
        if (j() != 0) {
            ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.v2o
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.Y0(i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.oa1
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public f2h<ka1> W(ProductItemListDto productItemListDto) {
        if (productItemListDto == null) {
            return null;
        }
        List<ThemewProductItemDto> items = productItemListDto.getItems();
        ArrayList arrayList = new ArrayList();
        if (items != null) {
            ArrayList arrayList2 = new ArrayList();
            for (ThemewProductItemDto themewProductItemDto : (List) items.stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.u2o
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return f3o.N0((ThemewProductItemDto) obj);
                }
            }).collect(Collectors.toList())) {
                String pkgNameMd5 = themewProductItemDto.getPkgNameMd5();
                String str = this.x.get(pkgNameMd5);
                if (TextUtils.isEmpty(str)) {
                    hnp.a("UpdateListPresenter", "not find versionKey, wfUnique:" + pkgNameMd5);
                } else {
                    int iB = vlp.b(str);
                    if (iB < themewProductItemDto.getVersionCode()) {
                        hnp.a("UpdateListPresenter", "currentVersion " + iB + " cloudVersionCode " + themewProductItemDto.getVersionCode() + " itemDto" + themewProductItemDto.getPkgName() + " pkgNameMd5 " + pkgNameMd5);
                        f7l f7lVar = new f7l();
                        f7lVar.x(themewProductItemDto.getMasterId());
                        f7lVar.E(themewProductItemDto.getVersionId());
                        f7lVar.F(themewProductItemDto.getAppName());
                        f7lVar.G(themewProductItemDto.getPkgNameMd5());
                        f7lVar.B((int) themewProductItemDto.getFileSize());
                        f7lVar.D(themewProductItemDto.getVersionCode());
                        f7lVar.A(themewProductItemDto.getThumbnailPic());
                        f7lVar.C(themewProductItemDto.getFileSizeDesc());
                        f7lVar.w(themewProductItemDto.getJumpUrl());
                        f7lVar.z(themewProductItemDto.getPay());
                        k22 k22Var = new k22(1);
                        k22Var.g(com.heytap.health.watch.watchface.R$string.watch_face_install_update);
                        f7lVar.u(k22Var);
                        arrayList.add(f7lVar);
                        arrayList2.add(pkgNameMd5);
                    }
                }
            }
            t2o.d(this.p, GsonUtil.e(arrayList2));
        }
        return new f2h<>(true, arrayList);
    }

    public final void V0(u51 u51Var, DownloadDto downloadDto, f7l f7lVar) {
        hnp.a("UpdateListPresenter", "download info " + f7lVar);
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(downloadDto.getPkgNameMd5());
        wfDownloadInfoBean.setVersionId(downloadDto.getVersionId());
        wfDownloadInfoBean.setMasterId(downloadDto.getMasterId());
        wfDownloadInfoBean.setVersion(f7lVar.p() + "");
        wfDownloadInfoBean.setPreviewUrl(f7lVar.i());
        wfDownloadInfoBean.setWfName(f7lVar.r());
        wfDownloadInfoBean.setKey(downloadDto.getKey());
        if (!downloadDto.getFileUrl().isEmpty()) {
            wfDownloadInfoBean.setDownUrl(downloadDto.getFileUrl().get(0));
        }
        wfDownloadInfoBean.setSize((int) downloadDto.getFileSize());
        Proto.DeviceInfo deviceInfoH = u51Var.h();
        wfDownloadInfoBean.setScreenInfo(new WfDownloadInfoBean.a(deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight()));
        this.w.N(u51Var.k(), wfDownloadInfoBean, new xmp.c() { // from class: com.oplus.aiunit.vision.e3o
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                hnp.a("UpdateListPresenter", "install resultCode " + i + " wfStatusBean " + wfStatusBean);
            }
        });
    }

    public final void W0() {
        if (!o0().isEmpty() || j() == 0) {
            return;
        }
        ((Activity) i()).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.d3o
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Z0();
            }
        });
    }

    public final void X0() {
        if (this.y && ((List) this.w.R().stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.z2o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WfDownloadInfoBean) obj).isUpdate();
            }
        }).collect(Collectors.toList())).isEmpty()) {
            T0(false);
        }
    }

    public final /* synthetic */ void Y0(int i) {
        ((ja1) j()).g4().setText(i);
    }

    public final /* synthetic */ void Z0() {
        ((ja1) j()).getCustomLayout().setVisibility(8);
    }

    public final /* synthetic */ void a1(add addVar) throws Throwable {
        ja1 ja1Var = (ja1) j();
        if (ja1Var != null) {
            List<ka1> listY9 = ja1Var.Y9();
            for (ka1 ka1Var : listY9) {
                hnp.a("UpdateListPresenter", "onCancelUpdate item " + ka1Var);
                this.w.H(((f7l) ka1Var).s());
            }
            addVar.onNext(Integer.valueOf(listY9.size()));
        }
        addVar.onComplete();
    }

    @Override // com.oplus.aiunit.vision.oa1
    public ocd<ProductItemListDto> b0(sq9 sq9Var, int i, int i2) {
        List<BaseWatchFaceBean> listK = this.q.k();
        ArrayList arrayList = new ArrayList();
        if (listK != null) {
            this.x.clear();
            for (BaseWatchFaceBean baseWatchFaceBean : listK) {
                String wfUnique = baseWatchFaceBean.getWfUnique();
                String wfVersion = baseWatchFaceBean.getWfVersion();
                if (!bc4.e(this.q, wfUnique)) {
                    arrayList.add(vlp.a(wfUnique, wfVersion));
                    this.x.put(wfUnique, wfVersion);
                }
            }
        }
        hnp.a("UpdateListPresenter", "[queryListObservable] appImpInfos " + arrayList);
        return sq9Var.h(arrayList);
    }

    public final /* synthetic */ void b1(Integer num) throws Throwable {
        T0(false);
    }

    public final /* synthetic */ void c1(boolean z, int i, int i2, List list) throws Throwable {
        hnp.a("UpdateListPresenter", "downloadDtos " + list);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                hnp.a("UpdateListPresenter", "downloadDto " + pair);
                V0(this.q, (DownloadDto) pair.first, (f7l) pair.second);
            }
        }
        if (z) {
            if (i == 0) {
                iin.e(i().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_update_count_max_once_format, i2, Integer.valueOf(i2)));
            } else {
                iin.e(i().getResources().getQuantityString(com.heytap.health.watch.watchface.R$plurals.watch_face_update_count_max_again_format, i2, Integer.valueOf(i2)));
            }
        }
    }

    @SuppressLint({"AutoDispose"})
    public final void d1() {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.w2o
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.a1(addVar);
            }
        }).D0(mqh.f()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.x2o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.b1((Integer) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.y2o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.g("UpdateListPresenter", "throwable " + ((Throwable) obj));
            }
        });
    }

    @SuppressLint({"AutoDispose"})
    public final void e1() {
        Context contextI = i();
        if (contextI == null || !br3.a.a(contextI)) {
            return;
        }
        int iD1 = tkp.a(lo4.managerApi.getCurrentConnectId()).d1();
        final List listY9 = ((ja1) j()).Y9();
        final int size = listY9.size();
        final int size2 = this.w.R().size();
        if (size2 >= iD1) {
            iin.e(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_store_install_queue_full));
            return;
        }
        final boolean z = true;
        T0(true);
        if (size + size2 > iD1) {
            size = iD1 - size2;
        } else {
            z = false;
        }
        final ArrayList arrayList = new ArrayList();
        sq9 sq9VarG = this.q.g();
        List list = (List) listY9.stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.a3o
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return f3o.S0((ka1) obj);
            }
        }).collect(Collectors.toList());
        Iterator it = list.subList(0, Math.min(size, list.size())).iterator();
        while (it.hasNext()) {
            arrayList.add(sq9VarG.c(((f7l) ((ka1) it.next())).q(), null));
        }
        ocd.c1(arrayList, new g98() { // from class: com.oplus.aiunit.vision.b3o
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return f3o.O0(arrayList, listY9, (Object[]) obj);
            }
        }).D0(mqh.f()).h0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.c3o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.c1(z, size2, size, (List) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void m0(int i, int i2, f7l f7lVar) {
        super.m0(i, i2, f7lVar);
        X0();
    }

    @Override // com.oplus.aiunit.vision.ab1
    public k22 n0(f7l f7lVar) {
        return new k22(1, com.heytap.health.watch.watchface.R$string.watch_face_install_update);
    }
}
