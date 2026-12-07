package com.heytap.health.watch.contactsync;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.heytap.health.base.base.BaseService;
import com.oplus.aiunit.vision.ewe;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.q44;

/* loaded from: classes2.dex */
public class ContactSyncService extends BaseService {
    public HandlerThread i;
    public a j;
    public c k = new c();

    public class a extends Handler {
        public final SparseIntArray a;

        public a(Looper looper) {
            super(looper);
            this.a = new SparseIntArray(3);
        }

        public final boolean a(int i) {
            return com.heytap.health.watch.contactsync.a.w(i);
        }

        public final boolean b(int i) {
            return com.heytap.health.watch.contactsync.a.y(i);
        }

        public final boolean c(int i) {
            return com.heytap.health.watch.contactsync.a.x(i);
        }

        public void d(int i, String str, byte[] bArr) {
            sendMessage(obtainMessage(i, b.b(str, bArr)));
        }

        public void e(int i, int i2, String str, long j, int i3) {
            if (j <= 0 || this.a.get(i3) != i) {
                if (j > 0) {
                    this.a.put(i3, i);
                }
                sendMessageDelayed(obtainMessage(i, b.a(str, i2, i3)), j);
            }
        }

        @Override // android.os.Handler
        @SuppressLint({"CheckResult"})
        public void handleMessage(Message message) {
            super.handleMessage(message);
            b bVar = (b) message.obj;
            ContactSyncService contactSyncService = ContactSyncService.this;
            int i = message.what;
            int i2 = bVar.d;
            if (i == 1) {
                if (b(i2)) {
                    ewe.c(contactSyncService, bVar.a).G(bVar.b);
                }
                if (c(i2)) {
                    ewe.b(contactSyncService, bVar.a).G(bVar.b);
                }
                if (a(i2)) {
                    ewe.a(contactSyncService, bVar.a).G(bVar.b);
                }
            } else if (i == 2) {
                ewe.c(contactSyncService, bVar.a).H(bVar.c);
            } else if (i == 3) {
                ewe.b(contactSyncService, bVar.a).H(bVar.c);
            } else if (i == 4) {
                ewe.a(contactSyncService, bVar.a).H(bVar.c);
            } else if (i == 100) {
                if (b(i2)) {
                    ewe.c(contactSyncService, bVar.a).p().clear();
                }
                if (c(i2)) {
                    ewe.b(contactSyncService, bVar.a).p().clear();
                }
                if (a(i2)) {
                    ewe.a(contactSyncService, bVar.a).p().clear();
                }
            }
            this.a.delete(i2);
        }
    }

    public class c extends Binder {
        public c() {
        }

        public ContactSyncService a() {
            return ContactSyncService.this;
        }
    }

    public static Intent c(Context context, String str, String str2, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            q44.b("ContactSyncService", "getStartActionIntent: macAddress isEmpty", new Throwable());
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) ContactSyncService.class);
        intent.putExtra("extra_sync_action", str2);
        intent.putExtra("extra_sync_node_id", str);
        intent.putExtra("extra_sync_reason", i);
        intent.putExtra("extra_sync_handle", i2);
        return intent;
    }

    public static Intent d(Context context, String str, String str2, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            q44.b("ContactSyncService", "getStartResultActionIntent: macAddress isEmpty", new Throwable());
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) ContactSyncService.class);
        intent.putExtra("extra_sync_action", str2);
        intent.putExtra("extra_sync_node_id", str);
        intent.putExtra("extra_sync_data", bArr);
        return intent;
    }

    public final long b(int i) {
        return i == 2 ? 5000L : 0L;
    }

    public void e(Intent intent) {
        if (intent == null) {
            q44.d("ContactSyncService", "intent is null", new Object[0]);
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("extra_sync_action");
            q44.d("ContactSyncService", "handleAction(), action = %s", stringExtra);
            String strH = oea.h(intent, "extra_sync_node_id");
            int iE = oea.e(intent, "extra_sync_reason", 0);
            byte[] bArrD = oea.d(intent, "extra_sync_data");
            int iE2 = oea.e(intent, "extra_sync_handle", 14);
            if ("com.heytap.health.watch.contactsync.action.ACTION_FULL_CHECK".equals(stringExtra)) {
                this.j.e(1, iE, strH, b(iE), iE2);
                return;
            }
            if ("com.heytap.health.watch.contactsync.action.ACTION_CONTACTS_RESULT".equals(stringExtra)) {
                this.j.d(2, strH, bArrD);
                return;
            }
            if ("com.heytap.health.watch.contactsync.action.ACTION_CALLS_RESULT".equals(stringExtra)) {
                this.j.d(3, strH, bArrD);
            } else if ("com.heytap.health.watch.contactsync.action.ACTION_BLOCKED_RESULT".equals(stringExtra)) {
                this.j.d(4, strH, bArrD);
            } else if ("com.heytap.health.watch.contactsync.action.ACTION_CLEAR_DEVICE_DATA".equals(stringExtra)) {
                this.j.e(100, iE, strH, b(iE), iE2);
            }
        } catch (Exception e) {
            f2b.v("ContactSyncService", "handleAction: get extra error " + e);
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        q44.d("ContactSyncService", "onBind() called with: intent = [" + intent + "]", new Object[0]);
        e(intent);
        return this.k;
    }

    @Override // android.app.Service
    public void onCreate() {
        q44.d("ContactSyncService", "onCreate()", new Object[0]);
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("ContactSyncServiceHandler");
        this.i = handlerThread;
        handlerThread.start();
        this.j = new a(this.i.getLooper());
    }

    @Override // android.app.Service
    public void onDestroy() {
        q44.d("ContactSyncService", "onDestroy()", new Object[0]);
        super.onDestroy();
        this.i.quit();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        q44.d("ContactSyncService", "onRebind() called with: intent = [" + intent + "]", new Object[0]);
        e(intent);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        q44.d("ContactSyncService", "onUnbind() called with: intent = [" + intent + "]", new Object[0]);
        return super.onUnbind(intent);
    }

    public static final class b {
        public String a;
        public int b;
        public byte[] c;
        public int d;

        public b(String str, byte[] bArr) {
            this.d = 14;
            this.a = str;
            this.c = bArr;
        }

        public static b a(String str, int i, int i2) {
            return new b(str, i, i2);
        }

        public static b b(String str, byte[] bArr) {
            return new b(str, bArr);
        }

        public b(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.d = i2;
        }
    }
}
