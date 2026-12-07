package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.content.res.ResourcesCompat;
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
final class zzdvw extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdwk zza;
    final /* synthetic */ int zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvw(zzdwk zzdwkVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdwkVar;
        this.zzb = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdvw(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdvw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable;
        zzche zzcheVar;
        Bitmap bitmapZzb;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            Resources resources = this.zza.zzr;
            if (resources == null || (drawable = ResourcesCompat.getDrawable(resources, this.zzb, null)) == null || (bitmapZzb = (zzcheVar = zzche.zza).zzb(drawable, 100)) == null) {
                return null;
            }
            return zzcheVar.zzc(bitmapZzb, 100);
        } catch (Resources.NotFoundException e) {
            int i = this.zzb;
            String str = zzdwk.zzu;
            if (Log.isLoggable(str, 6)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
                sb.append("Failed to find iconResId=");
                sb.append(i);
                sb.append(" in resources.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            return null;
        }
    }
}
