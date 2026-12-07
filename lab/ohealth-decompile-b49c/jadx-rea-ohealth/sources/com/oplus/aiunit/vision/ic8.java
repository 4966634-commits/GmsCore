package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ic8 extends qc1<Proto.WfEntity, List<Proto.WfEntity>> {
    public final u51 a;
    public final List<BaseWatchFaceBean> b;
    public final ConfigHolder c;

    public ic8(u51 u51Var) {
        this.a = u51Var;
        this.b = u51Var.k();
        this.c = u51Var.e();
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void b(List<Proto.WfEntity> list) {
        synchronized (ic8.class) {
            Proto.WfEntity wfEntity = list.get(0);
            oop.c(this.b, this.c, wfEntity.getWfUnique(), wfEntity.getStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
        }
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void c(List<Proto.WfEntity> list) {
        BaseWatchFaceBean baseWatchFaceBean;
        synchronized (ic8.class) {
            try {
                String wfUnique = list.get(0).getWfUnique();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                boolean z = false;
                int i = 0;
                for (int i2 = 0; i2 < this.b.size(); i2++) {
                    BaseWatchFaceBean baseWatchFaceBean2 = this.b.get(i2);
                    (baseWatchFaceBean2.isUniversal() ? arrayList : arrayList2).add(baseWatchFaceBean2);
                    if (baseWatchFaceBean2.isCurrent() && TextUtils.equals(baseWatchFaceBean2.getWfUnique(), wfUnique)) {
                        i = i2;
                        z = true;
                    }
                }
                if (z) {
                    if (i == arrayList.size() - 1) {
                        BaseWatchFaceBean baseWatchFaceBean3 = this.b.get(i - 1);
                        if (baseWatchFaceBean3.isNoPay()) {
                            this.b.get(i - 2).setCurrent(true);
                        } else {
                            baseWatchFaceBean3.setCurrent(true);
                        }
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean4 = this.b.get(i + 1);
                        if (!baseWatchFaceBean4.isNoPay()) {
                            baseWatchFaceBean4.setCurrent(true);
                        } else if (i == arrayList.size() - 2) {
                            this.b.get(i - 1).setCurrent(true);
                        } else {
                            this.b.get(i + 2).setCurrent(true);
                        }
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
                    hnp.a("GenV2OperateEventHelper", "[onGetDeleteWatchFaces] historyCount " + size + " -- maxHistoryCount " + this.c.getMaxHistoryCount());
                    if (size > this.c.getMaxHistoryCount()) {
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                }
                this.b.clear();
                this.b.addAll(arrayList);
                this.b.addAll(arrayList2);
                hnp.a("GenV2OperateEventHelper", "[onGetDeleteWatchFaces] last mFavorites " + this.b);
                h7l.a(-1, 4);
                cxe.e().h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void d(List<Proto.WfEntity> list) {
        g(list.get(0));
    }

    @Override // com.oplus.aiunit.vision.qc1
    public void e(List<Proto.WfEntity> list) {
    }

    @Override // com.oplus.aiunit.vision.qc1
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void a(List<Proto.WfEntity> list) {
        hnp.a("GenV2OperateEventHelper", "[onGetAddWatchFaces] operateWfList " + list);
    }

    public void g(Proto.WfEntity wfEntity) {
        synchronized (ic8.class) {
            oop.c(this.b, this.c, wfEntity.getWfUnique(), wfEntity.getStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
        }
    }
}
