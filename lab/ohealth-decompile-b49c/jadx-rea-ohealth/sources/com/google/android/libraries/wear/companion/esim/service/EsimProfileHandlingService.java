package com.google.android.libraries.wear.companion.esim.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdgx;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002 !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/service/EsimProfileHandlingService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Ljava/io/FileDescriptor;", "fd", "Ljava/io/PrintWriter;", "writer", "", "", "args", "dump", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lcom/google/android/libraries/wear/companion/esim/service/EsimProfileHandlingServiceManager;", "profileHandlingServiceManager", "Lcom/google/android/libraries/wear/companion/esim/service/EsimProfileHandlingServiceManager;", "getProfileHandlingServiceManager", "()Lcom/google/android/libraries/wear/companion/esim/service/EsimProfileHandlingServiceManager;", "setProfileHandlingServiceManager", "(Lcom/google/android/libraries/wear/companion/esim/service/EsimProfileHandlingServiceManager;)V", "ServiceSubcomponent", "Companion", "java.com.google.android.libraries.wear.companion.esim.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EsimProfileHandlingService extends Service {
    public static final zza zza = new zza(null);
    private static final String[] zzc = zzbni.zza(zzdgx.zzc(), "[EsimProfileHandlingService]");
    public zzd zzb;

    @Override // android.app.Service
    public final void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        String[] strArr = zzc;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strJoinToString$default = ArraysKt.joinToString$default(args, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 6);
            sb.append("dump(");
            sb.append(strJoinToString$default);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzbnc zzbncVar = new zzbnc(writer, null, 0, 0, 14, null);
        zzdtu.zza(zzbncVar);
        zza().zza(zzbncVar);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        super.onCreate();
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(EsimProfileHandlingService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int flags, int startId) {
        zza().zzb();
        return super.onStartCommand(intent, flags, startId);
    }

    public final zzd zza() {
        zzd zzdVar = this.zzb;
        if (zzdVar != null) {
            return zzdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileHandlingServiceManager");
        return null;
    }
}
