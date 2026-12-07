package com.google.android.libraries.wear.companion.incomingcall.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.gms.internal.wear_companion.zzbmi;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J-\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u000e\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&H\u0014¢\u0006\u0002\u0010(R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/google/android/libraries/wear/companion/incomingcall/service/IncomingCallService;", "Landroid/app/Service;", "<init>", "()V", "controller", "Lcom/google/android/libraries/wear/companion/incomingcall/service/IncomingCallServiceController;", "getController", "()Lcom/google/android/libraries/wear/companion/incomingcall/service/IncomingCallServiceController;", "setController", "(Lcom/google/android/libraries/wear/companion/incomingcall/service/IncomingCallServiceController;)V", "mainCoroutineDispatcher", "Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "getMainCoroutineDispatcher", "()Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;", "setMainCoroutineDispatcher", "(Lcom/google/android/libraries/wear/common/coroutine/MainCoroutineDispatcher;)V", "settingsManager", "Lcom/google/android/libraries/wear/protogen/manager/SettingManager;", "getSettingsManager", "()Lcom/google/android/libraries/wear/protogen/manager/SettingManager;", "setSettingsManager", "(Lcom/google/android/libraries/wear/protogen/manager/SettingManager;)V", "onCreate", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "dump", "fd", "Ljava/io/FileDescriptor;", "writer", "Ljava/io/PrintWriter;", "args", "", "", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.incomingcall.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class IncomingCallService extends Service {
    public zzf zza;
    public zzbmi zzb;
    public a zzc;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzc(CoroutineScope coroutineScope, IncomingCallService incomingCallService, Intent intent, int i, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getValue(), Boolean.TRUE)) {
            String str = zzh.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it2 = StringsKt.chunked("SETTING_CALL_SYNC disabled", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str2 = zzh.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it3 = StringsKt.chunked("SETTING_CALL_SYNC enabled.", 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str2, it3.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzd(incomingCallService, intent, i, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        String str = zzh.zza;
        if (Log.isLoggable(str, 4)) {
            String strJoinToString$default = ArraysKt.joinToString$default(args, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 6);
            sb.append("dump(");
            sb.append(strJoinToString$default);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbnc zzbncVar = new zzbnc(writer, null, 0, 0, 14, null);
        zzdtu.zza(zzbncVar);
        if (this.zza != null) {
            zza().zza(zzbncVar);
        } else {
            zzbncVar.println("IncomingCallServiceController: null");
        }
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        super.onCreate();
        String str = zzh.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onCreate", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(IncomingCallService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int flags, final int startId) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzh.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(intent).length() + 33 + String.valueOf(flags).length() + 11 + String.valueOf(startId).length());
            sb.append("onStartCommand, intent: ");
            sb.append(intent);
            sb.append(", flags: ");
            sb.append(flags);
            sb.append(", startId: ");
            sb.append(startId);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        a aVar = null;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        zzbmi zzbmiVar = this.zzb;
        if (zzbmiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
            zzbmiVar = null;
        }
        final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(zzbmiVar.zza().plus(completableJobJob$default));
        a aVar2 = this.zzc;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsManager");
        } else {
            aVar = aVar2;
        }
        SharedSetting<Boolean> SETTING_CALL_SYNC = SyncApi.SETTING_CALL_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALL_SYNC, "SETTING_CALL_SYNC");
        aVar.zzb(SETTING_CALL_SYNC).subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.incomingcall.service.zza
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return IncomingCallService.zzc(CoroutineScope, this, intent, startId, (SettingResult) obj);
            }
        });
        return 2;
    }

    public final zzf zza() {
        zzf zzfVar = this.zza;
        if (zzfVar != null) {
            return zzfVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("controller");
        return null;
    }
}
