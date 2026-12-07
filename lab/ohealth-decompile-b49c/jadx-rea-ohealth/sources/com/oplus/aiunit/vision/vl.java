package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.zoh;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/vl;", "Lcom/oplus/aiunit/vision/ro9;", "<init>", "()V", "", "getSsoid", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "b", "c", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class vl implements ro9 {
    @Override // com.oplus.aiunit.vision.ro9
    public boolean a() {
        zoh.Companion companion = zoh.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        boolean zB = companion.b(contextA);
        wm4.c("AccountDelegateImpl", "salesMode:" + zB);
        return zB;
    }

    @Override // com.oplus.aiunit.vision.ro9
    public boolean b() {
        return iln.d();
    }

    @Override // com.oplus.aiunit.vision.ro9
    @NotNull
    public String c() {
        String strN = bm.a().n();
        Intrinsics.checkNotNullExpressionValue(strN, "noAccountSsoid(...)");
        return strN;
    }

    @Override // com.oplus.aiunit.vision.ro9
    @Nullable
    public String getSsoid() {
        return bm.a().getSsoid();
    }
}
