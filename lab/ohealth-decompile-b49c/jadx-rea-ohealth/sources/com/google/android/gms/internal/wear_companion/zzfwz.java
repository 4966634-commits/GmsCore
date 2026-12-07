package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.telephony.SmsManager;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes3.dex */
public final class zzfwz implements zzfwx {
    private final Context zza;
    private final SmsManager zzb;

    public zzfwz(Context context, SmsManager smsManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smsManager, "smsManager");
        this.zza = context;
        this.zzb = smsManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfwx
    public final Object zza(Uri uri, String str, Continuation continuation) {
        String schemeSpecificPart;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Context context = this.zza;
        if (context.checkSelfPermission("android.permission.SEND_SMS") != 0) {
            String str2 = zzfxa.zza;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it = StringsKt.chunked("Need SEND_SMS permission to send SMS", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str2, it.next());
                }
            }
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzaej.ERROR_NO_PERMISSION));
        } else if (str == null || str.length() == 0) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzaej.ERROR_NO_BODY));
        } else {
            String schemeSpecificPart2 = null;
            if (Intrinsics.areEqual(uri != null ? uri.getScheme() : null, "smsto") && (schemeSpecificPart = uri.getSchemeSpecificPart()) != null && schemeSpecificPart.length() != 0 && uri.getFragment() == null) {
                schemeSpecificPart2 = uri.getSchemeSpecificPart();
            }
            String str3 = schemeSpecificPart2;
            if (str3 == null) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzaej.ERROR_INVALID_URI_FORMAT));
            } else {
                SmsManager smsManager = this.zzb;
                ArrayList<String> arrayListDivideMessage = smsManager.divideMessage(str);
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = arrayListDivideMessage.size();
                zzfwy zzfwyVar = new zzfwy(intRef, cancellableContinuationImpl, this);
                PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent("com.google.android.libraries.wear.companion.remoteactions.SMS_SENT_INTENT").setPackage(context.getPackageName()), 67108864);
                ContextCompat.registerReceiver(context, zzfwyVar, new IntentFilter("com.google.android.libraries.wear.companion.remoteactions.SMS_SENT_INTENT"), 2);
                String str4 = zzfxa.zza;
                if (Log.isLoggable(str4, 4)) {
                    int size = arrayListDivideMessage.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 39);
                    sb.append("Sending text message, number of parts: ");
                    sb.append(size);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str4, it2.next());
                    }
                }
                smsManager.sendMultipartTextMessage(str3, null, arrayListDivideMessage, new ArrayList<>(Collections.nCopies(arrayListDivideMessage.size(), broadcast)), null);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
