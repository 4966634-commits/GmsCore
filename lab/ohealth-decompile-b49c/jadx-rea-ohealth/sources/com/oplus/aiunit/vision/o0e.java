package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class o0e extends x71 {
    public final List<BaseWatchFaceBean> a;
    public final ConfigHolder b;

    public o0e(u51 u51Var) {
        this.a = u51Var.k();
        this.b = u51Var.e();
    }

    public void a(List<Proto.WfEntity> list) {
        hnp.a("BandV2BaseEventHelper", "[onGetAddWatchFaces] operateWfList " + list);
    }

    public void b(List<Proto.WfEntity> list) {
        synchronized (o0e.class) {
            Proto.WfEntity wfEntity = list.get(0);
            god.c(this.a, this.b, wfEntity.getWfUnique(), wfEntity.getStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
        }
    }

    public void c(List<Proto.WfEntity> list) {
        BaseWatchFaceBean baseWatchFaceBean;
        synchronized (o0e.class) {
            try {
                String wfUnique = list.get(0).getWfUnique();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                boolean z = false;
                int i = 0;
                for (int i2 = 0; i2 < this.a.size(); i2++) {
                    BaseWatchFaceBean baseWatchFaceBean2 = this.a.get(i2);
                    (baseWatchFaceBean2.isUniversal() ? arrayList : arrayList2).add(baseWatchFaceBean2);
                    if (baseWatchFaceBean2.isCurrent() && TextUtils.equals(baseWatchFaceBean2.getWfUnique(), wfUnique)) {
                        i = i2;
                        z = true;
                    }
                }
                if (z) {
                    if (i == arrayList.size() - 1) {
                        this.a.get(i - 1).setCurrent(true);
                    } else {
                        this.a.get(i + 1).setCurrent(true);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        baseWatchFaceBean = null;
                        break;
                    }
                    baseWatchFaceBean = (BaseWatchFaceBean) it.next();
                    if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), wfUnique)) {
                        it.remove();
                        break;
                    }
                }
                if (baseWatchFaceBean != null) {
                    baseWatchFaceBean.setUniversal(false);
                    baseWatchFaceBean.setCurrent(false);
                    arrayList2.add(0, baseWatchFaceBean);
                    int size = arrayList2.size();
                    hnp.a("BandV2BaseEventHelper", "[onGetDeleteWatchFaces] historyCount " + size + " -- maxHistoryCount " + this.b.getMaxHistoryCount());
                    if (size > this.b.getMaxHistoryCount()) {
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
                this.a.clear();
                this.a.addAll(arrayList);
                this.a.addAll(arrayList2);
                hnp.a("BandV2BaseEventHelper", "[onGetDeleteWatchFaces] last mFavorites " + this.a);
                h7l.a(-1, 4);
                cxe.e().h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(List<Proto.WfEntity> list) {
        synchronized (o0e.class) {
            Proto.WfEntity wfEntity = list.get(0);
            god.c(this.a, this.b, wfEntity.getWfUnique(), wfEntity.getStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
        }
    }

    public void e(List<Proto.WfEntity> list) {
    }
}
