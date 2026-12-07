package com.heytap.wsport.service;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.common.C;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.devicemanager.api.WatchMainService;
import com.heytap.health.main.MainActivity;
import com.heytap.wsport.courier.StaminaParmCourier;
import com.heytap.wsport.service.OperatorService;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fjm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.z5o;
import com.oppo.sportwithwatch.R;

/* loaded from: classes7.dex */
public class OperatorService extends Service {
    public Messenger i;
    public boolean j = false;
    public boolean k = false;
    public Observer<Integer> l = new Observer() { // from class: com.oplus.aiunit.vision.dnd
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws RemoteException {
            this.i.o((Integer) obj);
        }
    };

    @SuppressLint({"HandlerLeak"})
    public Messenger m = new Messenger(new a());
    public b n;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        @SuppressLint({"CheckResult"})
        public void handleMessage(@NonNull Message message) {
            try {
                OperatorService.this.i = message.replyTo;
                fjm.a("OperatorService", " Messenger  ===== handleMessage ===== ", Integer.valueOf(message.what), message.replyTo);
                int i = message.what;
                if (i == 3) {
                    OperatorService.this.q(message);
                } else {
                    if (i != 4) {
                        return;
                    }
                    OperatorService.this.n(message);
                }
            } catch (Exception e) {
                fjm.a("OperatorService", " Messenger  ===== handleMessage error ===== ", e.getMessage());
            }
        }
    }

    public class b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Resources.NotFoundException {
            String action = intent.getAction();
            fjm.a("SportNotifyBroadcastReceiver ->action", action, " -> mNotifyGPSing: " + OperatorService.this.k);
            if ("local_broad_stop_sport".equals(action)) {
                OperatorService.this.j = false;
            } else if (!"local_broad_start_sport".equals(action)) {
                return;
            } else {
                OperatorService.this.j = true;
            }
            if (OperatorService.this.k) {
                if (OperatorService.this.j) {
                    fjm.a("手机开始运动 需要移除GPS辅助定位通知 ");
                    OperatorService.this.m();
                } else {
                    fjm.a("运动结束 需要显示GPS辅助定位通知 ");
                    OperatorService.this.r();
                }
            }
        }

        public b() {
        }
    }

    public static /* synthetic */ void a(Bundle bundle, Message message, Messenger messenger, Object obj) {
        bundle.putString("INTENT_EXTRA", obj.toString());
        message.setData(bundle);
        fjm.a("OperatorService", "  ===== getWatchDeviceId succeed =>>>>  ", messenger);
    }

    public static /* synthetic */ void c(Messenger messenger, Message message) throws RemoteException {
        fjm.a("OperatorService", "  ===== getWatchDeviceId complete =>>>>  ", messenger);
        if (messenger != null) {
            messenger.send(message);
        }
    }

    public static /* synthetic */ void d(Messenger messenger, Message message, Throwable th) throws RemoteException {
        fjm.f(th);
        fjm.a("OperatorService", "  ===== getWatchDeviceId error =>>>>  ", messenger);
        if (messenger != null) {
            messenger.send(message);
        }
    }

    public static boolean p() {
        return (xim.B() || xim.G() || xim.E() || xim.C() || xim.L() || xim.J()) && Build.VERSION.SDK_INT >= 32 && ((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new z5o())).booleanValue();
    }

    public final void m() {
        f2b.b("deleteNotificationChannel ");
        stopForeground(true);
        stopSelf();
    }

    public final void n(@NonNull Message message) throws Resources.NotFoundException {
        boolean z = message.getData().getBoolean("INTENT_EXTRA");
        this.k = z;
        fjm.a("OperatorService", "  ===== 前台GPS辅助通知 =>>>>  ", Boolean.valueOf(z));
        if (!this.k) {
            fjm.a("OperatorService", "  ===== 关闭辅助通知 =>>>>  ");
            m();
        } else if (this.j) {
            fjm.a("OperatorService", "  ===== 前台GPS辅助通知 不显示 因为有运动中的前台通知/常驻通知=>>>>  ");
        } else {
            fjm.a("OperatorService", "  ===== 前台GPS辅助通知 显示  没有运动中的前台通知=>>>>  ");
            r();
        }
    }

    public final /* synthetic */ void o(Integer num) throws RemoteException {
        if (this.i == null) {
            fjm.a("OperatorService", " ===== watchFitnessDataUpdateWatcher().observeForever error ===== mClientMsg is null");
            return;
        }
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putInt("INTENT_EXTRA", num.intValue());
            messageObtain.setData(bundle);
            fjm.a("OperatorService", " ===== watchFitnessDataUpdateWatcher().observeForever ===== ", num, this.i);
            this.i.send(messageObtain);
        } catch (RemoteException e) {
            fjm.a("OperatorService", " ===== watchFitnessDataUpdateWatcher().observeForever error ===== ", e.getMessage());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        fjm.a("OperatorService", " OperatorService onBind >>>> ");
        return this.m.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        fjm.a("OperatorService", " OperatorService onCreate >>>> ");
        if (xim.E()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("local_broad_start_sport");
            intentFilter.addAction("local_broad_stop_sport");
            this.n = new b();
            LocalBroadcastManager.getInstance(jf8.a()).registerReceiver(this.n, intentFilter);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m();
        f2b.o("OperatorService", " OperatorService onDestory xxxx ");
        if (xim.K()) {
            LocalBroadcastManager.getInstance(jf8.a()).unregisterReceiver(this.n);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("INTENT_COURIER");
            if (TextUtils.isEmpty(stringExtra)) {
                return 2;
            }
            f2b.o("OperatorService", " 通过服务 调用 协议方法 同步数据 -->" + stringExtra);
            if ("StaminaParmCourier".equals(stringExtra)) {
                StaminaParmCourier.b((StaminaParmCourier.a) nk8.a(intent.getStringExtra("INTENT_EXTRA"), StaminaParmCourier.a.class));
            }
        }
        return 2;
    }

    @SuppressLint({"CheckResult"})
    public final void q(@NonNull Message message) {
        final Messenger messenger = message.replyTo;
        fjm.a("OperatorService", "  ===== getWatchDeviceId =>>>>  ", messenger);
        final Message messageObtain = Message.obtain();
        final Bundle bundle = new Bundle();
        messageObtain.what = 3;
        StaminaParmCourier.a().B0(new a04() { // from class: com.oplus.aiunit.vision.end
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                OperatorService.a(bundle, messageObtain, messenger, obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.fnd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws RemoteException {
                OperatorService.d(messenger, messageObtain, (Throwable) obj);
            }
        }, new qr() { // from class: com.oplus.aiunit.vision.gnd
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws RemoteException {
                OperatorService.c(messenger, messageObtain);
            }
        });
    }

    public final void r() throws Resources.NotFoundException {
        if (s()) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) jf8.a().getSystemService("notification");
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("WS_GPS_ID", "WS_GPS_HELPER", 4);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "WS_GPS_ID");
        String string = jf8.a().getResources().getString(R.string.ws_notify_gps_detail);
        String string2 = jf8.a().getResources().getString(R.string.ws_notify_gps_title_new);
        int i = BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Context contextA = jf8.a();
        Intent launchIntentForPackage = contextA.getPackageManager().getLaunchIntentForPackage(contextA.getPackageName());
        try {
            WatchMainService watchMainService = MainActivity.u;
            launchIntentForPackage = new Intent(contextA, (Class<?>) MainActivity.class);
        } catch (ClassNotFoundException e) {
            f2b.f("homeIntent > " + e.getMessage());
        }
        builder.setContentIntent(PendingIntent.getActivity(contextA, 100, launchIntentForPackage, i));
        builder.setOngoing(true).setAutoCancel(false).setContentText(string2).setContentTitle(string).setChannelId("WS_GPS_ID").setWhen(System.currentTimeMillis()).setSmallIcon(R$mipmap.icon_notifycation).setVisibility(1).setPriority(64);
        Notification notificationBuild = builder.build();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(-1308768698, notificationBuild, 8);
        } else {
            startForeground(-1308768698, notificationBuild);
        }
    }

    public final boolean s() {
        return !p();
    }
}
