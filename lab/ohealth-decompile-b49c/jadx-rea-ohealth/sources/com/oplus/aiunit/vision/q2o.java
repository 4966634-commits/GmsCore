package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.theme.watch.domain.dto.response.ProductItemListDto;
import com.heytap.theme.watch.domain.dto.response.ThemewPicDto;
import com.heytap.theme.watch.domain.dto.response.ThemewProductItemDto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class q2o {
    public static /* synthetic */ void b(Map map, add addVar, ProductItemListDto productItemListDto) {
        HashSet hashSet = new HashSet();
        if (productItemListDto != null) {
            List<ThemewProductItemDto> items = productItemListDto.getItems();
            hnp.a("UpdateCheckHelper", "[getBatchWatchFaceInfo] items " + items);
            if (items != null) {
                for (ThemewProductItemDto themewProductItemDto : items) {
                    String pkgNameMd5 = themewProductItemDto.getPkgNameMd5();
                    BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) map.get(pkgNameMd5);
                    if (baseWatchFaceBean != null) {
                        baseWatchFaceBean.setWfName(themewProductItemDto.getAppName());
                        f(baseWatchFaceBean, themewProductItemDto);
                        String wfVersion = baseWatchFaceBean.getWfVersion();
                        if (TextUtils.isEmpty(wfVersion)) {
                            hnp.a("UpdateCheckHelper", "not find versionKey, wfUnique:" + pkgNameMd5);
                        } else if (Integer.valueOf(wfVersion).intValue() < themewProductItemDto.getVersionCode()) {
                            hashSet.add(pkgNameMd5);
                        }
                    }
                }
            }
        }
        addVar.onNext(hashSet);
        addVar.onComplete();
    }

    public static /* synthetic */ s2o c(String str, Set set) {
        if (set == null || set.size() <= 0) {
            return new s2o();
        }
        int size = set.size();
        List listC = GsonUtil.c(t2o.a(str), String.class);
        if (listC != null) {
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                set.remove((String) it.next());
            }
        }
        return new s2o(size, set.size() != 0);
    }

    public static ocd<Set<String>> d(final u51 u51Var) {
        List<BaseWatchFaceBean> listK = u51Var.k();
        final ArrayList arrayList = new ArrayList();
        final HashMap map = new HashMap();
        if (listK != null) {
            for (BaseWatchFaceBean baseWatchFaceBean : listK) {
                arrayList.add(vlp.a(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean.getWfVersion()));
                map.put(baseWatchFaceBean.getWfUnique(), baseWatchFaceBean);
            }
        }
        hnp.a("UpdateCheckHelper", "[queryUserPayInfoByPb] appImpInfos " + arrayList);
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.o2o
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                u51Var.g().h(arrayList).D0(pz8.a()).h0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.p2o
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        q2o.b(map, addVar, (ProductItemListDto) obj);
                    }
                });
            }
        });
    }

    public static ocd<s2o> e(u51 u51Var) {
        final String strI = u51Var.i();
        return d(u51Var).e0(new g98() { // from class: com.oplus.aiunit.vision.n2o
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return q2o.c(strI, (Set) obj);
            }
        });
    }

    public static void f(BaseWatchFaceBean baseWatchFaceBean, ThemewProductItemDto themewProductItemDto) {
        List<ThemewPicDto> previewPic;
        List<String> previewUrls = baseWatchFaceBean.getPreviewUrls();
        if ((previewUrls == null || previewUrls.size() == 0) && (previewPic = themewProductItemDto.getPreviewPic()) != null && previewPic.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<ThemewPicDto> it = previewPic.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getUrl());
            }
            baseWatchFaceBean.setPreviewUrls(arrayList);
        }
    }
}
