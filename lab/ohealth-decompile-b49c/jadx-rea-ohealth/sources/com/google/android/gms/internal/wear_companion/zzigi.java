package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import com.google.android.gms.wearable.DataItemAsset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzigi extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhyr zzc;
    final /* synthetic */ zziic zzd;
    final /* synthetic */ String[] zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigi(zzhyr zzhyrVar, zziic zziicVar, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhyrVar;
        this.zzd = zziicVar;
        this.zze = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzigi(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r11 == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zziic zziicVar;
        Bitmap bitmap;
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataItemAsset dataItemAssetZze = this.zzc.zze();
            if (dataItemAssetZze != null) {
                zziicVar = this.zzd;
                zzhyv zzhyvVar = zziicVar.zzl;
                this.zza = zziicVar;
                this.zzb = 1;
                obj = zzhyvVar.zzi(dataItemAssetZze, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            bitmap = null;
            strArr = this.zze;
            if (Log.isLoggable(strArr[0], 4)) {
            }
            if (bitmap == null) {
            }
        } else {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                bitmap = (Bitmap) obj;
                strArr = this.zze;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked(bitmap == null ? "fail" : "finish", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                if (bitmap == null) {
                    return null;
                }
                Resources resources = this.zzd.zzt;
                Intrinsics.checkNotNullExpressionValue(resources, "access$getResources$p(...)");
                return new BitmapDrawable(resources, bitmap);
            }
            zziicVar = (zziic) this.zza;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap2 = (Bitmap) obj;
        if (bitmap2 != null) {
            this.zza = null;
            this.zzb = 2;
            obj = zziicVar.zzaH(bitmap2, this);
        }
        bitmap = null;
        strArr = this.zze;
        if (Log.isLoggable(strArr[0], 4)) {
        }
        if (bitmap == null) {
        }
    }
}
