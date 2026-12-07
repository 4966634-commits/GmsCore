package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class d8h extends w71 {
    public e8h a;
    public l8h b;

    public class a extends r6 {
        public final /* synthetic */ vki c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.c = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onSuccess(Boolean.TRUE);
            g7l.a(-1, 4);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
            this.c.onError(new Throwable("SET_CURRENT_SELECT_WATCH_FACE_FAIL"));
        }
    }

    public d8h(e8h e8hVar, l8h l8hVar) {
        this.a = e8hVar;
        this.b = l8hVar;
    }

    @Override // com.oplus.aiunit.vision.w71
    public void a(final BaseWatchFaceBean baseWatchFaceBean, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.c8h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.c(baseWatchFaceBean, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final /* synthetic */ void c(BaseWatchFaceBean baseWatchFaceBean, vki vkiVar) throws Throwable {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(0);
        Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
        builderNewBuilder2.setIsCurrent(true);
        builderNewBuilder2.setWfUnique(baseWatchFaceBean.getWfUnique());
        builderNewBuilder2.setStyleIndex(baseWatchFaceBean.getCurrentStyleIndex());
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
        f6c.b().i(watchFaceMessageB, new a(watchFaceMessageB, vkiVar));
    }

    public void d(List<Proto.WfEntity> list) {
        synchronized (d8h.class) {
            try {
                Proto.WfEntity wfEntity = list.get(0);
                BaseWatchFaceBean baseWatchFaceBeanJ = this.b.j(wfEntity);
                if (baseWatchFaceBeanJ != null) {
                    baseWatchFaceBeanJ.setCurrent(true);
                    baseWatchFaceBeanJ.setCurrentStyleIndex(wfEntity.getStyleIndex());
                    List<BaseWatchFaceBean> listG = this.a.g();
                    Iterator<BaseWatchFaceBean> it = listG.iterator();
                    while (it.hasNext()) {
                        it.next().setCurrent(false);
                    }
                    listG.add(baseWatchFaceBeanJ);
                    g7l.a(-1, 4);
                    fxe.c().f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(List<Proto.WfEntity> list) {
        synchronized (d8h.class) {
            try {
                Proto.WfEntity wfEntity = list.get(0);
                for (BaseWatchFaceBean baseWatchFaceBean : this.a.g()) {
                    if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), wfEntity.getWfUnique())) {
                        baseWatchFaceBean.setCurrent(true);
                        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                    } else {
                        baseWatchFaceBean.setCurrent(false);
                    }
                }
                g7l.a(-1, 4);
                fxe.c().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(List<Proto.WfEntity> list) {
        synchronized (d8h.class) {
            boolean z = false;
            try {
                String wfUnique = list.get(0).getWfUnique();
                List<BaseWatchFaceBean> listG = this.a.g();
                int i = 0;
                while (true) {
                    if (i >= listG.size()) {
                        i = 0;
                        break;
                    }
                    BaseWatchFaceBean baseWatchFaceBean = listG.get(i);
                    if (baseWatchFaceBean.isCurrent() && TextUtils.equals(baseWatchFaceBean.getWfUnique(), wfUnique)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                    if (i == listG.size() - 1) {
                        listG.get(listG.size() - 1).setCurrent(true);
                    } else {
                        listG.get(i + 1).setCurrent(true);
                    }
                }
                Iterator<BaseWatchFaceBean> it = listG.iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().getWfUnique(), wfUnique)) {
                        it.remove();
                    }
                }
                g7l.a(-1, 4);
                fxe.c().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(List<Proto.WfEntity> list) {
        synchronized (d8h.class) {
            try {
                Proto.WfEntity wfEntity = list.get(0);
                for (BaseWatchFaceBean baseWatchFaceBean : this.a.g()) {
                    if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), wfEntity.getWfUnique())) {
                        baseWatchFaceBean.setCurrent(true);
                        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                    } else {
                        baseWatchFaceBean.setCurrent(false);
                    }
                }
                g7l.a(-1, 4);
                fxe.c().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
