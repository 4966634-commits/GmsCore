package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class b8h extends f41 {
    public AtomicBoolean e;

    public class a extends s6 {
        public final /* synthetic */ bed e;
        public final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, bed bedVar, boolean z) {
            super(watchFaceMessage);
            this.e = bedVar;
            this.f = z;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onNext("");
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            if (this.f) {
                grf.a(i);
            }
        }
    }

    public class b extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            this.e.onError(new Throwable("deleteMemoryAlbumFiles onError()"));
        }
    }

    public class c extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            grf.a(i);
            this.e.onError(new Throwable("replaceAlbumDir onSendFail()"));
        }
    }

    public b8h(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
        this.e = new AtomicBoolean();
    }

    @Override // com.oplus.aiunit.vision.f41
    public void d(final List<String> list, final boolean z, final bed<String> bedVar, final boolean z2) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.u7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.j(z, list, bedVar, z2, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).v();
    }

    @Override // com.oplus.aiunit.vision.f41
    public void e(eli eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.y7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.k(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public final /* synthetic */ void j(boolean z, List list, bed bedVar, boolean z2, vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.CUSTOM_ALBUM);
        builderNewBuilder.setIsAllSelect(z);
        if (list != null) {
            builderNewBuilder.addAllImageNames(list);
        }
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new a(watchFaceMessageB, bedVar, z2));
        vkiVar.onSuccess(Boolean.TRUE);
    }

    public final /* synthetic */ void k(vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.MEMORY_ALBUM);
        builderNewBuilder.setIsAllSelect(true);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new b(watchFaceMessageB, vkiVar));
    }

    public final /* synthetic */ void l(boolean z, vki vkiVar) throws Throwable {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(3);
        builderNewBuilder.setCurrentAlbum(z ? ConfigHolder.CUSTOM_ALBUM : ConfigHolder.MEMORY_ALBUM);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new c(watchFaceMessageB, vkiVar));
    }

    public void m(final boolean z, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.w7h
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.l(z, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }
}
