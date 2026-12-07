package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.android.libraries.wear.companion.invisibleactivity.impl.InvisibleActivity;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.watchpair.PairStateControl;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.heytap.health.watchpair.setting.ui.WearosFailActivity;
import com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectActivity;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncActivity;
import com.oplus.aiunit.vision.a1p;
import com.oplus.aiunit.vision.tq5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class h1p extends jc1 {
    public static volatile h1p o;
    public mz0 m;
    public volatile boolean n;

    public class a extends yb1<List<UserDeviceInfo>> {
        public final /* synthetic */ String i;
        public final /* synthetic */ BaseActivity j;

        public a(String str, BaseActivity baseActivity) {
            this.i = str;
            this.j = baseActivity;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            gp4.a("WatchOOBEOperator", "onFailure");
            h1p.this.x(this.j, this.i);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<UserDeviceInfo> list) {
            if (list != null && !list.isEmpty()) {
                Iterator<UserDeviceInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (this.i.equals(it.next().getDeviceUniqueId())) {
                        h1p.this.C(this.j, this.i);
                        return;
                    }
                }
            }
            gp4.a("WatchOOBEOperator", " check current watch not binded under this user");
        }
    }

    public class b extends yv0<List<UserDeviceInfo>> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<UserDeviceInfo> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            gp4.b("WatchOOBEOperator", "dbDeviceInfos size:" + list.size());
            Iterator<UserDeviceInfo> it = list.iterator();
            while (it.hasNext()) {
                if (this.i.equals(it.next().getDeviceUniqueId())) {
                    gp4.a("WatchOOBEOperator", " start send binded status to watch");
                    h1p.this.m.o();
                    return;
                }
            }
        }
    }

    public class c implements a1p.d {
        public final /* synthetic */ BaseActivity a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public class a implements syg<Drawable> {
            public final /* synthetic */ String i;

            public a(String str) {
                this.i = str;
            }

            @Override // com.oplus.aiunit.vision.syg
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean e(@NonNull Drawable drawable, @NonNull Object obj, @Nullable ikm<Drawable> ikmVar, @NonNull DataSource dataSource, boolean z) {
                gp4.d("WatchOOBEOperator", "ImageShowUtil preload() onResourceReady");
                c cVar = c.this;
                h1p.this.y(cVar.b, cVar.a);
                DeviceIdManager.a.j(c.this.c, this.i);
                return false;
            }

            @Override // com.oplus.aiunit.vision.syg
            public boolean b(@Nullable GlideException glideException, Object obj, @NonNull ikm<Drawable> ikmVar, boolean z) {
                gp4.d("WatchOOBEOperator", "ImageShowUtil preload() onLoadFailed");
                c cVar = c.this;
                h1p.this.y(cVar.b, cVar.a);
                return false;
            }
        }

        public c(BaseActivity baseActivity, int i, String str) {
            this.a = baseActivity;
            this.b = i;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.a1p.d
        public void a() {
            h1p.this.y(this.b, this.a);
        }

        @Override // com.oplus.aiunit.vision.a1p.d
        public void onSuccess(String str) {
            hnh.l().B("picture_id", str);
            gp4.d("WatchOOBEOperator", "ImageShowUtil preload()");
            m3a.b(this.a, str, 3000, new a(str));
        }
    }

    public h1p(mz0 mz0Var) {
        this.m = mz0Var;
    }

    public static /* synthetic */ List r(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    public static h1p z(mz0 mz0Var) {
        if (o == null) {
            synchronized (h1p.class) {
                try {
                    if (o == null) {
                        o = new h1p(mz0Var);
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public final void A(Activity activity, String str) {
        if (activity instanceof WearosFailActivity) {
            gp4.d("WatchOOBEOperator", "stackTopActivity is WearosFailActivity,filter");
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) WearosFailActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("device_address", str);
        activity.startActivity(intent);
        bt.j().g(WearosSyncActivity.class);
    }

    public final void C(BaseActivity baseActivity, String str) {
        gp4.a("WatchOOBEOperator", " start send binded status to watch");
        g5d.k(baseActivity, str, 11);
        this.m.o();
    }

    @Override // com.oplus.aiunit.vision.mt9
    public void a(final BaseActivity baseActivity, int i, String str, int i2, int i3) {
        if (g5d.g(str, i)) {
            Activity activityL = bt.j().l();
            boolean z = activityL != null && ConnectErrorActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName());
            gp4.d("WatchOOBEOperator", " receive message from watch，status = " + i + " oobeState = " + i3 + " oobeFrom=" + i2 + " stackTopActivity = " + activityL);
            boolean z2 = (activityL instanceof wjd) || (activityL instanceof InvisibleActivity);
            if ((activityL instanceof WearosConnectActivity) && ((WearosConnectActivity) activityL).getIsTimeout()) {
                gp4.d("WatchOOBEOperator", "in wearos connect and timeout");
                return;
            }
            if (z2 && i3 == 1) {
                A(activityL, str);
                return;
            }
            if (!z2 && i2 == 1) {
                if (i < 18 || i >= 60) {
                    return;
                }
                p(baseActivity, str);
                return;
            }
            boolean zI = i();
            if (10 < i && 60 > i && zI) {
                if (z) {
                    g(i, baseActivity, str);
                    return;
                } else {
                    g5d.k(baseActivity, str, 11);
                    n(baseActivity, 11, str);
                    return;
                }
            }
            if (10 == i && zI) {
                final String currentConnectId = lo4.managerApi.getCurrentConnectId();
                baseActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.f1p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.B(currentConnectId, baseActivity);
                    }
                });
            } else if (i == 0 && zI) {
                gp4.d("WatchOOBEOperator", " onOobeStateNotifyL, current status is 0 , oobeState == OOBE_OUTED");
                mz0.h().q(p1f.e());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jc1
    public void g(int i, BaseActivity baseActivity, String str) {
        if (this.n) {
            gp4.d("WatchOOBEOperator", "enterOOBE | last enterOOBE unfinished");
            return;
        }
        this.n = true;
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            gp4.d("WatchOOBEOperator", "enterOOBE | connectedList is empty");
            y(i, baseActivity);
        } else if (TextUtils.isEmpty(hnh.l().t("picture_id"))) {
            gp4.a("WatchOOBEOperator", "enterOOBE | imageUrl is empty, getDeviceImageUrl");
            new a1p().c(currentConnectId, new c(baseActivity, i, str));
        } else {
            gp4.d("WatchOOBEOperator", "enterOOBE | imageUrl is not empty, start activity");
            y(i, baseActivity);
        }
    }

    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final void B(String str, BaseActivity baseActivity) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        tp5.a().k(baseActivity, new a(str, baseActivity));
    }

    public final void x(BaseActivity baseActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            gp4.b("WatchOOBEOperator", "checkBindedFromDatabase, mac is null");
        } else {
            ((wdd) DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.g1p
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return h1p.r((z2h) obj);
                }
            }).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(baseActivity, Lifecycle.Event.ON_DESTROY)))).subscribe(new b(str));
        }
    }

    public final void y(int i, Context context) {
        gp4.d("WatchOOBEOperator", " enterOOBE, status = " + i);
        String strP = lo4.managerApi.p(tq5.a.c);
        String strC = w56.c(strP);
        g5d.h(context, strP);
        g5d.i(context, strC);
        PairStateControl pairStateControl = (PairStateControl) u1.c().a("/watch/pair/PairStateControl").navigation();
        Intent intentE = g5d.e(strP, strC);
        intentE.putExtra("OOBE_STATUS", i);
        pairStateControl.D1(context, intentE);
        this.n = false;
    }
}
