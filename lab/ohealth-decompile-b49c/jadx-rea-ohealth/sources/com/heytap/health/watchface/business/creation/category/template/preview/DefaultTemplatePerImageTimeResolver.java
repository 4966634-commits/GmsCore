package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.PerImageTimeResolveRequest;
import com.oplus.aiunit.vision.PerImageTimeResolveResult;
import com.oplus.aiunit.vision.ah5;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.tym;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/DefaultTemplatePerImageTimeResolver;", "Lcom/oplus/aiunit/vision/tym;", "Lcom/oplus/aiunit/vision/m2n;", "timeStyleResolver", "<init>", "(Lcom/oplus/aiunit/vision/m2n;)V", "Lcom/oplus/aiunit/vision/qnm;", "template", "", "Lcom/oplus/aiunit/vision/mbe;", "requests", "Lcom/oplus/aiunit/vision/nbe;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qnm;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/m2n;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DefaultTemplatePerImageTimeResolver implements tym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final m2n timeStyleResolver;

    public DefaultTemplatePerImageTimeResolver(@NotNull m2n timeStyleResolver) {
        Intrinsics.checkNotNullParameter(timeStyleResolver, "timeStyleResolver");
        this.timeStyleResolver = timeStyleResolver;
    }

    @Override // com.oplus.aiunit.vision.tym
    @Nullable
    public Object a(@NotNull qnm qnmVar, @NotNull List<PerImageTimeResolveRequest> list, @NotNull Continuation<? super List<PerImageTimeResolveResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new DefaultTemplatePerImageTimeResolver$resolveAll$2(list, this, qnmVar, null), continuation);
    }

    public /* synthetic */ DefaultTemplatePerImageTimeResolver(m2n m2nVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ah5() : m2nVar);
    }
}
