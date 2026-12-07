package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.homev4.cards.insight.recycle.InsightAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\"\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/hsn;", "", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/homev4/cards/insight/recycle/InsightAdapter;", "insightAdapter", "", "b", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/heytap/health/homev4/cards/insight/recycle/InsightAdapter;)V", "c", "", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "d", "(I)V", "insightCardPos", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hsn {

    /* renamed from: b, reason: from kotlin metadata */
    public static int insightCardPos;

    @NotNull
    public static final hsn a = new hsn();
    public static final int c = 8;

    public final int a() {
        return insightCardPos;
    }

    public final void b(@NotNull RecyclerView recyclerView, @NotNull InsightAdapter insightAdapter) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(insightAdapter, "insightAdapter");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        f2b.o("InsightTrackUtil", "reportCardShow " + itemCount + ", insightCardPos:" + insightCardPos);
        for (int i = 0; i < itemCount; i++) {
            String strB = insightAdapter.B(i);
            f2b.c("InsightTrackUtil", "reportCardShow name:" + strB);
            if (strB.length() > 0) {
                pqc.d().a("moduleid", Integer.valueOf(insightCardPos)).a("element", strB).a("home_card_name", "健康智眼").b();
            }
        }
    }

    public final void c() {
        pqc.a().a("moduleid", Integer.valueOf(insightCardPos)).a("position1", 1).a("home_card_name", "健康智眼").b();
    }

    public final void d(int i) {
        insightCardPos = i;
    }
}
