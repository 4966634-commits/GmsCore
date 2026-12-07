package com.heytap.log.brd;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.zbn;

/* loaded from: classes2.dex */
public class KitBrdcast extends BroadcastReceiver {

    public class a implements Runnable {
        public final /* synthetic */ Intent i;
        public final /* synthetic */ Context j;

        public a(Intent intent, Context context) {
            this.i = intent;
            this.j = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = this.i;
                if (intent != null) {
                    String action = intent.getAction();
                    if (TextUtils.isEmpty(action)) {
                        return;
                    }
                    if (!KitBrdcast.this.b()) {
                        Log.d("HLog_KitBrdcast", "Kitcast onReceive can not deal this action : " + action);
                        return;
                    }
                    Log.d("HLog_KitBrdcast", "Kitcast can deal this action : " + action + " pkg : " + this.j.getPackageName());
                    if (action.equals("com.heytap.log.brd.action.SYNC_HLOG_TASK")) {
                        String stringExtra = this.i.getStringExtra("taskconfig");
                        if (TextUtils.isEmpty(stringExtra)) {
                            return;
                        }
                        rla.n(stringExtra);
                        return;
                    }
                    if (action.equalsIgnoreCase("com.heytap.log.brd.action.HLOG_FLUSH")) {
                        String stringExtra2 = this.i.getStringExtra(DataCollection.BUSINESS);
                        if (TextUtils.isEmpty(stringExtra2)) {
                            return;
                        }
                        com.heytap.log.a aVarS = rla.r().s(stringExtra2);
                        if (aVarS != null) {
                            aVarS.k(false);
                        }
                        sla.a(stringExtra2);
                        return;
                    }
                    if (action.equalsIgnoreCase("com.heytap.log.brd.action.HLOG_STRATEGY")) {
                        String stringExtra3 = this.i.getStringExtra("kitconfig");
                        if (TextUtils.isEmpty(stringExtra3)) {
                            return;
                        }
                        rla.m(stringExtra3);
                        rla.r().q();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean b() {
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.d("HLog_KitBrdcast", "KitBrdcast onReceive ... ");
        zbn.a(new a(intent, context));
    }
}
