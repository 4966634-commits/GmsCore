package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.media3.session.MediaSessionService;
import com.heytap.databaseengine.option.DataSyncOption;

/* loaded from: classes8.dex */
public class p4m {
    public static String b;
    public static final Object c = new Object();
    public final Context a;

    public static class a {

        @SuppressLint({"StaticFieldLeak"})
        public static final p4m a = new p4m();
    }

    public static p4m c() {
        return a.a;
    }

    public static boolean f(DataSyncOption dataSyncOption, String str) {
        if (str == null || str.contains("com.")) {
            wm4.d("SyncFriendDataControl", "id invalid, can not sync");
            return false;
        }
        if (fhm.a(dataSyncOption.getSyncDataType())) {
            return true;
        }
        wm4.d("SyncFriendDataControl", "paraCheck error syncType type is " + dataSyncOption.getSyncDataType());
        return false;
    }

    public final void a(DataSyncOption dataSyncOption) {
        wm4.c("SyncFriendDataControl", "startSync hiSyncOption = " + dataSyncOption);
        if (dataSyncOption == null) {
            wm4.d("SyncFriendDataControl", "dataSyncOption is null");
            return;
        }
        String ssoid = dataSyncOption.getSsoid();
        b = ssoid;
        if (!f(dataSyncOption, ssoid)) {
            wm4.d("SyncFriendDataControl", "doSync para check fail!");
            return;
        }
        if (!e()) {
            wm4.d("SyncFriendDataControl", "if can sync not!");
        } else if (dataSyncOption.getEarliestVersion() >= b(b)) {
            wm4.c("SyncFriendDataControl", "synCloud() start");
            new p25(b, dataSyncOption).h();
            i(b);
            h(b, dataSyncOption.getEarliestVersion());
        }
    }

    public long b(String str) {
        return q42.spData.R("SYNC_FRIEND_DATA", "earliestVersion_" + str, 0L);
    }

    public final long d(String str) {
        return q42.spData.R("SYNC_FRIEND_DATA", "lastSyncBeginTime_" + str, 0L);
    }

    public final boolean e() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getApplicationContext().getSystemService("connectivity");
        try {
            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        } catch (Exception e) {
            wm4.b("SyncFriendDataControl", "ifCanSync not! get networkCapabilities e = " + e.getMessage());
            networkCapabilities = null;
        }
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            wm4.d("SyncFriendDataControl", "ifCanSync not! no networkConnected");
            return false;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - d(b));
        if (jAbs > MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS) {
            return true;
        }
        wm4.d("SyncFriendDataControl", "sync too quick, intervalTime is " + jAbs);
        return false;
    }

    public final String g() {
        String strF = q42.common.f();
        wm4.c("SyncFriendDataControl", "querySyncState, value is: " + strF);
        return strF;
    }

    public final void h(String str, long j) {
        q42.spData.K("SYNC_FRIEND_DATA", "earliestVersion_" + str, j);
    }

    public final void i(String str) {
        q42.spData.K("SYNC_FRIEND_DATA", "lastSyncBeginTime_" + str, System.currentTimeMillis());
    }

    public void j(DataSyncOption dataSyncOption) {
        wm4.a("SyncFriendDataControl", "startSyncData() synCloud!");
        if ("0".equals(g())) {
            wm4.c("SyncFriendDataControl", "sync switch is close, end!");
            return;
        }
        synchronized (c) {
            a(dataSyncOption);
        }
    }

    public p4m() {
        this.a = q42.common.c();
    }
}
