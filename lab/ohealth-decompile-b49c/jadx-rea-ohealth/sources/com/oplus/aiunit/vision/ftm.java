package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewAdapter;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePreviewViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0016\u0010'\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/ftm;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;", "previewAdapter", "Landroidx/viewpager2/widget/ViewPager2;", "previewViewPager", "Lcom/oplus/aiunit/vision/ftm$a;", "callbacks", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;Landroidx/viewpager2/widget/ViewPager2;Lcom/oplus/aiunit/vision/ftm$a;)V", "", TypedValues.AttributesType.S_TARGET, "", "g", "(Ljava/lang/Integer;)V", "f", "()Ljava/lang/Integer;", "", "Lcom/oplus/aiunit/vision/azm;", "frames", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "position", TypedValues.AttributesType.S_FRAME, "", "videoSave", "d", "(ILcom/oplus/aiunit/vision/azm;Z)V", "c", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplatePreviewAdapter;", "b", "Landroidx/viewpager2/widget/ViewPager2;", "Lcom/oplus/aiunit/vision/ftm$a;", "Ljava/lang/Integer;", "pendingPreviewPosition", "e", "Z", "pendingPathPersistAfterFrameSelection", "pendingPathPersistPosition", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditVpRefreshCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditVpRefreshCoordinator.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/TemplateEditVpRefreshCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: classes2.dex */
public final class ftm {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TemplatePreviewAdapter previewAdapter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ViewPager2 previewViewPager;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final a callbacks;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Integer pendingPreviewPosition;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean pendingPathPersistAfterFrameSelection;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Integer pendingPathPersistPosition;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ftm$a;", "", "", "getCurrentPosition", "()I", "position", "", "c", "(I)V", "b", "frameCount", "d", "", "f", "()Z", "", "Lcom/oplus/aiunit/vision/azm;", "frames", "Lkotlin/Pair;", "e", "(Ljava/util/List;)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        boolean a(int position);

        void b(int position);

        void c(int position);

        void d(int frameCount);

        @Nullable
        Pair<Integer, TemplatePreviewFrame> e(@NotNull List<TemplatePreviewFrame> frames);

        boolean f();

        int getCurrentPosition();
    }

    public ftm(@NotNull TemplatePreviewAdapter previewAdapter, @NotNull ViewPager2 previewViewPager, @NotNull a callbacks) {
        Intrinsics.checkNotNullParameter(previewAdapter, "previewAdapter");
        Intrinsics.checkNotNullParameter(previewViewPager, "previewViewPager");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.previewAdapter = previewAdapter;
        this.previewViewPager = previewViewPager;
        this.callbacks = callbacks;
    }

    public static final Unit e(ftm ftmVar, int i, TemplatePreviewFrame templatePreviewFrame) {
        ftmVar.pendingPathPersistAfterFrameSelection = true;
        ftmVar.pendingPathPersistPosition = Integer.valueOf(i);
        hnp.a("TemplateEditActivity", "vp_preview catalog defer remount frameSelection pos=" + i + " pageId=" + templatePreviewFrame.getPageId());
        return Unit.INSTANCE;
    }

    public static final void i(ftm ftmVar, List list, int i, TemplatePreviewFrame templatePreviewFrame) {
        ftmVar.c();
        if (!ftmVar.callbacks.f()) {
            if (!ftmVar.callbacks.a(i)) {
                if (templatePreviewFrame != null) {
                    ftmVar.d(i, templatePreviewFrame, false);
                    return;
                }
                return;
            } else {
                hnp.a("TemplateEditActivity", "vp_preview catalog skipped videoSavePending pos=" + i);
                return;
            }
        }
        Pair<Integer, TemplatePreviewFrame> pairE = ftmVar.callbacks.e(list);
        if (pairE == null) {
            int iCoerceIn = RangesKt.coerceIn(ftmVar.callbacks.getCurrentPosition(), 0, CollectionsKt.getLastIndex(list));
            TemplatePreviewFrame templatePreviewFrame2 = (TemplatePreviewFrame) CollectionsKt.getOrNull(list, iCoerceIn);
            pairE = templatePreviewFrame2 != null ? TuplesKt.to(Integer.valueOf(iCoerceIn), templatePreviewFrame2) : null;
            if (pairE == null) {
                return;
            }
        }
        int iIntValue = pairE.component1().intValue();
        TemplatePreviewFrame templatePreviewFrameComponent2 = pairE.component2();
        if (dzm.a(templatePreviewFrameComponent2)) {
            hnp.a("TemplateEditActivity", "vp_preview videoSave deferred pos=" + iIntValue + " pageId=" + templatePreviewFrameComponent2.getPageId());
            ftmVar.callbacks.b(iIntValue);
        }
    }

    public final void c() {
        Integer num = this.pendingPreviewPosition;
        if (num != null) {
            int iIntValue = num.intValue();
            int j = this.previewAdapter.getJ();
            if (j <= 0) {
                return;
            }
            int iCoerceIn = RangesKt.coerceIn(iIntValue, 0, j - 1);
            this.pendingPreviewPosition = null;
            if (this.callbacks.getCurrentPosition() != iCoerceIn) {
                this.callbacks.c(iCoerceIn);
                this.previewViewPager.setCurrentItem(iCoerceIn, false);
            }
        }
    }

    public final void d(final int position, final TemplatePreviewFrame frame, boolean videoSave) {
        TemplatePreviewViewHolder templatePreviewViewHolderO = this.previewAdapter.o(position);
        if (templatePreviewViewHolderO == null) {
            this.previewAdapter.h(position);
            return;
        }
        hnp.a("TemplateEditActivity", "vp_preview catalog " + templatePreviewViewHolderO.W(frame, videoSave, new Function0() { // from class: com.oplus.aiunit.vision.etm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ftm.e(this.i, position, frame);
            }
        }) + " pos=" + position + " pageId=" + frame.getPageId() + " videoSave=" + videoSave);
    }

    @Nullable
    public final Integer f() {
        if (!this.pendingPathPersistAfterFrameSelection) {
            return null;
        }
        this.pendingPathPersistAfterFrameSelection = false;
        Integer num = this.pendingPathPersistPosition;
        int iIntValue = num != null ? num.intValue() : this.callbacks.getCurrentPosition();
        this.pendingPathPersistPosition = null;
        return Integer.valueOf(iIntValue);
    }

    public final void g(@Nullable Integer target) {
        this.pendingPreviewPosition = target;
        c();
    }

    public final void h(@NotNull final List<TemplatePreviewFrame> frames) {
        Intrinsics.checkNotNullParameter(frames, "frames");
        final int iCoerceIn = frames.isEmpty() ? 0 : RangesKt.coerceIn(this.callbacks.getCurrentPosition(), 0, CollectionsKt.getLastIndex(frames));
        final TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.getOrNull(frames, iCoerceIn);
        this.previewAdapter.submitList(frames, new Runnable() { // from class: com.oplus.aiunit.vision.dtm
            @Override // java.lang.Runnable
            public final void run() {
                ftm.i(this.i, frames, iCoerceIn, templatePreviewFrame);
            }
        });
        if (frames.isEmpty()) {
            this.callbacks.c(0);
        }
        this.callbacks.d(frames.size());
    }
}
