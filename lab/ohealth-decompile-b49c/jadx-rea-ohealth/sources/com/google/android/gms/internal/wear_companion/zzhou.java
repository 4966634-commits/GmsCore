package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.text.Spanned;
import androidx.core.text.HtmlCompat;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.libraries.wear.companion.R;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzhou extends zzhob {
    private final Context zzb;
    private final zzgzz zzc;
    private final zzfyj zzd;
    private final zzflr zze;
    private final zzfld zzf;
    private final zzfkk zzg;
    private final zzbuo zzh;
    private final CoroutineDispatcher zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhou(Context appContext, zzgzz setupStateInternal, zzfyj rowLe, zzflr loggingConsentApi, zzcwp consentManager, zzfld cloudSyncManager, zzfkk wifiSyncManager, zzbuo auditRecording, zzdsw invisibleActivityProvider, CoroutineDispatcher mainDispatcher, ConnectionClient connectionClient, StyleConfiguration styleConfiguration, zzbib capabilityManager, zzgnx setupLogger, zzdrl featureFlags) {
        super(appContext, setupStateInternal, rowLe, loggingConsentApi, consentManager, cloudSyncManager, wifiSyncManager, auditRecording, invisibleActivityProvider, mainDispatcher, connectionClient, styleConfiguration, capabilityManager, setupLogger, featureFlags);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(loggingConsentApi, "loggingConsentApi");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(wifiSyncManager, "wifiSyncManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = appContext;
        this.zzc = setupStateInternal;
        this.zzd = rowLe;
        this.zze = loggingConsentApi;
        this.zzf = cloudSyncManager;
        this.zzg = wifiSyncManager;
        this.zzh = auditRecording;
        this.zzi = mainDispatcher;
    }

    private final TermsOfServiceSetupStep.TermInfo zzA() {
        Context context = this.zzb;
        String string = context.getString(R.string.tos_updates_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Spanned spannedFromHtml = HtmlCompat.fromHtml(context.getString(R.string.tos_updates_description), 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return new TermsOfServiceSetupStep.TermInfo(string, null, spannedFromHtml, null, 10, null);
    }

    private final TermsOfServiceSetupStep.TermInfo zzx() {
        Context context = this.zzb;
        String string = context.getString(R.string.tos_google_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Spanned spannedFromHtml = HtmlCompat.fromHtml(context.getString(R.string.tos_google_description), 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return new TermsOfServiceSetupStep.TermInfo(string, null, spannedFromHtml, null, 10, null);
    }

    private final TermsOfServiceSetupStep.TermInfo zzy() {
        Context context = this.zzb;
        String string = context.getString(R.string.tos_logging_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TermsOfServiceSetupStep.ExplicitTerm explicitTerm = TermsOfServiceSetupStep.ExplicitTerm.DIAGNOSTIC_REPORTING;
        Spanned spannedFromHtml = HtmlCompat.fromHtml(context.getString(R.string.tos_logging_description), 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return new TermsOfServiceSetupStep.TermInfo(string, explicitTerm, spannedFromHtml, null, 8, null);
    }

    private final TermsOfServiceSetupStep.TermInfo zzz() {
        Context context = this.zzb;
        String string = context.getString(R.string.tos_location_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TermsOfServiceSetupStep.ExplicitTerm explicitTerm = TermsOfServiceSetupStep.ExplicitTerm.LOCATION;
        Spanned spannedFromHtml = HtmlCompat.fromHtml(context.getString(R.string.tos_location_description), 63);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return new TermsOfServiceSetupStep.TermInfo(string, explicitTerm, spannedFromHtml, null, 8, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhnz, com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    @Deprecated(message = "Legacy API")
    public final void accept(final List<? extends TermsOfServiceSetupStep.ExplicitTerm> acceptedTerms) {
        Intrinsics.checkNotNullParameter(acceptedTerms, "acceptedTerms");
        zzg(TermsOfServiceSetupStep.Status.Initialized.INSTANCE, "accept(...)");
        zzhov.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhoj
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                List list = acceptedTerms;
                new StringBuilder(String.valueOf(list).length() + 52);
                Objects.toString(list);
                return "Terms of service accepted. Optional terms accepted: ".concat(String.valueOf(list));
            }
        });
        zzf(TermsOfServiceSetupStep.Status.InProgress.INSTANCE);
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.zzi.plus(completableJobJob$default));
        if (acceptedTerms.contains(TermsOfServiceSetupStep.ExplicitTerm.CLOUD_SYNC)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhol(this, null), 3, null);
        } else {
            zzhov.zza.zzg(zzhoe.zza);
        }
        if (acceptedTerms.contains(TermsOfServiceSetupStep.ExplicitTerm.DIAGNOSTIC_REPORTING)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhon(this, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhop(this, null), 3, null);
        }
        this.zzc.zzg(acceptedTerms.contains(TermsOfServiceSetupStep.ExplicitTerm.LOCATION));
        if (!this.zzd.zza() && !this.zzg.zza()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhor(this, null), 3, null);
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhot(this, null), 3, null);
        completableJobJob$default.complete();
        completableJobJob$default.invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhof
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzhov.zza.zzi(zzhoi.zza);
                this.zza.zzf(TermsOfServiceSetupStep.Status.Accepted.INSTANCE);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhnz, com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    @Deprecated(message = "Legacy API")
    public final void decline() {
        zzh(TermsOfServiceSetupStep.Status.InProgress.INSTANCE, "decline()");
        zzhov.zza.zzg(zzhog.zza);
        zzc().abortSetup();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhnz, com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    @Deprecated(message = "Legacy API")
    public final List<TermsOfServiceSetupStep.TermInfo> getTermsOfService() {
        List listEmptyList;
        zzg(TermsOfServiceSetupStep.Status.Initialized.INSTANCE, "getTermsOfService()");
        zzhov.zza.zzi(zzhoh.zza);
        if (this.zzd.zza()) {
            TermsOfServiceSetupStep.TermInfo termInfoZzx = zzx();
            TermsOfServiceSetupStep.TermInfo termInfoZzy = zzy();
            TermsOfServiceSetupStep.TermInfo termInfoZzz = zzz();
            TermsOfServiceSetupStep.TermInfo termInfoZzA = zzA();
            Context context = this.zzb;
            String string = context.getString(R.string.tos_sogou_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Spanned spannedFromHtml = HtmlCompat.fromHtml(context.getString(R.string.tos_sogou_description), 63);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
            return CollectionsKt.listOf((Object[]) new TermsOfServiceSetupStep.TermInfo[]{termInfoZzx, termInfoZzy, termInfoZzz, termInfoZzA, new TermsOfServiceSetupStep.TermInfo(string, null, spannedFromHtml, HtmlCompat.fromHtml(context.getString(R.string.tos_sogou_details), 63), 2, null)});
        }
        List listListOf = CollectionsKt.listOf(zzx());
        if (Intrinsics.areEqual(zza(), Boolean.FALSE)) {
            Context context2 = this.zzb;
            String string2 = context2.getString(R.string.tos_wifi_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TermsOfServiceSetupStep.ExplicitTerm explicitTerm = TermsOfServiceSetupStep.ExplicitTerm.CLOUD_SYNC;
            Spanned spannedFromHtml2 = HtmlCompat.fromHtml(context2.getString(R.string.tos_wifi_description), 63);
            Intrinsics.checkNotNullExpressionValue(spannedFromHtml2, "fromHtml(...)");
            listEmptyList = CollectionsKt.listOf(new TermsOfServiceSetupStep.TermInfo(string2, explicitTerm, spannedFromHtml2, null, 8, null));
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOf, (Iterable) listEmptyList), (Iterable) CollectionsKt.listOf((Object[]) new TermsOfServiceSetupStep.TermInfo[]{zzy(), zzz(), zzA()}));
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return (Intrinsics.areEqual(getStatus().getCurrentValue(), TermsOfServiceSetupStep.Status.Accepted.INSTANCE) || this.zzc.isPhoneSwitching()) ? false : true;
    }

    public final String toString() {
        boolean zIsAvailable = isAvailable();
        Object objZza = zzd().zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 43 + String.valueOf(objZza).length() + 1);
        sb.append("TermsOfServiceSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
