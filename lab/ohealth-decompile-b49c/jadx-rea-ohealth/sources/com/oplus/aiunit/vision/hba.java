package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.insight.service.InsightQueryService;
import insight.IInsightQueryService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/hba;", "Lcom/oplus/aiunit/vision/vo9;", "Linsight/IInsightQueryService;", "<init>", "()V", "f", "()Linsight/IInsightQueryService;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/insight/service/InsightQueryService;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/insight/service/InsightQueryService;", "queryServiceImpl", "j", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hba implements vo9<IInsightQueryService> {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy queryServiceImpl = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gba
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return hba.g();
        }
    });

    public static final InsightQueryService g() {
        return new InsightQueryService();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("InsightQueryApiProvider", "onDestroy");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("InsightQueryApiProvider", "onCreate");
    }

    public final InsightQueryService e() {
        return (InsightQueryService) this.queryServiceImpl.getValue();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public IInsightQueryService c() {
        return e();
    }
}
