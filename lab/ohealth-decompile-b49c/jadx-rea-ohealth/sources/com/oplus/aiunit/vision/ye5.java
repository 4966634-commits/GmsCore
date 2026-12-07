package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/ye5;", "Lcom/oplus/aiunit/vision/zv9;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/a7h;", "router", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/a7h;)Z", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ye5 implements zv9 {
    @Override // com.oplus.aiunit.vision.zv9
    public boolean a(@NotNull Context context, @NotNull RouterData router) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(router, "router");
        Intent intentAddFlags = new Intent(context, router.a()).putExtra("$webext_uri", router.getUri()).putExtra("$webext_fragment", router.d()).putExtra("$webext_ext_bundle", router.getExtBundle()).addFlags(router.getFlag());
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "Intent(context, router.a…   .addFlags(router.flag)");
        context.startActivity(intentAddFlags);
        return true;
    }
}
