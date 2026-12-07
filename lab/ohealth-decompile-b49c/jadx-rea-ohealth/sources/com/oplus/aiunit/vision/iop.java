package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class iop {

    public class a extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "[sendDelMemoryAlbumWfMsgV1] success");
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendDelMemoryAlbumWfMsgV1] fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class b extends s6 {
        public final /* synthetic */ List e;
        public final /* synthetic */ add f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, List list, add addVar) {
            super(watchFaceMessage);
            this.e = list;
            this.f = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "[onSendSuccess] --> sync edit start:" + this.e);
            this.f.onNext(Boolean.TRUE);
            this.f.onComplete();
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[onSendFail] --> sync edit start:" + this.e);
            this.f.onError(new Throwable("onSendFail " + i));
        }
    }

    public class c extends s6 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ vki g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Proto.WatchFaceMessage watchFaceMessage, String str, boolean z, vki vkiVar) {
            super(watchFaceMessage);
            this.e = str;
            this.f = z;
            this.g = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "send success wfUnique=" + this.e + " isOn=" + this.f);
            this.g.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "send fail wfUnique=" + this.e + " isOn=" + this.f + " reason=" + i);
            vki vkiVar = this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("onSendFail ");
            sb.append(i);
            vkiVar.onError(new Throwable(sb.toString()));
        }
    }

    public class d extends s6 {
        public final /* synthetic */ add e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Proto.WatchFaceMessage watchFaceMessage, add addVar) {
            super(watchFaceMessage);
            this.e = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "[onSendSuccess] ");
            this.e.onComplete();
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[onSendFail] --> sync edit start: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
        }
    }

    public class e extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "[sendSwitchAutoPlayMsg] sendDelCreationWfMsg success");
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendSwitchAutoPlayMsg] fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class f extends s6 {
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;
        public final /* synthetic */ add g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Proto.WatchFaceMessage watchFaceMessage, String str, int i, add addVar) {
            super(watchFaceMessage);
            this.e = str;
            this.f = i;
            this.g = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "[sendMsgSetCurrentAndStyle] onSendSuccess uniqueId = " + this.e + " ,styleIndex = " + this.f);
            this.g.onNext(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendMsgSetCurrentAndStyle] onSendFail reason = " + i);
            this.g.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class g extends s6 {
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;
        public final /* synthetic */ add g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Proto.WatchFaceMessage watchFaceMessage, String str, int i, add addVar) {
            super(watchFaceMessage);
            this.e = str;
            this.f = i;
            this.g = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "[sendMsgSetCurrentAndStyle] onSendSuccess uniqueId = " + this.e + " ,styleIndex = " + this.f);
            this.g.onNext(Boolean.TRUE);
            this.g.onComplete();
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendMsgSetCurrentAndStyle] onSendFail reason = " + i);
            this.g.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class h extends s6 {
        public final /* synthetic */ add e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, Proto.WatchFaceMessage watchFaceMessage, add addVar) {
            super(i, watchFaceMessage);
            this.e = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "[sendSortWfMsg] --> sort success");
            this.e.onNext(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendSortWfMsg] fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class i extends s6 {
        public final /* synthetic */ add e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i, Proto.WatchFaceMessage watchFaceMessage, add addVar) {
            super(i, watchFaceMessage);
            this.e = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "[sendDelWfsMsg] --> delete success");
            this.e.onNext(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendSortWfMsg] fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class j extends s6 {
        public final /* synthetic */ add e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Proto.WatchFaceMessage watchFaceMessage, add addVar) {
            super(watchFaceMessage);
            this.e = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "sendDelCreationWfMsg success");
            this.e.onNext(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "sendDelCreationWfMsg fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class k extends s6 {
        public final /* synthetic */ String e;
        public final /* synthetic */ add f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Proto.WatchFaceMessage watchFaceMessage, String str, add addVar) {
            super(watchFaceMessage);
            this.e = str;
            this.f = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.d("WfMessageEventHelper", "[onSendSuccess] --> sync creation start:" + this.e);
            this.f.onNext(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[onSendFail] --> sync creation start:" + this.e);
            this.f.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public class l extends s6 {
        public final /* synthetic */ vki e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Proto.WatchFaceMessage watchFaceMessage, vki vkiVar) {
            super(watchFaceMessage);
            this.e = vkiVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfMessageEventHelper", "[sendDelCustomAlbumV1Msg] success");
            this.e.onSuccess(Boolean.TRUE);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfMessageEventHelper", "[sendDelCustomAlbumV1Msg] fail: " + i);
            this.e.onError(new Throwable("onSendFail " + i));
            grf.a(i);
        }
    }

    public static ocd<Boolean> A(final List<BaseWatchFaceBean> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wnp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.f(list, addVar);
            }
        });
    }

    public static ocd<Boolean> B(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.snp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.d(str, addVar);
            }
        });
    }

    public static ocd<Boolean> C(final List<String> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.aop
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.p(list, addVar);
            }
        });
    }

    public static ocd<Boolean> D() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.znp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.h(addVar);
            }
        });
    }

    public static lki<Boolean> E(final String str, final boolean z) {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.fop
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                iop.e(str, z, vkiVar);
            }
        });
    }

    public static /* synthetic */ void a(add addVar, Throwable th) {
        hnp.g("WfMessageEventHelper", "wf check failed " + th);
        iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_store_install_network_error_tips));
        addVar.onError(th);
    }

    public static /* synthetic */ void b(String str, List list, add addVar) {
        Proto.MessageEnhanceBody.Builder builderNewBuilder = Proto.MessageEnhanceBody.newBuilder();
        Proto.CreationStyleSync.Builder builderNewBuilder2 = Proto.CreationStyleSync.newBuilder();
        builderNewBuilder2.setEventType(1).setWfUnique(str).addAllStyleZips(list);
        builderNewBuilder.setStyleSyncMsg(builderNewBuilder2.build());
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(19, builderNewBuilder.build());
        e6c.b().i(watchFaceMessageB, new j(watchFaceMessageB, addVar));
    }

    public static /* synthetic */ void c(boolean z, int i2, vki vkiVar) {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(5);
        builderNewBuilder.setCurrentAlbum(z ? ConfigHolder.CUSTOM_ALBUM : ConfigHolder.MEMORY_ALBUM);
        builderNewBuilder.setTextColor(i2);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new e(watchFaceMessageB, vkiVar));
    }

    public static /* synthetic */ void d(String str, add addVar) {
        Proto.CreationStyleSync.Builder builderNewBuilder = Proto.CreationStyleSync.newBuilder();
        builderNewBuilder.setEventType(2);
        builderNewBuilder.setWfUnique(str);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(19, Proto.MessageEnhanceBody.newBuilder().setStyleSyncMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new k(watchFaceMessageB, str, addVar));
    }

    public static /* synthetic */ void e(String str, boolean z, vki vkiVar) {
        hnp.d("WfMessageEventHelper", "send enter wfUnique=" + str + " isOn=" + z + " commandId=30");
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(30, Proto.MessageEnhanceBody.newBuilder().setWristFreeScreenOnStatusSync(Proto.WristFreeScreenOnStatusSync.newBuilder().setWfUnique(str == null ? "" : str).setIsOn(z).build()).build());
        e6c.b().i(watchFaceMessageB, new c(watchFaceMessageB, str, z, vkiVar));
    }

    public static /* synthetic */ void f(List list, add addVar) {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(3);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) it.next();
            Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
            builderNewBuilder2.setWfUnique(baseWatchFaceBean.getWfUnique());
            builderNewBuilder2.setIsCurrent(baseWatchFaceBean.isCurrent());
            arrayList.add(builderNewBuilder2.build());
        }
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(4, builderNewBuilder3.build());
        e6c.b().i(watchFaceMessageB, new h(3, watchFaceMessageB, addVar));
    }

    public static /* synthetic */ void h(add addVar) {
        Proto.WidgetListSupportRequest.Builder builderNewBuilder = Proto.WidgetListSupportRequest.newBuilder();
        builderNewBuilder.setSlotId(0);
        builderNewBuilder.setWidgetMode(13);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(27, Proto.MessageEnhanceBody.newBuilder().setWidgetListSupportRequest(builderNewBuilder).build());
        e6c.b().i(watchFaceMessageB, new d(watchFaceMessageB, addVar));
    }

    public static /* synthetic */ void i(int i2, add addVar, Integer num) {
        if (i2 != num.intValue()) {
            hnp.g("WfMessageEventHelper", "sendSetCurrentAndStyleMsg query payStatus != realPay,payStatus  " + i2 + ",realPay " + num);
        }
        addVar.onNext(num);
        addVar.onComplete();
    }

    public static /* synthetic */ void l(vki vkiVar) {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.MEMORY_ALBUM);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new a(watchFaceMessageB, vkiVar));
    }

    public static /* synthetic */ void m(List list, add addVar) {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) list.get(i2);
            Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
            builderNewBuilder2.setWfUnique(baseWatchFaceBean.getWfUnique());
            arrayList.add(builderNewBuilder2.build());
        }
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(4, builderNewBuilder3.build());
        e6c.b().i(watchFaceMessageB, new i(10, watchFaceMessageB, addVar));
    }

    public static /* synthetic */ void n(String str, int i2, String str2, add addVar) {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
        builderNewBuilder2.setIsCurrent(true);
        builderNewBuilder2.setWfUnique(str);
        builderNewBuilder2.setStyleIndex(i2);
        if (!TextUtils.isEmpty(str2)) {
            builderNewBuilder2.setStyleUnique(str2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(4, builderNewBuilder3.build());
        e6c.b().i(watchFaceMessageB, new f(watchFaceMessageB, str, i2, addVar));
    }

    public static /* synthetic */ void o(boolean z, List list, vki vkiVar) {
        Proto.AlbumEventMessage.Builder builderNewBuilder = Proto.AlbumEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        builderNewBuilder.setCurrentAlbum(ConfigHolder.CUSTOM_ALBUM);
        builderNewBuilder.setIsAllSelect(z);
        if (list != null) {
            builderNewBuilder.addAllImageNames(list);
        }
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(5, Proto.MessageEnhanceBody.newBuilder().setAlbumEventMsg(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageB, new l(watchFaceMessageB, vkiVar));
    }

    public static /* synthetic */ void p(List list, add addVar) {
        Proto.WfEditConfigRequest.Builder builderNewBuilder = Proto.WfEditConfigRequest.newBuilder();
        builderNewBuilder.addAllWfUniqueList(list);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(23, Proto.MessageEnhanceBody.newBuilder().setEditConfigRequest(builderNewBuilder).build());
        e6c.b().i(watchFaceMessageB, new b(watchFaceMessageB, list, addVar));
    }

    public static lki<Boolean> q(final boolean z, final int i2) {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.gop
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                iop.c(z, i2, vkiVar);
            }
        });
    }

    public static void r(String str, int i2, String str2, String str3, add<Boolean> addVar, int i3) {
        Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
        builderNewBuilder.setEventType(1);
        Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
        builderNewBuilder2.setIsCurrent(true);
        builderNewBuilder2.setWfUnique(str);
        builderNewBuilder2.setStyleIndex(i2);
        if (!TextUtils.isEmpty(str2)) {
            builderNewBuilder2.setStyleUnique(str2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(builderNewBuilder2.build());
        builderNewBuilder.addAllOperateWf(arrayList);
        Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
        if (!TextUtils.isEmpty(str3)) {
            Proto.WfPayInfo.Builder builderNewBuilder4 = Proto.WfPayInfo.newBuilder();
            builderNewBuilder4.setPayStatus(bbe.a.a(str3, str, String.valueOf(i3)));
            builderNewBuilder3.setPayInfo(builderNewBuilder4.build());
        }
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(4, builderNewBuilder3.build());
        e6c.b().i(watchFaceMessageB, new g(watchFaceMessageB, str, i2, addVar));
    }

    public static ocd<Boolean> s(final String str, final List<String> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.vnp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.b(str, list, addVar);
            }
        });
    }

    public static lki<Boolean> t(final List<String> list, final boolean z) {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.eop
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                iop.o(z, list, vkiVar);
            }
        });
    }

    public static lki<Boolean> u() {
        return lki.f(new gli() { // from class: com.oplus.aiunit.vision.ynp
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) {
                iop.l(vkiVar);
            }
        });
    }

    public static ocd<Boolean> v(final List<BaseWatchFaceBean> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hop
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.m(list, addVar);
            }
        });
    }

    public static ocd<Boolean> w(String str, int i2) {
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            x71 x71VarJ = u51VarG.j();
            if (x71VarJ instanceof y4p) {
                hnp.a("WfMessageEventHelper", "WearOs2EventHelper " + x71VarJ);
                return ((y4p) x71VarJ).g(u51VarG, str);
            }
        }
        return x(str, i2, null);
    }

    public static ocd<Boolean> x(final String str, final int i2, final String str2) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dop
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.n(str, i2, str2, addVar);
            }
        });
    }

    public static ocd<Boolean> y(final String str, String str2, final String str3, final int i2, final String str4, final String str5, final int i3) {
        final u51 u51VarG = onp.l().g();
        return u51VarG == null ? ocd.K(new Throwable("set current and style failed. currentDataManager == null ")) : bc4.f(u51VarG, str, str2) ? z(str, i2, str4, str5, i3) : ocd.q(new odd() { // from class: com.oplus.aiunit.vision.bop
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                abe.a.a(u51VarG.p(), str, vlp.c(str3)).b(new a04() { // from class: com.oplus.aiunit.vision.tnp
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        iop.i(i, addVar, (Integer) obj);
                    }
                }, new a04() { // from class: com.oplus.aiunit.vision.unp
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        iop.a(addVar, (Throwable) obj);
                    }
                });
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.cop
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return iop.z(str, i2, str4, str5, ((Integer) obj).intValue());
            }
        });
    }

    public static ocd<Boolean> z(final String str, final int i2, final String str2, final String str3, final int i3) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.xnp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                iop.r(str, i2, str2, str3, addVar, i3);
            }
        });
    }
}
