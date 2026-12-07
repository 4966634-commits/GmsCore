package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzikc implements FlowCollector {
    public static final zzikc zza = new zzikc();

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(zzijc zzijcVar, Continuation continuation) {
        String str = zzikf.zzj;
        if (Log.isLoggable(str, 6)) {
            Iterator<String> it = StringsKt.chunked("Photo sync channel failed with error ".concat(String.valueOf(zzijcVar.name())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
