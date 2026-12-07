package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/wearable/linkservice/sdk/Node;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/wearable/linkservice/sdk/Node;)Z", "lib_heytapconnect_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class cvc {
    public static final boolean a(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "<this>");
        if (node.getMainModule() == null) {
            return false;
        }
        if (node.getMainModule().getState() == 2) {
            return true;
        }
        Module stubModule = node.getStubModule();
        return stubModule != null && stubModule.getState() == 2;
    }
}
