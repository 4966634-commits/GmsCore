package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.heytap.health.video.depth.MaskedSlotOverlayVideoView;
import com.heytap.health.video.depth.PlainOverlayVideoView;
import com.heytap.health.video.depth.SplitPortraitOverlayVideoView;
import com.oplus.aiunit.vision.bm5;
import com.oplus.aiunit.vision.dzd;
import java.io.FileNotFoundException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017JW\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0019Jk\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010 \u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b \u0010!J-\u0010#\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J1\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0'2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J+\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b/\u0010+J5\u00102\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103J'\u00108\u001a\u00020,2\u0006\u00105\u001a\u0002042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109JQ\u0010=\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010;\u001a\u00020:2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010<\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/bm5;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/zgo;", "editor", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "previewHostWidthPx", "layerZ", "", "alpha", "", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_LAYOUT, "", "b", "(Lcom/oplus/aiunit/vision/zgo;Landroid/content/Context;Landroid/net/Uri;IIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;Lcom/oplus/aiunit/vision/dzd$e;)J", "c", "(Lcom/oplus/aiunit/vision/zgo;Landroid/content/Context;Landroid/net/Uri;IIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "maskThreshold", "maskSoftness", "d", "(Lcom/oplus/aiunit/vision/zgo;Landroid/content/Context;Landroid/net/Uri;IFFIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "e", "(Lcom/oplus/aiunit/vision/zgo;Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd$c;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "overlayId", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/zgo;JLcom/oplus/aiunit/vision/dzd$c;Landroid/content/Context;)Z", "intrinsicW", "intrinsicH", "Lkotlin/Pair;", "k", "(III)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Pair;", "", "n", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd$c;)V", CmcdData.OBJECT_TYPE_MANIFEST, "playUri", "portraitOnlySampling", "j", "(Landroid/content/Context;Landroid/net/Uri;Z)Lkotlin/Pair;", "Lcom/heytap/health/video/depth/MaskedSlotOverlayVideoView;", "view", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "f", "(Lcom/heytap/health/video/depth/MaskedSlotOverlayVideoView;Lcom/oplus/aiunit/vision/dzd$c;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)V", "Lcom/heytap/health/video/depth/ExoOverlayVideoView;", "overlay", "rotationDegrees", "g", "(Lcom/oplus/aiunit/vision/zgo;Lcom/heytap/health/video/depth/ExoOverlayVideoView;Landroid/net/Uri;IIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthOverlayAttachmentBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthOverlayAttachmentBuilders.kt\ncom/heytap/health/video/api/DepthOverlayAttachmentBuilders\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1#2:382\n*E\n"})
/* loaded from: classes10.dex */
public final class bm5 {

    @NotNull
    public static final bm5 a = new bm5();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlOverlayVideoKind.values().length];
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/bm5$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements View.OnAttachStateChangeListener {
        public final /* synthetic */ zgo i;
        public final /* synthetic */ ExoOverlayVideoView j;

        public b(zgo zgoVar, ExoOverlayVideoView exoOverlayVideoView) {
            this.i = zgoVar;
            this.j = exoOverlayVideoView;
        }

        public static final void b(zgo zgoVar, View view, ExoOverlayVideoView exoOverlayVideoView, b bVar) {
            if (zgoVar.K0(view)) {
                return;
            }
            exoOverlayVideoView.x();
            view.removeOnAttachStateChangeListener(bVar);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(final View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            final zgo zgoVar = this.i;
            final ExoOverlayVideoView exoOverlayVideoView = this.j;
            v.post(new Runnable() { // from class: com.oplus.aiunit.vision.cm5
                @Override // java.lang.Runnable
                public final void run() {
                    bm5.b.b(zgoVar, v, exoOverlayVideoView, this);
                }
            });
        }
    }

    public static final Unit h(ExoOverlayVideoView exoOverlayVideoView) {
        exoOverlayVideoView.w();
        return Unit.INSTANCE;
    }

    public final long b(@NotNull zgo editor, @NotNull Context context, @NotNull Uri uri, int previewHostWidthPx, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack, @Nullable dzd.RectLayout layout) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ImageView imageView = new ImageView(context);
        imageView.setTag(pm5.a.a(), uri);
        imageView.setImageURI(uri);
        if (layout != null) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(layout.getWidthPx(), 1), RangesKt.coerceAtLeast(layout.getHeightPx(), 1));
            layoutParams.leftMargin = layout.getLeftPx();
            layoutParams.topMargin = layout.getTopPx();
            imageView.setLayoutParams(layoutParams);
        } else {
            bm5 bm5Var = a;
            Pair<Integer, Integer> pairI = bm5Var.i(context, uri);
            if (pairI == null) {
                return -1L;
            }
            Pair<Integer, Integer> pairK = bm5Var.k(previewHostWidthPx, pairI.getFirst().intValue(), pairI.getSecond().intValue());
            int iIntValue = pairK.component1().intValue();
            int iIntValue2 = pairK.component2().intValue();
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setAdjustViewBounds(true);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(iIntValue, iIntValue2, 17));
        }
        return editor.k0(imageView, layerZ, alpha, includeInExport, exportTrack);
    }

    public final long c(@NotNull zgo editor, @NotNull Context context, @NotNull Uri uri, int previewHostWidthPx, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Pair<Integer, Integer> pairM = m(context, uri);
        if (pairM == null) {
            return -1L;
        }
        int iA = zn5.a.a(context, uri);
        Pair<Integer, Integer> pairK = k(previewHostWidthPx, pairM.getFirst().intValue(), pairM.getSecond().intValue());
        int iIntValue = pairK.component1().intValue();
        int iIntValue2 = pairK.component2().intValue();
        PlainOverlayVideoView plainOverlayVideoView = new PlainOverlayVideoView(context, null, 2, null);
        plainOverlayVideoView.setLayoutParams(new FrameLayout.LayoutParams(iIntValue, iIntValue2, 17));
        return g(editor, plainOverlayVideoView, uri, iA, layerZ, alpha, includeInExport, exportTrack);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(@NotNull zgo editor, @NotNull Context context, @NotNull Uri uri, int previewHostWidthPx, float maskThreshold, float maskSoftness, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        zn5 zn5Var = zn5.a;
        Pair<Integer, Integer> pairB = zn5Var.b(context, uri);
        if (pairB == null) {
            return -1L;
        }
        int iA = zn5Var.a(context, uri);
        Pair<Integer, Integer> pairK = k(previewHostWidthPx, pairB.getFirst().intValue(), pairB.getSecond().intValue());
        int iIntValue = pairK.component1().intValue();
        int iIntValue2 = pairK.component2().intValue();
        SplitPortraitOverlayVideoView splitPortraitOverlayVideoView = new SplitPortraitOverlayVideoView(context, null, 2, 0 == true ? 1 : 0);
        splitPortraitOverlayVideoView.setLayoutParams(new FrameLayout.LayoutParams(iIntValue, iIntValue2, 17));
        splitPortraitOverlayVideoView.D(maskThreshold, maskSoftness);
        return g(editor, splitPortraitOverlayVideoView, uri, iA, layerZ, alpha, includeInExport, exportTrack);
    }

    public final long e(@NotNull zgo editor, @NotNull Context context, @NotNull dzd.MaskedSlotVideo spec, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        MaskedSlotOverlayPlan maskedSlotOverlayPlanA = MaskedSlotOverlayPlan.INSTANCE.a(spec);
        Uri playUri = maskedSlotOverlayPlanA.getPlayUri();
        Pair<Integer, Integer> pairJ = j(context, playUri, spec.getPortraitOnlySampling());
        if (pairJ == null) {
            return -1L;
        }
        int iA = zn5.a.a(context, playUri);
        TextureWindowState textureWindowStateA = gab.a.a(spec, pairJ.getFirst().intValue(), pairJ.getSecond().intValue());
        dzd.RectLayout layout = spec.getLayout();
        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = new MaskedSlotOverlayVideoView(context, null, maskedSlotOverlayPlanA.getKind(), 2, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(RangesKt.coerceAtLeast(layout.getWidthPx(), 1), RangesKt.coerceAtLeast(layout.getHeightPx(), 1));
        layoutParams.leftMargin = layout.getLeftPx();
        layoutParams.topMargin = layout.getTopPx();
        maskedSlotOverlayVideoView.setLayoutParams(layoutParams);
        maskedSlotOverlayVideoView.E(spec.getForegroundSlotMask(), spec.getBackgroundSlotMask(), spec.getContentScale(), spec.getContentTranslateX(), spec.getContentTranslateY(), spec.getContentViewWidth(), spec.getContentViewHeight(), textureWindowStateA, spec.getMaskOutsideVideoAlpha(), spec.getOpaqueInsideSlotMask());
        maskedSlotOverlayVideoView.setPortraitOnlySampling(spec.getPortraitOnlySampling());
        a.f(maskedSlotOverlayVideoView, spec, maskedSlotOverlayPlanA.getKind());
        return g(editor, maskedSlotOverlayVideoView, playUri, iA, layerZ, alpha, includeInExport, exportTrack);
    }

    public final void f(MaskedSlotOverlayVideoView view, dzd.MaskedSlotVideo spec, GlOverlayVideoKind kind) {
        switch (a.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                view.D(spec.getMaskThreshold(), spec.getMaskSoftness());
                view.setOutlineParams(spec.getOutlineParams());
                return;
            case 2:
                view.D(spec.getMaskThreshold(), spec.getMaskSoftness());
                return;
            case 3:
                if (spec.getPortraitOnlySampling()) {
                    view.D(spec.getMaskThreshold(), spec.getMaskSoftness());
                    return;
                }
                return;
            case 4:
                view.setOutlineParams(spec.getOutlineParams());
                return;
            case 5:
            case 6:
                throw new IllegalStateException(("MaskedSlot view cannot use kind=" + kind).toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final long g(zgo editor, final ExoOverlayVideoView overlay, Uri uri, int rotationDegrees, int layerZ, float alpha, boolean includeInExport, DepthOverlayExportTrack exportTrack) {
        long jK0 = editor.k0(overlay, layerZ, alpha, includeInExport, exportTrack);
        if (jK0 < 0) {
            return jK0;
        }
        overlay.v(uri, rotationDegrees);
        Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.am5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return bm5.h(overlay);
            }
        };
        editor.s0(overlay, function0);
        function0.invoke();
        overlay.addOnAttachStateChangeListener(new b(editor, overlay));
        return jK0;
    }

    @Nullable
    public final Pair<Integer, Integer> i(@NotNull Context context, @NotNull Uri uri) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    int i = options.outWidth;
                    int i2 = options.outHeight;
                    Pair<Integer, Integer> pair = (i <= 0 || i2 <= 0) ? null : TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                    return pair;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final Pair<Integer, Integer> j(Context context, Uri playUri, boolean portraitOnlySampling) {
        return portraitOnlySampling ? zn5.a.b(context, playUri) : m(context, playUri);
    }

    @NotNull
    public final Pair<Integer, Integer> k(int previewHostWidthPx, int intrinsicW, int intrinsicH) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(previewHostWidthPx, 1);
        if (intrinsicW <= 0 || intrinsicH <= 0) {
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast / 3, 1);
            return TuplesKt.to(Integer.valueOf(iCoerceAtLeast2), Integer.valueOf(iCoerceAtLeast2));
        }
        float f = iCoerceAtLeast;
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(f / 3.0f), 1)), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(((intrinsicH * f) / intrinsicW) / 3.0f), 1)));
    }

    public final boolean l(@NotNull zgo editor, long overlayId, @NotNull dzd.MaskedSlotVideo spec, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(context, "context");
        View viewJ = editor.J(overlayId);
        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = viewJ instanceof MaskedSlotOverlayVideoView ? (MaskedSlotOverlayVideoView) viewJ : null;
        if (maskedSlotOverlayVideoView == null) {
            return false;
        }
        MaskedSlotOverlayPlan maskedSlotOverlayPlanA = MaskedSlotOverlayPlan.INSTANCE.a(spec);
        Pair<Integer, Integer> pairJ = j(context, maskedSlotOverlayPlanA.getPlayUri(), spec.getPortraitOnlySampling());
        if (pairJ == null) {
            pairJ = TuplesKt.to(0, 0);
        }
        maskedSlotOverlayVideoView.E(spec.getForegroundSlotMask(), spec.getBackgroundSlotMask(), spec.getContentScale(), spec.getContentTranslateX(), spec.getContentTranslateY(), spec.getContentViewWidth(), spec.getContentViewHeight(), gab.a.a(spec, pairJ.getFirst().intValue(), pairJ.getSecond().intValue()), spec.getMaskOutsideVideoAlpha(), spec.getOpaqueInsideSlotMask());
        maskedSlotOverlayVideoView.setPortraitOnlySampling(spec.getPortraitOnlySampling());
        f(maskedSlotOverlayVideoView, spec, maskedSlotOverlayPlanA.getKind());
        return true;
    }

    @Nullable
    public final Pair<Integer, Integer> m(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        zn5 zn5Var = zn5.a;
        Pair<Integer, Integer> pairC = zn5Var.c(context, uri);
        if (pairC == null) {
            return null;
        }
        int iA = zn5Var.a(context, uri);
        return (iA == 90 || iA == 270) ? TuplesKt.to(pairC.getSecond(), pairC.getFirst()) : pairC;
    }

    public final void n(@NotNull Context context, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(spec, "spec");
        zn5.a.d(context, MaskedSlotOverlayPlan.INSTANCE.a(spec).getPlayUri());
    }
}
