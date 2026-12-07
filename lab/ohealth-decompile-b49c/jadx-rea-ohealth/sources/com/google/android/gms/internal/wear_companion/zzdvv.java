package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import java.util.Iterator;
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
final class zzdvv extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdwk zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdvv(zzdwk zzdwkVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdwkVar;
        this.zzb = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdvv(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdvv) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        zzche zzcheVar;
        Bitmap bitmapZzb;
        Bitmap bitmapZzs;
        AdaptiveIconDrawable adaptiveIconDrawable;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                Drawable applicationIcon = this.zza.zzj.getPackageManager().getApplicationIcon(this.zzb);
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                adaptiveIconDrawable = applicationIcon instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) applicationIcon : null;
            } catch (PackageManager.NameNotFoundException e) {
                String str = this.zzb;
                String str2 = zzdwk.zzu;
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it = StringsKt.chunked("Unable to load monochrome application icon for ".concat(str), 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str2, it.next(), e);
                    }
                }
            }
            Drawable monochrome = adaptiveIconDrawable != null ? adaptiveIconDrawable.getMonochrome() : null;
            if (monochrome != null && (bitmapZzb = (zzcheVar = zzche.zza).zzb(monochrome, 108)) != null && (bitmapZzs = this.zza.zzs(bitmapZzb)) != null) {
                return zzcheVar.zzc(bitmapZzs, 80);
            }
        }
        return null;
    }
}
