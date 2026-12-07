package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.pm.PackageManager;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.assistant.ErrorCode;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzgsm extends GoogleAssistantSetupStep {
    public static final /* synthetic */ int zza = 0;
    private static final zzgrp zzb = new zzgrp(null);
    private static final zzdbp zzp = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[GoogleAssistantStep]");
    private static final long zzq;
    private final PackageManager zzc;
    private final zzgzz zzd;
    private final zzgnx zze;
    private final zzdsw zzf;
    private final zzbtg zzg;
    private final com.google.android.libraries.wear.companion.experience.zzk zzh;
    private final CoroutineDispatcher zzi;
    private final Object zzj;

    @GuardedBy("statusLock")
    private final zzbpg zzk;
    private final ValueStream zzl;
    private StepCompletionProvider zzm;
    private ComponentActivity zzn;
    private final Set zzo;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzq = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public zzgsm(PackageManager packageManager, zzgzz setupState, zzgnx setupLogger, zzdsw invisibleActivityProvider, zzbtg googleAssistantIntentProvider, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(googleAssistantIntentProvider, "googleAssistantIntentProvider");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzc = packageManager;
        this.zzd = setupState;
        this.zze = setupLogger;
        this.zzf = invisibleActivityProvider;
        this.zzg = googleAssistantIntentProvider;
        this.zzh = experienceApiInternal;
        this.zzi = mainDispatcher;
        this.zzj = new Object();
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzk = zzbpgVar;
        this.zzl = zzbpgVar.zzc();
        this.zzo = SetsKt.setOf((Object[]) new GoogleAssistantSetupStep.Status[]{GoogleAssistantSetupStep.Status.Success.INSTANCE, new GoogleAssistantSetupStep.Status.Failed(ErrorCode.UNSUPPORTED_LOCALE_ERROR)});
    }

    public static /* synthetic */ void zzh(final zzgsm zzgsmVar, final ActivityResult result) {
        GoogleAssistantSetupStep.Status failed;
        Intrinsics.checkNotNullParameter(result, "result");
        zzgsmVar.zzn();
        final boolean zZza = zzbtd.zza(zzgsmVar.zzc, "14.28");
        zzdbp zzdbpVar = zzp;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgsm.zza;
                int resultCode = result.getResultCode();
                int length = String.valueOf(resultCode).length();
                boolean z = zZza;
                StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(z).length());
                sb.append("finish with result: ");
                sb.append(resultCode);
                sb.append(", isResultCodeSupported: ");
                sb.append(z);
                return sb.toString();
            }
        });
        if (zZza) {
            int resultCode = result.getResultCode();
            if (resultCode != -1) {
                failed = resultCode != 0 ? resultCode != 1 ? resultCode != 2 ? new GoogleAssistantSetupStep.Status.Failed(ErrorCode.UNKNOWN_ERROR) : new GoogleAssistantSetupStep.Status.Failed(ErrorCode.UNSUPPORTED_LOCALE_ERROR) : GoogleAssistantSetupStep.Status.UserSkipped.INSTANCE : GoogleAssistantSetupStep.Status.Canceled.INSTANCE;
            } else {
                zzgsmVar.zzm();
                failed = GoogleAssistantSetupStep.Status.Success.INSTANCE;
            }
        } else {
            zzdbpVar.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrs
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "result code not supported, agsa: ".concat(zzbte.zzb(this.zza.zzc));
                }
            });
            zzgsmVar.zzm();
            failed = GoogleAssistantSetupStep.Status.Success.INSTANCE;
        }
        zzgsmVar.zzk(failed);
    }

    private final GoogleAssistantSetupStep.Status zzj() {
        GoogleAssistantSetupStep.Status status;
        synchronized (this.zzj) {
            status = (GoogleAssistantSetupStep.Status) this.zzk.zza();
            if (status == null) {
                status = GoogleAssistantSetupStep.Status.NotStarted.INSTANCE;
            }
        }
        return status;
    }

    private final void zzk(final GoogleAssistantSetupStep.Status status) {
        synchronized (this.zzj) {
            zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgsg
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzgsm.zza;
                    GoogleAssistantSetupStep.Status status2 = status;
                    new StringBuilder(String.valueOf(status2).length() + 11);
                    Objects.toString(status2);
                    return "setStatus: ".concat(String.valueOf(status2));
                }
            });
            this.zzk.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(Continuation continuation) {
        zzgsh zzgshVar;
        if (continuation instanceof zzgsh) {
            zzgshVar = (zzgsh) continuation;
            int i = zzgshVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgshVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgshVar = new zzgsh(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzgshVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgshVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzq;
            zzgsk zzgskVar = new zzgsk(this, null);
            zzgshVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzgskVar, zzgshVar);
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
        return styleConfiguration == null ? this.zzh.getDefaultAppTheme() : styleConfiguration;
    }

    private final void zzm() {
        ImmutableList immutableListOf = ImmutableList.of();
        Intrinsics.checkNotNullExpressionValue(immutableListOf, "of(...)");
        this.zzd.zzac(immutableListOf);
    }

    private final void zzn() {
        zzp.zzi(zzgru.zza);
        ComponentActivity componentActivity = this.zzn;
        if (componentActivity != null) {
            componentActivity.finish();
        }
        this.zzn = null;
    }

    private final void zzo(String str, Function1 function1) {
        synchronized (this.zzj) {
            GoogleAssistantSetupStep.Status status = (GoogleAssistantSetupStep.Status) this.zzk.zza();
            if (!((Boolean) function1.invoke(status)).booleanValue()) {
                StringBuilder sb = new StringBuilder(str.length() + 23 + String.valueOf(status).length() + 1);
                sb.append(str);
                sb.append(" called when status is ");
                sb.append(status);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzp(boolean z, GoogleAssistantSetupStep.Status status, Ref.ObjectRef objectRef, zzgsm zzgsmVar) {
        zzgzz zzgzzVar = zzgsmVar.zzd;
        Object obj = objectRef.element;
        boolean zZzL = zzgzzVar.zzL();
        boolean zZzN = zzgzzVar.zzN();
        boolean zIsPhoneSwitching = zzgzzVar.isPhoneSwitching();
        boolean zZzc = zzbte.zzc(zzgzzVar);
        boolean zZzw = zzgzzVar.zzw();
        ImmutableList immutableListZzab = zzgzzVar.zzab();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(immutableListZzab, 10));
        Iterator<E> it = immutableListZzab.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzamy) it.next()).zza());
        }
        int length = String.valueOf(z).length();
        StringBuilder sb = new StringBuilder(length + 48 + String.valueOf(status).length() + 27 + String.valueOf(obj).length() + 32 + String.valueOf(zZzL).length() + 43 + String.valueOf(zZzN).length() + 28 + String.valueOf(zIsPhoneSwitching).length() + 29 + String.valueOf(zZzc).length() + 23 + String.valueOf(zZzw).length() + 27 + arrayList.toString().length() + 8);
        sb.append("\n        Step available: ");
        sb.append(z);
        sb.append("\" --\n          status: ");
        sb.append(status);
        sb.append("\n          agsa available: ");
        sb.append(obj);
        sb.append("\n          account transferred: ");
        sb.append(zZzL);
        sb.append("\n          supervised account transferred: ");
        sb.append(zZzN);
        sb.append("\n          phone switching: ");
        sb.append(zIsPhoneSwitching);
        sb.append("\n          setup capability: ");
        sb.append(zZzc);
        sb.append("\n          wear3 flag: ");
        sb.append(zZzw);
        sb.append("\n          preloaded list: ");
        sb.append(arrayList);
        sb.append("\n       ");
        return StringsKt.trimIndent(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzq(zzgsm zzgsmVar, GoogleAssistantSetupStep.Status status) {
        return (Intrinsics.areEqual(status, GoogleAssistantSetupStep.Status.InProgress.INSTANCE) || CollectionsKt.contains(zzgsmVar.zzo, status)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzr(final zzgsm zzgsmVar, StyleConfiguration styleConfiguration, ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        zzgsmVar.zzn = activity;
        ActivityResultLauncher activityResultLauncherZza = registry.zza("GoogleAssistantStep", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzgrv
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzgsm.zzh(this.zza, (ActivityResult) obj);
            }
        });
        zzhxk zzhxkVarZzaq = zzgsmVar.zzd.zzaq();
        String strOrNull = zzhxkVarZzaq.getMacAddress().orNull();
        if (strOrNull == null) {
            throw new IllegalStateException("Current watch has no address");
        }
        String peerId = zzhxkVarZzaq.getPeerId();
        try {
            activityResultLauncherZza.launch(zzgsmVar.zzg.zza(peerId, strOrNull, styleConfiguration));
        } catch (ActivityNotFoundException unused) {
            zzp.zzc(zzgrw.zza);
            zzgsmVar.zzk(new GoogleAssistantSetupStep.Status.Failed(ErrorCode.UNSUPPORTED_API_ERROR));
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzp.zzi(zzgrt.zza);
        zzn();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep
    public final void finish() {
        zzp.zzg(zzgrx.zza);
        synchronized (this.zzj) {
            try {
                zzo("finish", zzgry.zza);
                StepCompletionProvider stepCompletionProvider = this.zzm;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep
    public final ValueStream<GoogleAssistantSetupStep.Status> getStatus() {
        return this.zzl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, java.lang.Boolean] */
    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isAvailable() {
        final GoogleAssistantSetupStep.Status statusZzj = zzj();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final boolean z = false;
        if (!this.zzo.contains(statusZzj)) {
            zzgzz zzgzzVar = this.zzd;
            if (zzgzzVar.zzL() && !zzgzzVar.zzN() && !zzgzzVar.isPhoneSwitching()) {
                if (zzbte.zzc(zzgzzVar) || !zzgzzVar.zzw()) {
                    if (zzbte.zzc(zzgzzVar)) {
                        ImmutableList immutableListZzab = zzgzzVar.zzab();
                        if (immutableListZzab.size() == 1 && Intrinsics.areEqual(((zzamy) immutableListZzab.get(0)).zza(), "com.google.android.wearable.assistant")) {
                            boolean zZza = zzbte.zza(this.zzc);
                            objectRef.element = Boolean.valueOf(zZza);
                            if (zZza) {
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        zzp.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgsm.zzp(z, statusZzj, objectRef, this);
            }
        });
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep
    public final boolean navigateBack() {
        boolean zNavigateBack;
        zzp.zzg(zzgsb.zza);
        synchronized (this.zzj) {
            try {
                zzo("navigateBack", zzgsc.zza);
                StepCompletionProvider stepCompletionProvider = this.zzm;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                zNavigateBack = stepCompletionProvider.navigateBack();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zNavigateBack;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzm = stepCompletionProvider;
        zzk(GoogleAssistantSetupStep.Status.NotStarted.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep
    public final void setupAssistant() {
        zzp.zzg(zzgsd.zza);
        synchronized (this.zzj) {
            zzo("setupAssistant", new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgse
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return new Boolean(zzgsm.zzq(this.zza, (GoogleAssistantSetupStep.Status) obj));
                }
            });
            zzk(GoogleAssistantSetupStep.Status.InProgress.INSTANCE);
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzi), null, null, new zzgsl(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep
    public final void skip() {
        zzp.zzg(zzgrz.zza);
        synchronized (this.zzj) {
            try {
                zzo("skip", zzgsa.zza);
                this.zze.zzc(this, zzbpo.zzb, zzbpp.zzc);
                StepCompletionProvider stepCompletionProvider = this.zzm;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        GoogleAssistantSetupStep.Status statusZzj = zzj();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 44 + String.valueOf(statusZzj).length() + 1);
        sb.append("GoogleAssistantSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(statusZzj);
        sb.append(")");
        return sb.toString();
    }
}
