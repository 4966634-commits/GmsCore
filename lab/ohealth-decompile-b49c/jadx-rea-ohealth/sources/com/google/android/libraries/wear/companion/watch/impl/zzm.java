package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbmb;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzjkj;
import com.google.android.gms.internal.wear_companion.zzlm;
import com.google.android.gms.internal.wear_companion.zzln;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.UnpairError;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes4.dex */
public final class zzm implements MessageClient.OnMessageReceivedListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ CancellableContinuation zzc;

    public zzm(String str, zzp zzpVar, CancellableContinuation cancellableContinuation) {
        this.zza = str;
        this.zzb = zzpVar;
        this.zzc = cancellableContinuation;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) throws zzjkj {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String str = zzp.zzd;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(messageEvent).length() + 22);
            Objects.toString(messageEvent);
            Iterator<String> it = StringsKt.chunked("messageEvent received ".concat(String.valueOf(messageEvent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (Intrinsics.areEqual(messageEvent.getPath(), zzln.zzb.zza())) {
            String sourceNodeId = messageEvent.getSourceNodeId();
            String str2 = this.zza;
            if (Intrinsics.areEqual(sourceNodeId, str2)) {
                this.zzb.zzb.zzb("companion_unpaired", this);
                String str3 = zzp.zzd;
                if (Log.isLoggable(str3, 4)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 24);
                    sb.append("Watch ");
                    sb.append(str2);
                    sb.append(" was factory reset");
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str3, it2.next());
                    }
                }
                zzlm zzlmVarZzc = zzlm.zzc(messageEvent.getData());
                Intrinsics.checkNotNullExpressionValue(zzlmVarZzc, "parseFrom(...)");
                if (zzlmVarZzc.zza()) {
                    int i = zzl.zza[zzlmVarZzc.zzb().ordinal()];
                    if (i == 1) {
                        objCreateFailure = Unit.INSTANCE;
                    } else if (i == 2) {
                        objCreateFailure = Result.INSTANCE.createFailure(UnpairError.UNKNOWN);
                    } else if (i != 3) {
                        String str4 = zzp.zzd;
                        if (Log.isLoggable(str4, 5)) {
                            Iterator<String> it3 = StringsKt.chunked("CompanionUnpairedAckPayload has unknown status, assuming success.", 4064 - str4.length()).iterator();
                            while (it3.hasNext()) {
                                Log.w(str4, it3.next());
                            }
                        }
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = Result.INSTANCE.createFailure(UnpairError.LOCKSCREEN_TOO_MANY_ATTEMPTS);
                    }
                } else {
                    String str5 = zzp.zzd;
                    if (Log.isLoggable(str5, 4)) {
                        Iterator<String> it4 = StringsKt.chunked("CompanionUnpairedAckPayload has no status, assuming success.", 4064 - str5.length()).iterator();
                        while (it4.hasNext()) {
                            Log.i(str5, it4.next());
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
                zzbmb.zzc(this.zzc, Result.m4794boximpl(objCreateFailure));
                return;
            }
        }
        String str6 = zzp.zzd;
        if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
            Iterator<String> it5 = StringsKt.chunked("MessageEvent not valid", 4064 - str6.length()).iterator();
            while (it5.hasNext()) {
                Log.d(str6, it5.next());
            }
        }
    }
}
