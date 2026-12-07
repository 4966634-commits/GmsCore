package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
final class zzfcx implements Runnable {
    final /* synthetic */ Intent zza;
    final /* synthetic */ zzfdb zzb;

    public zzfcx(zzfdb zzfdbVar, Intent intent) {
        this.zzb = zzfdbVar;
        this.zza = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfdb zzfdbVar = this.zzb;
        PackageManager packageManager = zzfdbVar.zzb.getPackageManager();
        Intent intent = this.zza;
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        ArrayList arrayList = new ArrayList();
        if (listQueryBroadcastReceivers != null) {
            for (int i = 0; i < listQueryBroadcastReceivers.size(); i++) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(i).activityInfo;
                ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                arrayList.add(intent2);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzfdbVar.zzb.sendBroadcast((Intent) arrayList.get(i2));
        }
        zzfdbVar.zzb.sendBroadcast(intent);
        zzfdb.zzn(zzfdbVar, false);
    }
}
