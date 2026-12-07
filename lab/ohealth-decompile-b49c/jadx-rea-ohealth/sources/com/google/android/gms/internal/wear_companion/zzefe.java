package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzefe extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzegc zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzefe(zzegc zzegcVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzegcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzefe(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzefe) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1 A[ORIG_RETURN, RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        PackageManager.NameNotFoundException nameNotFoundException;
        zzefe zzefeVar;
        String str;
        PackageManager.NameNotFoundException e;
        zzeec zzeecVar;
        Drawable applicationIcon;
        String string;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            try {
                ResultKt.throwOnFailure(obj);
                zzefeVar = this;
            } catch (PackageManager.NameNotFoundException e2) {
                nameNotFoundException = e2;
                zzefeVar = this;
                zzegc zzegcVar = zzefeVar.zzb;
                str = zzegc.zzz;
                if (!Log.isLoggable(str, 6)) {
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                zzegc zzegcVar2 = this.zzb;
                zzeecVar = zzegcVar2.zzi;
                applicationIcon = zzegcVar2.zzh.getPackageManager().getApplicationIcon(zzegcVar2.zza());
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                String strZza = zzegcVar2.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 8);
                sb.append(strZza);
                sb.append("/appIcon");
                string = sb.toString();
                this.zza = 1;
                zzefeVar = this;
            } catch (PackageManager.NameNotFoundException e3) {
                e = e3;
                zzefeVar = this;
                nameNotFoundException = e;
                zzegc zzegcVar3 = zzefeVar.zzb;
                str = zzegc.zzz;
                if (!Log.isLoggable(str, 6)) {
                    return null;
                }
                Iterator<String> it = StringsKt.chunked("Unable to load application icon for ".concat(String.valueOf(zzegcVar3.zza())), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), nameNotFoundException);
                }
                return null;
            }
            try {
                obj = zzeec.zza(zzeecVar, applicationIcon, string, 0, 0, null, zzefeVar, 28, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (PackageManager.NameNotFoundException e4) {
                e = e4;
                nameNotFoundException = e;
                zzegc zzegcVar32 = zzefeVar.zzb;
                str = zzegc.zzz;
                if (!Log.isLoggable(str, 6)) {
                }
            }
        }
        return (zzedv) obj;
    }
}
