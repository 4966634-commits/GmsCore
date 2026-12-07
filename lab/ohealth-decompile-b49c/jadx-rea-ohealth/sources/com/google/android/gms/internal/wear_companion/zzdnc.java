package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdnc extends SuspendLambda implements Function2 {
    final /* synthetic */ zzfew zza;
    final /* synthetic */ zzdnl zzb;
    final /* synthetic */ WebView zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdnc(zzfew zzfewVar, zzdnl zzdnlVar, WebView webView, Continuation continuation) {
        super(2, continuation);
        this.zza = zzfewVar;
        this.zzb = zzdnlVar;
        this.zzc = webView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdnc(this.zza, this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdnc) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzfew zzfewVar = this.zza;
        StringBuilder sb = new StringBuilder(zzfewVar.zzc());
        String strZze = zzfewVar.zze();
        if (strZze != null && !StringsKt.isBlank(strZze)) {
            sb.append("?".concat(String.valueOf(zzfewVar.zze())));
        }
        String[] strArr = zzdnl.zzy;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(sb.toString().length() + 13);
            for (String str : StringsKt.chunked("Loading URL: ".concat(sb.toString()), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        HashSet<String> hashSetZzf = zzfewVar.zzf();
        if (hashSetZzf != null) {
            Iterator<T> it = hashSetZzf.iterator();
            while (it.hasNext()) {
                CookieManager.getInstance().setCookie(zzfewVar.zzc(), (String) it.next());
            }
        }
        this.zzc.loadUrl(sb.toString());
        return Unit.INSTANCE;
    }
}
