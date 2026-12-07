package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhyx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbjc zzb;
    final /* synthetic */ zzhzg zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhyx(zzbjc zzbjcVar, zzhzg zzhzgVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbjcVar;
        this.zzc = zzhzgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhyx(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhyx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzbjc zzbjcVar = this.zzb;
            this.zza = 1;
            obj = zzbjcVar.zzb(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length);
        zzhzg zzhzgVar = this.zzc;
        String[] strArr = zzhzgVar.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 33);
            sb.append("Complication provider icon size: ");
            sb.append(length);
            for (String str : StringsKt.chunked(sb.toString(), length2)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        if (bitmapDecodeByteArray != null) {
            return new BitmapDrawable(zzhzgVar.zzd, bitmapDecodeByteArray);
        }
        return null;
    }
}
