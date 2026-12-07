package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.business.online.local.bean.LocalDialBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class a8h extends e41 {

    public class a extends r6 {
        public final /* synthetic */ bed c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, bed bedVar, boolean z) {
            super(watchFaceMessage);
            this.c = bedVar;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onNext("");
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            if (this.d) {
                frf.a(i);
            }
        }
    }

    public class b extends r6 {
        public final /* synthetic */ vki c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.c = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            this.c.onError(new Throwable("deleteMemoryAlbumFiles onError()"));
        }
    }

    public class c extends r6 {
        public final /* synthetic */ vki c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.c = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
            this.c.onError(new Throwable("replaceAlbumDir onSendFail()"));
        }
    }

    public class d extends r6 {
        public final /* synthetic */ boolean c;
        public final /* synthetic */ String d;
        public final /* synthetic */ int e;
        public final /* synthetic */ List f;
        public final /* synthetic */ vki g;
        public final /* synthetic */ boolean h;

        public class a implements eli<BaseWatchFaceBean> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.eli
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(BaseWatchFaceBean baseWatchFaceBean) {
                if (baseWatchFaceBean == null) {
                    hnp.g("RsAlbumEventHelper", "[onError] --> album == null");
                    return;
                }
                baseWatchFaceBean.setCurrent(true);
                Iterator it = d.this.f.iterator();
                while (it.hasNext()) {
                    ((BaseWatchFaceBean) it.next()).setCurrent(false);
                }
                d.this.f.add(baseWatchFaceBean);
                d.this.g.onSuccess(Boolean.TRUE);
                g7l.a(-1, 4);
                fxe.c().f();
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onError(Throwable th) {
                hnp.b("RsAlbumEventHelper", "[onError] --> error=" + th.getMessage());
                d.this.g.onError(th);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Proto.WatchFaceMessage watchFaceMessage, boolean z, String str, int i, List list, vki vkiVar, boolean z2) {
            super(watchFaceMessage);
            this.c = z;
            this.d = str;
            this.e = i;
            this.f = list;
            this.g = vkiVar;
            this.h = z2;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() throws InterruptedException {
            if (!this.c) {
                a8h.this.o(this.d, this.e, new a());
                return;
            }
            this.g.onSuccess(Boolean.TRUE);
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            if (this.h) {
                frf.a(i);
            }
            this.g.onError(new Throwable("changeAlbumStyle onSendFail()"));
        }
    }

    public a8h(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(List list, String str, int i, boolean z, vki vkiVar) throws Throwable {
        Iterator it = list.iterator();
        boolean zIsCurrent = false;
        boolean z2 = false;
        while (it.hasNext()) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) it.next();
            if (TextUtils.equals(str, baseWatchFaceBean.getWfUnique())) {
                zIsCurrent = baseWatchFaceBean.isCurrent();
                baseWatchFaceBean.setCurrentStyleIndex(i);
                baseWatchFaceBean.setCurrent(true);
                z2 = true;
            } else {
                baseWatchFaceBean.setCurrent(false);
            }
        }
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        if (zIsCurrent) {
            builderNewBuilder.setEventType(4);
        } else {
            builderNewBuilder.setEventType(0);
        }
        Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
        builderNewBuilder2.setIsCurrent(true);
        builderNewBuilder2.setWfUnique(str);
        builderNewBuilder2.setStyleIndex(i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
        f6c.b().i(watchFaceMessageB, new d(watchFaceMessageB, z2, str, i, list, vkiVar, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(boolean z, List list, bed bedVar, boolean z2, vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.CUSTOM_ALBUM);
        builderNewBuilder.setIsAllSelect(z);
        if (list != null) {
            builderNewBuilder.addAllImageNames(list);
        }
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageB, new a(watchFaceMessageB, bedVar, z2));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.MEMORY_ALBUM);
        builderNewBuilder.setIsAllSelect(true);
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageB, new b(watchFaceMessageB, vkiVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(boolean z, vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(3);
        builderNewBuilder.setCurrentAlbum(z ? ConfigHolder.CUSTOM_ALBUM : ConfigHolder.MEMORY_ALBUM);
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageB, new c(watchFaceMessageB, vkiVar));
    }

    @Override // com.oplus.aiunit.vision.e41
    public void d(final int i, eli<Boolean> eliVar, final boolean z) {
        final String albumWfUnique = this.e.getAlbumWfUnique();
        final List<BaseWatchFaceBean> listF = rnp.j().f();
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.z7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(listF, albumWfUnique, i, z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    @Override // com.oplus.aiunit.vision.e41
    public void f(final List<String> list, final boolean z, final bed<String> bedVar, final boolean z2) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.t7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.q(z, list, bedVar, z2, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    @Override // com.oplus.aiunit.vision.e41
    public void g(eli eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.v7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.r(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    @Override // com.oplus.aiunit.vision.e41
    public void h(final boolean z, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.x7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.s(z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final void o(String str, int i, eli<BaseWatchFaceBean> eliVar) throws InterruptedException {
        LocalDialBean localDialBeanH = LocalWatchFaceManager.e().h(str);
        if (localDialBeanH == null) {
            eliVar.onError(new NullPointerException("response is null"));
            return;
        }
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setWfUnique(str);
        baseWatchFaceBean.setWfName(localDialBeanH.getDialName());
        baseWatchFaceBean.setWfNameEn(localDialBeanH.getDialName());
        baseWatchFaceBean.setCurrentStyleIndex(i);
        baseWatchFaceBean.setPreviewUrls(localDialBeanH.getStyleImgList());
        eliVar.onSuccess(baseWatchFaceBean);
    }
}
