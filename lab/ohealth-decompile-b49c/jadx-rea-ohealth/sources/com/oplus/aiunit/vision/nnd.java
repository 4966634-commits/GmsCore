package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class nnd extends e41 {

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
        public final /* synthetic */ vki c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar, boolean z) {
            super(watchFaceMessage);
            this.c = vkiVar;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            this.c.onSuccess(Boolean.TRUE);
            g7l.a(-1, 4);
            fxe.c().f();
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            if (this.d) {
                frf.a(i);
            }
            this.c.onError(new Throwable("changeAlbumStyle onSendFail()"));
        }
    }

    public nnd(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.e41
    public void d(final int i, eli<Boolean> eliVar, final boolean z) {
        final String albumWfUnique = this.e.getAlbumWfUnique();
        final List<BaseWatchFaceBean> listF = rnp.j().f();
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.lnd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.n(listF, albumWfUnique, i, z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    @Override // com.oplus.aiunit.vision.e41
    public void f(final List<String> list, final boolean z, final bed<String> bedVar, final boolean z2) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.knd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.o(z, list, bedVar, z2, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    @Override // com.oplus.aiunit.vision.e41
    public void g(eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.mnd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.p(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    @Override // com.oplus.aiunit.vision.e41
    public void h(final boolean z, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.jnd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.q(z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final /* synthetic */ void n(List list, String str, int i, boolean z, vki vkiVar) throws Throwable {
        Iterator it = list.iterator();
        boolean z2 = false;
        int positionIndex = 0;
        while (it.hasNext()) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) it.next();
            if (TextUtils.equals(str, baseWatchFaceBean.getWfUnique())) {
                positionIndex = baseWatchFaceBean.getPositionIndex();
                baseWatchFaceBean.setCurrentStyleIndex(i);
                baseWatchFaceBean.setCurrent(true);
                z2 = true;
            } else {
                baseWatchFaceBean.setCurrent(false);
            }
            if (!z2 && baseWatchFaceBean.getPositionIndex() > positionIndex) {
                positionIndex = baseWatchFaceBean.getPositionIndex();
            }
        }
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        Proto.WatchFace.Builder builderNewBuilder2 = Proto.WatchFace.newBuilder();
        builderNewBuilder2.setWatchFaceKey(str);
        if (z2) {
            builderNewBuilder2.setPositionIndex(positionIndex);
            builderNewBuilder2.setStyleIndex(i);
        } else {
            int i2 = positionIndex + 1;
            builderNewBuilder2.setPositionIndex(i2);
            builderNewBuilder2.setStyleIndex(i);
            ComponentName componentNameB = bvo.b(str);
            bzg bzgVar = this.c;
            Objects.requireNonNull(componentNameB);
            WatchFaceBean watchFaceBeanA = bzgVar.a(componentNameB.getPackageName(), componentNameB.getClassName(), i2, i);
            if (watchFaceBeanA == null) {
                vkiVar.onError(new Throwable("album watch face not installed"));
                return;
            }
            watchFaceBeanA.setCurrent(true);
            watchFaceBeanA.setPositionIndex(i2);
            watchFaceBeanA.setCurrentStyleIndex(i);
            list.add(watchFaceBeanA);
        }
        builderNewBuilder.setPresent(str);
        builderNewBuilder.setWatchFace(builderNewBuilder2.build());
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new d(watchFaceMessageC, vkiVar, z));
    }

    public final /* synthetic */ void o(boolean z, List list, bed bedVar, boolean z2, vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.CUSTOM_ALBUM);
        builderNewBuilder.setIsSelectAll(z);
        if (list != null) {
            builderNewBuilder.addAllImageNames(list);
        }
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new a(watchFaceMessageC, bedVar, z2));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void p(vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.MEMORY_ALBUM);
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new b(watchFaceMessageC, vkiVar));
    }

    public final /* synthetic */ void q(boolean z, vki vkiVar) throws Throwable {
        Proto.AlbumEvent.Builder builderNewBuilder = Proto.AlbumEvent.newBuilder();
        builderNewBuilder.setEventType(3);
        builderNewBuilder.setCurrentAlbum(z ? ConfigHolder.CUSTOM_ALBUM : ConfigHolder.MEMORY_ALBUM);
        builderNewBuilder.setWatchfaceKey(this.e.getAlbumWfUnique());
        Proto.WatchFaceMessage watchFaceMessageC = qvo.c(5, Proto.MessageBody.newBuilder().setAlbumEvent(builderNewBuilder.build()).build());
        f6c.b().i(watchFaceMessageC, new c(watchFaceMessageC, vkiVar));
    }
}
