package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.media3.common.C;
import com.oplus.aiunit.vision.gwp;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public final class zzejv implements zzejt {
    public static final zzeju zza = new zzeju(null);
    private final Context zzb;

    public zzejv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
    }

    private final List zzb(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfoE = gwp.a(this.zzb).e(str, C.BUFFER_FLAG_FIRST_SAMPLE);
        if (packageInfoE == null) {
            return CollectionsKt.emptyList();
        }
        SigningInfo signingInfo = packageInfoE.signingInfo;
        if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ArrayIteratorKt.iterator(signingInfo.getSigningCertificateHistory());
        while (it.hasNext()) {
            arrayList.add(((Signature) it.next()).toByteArray());
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzejt
    public final List zza(String packageName) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = zzb(packageName).iterator();
        while (it.hasNext()) {
            arrayList.add(messageDigest.digest((byte[]) it.next()));
        }
        return arrayList;
    }
}
