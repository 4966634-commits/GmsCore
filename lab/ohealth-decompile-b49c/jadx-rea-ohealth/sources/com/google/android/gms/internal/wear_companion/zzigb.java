package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzigb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ zzhys zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigb(zziic zziicVar, zzhys zzhysVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = zzhysVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzigb(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        if (r13 == r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        BitmapDrawable bitmapDrawable = null;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String[] strArr2 = this.zzb.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str : StringsKt.chunked("Getting flavor bitmap from provider: start", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str2 = strArr2[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr2[0], sb.toString());
                }
            }
            Function1 function1Zzc = this.zzc.zzc();
            this.zza = 1;
            obj = function1Zzc.invoke(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                Resources resources = this.zzb.zzt;
                Intrinsics.checkNotNullExpressionValue(resources, "access$getResources$p(...)");
                bitmapDrawable = new BitmapDrawable(resources, bitmap);
            }
        }
        strArr = this.zzb.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str3 : StringsKt.chunked("Getting flavor bitmap from provider: ".concat(bitmapDrawable == null ? "fail" : "finish"), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.i(strArr[0], sb2.toString());
            }
        }
        return bitmapDrawable;
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 != null) {
            zziic zziicVar = this.zzb;
            this.zza = 2;
            obj = zziicVar.zzaH(bitmap2, this);
        }
        strArr = this.zzb.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
        }
        return bitmapDrawable;
    }
}
