package com.heytap.health.video.depth;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR<\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/video/depth/SplitPortraitOverlayVideoView;", "Lcom/heytap/health/video/depth/ExoOverlayVideoView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "threshold", "softness", "", "D", "(FF)V", "Lkotlin/Pair;", "value", "t", "Lkotlin/Pair;", "getExportMaskEdge", "()Lkotlin/Pair;", "exportMaskEdge", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SplitPortraitOverlayVideoView extends ExoOverlayVideoView {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public Pair<Float, Float> exportMaskEdge;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SplitPortraitOverlayVideoView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D(float threshold, float softness) {
        this.exportMaskEdge = TuplesKt.to(Float.valueOf(threshold), Float.valueOf(softness));
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.a();
        }
    }

    @NotNull
    public final Pair<Float, Float> getExportMaskEdge() {
        return this.exportMaskEdge;
    }

    public /* synthetic */ SplitPortraitOverlayVideoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SplitPortraitOverlayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, GlOverlayVideoKind.SPLIT_PORTRAIT);
        Intrinsics.checkNotNullParameter(context, "context");
        this.exportMaskEdge = TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.08f));
    }
}
