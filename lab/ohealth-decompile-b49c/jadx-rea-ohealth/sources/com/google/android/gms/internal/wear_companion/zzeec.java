package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class zzeec {
    public static final /* synthetic */ int zza = 0;
    private static final zzedx zzb = new zzedx(null);
    private static final MessageDigest zze;
    private final CoroutineDispatcher zzc;
    private final Context zzd;

    static {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        zze = messageDigest;
    }

    public zzeec(CoroutineDispatcher backgroundDispatcher, Context context) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzc = backgroundDispatcher;
        this.zzd = context;
    }

    public static /* synthetic */ Object zza(zzeec zzeecVar, Drawable drawable, String str, int i, int i2, Function1 function1, Continuation continuation, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            function1 = zzedw.zza;
        }
        Function1 function12 = function1;
        int i4 = i3 & 4;
        int i5 = i3 & 2;
        int i6 = (i3 & 8) != 0 ? 80 : 0;
        int i7 = i4 != 0 ? 100 : 0;
        if (i5 != 0) {
            str = "icon";
        }
        return BuildersKt.withContext(zzeecVar.zzc, new zzedz(drawable, i7, function12, i6, str, null), continuation);
    }

    public final Object zzb(Bitmap bitmap, String str, int i, int i2, Continuation continuation) {
        return BuildersKt.withContext(this.zzc, new zzedy(bitmap, 198, 80, "artwork", null), continuation);
    }

    public final Object zzc(byte[] bArr, Continuation continuation) {
        return BuildersKt.withContext(this.zzc, new zzeea(bArr, null), continuation);
    }

    public final Object zzd(Bitmap bitmap, Continuation continuation) {
        return BuildersKt.withContext(this.zzc, new zzeeb(bitmap, null), continuation);
    }
}
