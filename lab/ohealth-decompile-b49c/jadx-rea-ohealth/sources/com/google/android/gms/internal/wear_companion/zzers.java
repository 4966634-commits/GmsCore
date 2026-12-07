package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzers implements zzeqo {
    private final zzbgf zza;
    private final PhoneAppsApi zzb;
    private final zzbji zzc;
    private StreamDisposable zzd;
    private final CoroutineScope zze;

    public zzers(zzbgf notificationDebugLogger, PhoneAppsApi phoneAppsApi, zzbji dataClientWriter, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(phoneAppsApi, "phoneAppsApi");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = notificationDebugLogger;
        this.zzb = phoneAppsApi;
        this.zzc = dataClientWriter;
        this.zze = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, Continuation continuation) {
        zzerq zzerqVar;
        if (continuation instanceof zzerq) {
            zzerqVar = (zzerq) continuation;
            int i = zzerqVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzerqVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzerqVar = new zzerq(this, continuation);
            }
        }
        Object objZzd = zzerqVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzerqVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            String strValueOf = String.valueOf(str);
            zzbji zzbjiVar = this.zzc;
            zzbjh zzbjhVarZzd = zzbjh.zza.zza().zzd("/bridge_mode/dismissal/".concat(strValueOf));
            zzerqVar.zzd = str;
            zzerqVar.zzc = 1;
            objZzd = zzbjiVar.zzd(zzbjhVarZzd, zzerqVar);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzerqVar.zzd;
            ResultKt.throwOnFailure(objZzd);
        }
        if (!((SuccessOrFailure) objZzd).isSuccess()) {
            String str2 = zzert.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it = StringsKt.chunked("Unable to remove data item for package: ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str2, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzf(zzers zzersVar, com.google.android.libraries.wear.companion.phoneapps.zza it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.zzb() == com.google.android.libraries.wear.companion.phoneapps.zzb.zzb) {
            String str = zzert.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it2 = StringsKt.chunked("Cleaning up dismissal data items on app uninstall", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            BuildersKt__Builders_commonKt.launch$default(zzersVar.zze, null, null, new zzerr(zzersVar, it, null), 3, null);
            zzersVar.zza.zzd(zzezs.zzm, zzbge.zza);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqo
    public final void zza() {
        this.zzd = this.zzb.getAppUpdates().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzerp
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzers.zzf(this.zza, (com.google.android.libraries.wear.companion.phoneapps.zza) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqo
    public final void zzb() {
        String str = zzert.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Unsubscribing to app updates", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        StreamDisposable streamDisposable = this.zzd;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
    }
}
