package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.request.AppImpInfo;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public abstract class m91 {
    public u51 a;
    public Proto.DeviceInfo b;
    public List<BaseWatchFaceBean> c;
    public ConfigHolder d;
    public String e;

    public m91(u51 u51Var) {
        this.a = u51Var;
        this.b = u51Var.h();
        this.d = u51Var.e();
        this.c = u51Var.k();
        this.e = this.b.getDeviceMac();
    }

    public void A(final List<BaseWatchFaceBean> list) {
        g(list).D0(pz8.a()).h0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.j91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.s(list, (ProductItemListDto) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.k91
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t(list, (Throwable) obj);
            }
        });
    }

    public void B(String str, String str2) {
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
        hnp.a("BaseGenV2SyncEventHelper", "[onGetDeleteWatchFaces] currentIndex " + i2 + ",firstHistoryIndex " + i);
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
        v(4);
    }

    public boolean C() {
        return this.a.p();
    }

    public abstract void D(boolean z, Proto.WatchFaceMessage watchFaceMessage);

    @Nullable
    public List<Proto.WfEntity> f(Proto.WatchFaceMessage watchFaceMessage) {
        if (!wrc.e()) {
            hnp.b("BaseGenV2SyncEventHelper", "[wfEntityToWfBean] --> none net ");
            u(1);
            return null;
        }
        Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
        if (enhanceBody == null) {
            hnp.g("BaseGenV2SyncEventHelper", "[onGetSyncMsg] --> enhanceBody==null");
            u(2);
            return null;
        }
        Proto.SyncEventMessage syncEventMsg = enhanceBody.getSyncEventMsg();
        if (syncEventMsg == null) {
            hnp.g("BaseGenV2SyncEventHelper", "[onGetSyncMsg] --> syncEventMsg==null");
            u(2);
            return null;
        }
        List<Proto.WfEntity> watchFacesList = syncEventMsg.getWatchFacesList();
        if (watchFacesList != null) {
            return watchFacesList;
        }
        hnp.g("BaseGenV2SyncEventHelper", "[onGetSyncMsg] --> facesList==null");
        u(2);
        return null;
    }

    public abstract ocd<ProductItemListDto> g(List<BaseWatchFaceBean> list);

    public AppImpInfo h(String str, String str2, String str3) {
        AppImpInfo appImpInfo = new AppImpInfo();
        if (C()) {
            appImpInfo.setPkgName(str2);
        } else {
            appImpInfo.setPkgNameMd5(str2);
        }
        appImpInfo.setVersionCode(Integer.valueOf(str3).intValue());
        return appImpInfo;
    }

    public List<AppImpInfo> i(List<BaseWatchFaceBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (BaseWatchFaceBean baseWatchFaceBean : list) {
                arrayList.add(h(baseWatchFaceBean.getWfPkgName(), baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfVersion()));
            }
        }
        return arrayList;
    }

    public Map<String, ThemewProductItemDto> j(List<ThemewProductItemDto> list) {
        HashMap map = new HashMap();
        if (list != null) {
            for (ThemewProductItemDto themewProductItemDto : list) {
                if (C()) {
                    map.put(themewProductItemDto.getPkgName(), themewProductItemDto);
                } else {
                    map.put(themewProductItemDto.getPkgNameMd5(), themewProductItemDto);
                }
            }
        }
        return map;
    }

    public ocd<y0p> k() {
        return this.a.g().g(this.b.getModel(), this.b.getSku());
    }

    public ocd<ProductItemListDto> l(List<BaseWatchFaceBean> list) {
        List<AppImpInfo> listI = i(list);
        hnp.a("BaseGenV2SyncEventHelper", "[startAssembleWfRes] netRequestParams " + listI);
        return this.a.g().h(listI);
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void t(Throwable th, List<BaseWatchFaceBean> list) {
        hnp.g("BaseGenV2SyncEventHelper", "[handleNetResException] throwable = " + th);
        u(1);
    }

    public abstract void n(ProductItemListDto productItemListDto, List<BaseWatchFaceBean> list);

    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public abstract void q(int i, String str, String str2, String str3, ProductItemListDto productItemListDto);

    public final /* synthetic */ void p(int i) {
        h7l.c(this.e, -1, i);
        cxe.e().h();
    }

    public final /* synthetic */ void r(int i, String str, String str2, String str3, Throwable th) throws Throwable {
        hnp.g("BaseGenV2SyncEventHelper", "onAppChangeEvent exception " + th);
        q(i, str, str2, str3, null);
    }

    public final /* synthetic */ void s(List list, ProductItemListDto productItemListDto) throws Throwable {
        n(productItemListDto, list);
        this.a.E(true);
    }

    public void u(int i) {
        h7l.c(this.e, i, 3);
    }

    public void v(final int i) {
        ThreadUtils.doInBackground("WfNotifyS", new Runnable() { // from class: com.oplus.aiunit.vision.l91
            @Override // java.lang.Runnable
            public final void run() {
                this.i.p(i);
            }
        });
    }

    public void w(final int i, final String str, final String str2, final String str3) {
        if (i == 2 || i == 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(h(str2, str, str3));
            this.a.g().h(arrayList).b(new a04() { // from class: com.oplus.aiunit.vision.h91
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.q(i, str, str2, str3, (ProductItemListDto) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.i91
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.r(i, str, str2, str3, (Throwable) obj);
                }
            });
        } else if (i == 1) {
            B(str, str2);
        }
    }

    public abstract void x(Proto.WatchFaceMessage watchFaceMessage);

    public abstract void y(Proto.WatchFaceMessage watchFaceMessage);

    public synchronized void z(boolean z, List<Proto.WfEntity> list) {
        try {
            hnp.a("BaseGenV2SyncEventHelper", "[preConvertWfData] isUniversalWfMsg = " + z + " , facesList " + list);
            if (z) {
                this.c.clear();
            }
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (Proto.WfEntity wfEntity : list) {
                    String wfUnique = wfEntity.getWfUnique();
                    String wfVersion = wfEntity.getWfVersion();
                    if (TextUtils.isEmpty(wfUnique) || TextUtils.isEmpty(wfVersion)) {
                        hnp.g("BaseGenV2SyncEventHelper", "[preConvertWfData] wfUnique = null || wfVersion = 0");
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                        baseWatchFaceBean.setWfCategory(1);
                        baseWatchFaceBean.setWfUnique(wfUnique);
                        baseWatchFaceBean.setWfName(upl.b(wfEntity.getWfName()));
                        baseWatchFaceBean.setWfVersion(wfVersion);
                        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                        baseWatchFaceBean.setCurrent(wfEntity.getIsCurrent());
                        baseWatchFaceBean.setUniversal(z);
                        if (this.d.isNewCreationInteractive()) {
                            baseWatchFaceBean.setStyleUnique(wfEntity.getStyleUnique());
                        }
                        baseWatchFaceBean.setCanEdit(wfEntity.getCanEdit());
                        baseWatchFaceBean.setHidden(wfEntity.getIsHidden());
                        baseWatchFaceBean.setWfPkgName(wfEntity.getWfPkgName());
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
            hnp.a("BaseGenV2SyncEventHelper", "[preConvertWfData] facesList = null) || (facesList.size() = 0");
        } catch (Throwable th) {
            throw th;
        }
    }
}
