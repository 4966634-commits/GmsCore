package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class rs6 extends ps6 {
    public snd c;
    public List<BaseWatchFaceBean> d;

    public class a extends r6 {
        public a(int i, Proto.WatchFaceMessage watchFaceMessage) {
            super(i, watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            hnp.d("EditWatchFacesPresenter", "[sortWatchFacesV1] --> sort success");
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public class b extends r6 {
        public b(int i, Proto.WatchFaceMessage watchFaceMessage) {
            super(i, watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            hnp.d("EditWatchFacesPresenter", "[delWatchFacesV1] --> delete success");
            List<BaseWatchFaceBean> listF = rnp.j().f();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= listF.size()) {
                    break;
                }
                if (listF.get(i2).isCurrent()) {
                    hnp.d("EditWatchFacesPresenter", "[delWatchFacesV1] --> originPosition=" + i2);
                    i = i2;
                    break;
                }
                i2++;
            }
            if (listF.get(i).isSelected()) {
                hnp.a("EditWatchFacesPresenter", "[delWatchFacesV1] --> originPosition selected, need to reset");
                int i3 = i + 1;
                while (true) {
                    if (i3 >= listF.size()) {
                        int i4 = i - 1;
                        while (true) {
                            if (i4 < 0) {
                                break;
                            }
                            BaseWatchFaceBean baseWatchFaceBean = listF.get(i4);
                            if (!baseWatchFaceBean.isSelected()) {
                                baseWatchFaceBean.setCurrent(true);
                                hnp.d("EditWatchFacesPresenter", "[delWatchFacesV1] --> reset current pos=" + i4);
                                break;
                            }
                            i4--;
                        }
                    } else {
                        BaseWatchFaceBean baseWatchFaceBean2 = listF.get(i3);
                        if (!baseWatchFaceBean2.isSelected()) {
                            baseWatchFaceBean2.setCurrent(true);
                            hnp.d("EditWatchFacesPresenter", "[delWatchFacesV1] --> reset current pos=" + i3);
                            break;
                        }
                        i3++;
                    }
                }
            }
            Iterator<BaseWatchFaceBean> it = listF.iterator();
            while (it.hasNext()) {
                if (it.next().isSelected()) {
                    it.remove();
                }
            }
            rs6.this.d.clear();
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public class c implements eli<Boolean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            hnp.d("EditWatchFacesPresenter", "[sortWatchFacesV0] --> sort success");
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("EditWatchFacesPresenter", "[sortWatchFacesV0] --> delete error = " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("EditWatchFacesPresenter", "[sortWatchFacesV0] --> syncDateWithWatch");
        }
    }

    public class d implements eli<Boolean> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            hnp.d("EditWatchFacesPresenter", "[delWatchFacesV0] --> delete success");
            rs6.this.d.clear();
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            hnp.b("EditWatchFacesPresenter", "[delWatchFacesV0] --> delete error = " + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("EditWatchFacesPresenter", "[delWatchFacesV0] --> onSubscribe");
        }
    }

    public rs6(List<BaseWatchFaceBean> list) {
        this.d = list;
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.c = new snd(rnp.j().e());
        Iterator<BaseWatchFaceBean> it = rnp.j().f().iterator();
        while (it.hasNext()) {
            it.next().setSelected(false);
        }
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        if (i() != null) {
            i().Q9();
        }
    }

    @Override // com.oplus.aiunit.vision.ps6
    public void p() {
        this.c.k(this.d, new d());
    }

    @Override // com.oplus.aiunit.vision.ps6
    public void q() {
        if (this.d.isEmpty()) {
            return;
        }
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.d.size(); i++) {
            BaseWatchFaceBean baseWatchFaceBean = this.d.get(i);
            Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
            builderNewBuilder2.setWfUnique(baseWatchFaceBean.getWfUnique());
            arrayList.add(builderNewBuilder2.build());
        }
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
        f6c.b().i(watchFaceMessageB, new b(5, watchFaceMessageB));
    }

    @Override // com.oplus.aiunit.vision.ps6
    public void r() {
        this.c.k(null, new c());
    }

    @Override // com.oplus.aiunit.vision.ps6
    public void s() {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(3);
        List<BaseWatchFaceBean> listF = rnp.j().f();
        ArrayList arrayList = new ArrayList();
        for (BaseWatchFaceBean baseWatchFaceBean : listF) {
            Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
            builderNewBuilder2.setWfUnique(baseWatchFaceBean.getWfUnique());
            builderNewBuilder2.setIsCurrent(baseWatchFaceBean.isCurrent());
            arrayList.add(builderNewBuilder2.build());
        }
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
        f6c.b().i(watchFaceMessageB, new a(3, watchFaceMessageB));
    }
}
