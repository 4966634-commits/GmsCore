package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.heytap.health.watch.colorconnect.event.ColorConnectAnnotation;
import com.heytap.health.watch.colorconnect.event.ColorConnectEventController;
import com.heytap.health.watch.colorconnect.event.ThreadMode;
import com.heytap.health.watch.watchface.business.main.bean.ResourceResultBean;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class hyo {
    public int a;
    public int b;
    public int c;
    public String d;
    public String e;
    public Handler f;
    public y30 g;
    public List<ResourceResultBean> h;
    public List<c> i;
    public io.reactivex.rxjava3.disposables.a j;
    public Runnable k;

    public class a extends s6 {
        public a(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hyo.this.r();
            if (i == -3) {
                hyo.this.n(4);
            } else if (i == -4) {
                hyo.this.n(3);
            } else {
                hyo.this.n(2);
            }
        }
    }

    public static class b {
        public static final hyo a = new hyo();
    }

    public interface c {
        void a(int i);

        void onStatus(int i);

        void onSuccess(List<WatchFaceBean> list);
    }

    public static hyo i() {
        return b.a;
    }

    public void addLoadStatusListener(c cVar) {
        if (this.i.contains(cVar)) {
            return;
        }
        this.i.add(cVar);
    }

    public final void d() {
        if (this.k == null) {
            this.k = new Runnable() { // from class: com.oplus.aiunit.vision.gyo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.l();
                }
            };
        }
        this.f.postDelayed(this.k, 10000L);
    }

    public void e(String str) {
        if (str != null) {
            f2b.c("WatchFaceResSyncManager", "[connectMac] --> connectMacAddress=" + str);
            hvo.b(str);
            this.e = hto.k().q();
        }
    }

    public void f(String str, c cVar) {
        e(str);
        addLoadStatusListener(cVar);
    }

    @NotNull
    public final List<WatchFaceBean> g(Proto.WatchFaceMessage watchFaceMessage) {
        List<WatchFaceBean> listA = ce7.a(watchFaceMessage);
        if (listA != null) {
            List<WatchFaceBean> listP = hto.k().p();
            listP.clear();
            listP.addAll(listA);
        }
        return listA;
    }

    public final void h(Proto.WatchFaceMessage watchFaceMessage) {
        yxo.e().d(watchFaceMessage.getBody().getStatusSync().getPreviewImagesList());
    }

    public final int j(String str, Proto.WatchFace watchFace) {
        if (watchFace.getPositionIndex() > -1 && !TextUtils.isEmpty(watchFace.getWatchFaceKey())) {
            return 1;
        }
        if (TextUtils.isEmpty(str) || watchFace.getPositionIndex() == -1) {
            return watchFace.getPositionIndex() == -1 ? 3 : 0;
        }
        return 2;
    }

    public final boolean k(String str) {
        String str2 = this.d;
        if (str2 == null) {
            this.d = str;
            return false;
        }
        if (TextUtils.equals(str, str2)) {
            if (this.c != 1) {
                return false;
            }
            o(1);
            f2b.c("WatchFaceResSyncManager", "[startSync] --> had start sync and return");
            return true;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null && !aVar.isDisposed()) {
            this.j.dispose();
        }
        s(str);
        return false;
    }

    public final /* synthetic */ void l() {
        n(5);
    }

    public final synchronized void m(Proto.WatchFaceMessage watchFaceMessage) {
        f2b.c("WatchFaceResSyncManager", "[loadResources] --> loadResources start ");
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null && !aVar.isDisposed()) {
            this.j.dispose();
        }
        if (watchFaceMessage == null) {
            return;
        }
        y30 y30Var = this.g;
        if (y30Var != null) {
            y30Var.f(watchFaceMessage);
        }
        h(watchFaceMessage);
        List<WatchFaceBean> listG = g(watchFaceMessage);
        v(watchFaceMessage);
        r();
        p(listG);
    }

    public final void n(int i) {
        Iterator<c> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(i);
        }
    }

    public final void o(int i) {
        Iterator<c> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onStatus(i);
        }
        this.c = i;
    }

    @ColorConnectAnnotation(thread = ThreadMode.MAIN_THREAD)
    public void onColorConnectEvent(Proto.WatchFaceMessage watchFaceMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("[onColorConnectEvent] --> CommandId :");
        sb.append((watchFaceMessage == null || watchFaceMessage.getHeader() == null) ? AbstractJsonLexerKt.NULL : Integer.valueOf(watchFaceMessage.getHeader().getCommandId()));
        f2b.c("WatchFaceResSyncManager", sb.toString());
        if (watchFaceMessage == null) {
            return;
        }
        if (watchFaceMessage.getHeader().getCommandId() == 3) {
            m(watchFaceMessage);
        } else if (watchFaceMessage.getHeader().getCommandId() == 4) {
            q(watchFaceMessage);
        }
    }

    public final void p(List<WatchFaceBean> list) {
        Iterator<c> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().onSuccess(list);
        }
    }

    public synchronized void q(Proto.WatchFaceMessage watchFaceMessage) {
        try {
            List<WatchFaceBean> listP = hto.k().p();
            Proto.WatchFacesActionEvent actionEvent = watchFaceMessage.getBody().getActionEvent();
            String present = actionEvent.getPresent();
            Proto.WatchFace watchFace = actionEvent.getWatchFace();
            int iJ = j(present, watchFace);
            f2b.c("WatchFaceResSyncManager", "From watch watchFaceBean present= " + actionEvent.getPresent() + " EventMode " + iJ + " WatchFaceKey= " + watchFace.getWatchFaceKey() + " PositionIndex= " + watchFace.getPositionIndex() + " StyleIndex " + watchFace.getStyleIndex());
            if (iJ == 1) {
                t(listP, watchFace);
            } else if (iJ == 2) {
                u(listP, present);
            }
            cxe.e().h();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void r() {
        Runnable runnable = this.k;
        if (runnable != null) {
            this.f.removeCallbacks(runnable);
            this.k = null;
        }
    }

    public void removeLoadStatusListener(c cVar) {
        if (this.i.contains(cVar)) {
            this.i.remove(cVar);
        }
    }

    public final void s(String str) {
        this.e = hto.k().q();
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = str;
        this.h.clear();
    }

    public final void t(List<WatchFaceBean> list, Proto.WatchFace watchFace) {
        String watchFaceKey = watchFace.getWatchFaceKey();
        if (TextUtils.equals(watchFaceKey, hto.k().h())) {
            for (int i = 0; i < list.size(); i++) {
                WatchFaceBean watchFaceBean = list.get(i);
                ComponentName componentNameB = cvo.b(watchFaceKey);
                if (componentNameB != null && TextUtils.equals(componentNameB.getPackageName(), watchFaceBean.getPackageName()) && TextUtils.equals(componentNameB.getClassName(), watchFaceBean.getServiceName())) {
                    watchFaceBean.setCurrentStyleIndex(watchFace.getStyleIndex());
                    f2b.c("WatchFaceResSyncManager", "[setAlbumWatchFaceStyle] --> styleIndex = " + watchFace.getStyleIndex());
                    return;
                }
            }
        }
    }

    public final void u(List<WatchFaceBean> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            WatchFaceBean watchFaceBean = list.get(i);
            watchFaceBean.setCurrent(false);
            if (!TextUtils.isEmpty(str) && str.equals(watchFaceBean.getWfUnique())) {
                f2b.c("WatchFaceResSyncManager", "[setWatchFaceCurrent] --> setCurrent " + watchFaceBean.getWfUnique());
                watchFaceBean.setCurrent(true);
            }
        }
    }

    public final void v(Proto.WatchFaceMessage watchFaceMessage) {
        hto htoVarK = hto.k();
        Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
        if (TextUtils.isEmpty(statusSync.getPresent())) {
            return;
        }
        htoVarK.y(statusSync.getAlbumKey());
        htoVarK.A(statusSync.getOutfitsKey());
        htoVarK.C(statusSync.getMaxCount());
        htoVarK.F(statusSync.getScreenWidth());
        htoVarK.E(statusSync.getScreenHeight());
        htoVarK.z(statusSync.getModel());
        htoVarK.B(statusSync.getSkuCode());
        htoVarK.D(statusSync.getWatchFaceVersion());
        cxe.e().h();
    }

    public void w() {
        if (k(hvo.a())) {
            return;
        }
        Proto.WatchFacesStatusSync.Builder builderNewBuilder = Proto.WatchFacesStatusSync.newBuilder();
        builderNewBuilder.setAiResMd5(hto.k().d());
        builderNewBuilder.addAllPreviewImages(yxo.e().f());
        d();
        Proto.WatchFaceMessage watchFaceMessageC = rvo.c(2, Proto.MessageBody.newBuilder().setStatusSync(builderNewBuilder.build()).build());
        e6c.b().i(watchFaceMessageC, new a(watchFaceMessageC));
    }

    public hyo() {
        this.c = 0;
        this.f = new Handler(Looper.getMainLooper());
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.g = new y30();
        ColorConnectEventController.getInstance().register(this);
    }
}
