package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcbr implements zzcbl {
    private final a zza;

    public zzcbr(a settingManager) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        this.zza = settingManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcbl
    public final /* synthetic */ Object zzb() {
        return Result.m4794boximpl(Result.INSTANCE.createFailure(Unit.INSTANCE));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    @Override // com.google.android.gms.internal.wear_companion.zzcbl
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final java.lang.Object zza(android.database.Cursor r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wear_companion.zzcbr.zza(android.database.Cursor, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
