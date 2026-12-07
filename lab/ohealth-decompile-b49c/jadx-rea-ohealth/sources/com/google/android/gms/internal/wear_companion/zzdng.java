package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.CompletionStatus;
import com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps.WebViewSetupStep;
import com.oplus.aiunit.vision.aia;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdng extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzdnl zzc;
    final /* synthetic */ zzfew zzd;
    final /* synthetic */ WebView zze;
    final /* synthetic */ URL zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdng(zzdnl zzdnlVar, zzfew zzfewVar, WebView webView, URL url, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzdnlVar;
        this.zzd = zzfewVar;
        this.zze = webView;
        this.zzf = url;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdng(this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdng) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00de A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0170 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019b A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a1 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a8 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0224 A[Catch: IOException -> 0x0034, TryCatch #0 {IOException -> 0x0034, blocks: (B:7:0x002d, B:38:0x018d, B:40:0x019b, B:43:0x01a8, B:44:0x01dd, B:46:0x01e3, B:47:0x0218, B:49:0x0224, B:50:0x022c, B:52:0x0232, B:53:0x0244, B:41:0x01a1, B:12:0x003b, B:23:0x00bd, B:25:0x00d1, B:28:0x00de, B:29:0x012f, B:31:0x0135, B:35:0x0170, B:61:0x026d, B:62:0x028e, B:64:0x02a8, B:65:0x02df, B:67:0x02e5, B:68:0x031a, B:69:0x0326, B:71:0x032c, B:73:0x034a, B:76:0x0359, B:77:0x03aa, B:79:0x03b0, B:74:0x0351, B:81:0x03ee, B:83:0x03fa, B:85:0x0402, B:87:0x0414, B:88:0x0419, B:26:0x00d7, B:21:0x00a2), top: B:98:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025f  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.net.URLConnection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        Object objWithContext;
        Object objWithContext2;
        int iIntValue;
        String str4;
        zzfew zzfewVar;
        Object objWithContext3;
        String str5;
        List<String> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.zzb;
        try {
        } catch (IOException e) {
            zzdnl zzdnlVar = this.zzc;
            zzfew zzfewVar2 = this.zzd;
            WebViewSetupStep.Status status = WebViewSetupStep.Status.ERROR;
            String strZzc = zzfewVar2.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getUrl(...)");
            zzdnl.zzb(zzdnlVar, status, new CompletionStatus.WebViewError(strZzc), null, null, 12, null);
            String[] strArr = zzdnl.zzy;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str6 : StringsKt.chunked("Error when connecting to web server", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str7 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb.append(str7);
                    sb.append(" ");
                    sb.append(str6);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
        }
        if (r2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzdnl zzdnlVar2 = this.zzc;
            CoroutineDispatcher coroutineDispatcherZza = zzdnlVar2.zzg.zza();
            str = " : ";
            str2 = "Header ";
            str3 = "Web server redirected to URL: [";
            zzdnd zzdndVar = new zzdnd(zzdnlVar2, this.zzd, this.zzf, null);
            this.zzb = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherZza, zzdndVar, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (r2 != 1) {
                if (r2 != 2) {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) this.zza;
                    ResultKt.throwOnFailure(obj);
                    objWithContext3 = obj;
                    r2 = httpURLConnection;
                    String str8 = (String) objWithContext3;
                    String[] strArr2 = zzdnl.zzy;
                    str5 = strArr2[0];
                    if (!zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                        int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 28);
                        sb2.append("Web server POST response: [");
                        sb2.append(str8);
                        sb2.append("]");
                        for (String str9 : StringsKt.chunked(sb2.toString(), length)) {
                            String str10 = strArr2[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb3.append(str10);
                            sb3.append(" ");
                            sb3.append(str9);
                            Log.d(strArr2[0], sb3.toString());
                        }
                    }
                    list = r2.getHeaderFields().get("Set-Cookie");
                    if (list != null) {
                        zzfew zzfewVar3 = this.zzd;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            CookieManager.getInstance().setCookie(zzfewVar3.zzc(), (String) it.next());
                        }
                    }
                    this.zze.loadDataWithBaseURL(this.zzd.zzc(), str8, "text/html", StandardCharsets.UTF_8.name(), null);
                    r2.disconnect();
                    return Unit.INSTANCE;
                }
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) this.zza;
                ResultKt.throwOnFailure(obj);
                str = " : ";
                str2 = "Header ";
                str3 = "Web server redirected to URL: [";
                objWithContext2 = obj;
                r2 = httpURLConnection2;
                iIntValue = ((Number) objWithContext2).intValue();
                String[] strArr3 = zzdnl.zzy;
                zzfew zzfewVar4 = this.zzd;
                str4 = strArr3[0];
                if (!zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    zzfewVar = zzfewVar4;
                } else {
                    int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
                    String strZzc2 = zzfewVar4.zzc();
                    zzfewVar = zzfewVar4;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(strZzc2).length() + 37 + String.valueOf(iIntValue).length() + 2);
                    sb4.append("Web server POST [");
                    sb4.append(strZzc2);
                    sb4.append("] response status: [");
                    sb4.append(iIntValue);
                    sb4.append("] ");
                    for (String str11 : StringsKt.chunked(sb4.toString(), length2)) {
                        String str12 = strArr3[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb5.append(str12);
                        sb5.append(" ");
                        sb5.append(str11);
                        Log.d(strArr3[0], sb5.toString());
                    }
                }
                if (iIntValue != 200) {
                    zzdnl zzdnlVar3 = this.zzc;
                    CoroutineDispatcher coroutineDispatcherZza2 = zzdnlVar3.zzg.zza();
                    zzdne zzdneVar = new zzdne(zzdnlVar3, r2, null);
                    this.zza = r2;
                    this.zzb = 3;
                    objWithContext3 = BuildersKt.withContext(coroutineDispatcherZza2, zzdneVar, this);
                    r2 = r2;
                    if (objWithContext3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str82 = (String) objWithContext3;
                    String[] strArr22 = zzdnl.zzy;
                    str5 = strArr22[0];
                    if (!zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    }
                    list = r2.getHeaderFields().get("Set-Cookie");
                    if (list != null) {
                    }
                    this.zze.loadDataWithBaseURL(this.zzd.zzc(), str82, "text/html", StandardCharsets.UTF_8.name(), null);
                    r2.disconnect();
                    return Unit.INSTANCE;
                }
                if (iIntValue == 301 || iIntValue == 302 || iIntValue == 303) {
                    URL url = new URL(this.zzf, r2.getHeaderField("Location"));
                    String[] strArr4 = zzdnl.zzy;
                    if (Log.isLoggable(strArr4[0], 4)) {
                        int length3 = (4063 - strArr4[1].length()) - strArr4[0].length();
                        StringBuilder sb6 = new StringBuilder(url.toString().length() + 32);
                        sb6.append(str3);
                        sb6.append(url);
                        sb6.append("]");
                        for (String str13 : StringsKt.chunked(sb6.toString(), length3)) {
                            String str14 = strArr4[1];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                            sb7.append(str14);
                            sb7.append(" ");
                            sb7.append(str13);
                            Log.i(strArr4[0], sb7.toString());
                        }
                    }
                    for (Map.Entry<String, List<String>> entry : r2.getHeaderFields().entrySet()) {
                        String key = entry.getKey();
                        List<String> value = entry.getValue();
                        String[] strArr5 = zzdnl.zzy;
                        String str15 = strArr5[0];
                        if (zzbne.zza() ? Log.isLoggable(str15, 3) : Log.isLoggable(str15, 4)) {
                            int length4 = (4063 - strArr5[1].length()) - strArr5[0].length();
                            String strD = aia.h("; ").d(value);
                            StringBuilder sb8 = new StringBuilder(String.valueOf(key).length() + 10 + String.valueOf(strD).length());
                            String str16 = str2;
                            sb8.append(str16);
                            sb8.append(key);
                            String str17 = str;
                            sb8.append(str17);
                            sb8.append(strD);
                            for (String str18 : StringsKt.chunked(sb8.toString(), length4)) {
                                String str19 = strArr5[1];
                                StringBuilder sb9 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                                sb9.append(str19);
                                sb9.append(" ");
                                sb9.append(str18);
                                Log.d(strArr5[0], sb9.toString());
                            }
                            str = str17;
                            str2 = str16;
                        }
                    }
                    List<String> list2 = r2.getHeaderFields().get("Set-Cookie");
                    HashSet<String> hashSet = list2 != null ? CollectionsKt.toHashSet(list2) : null;
                    zzfew.zza zzaVarZza = zzfew.zza();
                    zzaVarZza.zza(zzfem.GET);
                    zzaVarZza.zzb(url.toString());
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                    }
                    zzaVarZza.zze(hashSet);
                    zzfew zzfewVarZzf = zzaVarZza.zzf();
                    zzdnl zzdnlVar4 = this.zzc;
                    Intrinsics.checkNotNull(zzfewVarZzf);
                    zzdnlVar4.zzt(zzfewVarZzf, this.zze);
                } else {
                    zzdnl zzdnlVar5 = this.zzc;
                    WebViewSetupStep.Status status2 = WebViewSetupStep.Status.ERROR;
                    String strZzc3 = zzfewVar.zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc3, "getUrl(...)");
                    zzdnl.zzb(zzdnlVar5, status2, new CompletionStatus.WebViewError(strZzc3), null, null, 12, null);
                }
                r2.disconnect();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
            str = " : ";
            str2 = "Header ";
            str3 = "Web server redirected to URL: [";
        }
        HttpURLConnection httpURLConnection3 = (HttpURLConnection) objWithContext;
        if (httpURLConnection3 == null) {
            zzdnl zzdnlVar6 = this.zzc;
            zzfew zzfewVar5 = this.zzd;
            WebViewSetupStep.Status status3 = WebViewSetupStep.Status.ERROR;
            String strZzc4 = zzfewVar5.zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc4, "getUrl(...)");
            zzdnl.zzb(zzdnlVar6, status3, new CompletionStatus.WebViewError(strZzc4), null, null, 12, null);
            return Unit.INSTANCE;
        }
        CoroutineDispatcher coroutineDispatcherZza3 = this.zzc.zzg.zza();
        zzdnf zzdnfVar = new zzdnf(httpURLConnection3, null);
        this.zza = httpURLConnection3;
        this.zzb = 2;
        objWithContext2 = BuildersKt.withContext(coroutineDispatcherZza3, zzdnfVar, this);
        r2 = httpURLConnection3;
        if (objWithContext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        iIntValue = ((Number) objWithContext2).intValue();
        String[] strArr32 = zzdnl.zzy;
        zzfew zzfewVar42 = this.zzd;
        str4 = strArr32[0];
        if (!zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
        }
        if (iIntValue != 200) {
        }
    }
}
