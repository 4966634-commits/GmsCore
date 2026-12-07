package com.heytap.health.telecom;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nie;
import com.oplus.aiunit.vision.ys3;

/* loaded from: classes11.dex */
public class PhoneTelecomService extends Service {
    public static Messenger j;

    @SuppressLint({"HandlerLeak"})
    public Messenger i = new Messenger(new a());

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PhoneTelecomService.j = message.replyTo;
            Bundle data = message.getData();
            if (message.what != 1) {
                return;
            }
            int i = data.getInt("event_id");
            String string = data.getString("call_number");
            String string2 = data.getString("call_id");
            int i2 = data.getInt("call_subId");
            int i3 = data.getInt("disconnectCause");
            boolean z = data.getBoolean("mute_state");
            f2b.o("TelHealth.PhoneTelecomService", "mPhoneTelecomMessageReceiver.handleMessage() called with: eventId = [" + i + "], callId = [" + string2 + "], callSubId = [" + i2 + "], callDisconnectCause = [" + i3 + "], mute = [" + z + "]");
            if (i3 == 1) {
                f2b.o("TelHealth.PhoneTelecomService", "callDisconnectCause is ERROR, skip");
            } else {
                nie.d(PhoneTelecomService.this).h(ys3.b(i), string, i2, i3, z);
            }
        }
    }

    public static void b(Message message) throws RemoteException {
        try {
            Messenger messenger = j;
            if (messenger != null) {
                messenger.send(message);
            } else {
                f2b.g("TelHealth.PhoneTelecomService", "phoneTelecomMessageSender() is null");
            }
        } catch (RemoteException e) {
            f2b.g("TelHealth.PhoneTelecomService", "phoneTelecomMessageSender() " + e.getMessage());
        }
    }

    public final void c(Bundle bundle) throws RemoteException {
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        messageObtain.what = 2;
        b(messageObtain);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        int intExtra = -1;
        try {
            intExtra = intent.getIntExtra("version", -1);
        } catch (Exception e) {
            f2b.g("TelHealth.PhoneTelecomService", "onBind() " + e.getMessage());
        }
        f2b.o("TelHealth.PhoneTelecomService", "onBind() called with: intent = [" + intent + "], protocolVer = [" + intExtra + "]");
        return this.i.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f2b.o("TelHealth.PhoneTelecomService", "onStartCommand() called with: intent = [" + intent + "], flags = [" + i + "], startId = [" + i2 + "]");
        if (intent == null) {
            return 2;
        }
        try {
            c(intent.getBundleExtra("extra_data_bundle"));
            return 2;
        } catch (Exception e) {
            f2b.g("TelHealth.PhoneTelecomService", "onStartCommand() " + e.getMessage());
            return 2;
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        f2b.o("TelHealth.PhoneTelecomService", "onUnbind() called with: intent = [" + intent + "]");
        return super.onUnbind(intent);
    }
}
