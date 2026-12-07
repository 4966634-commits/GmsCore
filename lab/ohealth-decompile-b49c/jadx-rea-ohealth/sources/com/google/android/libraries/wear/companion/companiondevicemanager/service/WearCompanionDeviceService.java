package com.google.android.libraries.wear.companion.companiondevicemanager.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.companion.CompanionDeviceService;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzbyb;
import com.google.android.gms.internal.wear_companion.zzctd;
import com.google.android.gms.internal.wear_companion.zzctu;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtu;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\u000b\u0010\nJ/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u001c\u001a\u00020\u00042\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083.¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u0012\u0004\b\u001e\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010 ¨\u0006\""}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/service/WearCompanionDeviceService;", "Landroid/companion/CompanionDeviceService;", "<init>", "()V", "", "onCreate", "onDestroy", "", "rawAddress", "onDeviceAppeared", "(Ljava/lang/String;)V", "onDeviceDisappeared", "Ljava/io/FileDescriptor;", "fd", "Ljava/io/PrintWriter;", "writer", "", "args", "dump", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/service/ProxyBinding;", "proxyBinding", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/presence/CompanionDevicePresenceController;", "controller", "initialize$java_com_google_android_libraries_wear_companion_companiondevicemanager_service_service", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/google/android/libraries/wear/companion/companiondevicemanager/service/ProxyBinding;Lcom/google/android/libraries/wear/companion/companiondevicemanager/presence/CompanionDevicePresenceController;)V", "initialize", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDispatcher$annotations", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/service/ProxyBinding;", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/presence/CompanionDevicePresenceController;", "Companion", "java.com.google.android.libraries.wear.companion.companiondevicemanager.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"UseRequiresApi"})
@TargetApi(31)
/* loaded from: classes4.dex */
public class WearCompanionDeviceService extends CompanionDeviceService {
    private static final zzd zza = new zzd(null);
    private static final String[] zze = zzbni.zza(zzctd.zza(), "[CDS]v6.1.9-eap01:".concat(String.valueOf(zzdtv.zza.zza())));
    private CoroutineDispatcher zzb;
    private zzc zzc;
    private zzctu zzd;

    @Override // android.app.Service
    public final void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        String[] strArr = zze;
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
        zzbnc zzbncVar = new zzbnc(writer, null, 0, 100, 6, null);
        zzbncVar.println("========== WearCompanionDeviceService ==========");
        zzdtu.zza(zzbncVar);
        zzctu zzctuVar = this.zzd;
        if (zzctuVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            zzctuVar = null;
        }
        zzctuVar.zza(zzbncVar);
    }

    @Override // android.app.Service
    @SuppressLint({"RestrictedApi"})
    public final void onCreate() {
        zzdss zzdssVar;
        String[] strArr = zze;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("onCreate", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        super.onCreate();
        zzi zziVar = new zzi();
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzi.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(zziVar);
        CoroutineDispatcher dispatcher = zziVar.zza;
        zzc zzcVar = null;
        if (dispatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backgroundDispatcher");
            dispatcher = null;
        }
        zzc proxyBinding = new zzc(this);
        zzctu controller = zziVar.zzb;
        if (controller == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenceController");
            controller = null;
        }
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(proxyBinding, "proxyBinding");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.zzb = dispatcher;
        this.zzc = proxyBinding;
        this.zzd = controller;
        if (controller == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            controller = null;
        }
        controller.zzd("CDS::onCreate");
        zzc zzcVar2 = this.zzc;
        if (zzcVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxyBinding");
        } else {
            zzcVar = zzcVar2;
        }
        zzcVar.zza();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        String[] strArr = zze;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("onDestroy", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        super.onDestroy();
        zzctu zzctuVar = this.zzd;
        zzc zzcVar = null;
        if (zzctuVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
            zzctuVar = null;
        }
        zzctuVar.zzd("CDS::onDestroy");
        zzc zzcVar2 = this.zzc;
        if (zzcVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxyBinding");
        } else {
            zzcVar = zzcVar2;
        }
        zzcVar.zzb();
    }

    @Deprecated(message = "Newer APIs introduced in SDK 33")
    public final void onDeviceAppeared(String rawAddress) {
        Intrinsics.checkNotNullParameter(rawAddress, "rawAddress");
        zzctu zzctuVar = null;
        try {
            zzbyb zzbybVarZza = zzbyb.zza.zza(rawAddress);
            CoroutineDispatcher coroutineDispatcher = this.zzb;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
                coroutineDispatcher = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zze(this, zzbybVarZza, null), 3, null);
        } catch (IllegalArgumentException e) {
            zzctu zzctuVar2 = this.zzd;
            if (zzctuVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controller");
            } else {
                zzctuVar = zzctuVar2;
            }
            zzctuVar.zzd("CDS::Bad address appeared: ".concat(String.valueOf(rawAddress)));
            String[] strArr = zze;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("onDeviceAppeared: CDM provided invalid bluetooth address!", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
        }
    }

    @Deprecated(message = "Newer APIs introduced in SDK 33")
    public final void onDeviceDisappeared(String rawAddress) {
        Intrinsics.checkNotNullParameter(rawAddress, "rawAddress");
        zzctu zzctuVar = null;
        try {
            zzbyb zzbybVarZza = zzbyb.zza.zza(rawAddress);
            String[] strArr = zze;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(zzbybVarZza.toString().length() + 21);
                zzbybVarZza.toString();
                for (String str : StringsKt.chunked("onDeviceDisappeared: ".concat(zzbybVarZza.toString()), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            CoroutineDispatcher coroutineDispatcher = this.zzb;
            if (coroutineDispatcher == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
                coroutineDispatcher = null;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineDispatcher), null, null, new zzf(this, zzbybVarZza, null), 3, null);
        } catch (IllegalArgumentException e) {
            zzctu zzctuVar2 = this.zzd;
            if (zzctuVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controller");
            } else {
                zzctuVar = zzctuVar2;
            }
            zzctuVar.zzd("CDS::Bad address disappeared: ".concat(String.valueOf(rawAddress)));
            String[] strArr2 = zze;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("onDeviceAppeared: CDM provided invalid bluetooth address!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString(), e);
                }
            }
        }
    }
}
