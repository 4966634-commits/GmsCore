package com.heytap.httpdns.webkit.extension.api;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.uqg;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/httpdns/webkit/extension/api/RedirectFollowUpHandlerImpl;", "Lcom/oplus/aiunit/vision/uqg;", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "heyCenter", "<init>", "(Lcom/heytap/nearx/taphttp/core/HeyCenter;)V", "Lcom/oplus/aiunit/vision/n2b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "getLogger", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "b", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "c", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class RedirectFollowUpHandlerImpl implements uqg {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: b, reason: from kotlin metadata */
    public final HeyCenter heyCenter;

    public RedirectFollowUpHandlerImpl(@NotNull HeyCenter heyCenter) {
        Intrinsics.checkNotNullParameter(heyCenter, "heyCenter");
        this.heyCenter = heyCenter;
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.webkit.extension.api.RedirectFollowUpHandlerImpl$logger$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final n2b invoke() {
                return this.this$0.heyCenter.getLogger();
            }
        });
    }
}
