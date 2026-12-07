package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzblo implements zzbkz {
    public static final zzblj zza = new zzblj(null);
    private static final String zzc;
    private final MessageClient zzb;

    static {
        String strZzb = zzbne.zzb("LiveListenerMessage");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzblo(MessageClient messageClient) {
        Intrinsics.checkNotNullParameter(messageClient, "messageClient");
        this.zzb = messageClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzi(String str, Result result) {
        Object zza2 = result.getZza();
        if (Result.m4803isSuccessimpl(zza2)) {
            String str2 = zzc;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Successfully registered listener for pathPrefix ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str3 = zzc;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Unable to add listener for pathPrefix ".concat(String.valueOf(str)), 4064 - str3.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str3, it2.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzj(String str, nkm t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.p()) {
            String str2 = zzc;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("Successfully removed listener for pathPrefix ".concat(str), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
                return;
            }
            return;
        }
        String str3 = zzc;
        if (Log.isLoggable(str3, 5)) {
            Iterator<String> it2 = StringsKt.chunked("Unable to remove listener for pathPrefix ".concat(str), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str3, it2.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzk(String str, String str2, nkm t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.p()) {
            return;
        }
        String str3 = zzc;
        if (Log.isLoggable(str3, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(str2).length());
            sb.append("Unable to add service for pathPrefix ");
            sb.append(str);
            sb.append(" nodeId ");
            sb.append(str2);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.w(str3, it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzl(String str, String str2, nkm t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.p()) {
            return;
        }
        String str3 = zzc;
        if (Log.isLoggable(str3, 5)) {
            StringBuilder sb = new StringBuilder(str.length() + 52);
            sb.append("Unable to remove service for pathPrefix ");
            sb.append(str);
            sb.append(" nodeId null");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
            while (it.hasNext()) {
                Log.w(str3, it.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final nkm zza(final String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        nkm<Void> nkmVarAddListener = this.zzb.addListener(listener, new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority("*").path(pathPrefix).build(), 1);
        Intrinsics.checkNotNullExpressionValue(nkmVarAddListener, "addListener(...)");
        zzbiy.zzd(nkmVarAddListener, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzbln
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzblo.zzi(pathPrefix, (Result) obj);
            }
        });
        return nkmVarAddListener;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzb(final String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zzb.removeListener(listener).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzblk
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzblo.zzj(pathPrefix, nkmVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzc(final String pathPrefix, zzbld service, final String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        (str == null ? this.zzb.addRpcService(service.zza(), pathPrefix) : this.zzb.addRpcService(service.zza(), pathPrefix, str)).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzbll
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzblo.zzk(pathPrefix, str, nkmVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzd(final String pathPrefix, zzbld service, String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        final String str2 = null;
        this.zzb.removeRpcService(service.zza()).b(new lfd(pathPrefix, str2) { // from class: com.google.android.gms.internal.wear_companion.zzblm
            private final /* synthetic */ String zza;

            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzblo.zzl(this.zza, null, nkmVar);
            }
        });
    }
}
