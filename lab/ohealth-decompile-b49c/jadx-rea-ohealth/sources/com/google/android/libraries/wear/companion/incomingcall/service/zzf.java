package com.google.android.libraries.wear.companion.incomingcall.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzdbl;
import com.google.android.gms.internal.wear_companion.zzdrn;
import com.google.android.gms.internal.wear_companion.zzdrp;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzf implements zzdbl {
    private final zzdrn zza;
    private final Context zzb;
    private String zzc;
    private boolean zzd;

    public zzf(zzdrn callClient, Context context) {
        Intrinsics.checkNotNullParameter(callClient, "callClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = callClient;
        this.zzb = context;
        this.zzc = "";
    }

    private final boolean zzc(Intent intent) {
        return intent.getAction() != null && StringsKt.equals$default(intent.getAction(), "android.intent.action.PHONE_STATE", false, 2, null) && intent.hasExtra("state");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("IncomingCallServiceController:");
        writer.zzb(writer.zza() + 1);
        try {
            writer.print("prevState: ");
            writer.println(this.zzc);
            writer.print("isWaitingForSecondRingState: ");
            writer.println(this.zzd);
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        if (r11.zzb(r13) == r0) goto L139;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"ObsoleteSdkInt"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Intent intent, IncomingCallService incomingCallService, Continuation continuation) {
        zze zzeVar;
        String str;
        if (continuation instanceof zze) {
            zzeVar = (zze) continuation;
            int i = zzeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeVar = new zze(this, continuation);
            }
        }
        Object obj = zzeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = zzg.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("onServiceStarted called", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            if (Intrinsics.areEqual("com.google.android.clockwork.companion.incomingcall.RINGER_SILENCED", intent.getAction())) {
                String str3 = zzg.zza;
                if (Log.isLoggable(str3, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Ringer silenced. Remove caller info.", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str3, it2.next());
                    }
                }
                zzdrn zzdrnVar = this.zza;
                zzeVar.zzc = 1;
            } else {
                if (!zzc(intent)) {
                    String str4 = zzg.zza;
                    if (Log.isLoggable(str4, 4)) {
                        new StringBuilder(String.valueOf(intent).length() + 30);
                        intent.toString();
                        Iterator<String> it3 = StringsKt.chunked("Ignoring non-telephony intent:".concat(String.valueOf(intent)), 4064 - str4.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str4, it3.next());
                        }
                    }
                    return (Intrinsics.areEqual(this.zzc, "") || Intrinsics.areEqual(this.zzc, TelephonyManager.EXTRA_STATE_IDLE)) ? Boxing.boxBoolean(false) : Boxing.boxBoolean(true);
                }
                String stringExtra = intent.getStringExtra("state");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String stringExtra2 = intent.getStringExtra("incoming_number");
                String str5 = stringExtra2 != null ? stringExtra2 : "";
                if (Intrinsics.areEqual(stringExtra, this.zzc) && Intrinsics.areEqual(stringExtra, TelephonyManager.EXTRA_STATE_IDLE)) {
                    String str6 = zzg.zza;
                    if (Log.isLoggable(str6, 4)) {
                        StringBuilder sb = new StringBuilder(stringExtra.length() + 28);
                        sb.append("state & prevState: ");
                        sb.append(stringExtra);
                        sb.append(", ignored");
                        Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str6.length()).iterator();
                        while (it4.hasNext()) {
                            Log.i(str6, it4.next());
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                String str7 = zzg.zza;
                if (Log.isLoggable(str7, 4)) {
                    Bundle extras = intent.getExtras();
                    Iterator<String> it5 = StringsKt.chunked("intent.extras: ".concat(String.valueOf(extras != null ? zzdrp.zza(extras) : null)), 4064 - str7.length()).iterator();
                    while (it5.hasNext()) {
                        Log.i(str7, it5.next());
                    }
                }
                String str8 = zzg.zza;
                if (Log.isLoggable(str8, 4)) {
                    String str9 = this.zzc;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str9).length() + 4 + stringExtra.length() + 10 + str5.length());
                    sb2.append(str9);
                    sb2.append(" -> ");
                    sb2.append(stringExtra);
                    sb2.append(" : number=");
                    sb2.append(str5);
                    Iterator<String> it6 = StringsKt.chunked(sb2.toString(), 4064 - str8.length()).iterator();
                    while (it6.hasNext()) {
                        Log.i(str8, it6.next());
                    }
                }
                if (Intrinsics.areEqual(stringExtra, TelephonyManager.EXTRA_STATE_RINGING)) {
                    if (this.zzb.checkSelfPermission("android.permission.READ_CALL_LOG") == 0) {
                        if (str5.length() == 0 && !this.zzd) {
                            String str10 = zzg.zza;
                            if (Log.isLoggable(str10, 4)) {
                                Iterator<String> it7 = StringsKt.chunked("two ringing states, drop the one with no phone number set", 4064 - str10.length()).iterator();
                                while (it7.hasNext()) {
                                    Log.i(str10, it7.next());
                                }
                            }
                            this.zzd = true;
                            return Boxing.boxBoolean(false);
                        }
                        this.zzd = false;
                    }
                    if (Intrinsics.areEqual(this.zzc, TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                        String str11 = zzg.zza;
                        if (Log.isLoggable(str11, 4)) {
                            Iterator<String> it8 = StringsKt.chunked("Multiple calls possibly active. Any attempts to end call will be ignored as only OFFHOOK call can be ended.", 4064 - str11.length()).iterator();
                            while (it8.hasNext()) {
                                Log.i(str11, it8.next());
                            }
                        }
                        String str12 = zzg.zza;
                        if (Log.isLoggable(str12, 4)) {
                            Iterator<String> it9 = StringsKt.chunked("set multiple calls active", 4064 - str12.length()).iterator();
                            while (it9.hasNext()) {
                                Log.i(str12, it9.next());
                            }
                        }
                        zzh.zzb(true);
                    }
                    zzdrn zzdrnVar2 = this.zza;
                    zzeVar.zzd = stringExtra;
                    zzeVar.zzc = 2;
                    if (zzdrnVar2.zza(str5, zzeVar) != coroutine_suspended) {
                        str = stringExtra;
                    }
                } else {
                    zzdrn zzdrnVar3 = this.zza;
                    zzeVar.zzd = stringExtra;
                    zzeVar.zzc = 3;
                    if (zzdrnVar3.zzb(zzeVar) != coroutine_suspended) {
                        str = stringExtra;
                        if (Intrinsics.areEqual(str, TelephonyManager.EXTRA_STATE_IDLE)) {
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(true);
        }
        if (i2 == 2) {
            str = zzeVar.zzd;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzeVar.zzd;
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(str, TelephonyManager.EXTRA_STATE_IDLE)) {
                String str13 = zzg.zza;
                if (Log.isLoggable(str13, 4)) {
                    Iterator<String> it10 = StringsKt.chunked("multiple calls no longer active", 4064 - str13.length()).iterator();
                    while (it10.hasNext()) {
                        Log.i(str13, it10.next());
                    }
                }
                zzh.zzb(false);
                this.zzc = str;
                return Boxing.boxBoolean(false);
            }
        }
        this.zzc = str;
        return Boxing.boxBoolean(true);
    }
}
