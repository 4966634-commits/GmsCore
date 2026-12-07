package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.common.base.Optional;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzciu implements RecyclableDrawable {
    private final Function1 zza;
    private final CoroutineDispatcher zzb;
    private final CoroutineScope zzc;
    private WeakReference zzd;

    public zzciu(Function1 bitmapProvider, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(bitmapProvider, "bitmapProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = bitmapProvider;
        this.zzb = mainDispatcher;
        this.zzc = CoroutineScopeKt.CoroutineScope(mainDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(Continuation continuation) {
        zzcit zzcitVar;
        if (continuation instanceof zzcit) {
            zzcitVar = (zzcit) continuation;
            int i = zzcitVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcitVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcitVar = new zzcit(this, continuation);
            }
        }
        Object objInvoke = zzcitVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcitVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            WeakReference weakReference = this.zzd;
            Drawable drawable = weakReference != null ? (Drawable) weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Function1 function1 = this.zza;
            zzcitVar.zzc = 1;
            objInvoke = function1.invoke(zzcitVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Drawable drawable2 = (Drawable) objInvoke;
        this.zzd = new WeakReference(drawable2);
        return drawable2;
    }

    @Override // com.google.android.libraries.wear.companion.common.images.RecyclableDrawable
    public final SingleValueStream<Optional<Drawable>> get() {
        String str = zzciv.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Getting recyclable drawable value", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzc, null, null, new zzcis(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }
}
