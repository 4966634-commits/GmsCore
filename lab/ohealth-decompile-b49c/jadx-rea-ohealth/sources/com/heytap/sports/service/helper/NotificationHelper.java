package com.heytap.sports.service.helper;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.os.BuildCompat;
import androidx.lifecycle.Observer;
import androidx.media3.common.C;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.api.DeviceInfoApi;
import com.heytap.health.devicemanager.api.DeviceInformationService;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.main.MainActivity;
import com.heytap.sports.R$string;
import com.heytap.sports.service.BgConnect;
import com.heytap.sports.service.helper.NotificationHelper;
import com.heytap.wsport.service.OperatorService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xs9;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class NotificationHelper implements Observer<String>, up4.b {
    public final String i;
    public NotificationCompat.Builder j;
    public Notification k;
    public Context l;
    public boolean m;
    public String n;
    public NotificationManager o;
    public int p;
    public boolean q;
    public boolean r;
    public Observer<Integer> s;

    public class a implements xs9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void G1(String str) {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void M5() {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            NotificationHelper.this.r = true;
            f2b.g("NotificationHelper", "onLoginSuccess  -> ");
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void onLogout() {
            f2b.g("NotificationHelper", "onLogout  -> ");
            NotificationHelper.this.r = false;
            NotificationHelper.this.q = false;
            NotificationHelper.this.u();
        }
    }

    public static class b {
        public static NotificationHelper a = new NotificationHelper();
    }

    public static /* synthetic */ String c(uv5 uv5Var) {
        UserDeviceInfo deviceInfo = uv5Var.getDeviceInfo();
        String name = deviceInfo != null ? deviceInfo.getName() : "";
        return TextUtils.isEmpty(name) ? uv5Var.i7("") : name;
    }

    public static NotificationHelper k() {
        return b.a;
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NonNull Node node, @NonNull mvc mvcVar) {
        if (mvcVar == mvc.e.e) {
            s(node);
            return;
        }
        if (mvcVar == mvc.f.e) {
            t(node);
        } else if (mvcVar == mvc.j.e) {
            f2b.o("NotificationHelper", "UnBond");
            u();
        }
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
        arraySet.add(mvc.e.e);
        arraySet.add(mvc.f.e);
        arraySet.add(mvc.j.e);
    }

    public void i() {
        lo4.devicePrimary.nodeApi.b(this);
    }

    public NotificationHelper j(Context context) {
        this.l = context;
        ((DeviceInformationService) u1.c().g(DeviceInformationService.class)).x2().observeForever(this);
        l();
        return this;
    }

    public final void l() {
        f2b.c("NotificationHelper", "initNotification: >>> " + this.j);
        if (!ml0.i()) {
            f2b.g("NotificationHelper", "app is in background  -> " + this.q);
            return;
        }
        if (!this.q) {
            f2b.g("NotificationHelper", "app is not visible to user  -> " + this.q);
            return;
        }
        if (!this.r) {
            f2b.g("NotificationHelper", "app is login  -> " + this.r);
            return;
        }
        if (this.l == null) {
            f2b.g("NotificationHelper", "initNotification: mContext == null");
            return;
        }
        if (q()) {
            f2b.o("NotificationHelper", "notShowNotification");
            return;
        }
        if (this.m) {
            this.o = (NotificationManager) this.l.getSystemService("notification");
            NotificationChannel notificationChannel = new NotificationChannel("com.heytap.sportplugin", this.i, 4);
            notificationChannel.enableLights(false);
            notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
            notificationChannel.setShowBadge(true);
            notificationChannel.enableVibration(false);
            notificationChannel.setVibrationPattern(new long[]{0});
            notificationChannel.setSound(null, null);
            notificationChannel.setLockscreenVisibility(1);
            NotificationManager notificationManager = this.o;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this.l);
            this.j = builder;
            builder.setPriority(4);
            this.j.setAutoCancel(false).setSmallIcon(R$mipmap.icon_notifycation).setPriority(1);
            this.j.setTicker(this.l.getString(R$string.sports_app_name));
            this.j.setOnlyAlertOnce(true);
            int i = BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE;
            Intent launchIntentForPackage = this.l.getPackageManager().getLaunchIntentForPackage(this.l.getPackageName());
            try {
                Context context = this.l;
                WatchMainService watchMainService = MainActivity.u;
                launchIntentForPackage = new Intent(context, (Class<?>) MainActivity.class);
            } catch (ClassNotFoundException e) {
                f2b.f("homeIntent > " + e.getMessage());
            }
            this.j.setContentIntent(PendingIntent.getActivity(this.l, 100, launchIntentForPackage, i));
            this.j.setOngoing(true);
            this.j.setChannelId("com.heytap.sportplugin");
            this.k = this.j.setWhen(System.currentTimeMillis()).build();
            f2b.o("NotificationHelper", "initNotification -> startForeground");
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    ((Service) this.l).startForeground(R$string.sports_app_name, this.k, 256);
                } else {
                    ((Service) this.l).startForeground(R$string.sports_app_name, this.k);
                }
                BgConnect.c(this.l, com.heytap.health.sport.R$string.sports_app_name, this.k);
            } catch (Exception e2) {
                f2b.g("NotificationHelper", "startForeground error,message is " + e2.getMessage());
            }
            v();
        }
    }

    public final /* synthetic */ void m(Integer num) {
        this.p = num.intValue();
        if (num.intValue() != -1) {
            f2b.o("NotificationHelper", "initNotification : electric change -> " + num);
            v();
        }
    }

    public final /* synthetic */ void n() {
        if (this.r) {
            f2b.o("NotificationHelper", "onPeerConnected-> ");
            v();
        }
    }

    public final /* synthetic */ void o() {
        if (this.r) {
            f2b.o("NotificationHelper", "onPeerDisconnected-> ");
            this.p = -1;
            v();
        }
    }

    public final /* synthetic */ void p(String str) {
        this.n = ((DeviceInfoApi) u1.c().a("/devicesetting/DeviceInfoApiImpl").navigation()).a4(str);
        String str2 = (String) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.jyc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationHelper.c((uv5) obj);
            }
        });
        this.j.setAutoCancel(false).setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(str2).setContentText(this.n);
        this.j.setOngoing(true);
        this.j.setPriority(4);
        f2b.o("NotificationHelper", "showNotificationDevice > " + str2 + " : " + this.n);
        Notification notificationBuild = this.j.setWhen(System.currentTimeMillis()).build();
        this.k = notificationBuild;
        NotificationManager notificationManager = this.o;
        if (notificationManager != null) {
            notificationManager.notify(R$string.sports_app_name, notificationBuild);
        } else {
            f2b.g("NotificationHelper", "showNotificationDevice error mNotificationManager is null");
        }
    }

    public final boolean q() {
        if (!TextUtils.isEmpty(lo4.managerApi.getCurrActiveMac())) {
            return OperatorService.p();
        }
        f2b.o("NotificationHelper", "DeviceTypeUtil.getBoundDeviceByMac return null ,not show notification");
        return true;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onChanged(String str) {
        f2b.o("NotificationHelper", "liveData onChanged s.length()-> " + str.length());
        f2b.c("NotificationHelper", "liveData onChanged -> " + str);
        boolean zIsEmpty = TextUtils.isEmpty(str);
        this.m = zIsEmpty ^ true;
        if (!zIsEmpty) {
            v();
        } else {
            f2b.o("NotificationHelper", "三方设备要切换到 不显示通知 -> ");
            u();
        }
    }

    public void s(Node node) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kyc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.n();
            }
        });
    }

    public void t(Node node) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lyc
            @Override // java.lang.Runnable
            public final void run() {
                this.i.o();
            }
        });
    }

    public final void u() {
        f2b.o("NotificationHelper", "hide notify ");
        if (this.j != null) {
            ((Service) this.l).stopForeground(true);
            this.j = null;
            BgConnect.d(this.l);
        }
    }

    public final void v() {
        final String currActiveMac = lo4.managerApi.getCurrActiveMac();
        if (TextUtils.isEmpty(currActiveMac) || q()) {
            u();
        } else if (this.j == null) {
            l();
        } else {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.hyc
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.p(currActiveMac);
                }
            });
        }
    }

    public void w() {
        f2b.o("NotificationHelper", "updateNotification === mHasDevicePaired:" + this.m);
        this.q = true;
        this.r = true;
        if (this.m) {
            v();
        }
    }

    private NotificationHelper() {
        this.p = -1;
        this.r = true;
        this.s = new Observer() { // from class: com.oplus.aiunit.vision.iyc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.m((Integer) obj);
            }
        };
        this.i = jf8.a().getString(com.heytap.health.base.R$string.lib_base_default_notification_name);
        bm.a().w(new a());
    }
}
