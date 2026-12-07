package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.parentalcontrols.ParentalControlsSetupStep;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzhfv extends ParentalControlsSetupStep {
    public static final zzhfo zza = new zzhfo(null);
    private final com.google.android.libraries.wear.companion.experience.zzk zzb;
    private final CoroutineDispatcher zzc;
    private StepCompletionProvider zzd;

    public zzhfv(com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = experienceApiInternal;
        this.zzc = mainCoroutineDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(final Intent intent, StyleConfiguration styleConfiguration) {
        ThemeConfiguration theme;
        final String strValueOf = (styleConfiguration == null || (theme = styleConfiguration.getTheme()) == null) ? String.valueOf(this.zzb.getDefaultAppTheme().getTheme()) : theme.toString();
        intent.putExtra("colorTheme", strValueOf);
        zzhfw.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhfp
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                Intent intent2 = intent;
                int length = intent2.toString().length();
                String str = strValueOf;
                StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str).length());
                sb.append("Returning ");
                sb.append(intent2);
                sb.append(" with theme ");
                sb.append(str);
                return sb.toString();
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.parentalcontrols.ParentalControlsSetupStep
    public final void finish() {
        StepCompletionProvider stepCompletionProvider = this.zzd;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.parentalcontrols.ParentalControlsSetupStep
    public final SingleValueStream<Intent> getParentalControlIntent(String accountSelectionToken, String parentAccountName, long j) {
        Intrinsics.checkNotNullParameter(accountSelectionToken, "accountSelectionToken");
        Intrinsics.checkNotNullParameter(parentAccountName, "parentAccountName");
        zzbpe zzbpeVar = new zzbpe(null);
        Intent intent = new Intent("com.google.android.gms.wearable.kids.START_SUPERVISION_SETUP");
        intent.putExtra("kolToken", accountSelectionToken);
        intent.putExtra(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, parentAccountName);
        String string = Long.toString(j, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        intent.putExtra("deviceId", string);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzhfu(this, intent, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzd = stepCompletionProvider;
    }
}
