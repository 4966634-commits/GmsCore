package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.assistant.ErrorCode;
import com.google.android.libraries.wear.companion.assistant.GoogleAssistantModel;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzbto implements GoogleAssistantModel {
    private static final zzbti zza = new zzbti(null);
    private static final long zzi;
    private final CoroutineDispatcher zzb;
    private final WatchApi zzc;
    private final com.google.android.libraries.wear.companion.experience.zzk zzd;
    private final zzbtg zze;
    private final zzdsw zzf;
    private final String zzg;
    private final String[] zzh;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzi = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public zzbto(CoroutineDispatcher mainDispatcher, WatchApi watchApi, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal, zzbtg googleAssistantIntentProvider, zzdsw invisibleActivityProvider, String nodeId) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        Intrinsics.checkNotNullParameter(googleAssistantIntentProvider, "googleAssistantIntentProvider");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zzb = mainDispatcher;
        this.zzc = watchApi;
        this.zzd = experienceApiInternal;
        this.zze = googleAssistantIntentProvider;
        this.zzf = invisibleActivityProvider;
        this.zzg = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzh = zzbnfVar.zza("GoogleAssistantModel", sb.toString());
    }

    public static final /* synthetic */ void zzb(final zzbto zzbtoVar, StyleConfiguration styleConfiguration, final zzbpe zzbpeVar) {
        WatchApi watchApi = zzbtoVar.zzc;
        String str = zzbtoVar.zzg;
        Watch watchByPeerId = watchApi.getWatchByPeerId(str);
        if (watchByPeerId == null) {
            throw new IllegalStateException("Watch is required for assistant setup");
        }
        String strOrNull = watchByPeerId.getMacAddress().orNull();
        if (strOrNull == null) {
            throw new IllegalStateException("Current watch has no address");
        }
        final Intent intentZzb = zzbtoVar.zze.zzb(str, strOrNull, styleConfiguration);
        zzbtoVar.zzf.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzbtk
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzbto.zzi(this.zza, intentZzb, zzbpeVar, componentActivity, zzeVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(Continuation continuation) {
        zzbtl zzbtlVar;
        if (continuation instanceof zzbtl) {
            zzbtlVar = (zzbtl) continuation;
            int i = zzbtlVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbtlVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbtlVar = new zzbtl(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzbtlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbtlVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzi;
            zzbtm zzbtmVar = new zzbtm(this, null);
            zzbtlVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzbtmVar, zzbtlVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        StyleConfiguration styleConfiguration = (StyleConfiguration) objM6363withTimeoutOrNullKLykuaI;
        return styleConfiguration == null ? this.zzd.getDefaultAppTheme() : styleConfiguration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzh(ComponentActivity componentActivity, zzbto zzbtoVar, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        componentActivity.finish();
        String[] strArr = zzbtoVar.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int resultCode = result.getResultCode();
            StringBuilder sb = new StringBuilder(String.valueOf(resultCode).length() + 20);
            sb.append("finish with result: ");
            sb.append(resultCode);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzi(final zzbto zzbtoVar, Intent intent, zzbpe zzbpeVar, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GoogleAssistantModel", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzbtj
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzbto.zzh(activity, zzbtoVar, (ActivityResult) obj);
            }
        });
        try {
            String[] strArr = zzbtoVar.zzh;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("launching assistant settings setup", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            activityResultLauncherZza.launch(intent);
        } catch (ActivityNotFoundException unused) {
            String[] strArr2 = zzbtoVar.zzh;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("could not find assistant OOBE activity", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
            zzbpeVar.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(ErrorCode.UNSUPPORTED_API_ERROR)));
        }
        zzbpeVar.zzb(Result.m4794boximpl(Unit.INSTANCE));
    }

    @Override // com.google.android.libraries.wear.companion.assistant.GoogleAssistantModel
    public final SingleValueStream<Result<Unit, ErrorCode>> startAssistantSetup() {
        String[] strArr = this.zzh;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("assistant settings start setup", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzbtn(this, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    public final com.google.android.libraries.wear.companion.experience.zzk zza() {
        return this.zzd;
    }
}
