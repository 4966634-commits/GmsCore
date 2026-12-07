package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.webkit.WebView;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes3.dex */
public final class zzdnl extends WebViewSetupStep {
    public static final zzdmz zza = new zzdmz(null);
    private static final String[] zzy = zzbni.zza(zzdgx.zzd(), "[WebViewSetupStep]");
    private final /* synthetic */ zzdgw zzb;
    private final String zzc;
    private final zzdks zzd;
    private final zzdja zze;
    private final zzdjm zzf;
    private final zzbmh zzg;
    private final zzdnn zzh;
    private final com.google.android.libraries.wear.companion.esim.carrier.zzf zzi;
    private final Context zzj;
    private final zzbpj zzk;
    private final zzius zzl;
    private final zzhab zzm;
    private final Channel zzn;
    private Job zzo;
    private Job zzp;
    private final CoroutineScope zzq;
    private final CoroutineScope zzr;
    private final List zzs;
    private final zzbpg zzt;
    private StepCompletionProvider zzu;
    private zzbpi zzv;
    private final ValueStream zzw;
    private String zzx;
    private final zzdmg zzz;

    public zzdnl(String nodeId, zzdks odsaManager, zzdja setupState, zzdmg activationEventChannelProvider, zzdjm esimSetupHelper, zzbmi mainCoroutineDispatcher, zzbmh ioCoroutineDispatcher, zzdnn odsaLockOwner, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurations, Context application, zzbpj zzbpjVar, zzius cwEsimBuilder, zzhab stepCounterFactory) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(esimSetupHelper, "esimSetupHelper");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(odsaLockOwner, "odsaLockOwner");
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(cwEsimBuilder, "cwEsimBuilder");
        Intrinsics.checkNotNullParameter(stepCounterFactory, "stepCounterFactory");
        this.zzb = new zzdgw(cwEsimBuilder);
        this.zzc = nodeId;
        this.zzd = odsaManager;
        this.zze = setupState;
        this.zzz = activationEventChannelProvider;
        this.zzf = esimSetupHelper;
        this.zzg = ioCoroutineDispatcher;
        this.zzh = odsaLockOwner;
        this.zzi = carrierConfigurations;
        this.zzj = application;
        this.zzk = zzbpjVar;
        this.zzl = cwEsimBuilder;
        this.zzm = stepCounterFactory;
        this.zzn = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.zzq = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        this.zzr = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.zza());
        this.zzs = CollectionsKt.listOf((Object[]) new WebViewSetupStep.Status[]{WebViewSetupStep.Status.FINISHED, WebViewSetupStep.Status.ERROR, WebViewSetupStep.Status.ABORTED});
        zzbpg zzbpgVar = new zzbpg(WebViewSetupStep.Status.NOT_READY);
        this.zzt = zzbpgVar;
        this.zzw = zzbpgVar.zzc();
    }

    public static /* synthetic */ void zzb(zzdnl zzdnlVar, WebViewSetupStep.Status status, CompletionStatus completionStatus, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            completionStatus = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        zzdnlVar.zzw(status, completionStatus, str, null);
    }

    public static final /* synthetic */ void zzi(zzdnl zzdnlVar, String str) {
        zziuw zziuwVarZza = zziva.zza();
        zziuwVarZza.zza(str);
        zzdnlVar.zzl.zzd((zziva) zziuwVarZza.zzR());
    }

    public static final /* synthetic */ void zzn(zzdnl zzdnlVar, com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzv zzvVar) {
        if (zzdnlVar.zzn.isClosedForSend()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(zzdnlVar.zzq, null, null, new zzdnh(zzdnlVar, zzvVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzt(zzfew zzfewVar, WebView webView) {
        Job job;
        if (zzfewVar.zzb() == zzfem.GET) {
            CoroutineScope coroutineScope = this.zzq;
            Job job2 = this.zzp;
            if (job2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webviewJob");
                job = null;
            } else {
                job = job2;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, job, null, new zzdnc(zzfewVar, this, webView, null), 2, null);
            return;
        }
        zzdjm zzdjmVar = this.zzf;
        String strZzc = zzfewVar.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc, "getUrl(...)");
        URL urlZzc = zzdjmVar.zzc(strZzc);
        if (urlZzc != null) {
            CoroutineScope coroutineScope2 = this.zzq;
            Job job3 = this.zzp;
            if (job3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webviewJob");
                job3 = null;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, job3, null, new zzdng(this, zzfewVar, webView, urlZzc, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpURLConnection zzu(zzfew zzfewVar, URL url) throws IOException {
        try {
            HttpURLConnection.setFollowRedirects(false);
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            CookieHandler.setDefault(new CookieManager());
            HashMap<String, String> mapZzd = zzfewVar.zzd();
            Intrinsics.checkNotNullExpressionValue(mapZzd, "getHeaders(...)");
            for (Map.Entry<String, String> entry : mapZzd.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnection.setReadTimeout(15000);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
            Configuration configurationZzb = this.zzi.zzb();
            if (configurationZzb == null || !configurationZzb.getHttpFixedLength()) {
                httpURLConnection.setChunkedStreamingMode(0);
            } else {
                httpURLConnection.setFixedLengthStreamingMode(zzfewVar.zze() != null ? zzfewVar.zze().length() : 0);
            }
            httpURLConnection.setDoInput(true);
            String strZze = zzfewVar.zze();
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
            if (strZze == null) {
                strZze = "";
            }
            bufferedWriter.write(strZze);
            bufferedWriter.close();
            outputStream.close();
            return httpURLConnection;
        } catch (Exception e) {
            String[] strArr = zzy;
            if (!Log.isLoggable(strArr[0], 6)) {
                return null;
            }
            for (String str : StringsKt.chunked("Error POSTing to Web Server", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString(), e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzv(HttpURLConnection httpURLConnection) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strLineSeparator = System.lineSeparator();
                StringBuilder sb2 = new StringBuilder(line.length() + String.valueOf(strLineSeparator).length());
                sb2.append((Object) line);
                sb2.append(strLineSeparator);
                sb.append(sb2.toString());
            }
            bufferedReader.close();
        } catch (IOException unused) {
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Unable to read from URL", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb3.append(str2);
                    sb3.append(" ");
                    sb3.append(str);
                    Log.e(strArr[0], sb3.toString());
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void zzw(WebViewSetupStep.Status status, CompletionStatus completionStatus, String str, String str2) {
        zzbpg zzbpgVar = this.zzt;
        WebViewSetupStep.Status status2 = (WebViewSetupStep.Status) zzbpgVar.zza();
        if (!CollectionsKt.contains(this.zzs, status2)) {
            zzdja zzdjaVar = this.zze;
            zzdjaVar.zze(str);
            if (completionStatus != null && Intrinsics.areEqual(zzdjaVar.zzj(), com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza)) {
                zzdjaVar.zzk(completionStatus);
            }
            zzbpgVar.zzb(status);
            return;
        }
        String[] strArr = zzy;
        if (Log.isLoggable(strArr[0], 5)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(status).length() + 56 + String.valueOf(status2).length());
            sb.append("Ignore setStatus to ");
            sb.append(status);
            sb.append(" after WebView is already done with ");
            sb.append(status2);
            for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr[0], sb2.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep
    public final void finish() {
        WebViewSetupStep.Status status = (WebViewSetupStep.Status) this.zzt.zza();
        if (!CollectionsKt.contains(this.zzs, status)) {
            new StringBuilder(String.valueOf(status).length() + 22);
            Objects.toString(status);
            throw new IllegalStateException("Cannot finish step in ".concat(String.valueOf(status)));
        }
        zzdja zzdjaVar = this.zze;
        StepCompletionProvider stepCompletionProvider = null;
        if (zzdjaVar.zzj() instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh) {
            StepCompletionProvider stepCompletionProvider2 = this.zzu;
            if (stepCompletionProvider2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                stepCompletionProvider2 = null;
            }
            if (stepCompletionProvider2.navigateBack()) {
                return;
            }
            String[] strArr = zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Unable to navigate back to previous step", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            zzdjaVar.zzk(com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzl.zza);
        }
        StepCompletionProvider stepCompletionProvider3 = this.zzu;
        if (stepCompletionProvider3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider3 = null;
        }
        if (stepCompletionProvider3.isValid()) {
            StepCompletionProvider stepCompletionProvider4 = this.zzu;
            if (stepCompletionProvider4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            } else {
                stepCompletionProvider = stepCompletionProvider4;
            }
            stepCompletionProvider.finish();
            return;
        }
        String[] strArr2 = zzy;
        if (Log.isLoggable(strArr2[0], 6)) {
            for (String str3 : StringsKt.chunked("StepCompletionProvider is already invalidated", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.e(strArr2[0], sb2.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep
    public final ValueStream<WebViewSetupStep.Status> getStatus() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep
    public final String getUserActionUri() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzdja zzdjaVar = this.zze;
        return (!Intrinsics.areEqual(zzdjaVar.zzj(), com.google.android.libraries.wear.companion.esim.provisioning.odsa.zzh.zza) || zzdjaVar.zzf() == null || zzdjaVar.zzh()) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep
    @SuppressLint({"JavascriptInterface", "SetJavaScriptEnabled"})
    public final void loadWebView(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzw zzwVarZzf = this.zze.zzf();
        if (zzwVarZzf != null) {
            com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzh zzhVarZza = zzwVarZzf.zza();
            if (zzhVarZza instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzf) {
                com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzf zzfVar = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzf) zzhVarZza;
                webView.setWebViewClient(new zzdmy(this, zzfVar.zza(), zzfVar.zzb()));
            } else {
                if (!(zzhVarZza instanceof com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzg)) {
                    throw new NoWhenBranchMatchedException();
                }
                webView.setWebViewClient(new zzdnb(this, ((com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzg) zzhVarZza).zza()));
            }
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.getSettings().setSaveFormData(false);
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setDisplayZoomControls(false);
            List<com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi> listZza = zzwVarZzf.zzc().zza(this.zzn);
            if (listZza != null) {
                for (com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi zziVar : listZza) {
                    webView.addJavascriptInterface(zziVar.zzb(), zziVar.zza());
                }
            }
            zzt(zzwVarZzf.zzb(), webView);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzbpj zzbpjVar = this.zzk;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzb, this.zzb.zza(), 0L, 4, null);
        }
        this.zzv = zzbpjVar != null ? zzbpjVar.zze(zzdgv.zzp, this.zzb.zza()) : null;
        this.zzu = stepCompletionProvider;
        this.zzp = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzo = BuildersKt__Builders_commonKt.launch$default(this.zzq, null, null, new zzdnk(this, this.zzn, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        CompletionStatus completionStatus = this.zze.zzj();
        Intrinsics.checkNotNullParameter(completionStatus, "completionStatus");
        zzdgw zzdgwVar = this.zzb;
        zzdgwVar.zzb(completionStatus);
        zzbpj zzbpjVar = this.zzk;
        if (zzbpjVar != null) {
            zzbpj.zzb(zzbpjVar, zzdgv.zzc, zzdgwVar.zza(), 0L, 4, null);
        }
        zzbpi zzbpiVar = this.zzv;
        if (zzbpiVar != null) {
            zzbpiVar.zza();
        }
        Job job = this.zzo;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzo = null;
        Job job2 = this.zzp;
        if (job2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webviewJob");
            job2 = null;
        }
        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzt;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 36 + String.valueOf(objZza).length() + 1);
        sb.append("WebViewSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    public final void zza(String str) {
        this.zzx = str;
    }
}
