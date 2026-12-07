package com.coloros.platformalarmclock;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.coloros.alarmclock.IClockAidlInterface;
import com.coloros.alarmclock.IClockUpdateAidlInterface;
import com.oplus.aiunit.vision.voe;

/* loaded from: classes9.dex */
public class PlatformClockManager {

    @SuppressLint({"StaticFieldLeak"})
    public static PlatformClockManager h = new PlatformClockManager();
    public IClockAidlInterface a;
    public voe b;
    public PlatformClockInfo c;
    public Context d;
    public Handler e = new a(Looper.getMainLooper());
    public ServiceConnection f = new b();
    public IClockUpdateAidlInterface g = new c();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "handleMessage");
            PlatformClockManager platformClockManager2 = PlatformClockManager.this;
            if (platformClockManager2.b == null) {
                platformClockManager2.f(platformClockManager2.d);
                return;
            }
            Log.i("PlatformClockManager", "handleMessage msg.what = " + message.what);
            if (message.what == 1) {
                Bundle data = message.getData();
                if (data != null) {
                    PlatformClockInfo platformClockInfo = (PlatformClockInfo) data.getParcelable("key_for_handler_alarm_ring");
                    if (platformClockInfo == null) {
                        Log.e("PlatformClockManager", "handleMessage  clockInfo is null ");
                        return;
                    }
                    Log.i("PlatformClockManager", "handleMessage PlatformClockInfo = " + platformClockInfo.toString());
                    PlatformClockManager platformClockManager3 = PlatformClockManager.this;
                    platformClockManager3.c = platformClockInfo;
                    platformClockManager3.b.alarmClockRing(platformClockInfo);
                    return;
                }
                return;
            }
            Bundle data2 = message.getData();
            if (data2 == null) {
                Log.e("PlatformClockManager", "handleMessage  bundle is null ");
                return;
            }
            long j = data2.getLong("key_for_handler_alarm_id");
            Log.i("PlatformClockManager", "handleMessage alarmId = " + j);
            int i = message.what;
            if (i == 2) {
                PlatformClockManager.this.b.snoozeClock(j);
            } else if (i == 4) {
                PlatformClockManager.this.b.dismissClock(j);
            }
            PlatformClockManager.this.j();
        }
    }

    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "onServiceConnected");
            PlatformClockManager.this.a = IClockAidlInterface.Stub.asInterface(iBinder);
            PlatformClockManager platformClockManager2 = PlatformClockManager.this;
            IClockAidlInterface iClockAidlInterface = platformClockManager2.a;
            if (iClockAidlInterface != null) {
                try {
                    iClockAidlInterface.registerListener(platformClockManager2.g);
                    PlatformClockManager.this.a.bindAlarmClock();
                } catch (RemoteException e) {
                    PlatformClockManager platformClockManager3 = PlatformClockManager.h;
                    Log.e("PlatformClockManager", "onServiceConnected e.getMessage = " + e.getMessage());
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "onServiceDisconnected");
            PlatformClockManager.this.j();
        }
    }

    public class c extends IClockUpdateAidlInterface.Stub {
        public c() {
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void alarmClockRing(PlatformClockInfo platformClockInfo) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "alarmClockRing clockInfo = " + platformClockInfo.toString());
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_for_handler_alarm_ring", platformClockInfo);
            message.what = 1;
            message.setData(bundle);
            PlatformClockManager.this.e.sendMessage(message);
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void dismissClock(long j) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "dismissClock scheduleId = " + j);
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putLong("key_for_handler_alarm_id", j);
            message.what = 4;
            message.setData(bundle);
            PlatformClockManager.this.e.sendMessage(message);
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public String getChannelName() {
            Context context = PlatformClockManager.this.d;
            if (context == null) {
                PlatformClockManager platformClockManager = PlatformClockManager.h;
                Log.e("PlatformClockManager", "getChannelName  mContext != null ");
                return null;
            }
            String packageName = context.getApplicationContext().getPackageName();
            PlatformClockManager platformClockManager2 = PlatformClockManager.h;
            Log.i("PlatformClockManager", "getChannelName  channelName : " + packageName);
            return packageName;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public boolean getListenerIsNull() {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            StringBuilder sb = new StringBuilder();
            sb.append("getListenerIsNull = ");
            sb.append(PlatformClockManager.this.b == null);
            Log.e("PlatformClockManager", sb.toString());
            return PlatformClockManager.this.b == null;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public boolean isBindAlarmClock() {
            return true;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void onDataChanged(int i, int i2, long j) {
            try {
                voe voeVar = PlatformClockManager.this.b;
                if (voeVar != null) {
                    voeVar.onDataChanged(i, i2, j);
                }
            } catch (Exception e) {
                PlatformClockManager platformClockManager = PlatformClockManager.h;
                Log.e("PlatformClockManager", "onDataChanged error:" + e);
            }
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void snoozeClock(long j) {
            PlatformClockManager platformClockManager = PlatformClockManager.h;
            Log.i("PlatformClockManager", "snoozeClock scheduleId = " + j);
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putLong("key_for_handler_alarm_id", j);
            message.what = 2;
            message.setData(bundle);
            PlatformClockManager.this.e.sendMessage(message);
        }
    }

    public static PlatformClockManager e() {
        return h;
    }

    public final PlatformClockInfo a() {
        Log.i("PlatformClockManager", "getCurrentPlatformClockInfo getCurrentPlatformClockInfo ");
        try {
            IClockAidlInterface iClockAidlInterface = this.a;
            if (iClockAidlInterface == null) {
                Log.e("PlatformClockManager", "getCurrentPlatformClockInfo mIClockAidlInterface is null");
                return null;
            }
            PlatformClockInfo currentAlarm = iClockAidlInterface.getCurrentAlarm();
            Log.i("PlatformClockManager", "getCurrentPlatformClockInfo mIClockAidlInterface " + currentAlarm);
            return currentAlarm;
        } catch (RemoteException e) {
            Log.e("PlatformClockManager", "getCurrentPlatformClockInfo RemoteException : " + e.getMessage());
            return null;
        }
    }

    public final void b() {
        Intent intent = new Intent("com.coloros.alarmclock.service.unbind_services");
        intent.putExtra("extra_channel_name", this.d.getApplicationContext().getPackageName());
        intent.setFlags(32);
        intent.addFlags(268435456);
        intent.setComponent(new ComponentName(this.d, "com.coloros.alarmclock.alarmclock.AlarmReceiver"));
        this.d.sendBroadcast(intent, "oppo.permission.OPPO_COMPONENT_SAFE");
    }

    public boolean c(Context context) throws PackageManager.NameNotFoundException {
        Handler handler = this.e;
        Context contextCreatePackageContext = null;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        boolean zBindService = false;
        if (context != null) {
            this.d = context;
            Log.i("PlatformClockManager", "bind");
            try {
                Intent intent = new Intent();
                intent.setAction("com.coloros.alarmclock.service.PlatformUtilsClockServices");
                try {
                    contextCreatePackageContext = context.createPackageContext("com.coloros.alarmclock", 7);
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("", "get com.coloros.alarmclockContext Exception");
                }
                intent.setPackage(contextCreatePackageContext == null ? "com.oneplus.deskclock" : "com.coloros.alarmclock");
                zBindService = context.bindService(intent, this.f, 1);
                Log.i("PlatformClockManager", "bind  isBindSuccess = " + zBindService);
                voe voeVar = this.b;
                if (voeVar != null) {
                    voeVar.a(zBindService);
                    if (zBindService && this.c == null) {
                        Log.i("PlatformClockManager", "bind isBindSuccess = true  , mPlatformClockInfo == null ");
                        this.c = a();
                    }
                } else {
                    Log.e("PlatformClockManager", "bind  mPlatformClockListener is null ");
                }
            } catch (Exception e) {
                Log.e("PlatformClockManager", "bind bind : " + e.getMessage());
            }
        }
        return zBindService;
    }

    public void d() {
        try {
            if (this.a == null) {
                Log.e("PlatformClockManager", "dismissClock mIClockAidlInterface is null");
                return;
            }
            PlatformClockInfo platformClockInfo = this.c;
            Log.i("PlatformClockManager", "isDismissClockSuccess = " + this.a.dismissClock(platformClockInfo != null ? platformClockInfo.getScheduleId() : -1L));
        } catch (RemoteException e) {
            Log.e("PlatformClockManager", "dismissClock RemoteException : " + e.getMessage());
        }
    }

    public void f(Context context) {
        if (context != null) {
            Log.i("PlatformClockManager", "rebindAlarmClock package:" + context.getPackageName());
            Intent intent = new Intent("com.coloros.alarmclock.service.rebind_clock_services");
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent, "com.coloros.alarmclock.permission.ACCESS_CLOCK_RECEIVER_PLATFORM");
        }
    }

    public void g(Context context) {
        if (context != null) {
            this.d = context;
        }
    }

    public void h(voe voeVar) throws PackageManager.NameNotFoundException {
        Log.i("PlatformClockManager", "setPlatformClockListener");
        this.b = voeVar;
        Context context = this.d;
        if (context != null) {
            c(context);
        }
    }

    public void i() {
        long scheduleId;
        Log.i("PlatformClockManager", "snoozeAlarm snoozeAlarm ");
        try {
            if (this.a == null) {
                Log.e("PlatformClockManager", "snoozeAlarm mIClockAidlInterface is null");
                return;
            }
            PlatformClockInfo platformClockInfo = this.c;
            if (platformClockInfo != null) {
                scheduleId = platformClockInfo.getScheduleId();
            } else {
                Log.i("PlatformClockManager", "snoozeAlarm  mPlatformClockInfo is null");
                scheduleId = -1;
            }
            Log.i("PlatformClockManager", "snoozeAlarm  mPlatformClockInfo is scheduleId = " + scheduleId);
            Log.i("PlatformClockManager", "snoozeAlarm isSnoozeClockSuccess = " + this.a.snoozeClock(scheduleId));
        } catch (RemoteException e) {
            Log.e("PlatformClockManager", "snoozeAlarm RemoteException : " + e.getMessage());
        }
    }

    public void j() {
        Log.i("PlatformClockManager", "unbindAlarmClock  unbindAlarmClock");
        IClockAidlInterface iClockAidlInterface = this.a;
        if (iClockAidlInterface != null) {
            try {
                iClockAidlInterface.unbindAlarmClock();
                this.a = null;
            } catch (RemoteException e) {
                Log.e("PlatformClockManager", "unbindAlarmClock RemoteException : " + e.getMessage());
            }
        }
        try {
            if (this.d != null) {
                b();
                this.d.unbindService(this.f);
            }
        } catch (Exception e2) {
            Log.e("PlatformClockManager", "unbindService error:" + e2);
        }
        if (this.b != null) {
            this.b = null;
        }
        if (this.c != null) {
            this.c = null;
        }
    }
}
