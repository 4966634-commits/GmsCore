package com.oplus.aiunit.vision;

import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;

/* loaded from: classes2.dex */
public class byd {

    public class a extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            this.e.onSuccess(Boolean.TRUE);
            ColorConnectEventController.getInstance().postEvent(null);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            grf.a(i);
            this.e.onError(new Throwable("set current watch face failed"));
        }
    }

    public static class b {
        public static final byd a = new byd();
    }

    public static byd b() {
        return b.a;
    }

    public final /* synthetic */ void c(WatchFaceBean watchFaceBean, vki vkiVar) throws Throwable {
        Proto.WatchFacesActionEvent.Builder builderNewBuilder = Proto.WatchFacesActionEvent.newBuilder();
        builderNewBuilder.setPresent(watchFaceBean.getWfUnique());
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(4, Proto.MessageBody.newBuilder().setActionEvent(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new a(watchFaceMessageC, vkiVar));
    }

    public void d(final WatchFaceBean watchFaceBean, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.ayd
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.c(watchFaceBean, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public byd() {
    }
}
