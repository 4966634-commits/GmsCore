package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.LocationApi;
import com.google.android.gms.wearable.ConsentInfo;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzcwv {
    public zzcwp zza;
    public zzbmi zzb;
    public PackageManager zzc;
    public zzfyj zzd;
    private final Watch zze;
    private final String[] zzf;
    private boolean zzg;
    private Job zzh;
    private final zzdrl zzi;

    public zzcwv(Watch watch, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zze = watch;
        this.zzi = featureFlags;
        zzbnf zzbnfVar = zzbng.zza;
        String peerId = watch.getPeerId();
        StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 2);
        sb.append("[");
        sb.append(peerId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("WearConsentMonitor", sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x018e, code lost:
    
        if (r6 == r3) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0192, code lost:
    
        r18 = r6;
        r6 = r1;
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a6, code lost:
    
        if (r6 == r3) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x033a, code lost:
    
        if (r1 != r3) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x03bd, code lost:
    
        if (r1 != r3) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r9v31, types: [T, java.lang.Boolean, java.lang.Object] */
    @SuppressLint({"RestrictedApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(SettingResult settingResult, Continuation continuation) {
        zzcwu zzcwuVar;
        SettingResult settingResult2;
        char c;
        boolean zBooleanValue;
        Object objZza;
        Ref.ObjectRef objectRef;
        Object zza;
        int i;
        Object objZzg;
        Object objZzh;
        if (continuation instanceof zzcwu) {
            zzcwuVar = (zzcwu) continuation;
            int i2 = zzcwuVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcwuVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzcwuVar = new zzcwu(this, continuation);
            }
        }
        Object obj = zzcwuVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcwuVar.zzd;
        int i4 = 1;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.zzf;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(settingResult).length() + 25);
                sb.append("onLocationSettingUpdate(");
                settingResult2 = settingResult;
                sb.append(settingResult2);
                c = 0;
                sb.append(")");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.i(strArr[0], sb2.toString());
                }
            } else {
                settingResult2 = settingResult;
                c = 0;
            }
            PackageManager packageManager = this.zzc;
            if (packageManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("packageManager");
                packageManager = null;
            }
            if (!zzcpw.zza(packageManager, 222112000L)) {
                if (Log.isLoggable(strArr[c], 5)) {
                    for (String str3 : StringsKt.chunked("GMS Version too old. Not attempting to log consent.", (4063 - strArr[1].length()) - strArr[c].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.w(strArr[c], sb3.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            Boolean bool = (Boolean) settingResult2.getValue();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                if (this.zzg) {
                    zzcwp zzcwpVarZza = zza();
                    String peerId = this.zze.getPeerId();
                    zzcwuVar.zze = objectRef2;
                    zzcwuVar.zza = zBooleanValue;
                    zzcwuVar.zzd = 1;
                    objZza = zzcwpVarZza.zzb(peerId, zzcwuVar);
                } else {
                    zzcwp zzcwpVarZza2 = zza();
                    zzcwuVar.zze = objectRef2;
                    zzcwuVar.zza = zBooleanValue;
                    zzcwuVar.zzd = 2;
                    objZza = zzcwpVarZza2.zza(zzcwuVar);
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                ResultKt.throwOnFailure(obj);
                objZzh = ((Result) obj).getZza();
                c = 0;
                i = 1;
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzh);
                if (objM4798errorOrNullimpl != null) {
                    String[] strArr2 = this.zzf;
                    Exception exc = (Exception) objM4798errorOrNullimpl;
                    if (Log.isLoggable(strArr2[c], 5)) {
                        for (String str5 : StringsKt.chunked("Unable to record consent event", (4063 - strArr2[i].length()) - strArr2[c].length())) {
                            String str6 = strArr2[i];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                            sb4.append(str6);
                            sb4.append(" ");
                            sb4.append(str5);
                            Log.w(strArr2[c], sb4.toString(), exc);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzg = ((Result) obj).getZza();
            c = 0;
            i = 1;
            Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZzg);
            if (objM4798errorOrNullimpl2 != null) {
                String[] strArr3 = this.zzf;
                Exception exc2 = (Exception) objM4798errorOrNullimpl2;
                if (Log.isLoggable(strArr3[c], 5)) {
                    for (String str7 : StringsKt.chunked("Unable to record consent event", (4063 - strArr3[i].length()) - strArr3[c].length())) {
                        String str8 = strArr3[i];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb5.append(str8);
                        sb5.append(" ");
                        sb5.append(str7);
                        Log.w(strArr3[c], sb5.toString(), exc2);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        zBooleanValue = zzcwuVar.zza;
        objectRef = zzcwuVar.zze;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        c = 0;
        if (Result.m4803isSuccessimpl(zza)) {
            ?? BoxBoolean = Boxing.boxBoolean(((ConsentInfo) zza).hasOptIn(3));
            objectRef.element = BoxBoolean;
            if (!Intrinsics.areEqual((Object) BoxBoolean, Boxing.boxBoolean(zBooleanValue))) {
                String[] strArr4 = this.zzf;
                String str9 = strArr4[c];
                if (zzbne.zza() ? Log.isLoggable(str9, 3) : Log.isLoggable(str9, 4)) {
                    for (String str10 : StringsKt.chunked("Location consent changed.", (4063 - strArr4[1].length()) - strArr4[c].length())) {
                        String str11 = strArr4[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                        sb6.append(str11);
                        sb6.append(" ");
                        sb6.append(str10);
                        Log.d(strArr4[c], sb6.toString());
                    }
                }
            }
            return Unit.INSTANCE;
        }
        Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl3 != null) {
            String[] strArr5 = this.zzf;
            Exception exc3 = (Exception) objM4798errorOrNullimpl3;
            if (Log.isLoggable(strArr5[c], 5)) {
                for (String str12 : StringsKt.chunked("ConsentInfo fetch failed. Assuming location consent changed.", (4063 - strArr5[1].length()) - strArr5[c].length())) {
                    String str13 = strArr5[i4];
                    int i5 = i4;
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str13).length() + i4 + String.valueOf(str12).length());
                    sb7.append(str13);
                    sb7.append(" ");
                    sb7.append(str12);
                    Log.w(strArr5[c], sb7.toString(), exc3);
                    i4 = i5;
                }
            }
        }
        i = i4;
        String[] strArr6 = this.zzf;
        if (Log.isLoggable(strArr6[c], 4)) {
            int length2 = (4063 - strArr6[i].length()) - strArr6[c].length();
            Object obj2 = objectRef.element;
            StringBuilder sb8 = new StringBuilder(String.valueOf(obj2).length() + 40 + String.valueOf(zBooleanValue).length());
            sb8.append("Forwarding location setting update: ");
            sb8.append(obj2);
            sb8.append(" -> ");
            sb8.append(zBooleanValue);
            for (String str14 : StringsKt.chunked(sb8.toString(), length2)) {
                String str15 = strArr6[i];
                StringBuilder sb9 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                sb9.append(str15);
                sb9.append(" ");
                sb9.append(str14);
                Log.i(strArr6[c], sb9.toString());
            }
        }
        if (this.zzg) {
            zzcwp zzcwpVarZza3 = zza();
            String peerId2 = this.zze.getPeerId();
            zzcwuVar.zze = null;
            zzcwuVar.zzd = 3;
            objZzh = zzcwpVarZza3.zzh(3, zBooleanValue, peerId2, zzcwuVar);
        } else {
            zzcwp zzcwpVarZza4 = zza();
            String strValueOf = String.valueOf(this.zze.getPeerId());
            zzcwuVar.zze = null;
            zzcwuVar.zzd = 4;
            objZzg = zzcwpVarZza4.zzg(strValueOf.concat("::WATCH_SETTINGS"), 3, zBooleanValue, zzcwuVar);
        }
        return coroutine_suspended;
    }

    public final zzcwp zza() {
        zzcwp zzcwpVar = this.zza;
        if (zzcwpVar != null) {
            return zzcwpVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("consentManager");
        return null;
    }

    public final void zzb() {
        zzdss zzdssVar;
        if (zzfrs.zza.zzb()) {
            String[] strArr = this.zzf;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("initialize", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzcwv.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            zzfyj zzfyjVar = this.zzd;
            if (zzfyjVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rowLe");
                zzfyjVar = null;
            }
            boolean zZza = zzfyjVar.zza();
            this.zzg = !zZza;
            String str4 = true != zZza ? "Watch" : "Global";
            Watch watch = this.zze;
            String peerId = watch.getPeerId();
            StringBuilder sb2 = new StringBuilder(String.valueOf(peerId).length() + 4 + str4.length());
            sb2.append("[");
            sb2.append(peerId);
            sb2.append("]::");
            sb2.append(str4);
            zzbng.zzb(strArr, sb2.toString());
            WatchSettingsModel watchSettingsModel = watch.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_COMBINED_LOCATION = LocationApi.SETTING_COMBINED_LOCATION;
            Intrinsics.checkNotNullExpressionValue(SETTING_COMBINED_LOCATION, "SETTING_COMBINED_LOCATION");
            Flow flow = watchSettingsModel.subscribeTo(SETTING_COMBINED_LOCATION).toFlow();
            zzbmi zzbmiVar = this.zzb;
            if (zzbmiVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
                zzbmiVar = null;
            }
            this.zzh = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzcwt(flow, this, null), 3, null);
        }
    }

    public final void zzc() {
        if (this.zzh != null) {
            String[] strArr = this.zzf;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("cleanup", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            Job job = this.zzh;
            if (job == null) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job = null;
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
