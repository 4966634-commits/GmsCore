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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzefr extends SuspendLambda implements Function1 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzegc zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzefr(zzegc zzegcVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzegcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzefr(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzefr) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException {
        AdaptiveIconDrawable adaptiveIconDrawable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            if (Build.VERSION.SDK_INT < 33) {
                return null;
            }
            try {
                zzegc zzegcVar = this.zzb;
                Drawable applicationIcon = zzegcVar.zzh.getPackageManager().getApplicationIcon(zzegcVar.zza());
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                adaptiveIconDrawable = applicationIcon instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) applicationIcon : null;
            } catch (PackageManager.NameNotFoundException e) {
                zzegc zzegcVar2 = this.zzb;
                String str = zzegc.zzz;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Unable to load monochrome application icon for ".concat(String.valueOf(zzegcVar2.zza())), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
            }
            Drawable monochrome = adaptiveIconDrawable != null ? adaptiveIconDrawable.getMonochrome() : null;
            if (monochrome == null) {
                return null;
            }
            final zzegc zzegcVar3 = this.zzb;
            zzeec zzeecVar = zzegcVar3.zzi;
            String strValueOf = String.valueOf(zzegcVar3.zza());
            Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzefq
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    return zzegcVar3.zzO((Bitmap) obj2);
                }
            };
            this.zza = 1;
            obj = zzeec.zza(zzeecVar, monochrome, strValueOf.concat("/monochromeAppIcon"), 0, 0, function1, this, 12, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return (zzedv) obj;
    }
}
