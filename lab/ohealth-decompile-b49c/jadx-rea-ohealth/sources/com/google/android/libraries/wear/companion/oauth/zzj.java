package com.google.android.libraries.wear.companion.oauth;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.wear_companion.zzadz;
import com.google.android.gms.internal.wear_companion.zzaea;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes4.dex */
public final class zzj {
    public static final zzf zza = new zzf(null);
    private final Context zzb;
    private final zzbla zzc;
    private final CompletableJob zzd;
    private final CoroutineScope zze;
    private final PowerManager zzf;
    private zzg zzg;
    private zzm zzh;
    private boolean zzi;

    public zzj(Context context, CoroutineDispatcher mainDispatcher, zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zzb = context;
        this.zzc = messageClientSender;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzd = completableJobJob$default;
        this.zze = CoroutineScopeKt.CoroutineScope(mainDispatcher.plus(completableJobJob$default));
        Object systemService = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.zzf = (PowerManager) systemService;
    }

    private final void zzf(Intent intent) {
        int i;
        String strZzh = zzh(String.valueOf(intent.getData()));
        List<String> pathSegments = Uri.parse(strZzh).getPathSegments();
        int iIndexOf = pathSegments.indexOf("3p_auth");
        zzg zzgVar = null;
        if (iIndexOf != -1 && (i = iIndexOf + 1) < pathSegments.size()) {
            zzm zzmVar = this.zzh;
            if (zzmVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                zzmVar = null;
            }
            if (Intrinsics.areEqual(zzmVar.zzc(), pathSegments.get(i))) {
                String str = zzk.zza;
                if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                    Iterator<String> it = StringsKt.chunked("Got successful response", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                zzm zzmVar2 = this.zzh;
                if (zzmVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("request");
                    zzmVar2 = null;
                }
                int iZza = zzmVar2.zza();
                zzm zzmVar3 = this.zzh;
                if (zzmVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("request");
                    zzmVar3 = null;
                }
                String strZzd = zzmVar3.zzd();
                zzm zzmVar4 = this.zzh;
                if (zzmVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("request");
                    zzmVar4 = null;
                }
                zzg(iZza, strZzd, zzmVar4.zzc(), strZzh);
                zzg zzgVar2 = this.zzg;
                if (zzgVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewClient");
                } else {
                    zzgVar = zzgVar2;
                }
                zzgVar.zzb();
                return;
            }
        }
        String str2 = zzk.zza;
        if (Log.isLoggable(str2, 6)) {
            zzm zzmVar5 = this.zzh;
            if (zzmVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                zzmVar5 = null;
            }
            Iterator<String> it2 = StringsKt.chunked("Cannot complete request: Response URL doesn't have the package name as the last path component. Expected package name: ".concat(String.valueOf(zzmVar5.zzc())), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(str2, it2.next());
            }
        }
        zzg zzgVar3 = this.zzg;
        if (zzgVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewClient");
        } else {
            zzgVar = zzgVar3;
        }
        zzgVar.zzb();
    }

    private final void zzg(int i, String str, String str2, String str3) {
        zzadz zzadzVarZzb = zzaea.zzb();
        zzadzVarZzb.zzc(i);
        zzadzVarZzb.zzb(str3);
        zzadzVarZzb.zzd(str2);
        zzaea zzaeaVarZza = zzadzVarZzb.zza();
        String str4 = zzk.zza;
        if (Log.isLoggable(str4, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Sending OAuth response to the watch", 4064 - str4.length()).iterator();
            while (it.hasNext()) {
                Log.d(str4, it.next());
            }
        }
        zzbla zzblaVar = this.zzc;
        byte[] bArrZza = zzaeaVarZza.zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, str, "/authentication/3p_oauth_result", bArrZza, null, 8, null);
    }

    private final String zzh(String str) {
        return StringsKt.replace$default(str, "app.html?full_suffix_from_redirect=", "", false, 4, (Object) null);
    }

    public final void zza(zzg viewClient, Intent intent) {
        Intrinsics.checkNotNullParameter(viewClient, "viewClient");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.zzg = viewClient;
        if (intent.hasExtra("EXTRA_AUTH_REQUEST") && !this.zzi) {
            JobKt__JobKt.cancelChildren$default((Job) this.zzd, (CancellationException) null, 1, (Object) null);
            BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzi(this, viewClient, intent, null), 3, null);
        } else if (intent.getData() == null || !this.zzi) {
            viewClient.zzb();
        } else {
            zzf(intent);
        }
    }

    public final void zzb(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.zzi) {
            String str = zzk.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Saving pending request", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            zzm zzmVar = this.zzh;
            if (zzmVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("request");
                zzmVar = null;
            }
            outState.putParcelable("EXTRA_AUTH_REQUEST", zzmVar);
        }
    }

    public final void zzc(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        zzm zzmVar = (zzm) savedInstanceState.getParcelable("EXTRA_AUTH_REQUEST");
        if (zzmVar != null) {
            String str = zzk.zza;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Restoring pending request", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            this.zzh = zzmVar;
            this.zzi = true;
        }
    }

    @VisibleForTesting
    public final void zzd(zzg viewClient, Intent intent) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(viewClient, "viewClient");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Parcelable parcelableExtra = intent.getParcelableExtra("EXTRA_AUTH_REQUEST");
        if (parcelableExtra == null) {
            throw new IllegalStateException("Missing OAuth request");
        }
        this.zzh = (zzm) parcelableExtra;
        String strZzb = zza.zzb(this.zzb);
        if (strZzb == null) {
            throw new IllegalStateException("Missing redirect scheme");
        }
        zzm zzmVar = this.zzh;
        if (zzmVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("request");
            zzmVar = null;
        }
        Uri uri = Uri.parse(zzmVar.zzb());
        String queryParameter = uri.getQueryParameter("state");
        if (queryParameter == null) {
            queryParameter = "";
        }
        byte[] bytes = strZzb.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 11);
        StringBuilder sb = new StringBuilder(queryParameter.length() + 5 + String.valueOf(strEncodeToString).length());
        sb.append(queryParameter);
        sb.append("_sch_");
        sb.append(strEncodeToString);
        String string = sb.toString();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "state")) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        builderClearQuery.appendQueryParameter("state", string);
        String string2 = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        viewClient.zzc(string2);
        this.zzi = true;
    }
}
