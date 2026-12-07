package com.google.android.gms.internal.wear_companion;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
public final class zzfxo implements zzfxv {
    private final Context zza;
    private final SmsManager zzb;

    public zzfxo(Context context, SmsManager smsManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smsManager, "smsManager");
        this.zza = context;
        this.zzb = smsManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfxv
    public final Object zza(String str, String str2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Context context = this.zza;
        if (context.checkSelfPermission("android.permission.SEND_SMS") != 0) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzafs.RESULT_NO_PERMISSION));
        } else if (str2 == null || str2.length() == 0) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzafs.RESULT_NO_BODY));
        } else if (str == null || str.length() == 0) {
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(zzafs.RESULT_INVALID_URI_FORMAT));
        } else {
            SmsManager smsManager = this.zzb;
            ArrayList<String> arrayListDivideMessage = smsManager.divideMessage(str2);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = arrayListDivideMessage.size();
            zzfxn zzfxnVar = new zzfxn(intRef, cancellableContinuationImpl, this);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent("com.google.android.libraries.wear.companion.remoteevent.SMS_SENT_EVENT").setPackage(context.getPackageName()), 67108864);
            ContextCompat.registerReceiver(context, zzfxnVar, new IntentFilter("com.google.android.libraries.wear.companion.remoteevent.SMS_SENT_EVENT"), 2);
            String str3 = zzfxp.zza;
            if (Log.isLoggable(str3, 4)) {
                int size = arrayListDivideMessage.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 39);
                sb.append("Sending text message, number of parts: ");
                sb.append(size);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str3, it.next());
                }
            }
            smsManager.sendMultipartTextMessage(str, null, arrayListDivideMessage, new ArrayList<>(Collections.nCopies(arrayListDivideMessage.size(), broadcast)), null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
