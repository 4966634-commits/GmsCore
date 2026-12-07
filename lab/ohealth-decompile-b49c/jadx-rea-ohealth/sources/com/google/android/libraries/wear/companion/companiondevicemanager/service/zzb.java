package com.google.android.libraries.wear.companion.companiondevicemanager.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzb implements ServiceConnection {
    private com.google.android.libraries.wear.companion.proxy.service.zzb zza;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName className, IBinder binder) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(binder, "binder");
        String[] strArr = zzc.zzd;
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 21 + String.valueOf(binder).length() + 1);
            sb.append("onServiceConnected(");
            sb.append(className);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(binder);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zza = (com.google.android.libraries.wear.companion.proxy.service.zzb) binder;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName className) {
        Intrinsics.checkNotNullParameter(className, "className");
        String[] strArr = zzc.zzd;
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 23);
            sb.append("onServiceDisconnected(");
            sb.append(className);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zza = null;
    }
}
