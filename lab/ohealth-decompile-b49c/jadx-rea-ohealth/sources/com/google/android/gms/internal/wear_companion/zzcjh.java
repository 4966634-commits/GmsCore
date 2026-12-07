package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final /* synthetic */ class zzcjh extends FunctionReferenceImpl implements Function1 {
    public zzcjh(Object obj) {
        super(1, obj, zzbni.class, "w", "w-impl(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zza((Function0) obj);
        return Unit.INSTANCE;
    }

    public final void zza(Function0 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        String strZzd = ((zzbni) this.receiver).zzd();
        if (Log.isLoggable(strZzd, 5)) {
            Iterator<String> it = StringsKt.chunked((CharSequence) p0.invoke(), 4064 - strZzd.length()).iterator();
            while (it.hasNext()) {
                Log.w(strZzd, it.next());
            }
        }
    }
}
