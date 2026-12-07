package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportOverlayBandSlot;
import com.oplus.aiunit.vision.l97;
import com.oplus.aiunit.vision.m97;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJo\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00122\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u008f\u0001\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0018\u00010\u00122\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00152\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/v97;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qa7;", "state", "Landroid/graphics/Bitmap;", "bitmap", "", "overlayTexIdHolder", "", "r", "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;[I)V", "q", "belowOverlayBitmap", "aboveOverlayBitmap", "", "overlayTexId", "Lkotlin/Function1;", "drawForeground", "beforeDraw", "Lkotlin/Function0;", "applyOutline", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)I", "drawBackground", "backgroundOverlayBitmap", "g", "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;)I", "k", "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)I", "f", "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;ILkotlin/jvm/functions/Function1;)I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportDepthTrackComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportDepthTrackComposer\n*L\n1#1,244:1\n92#1,8:245\n92#1,8:253\n*S KotlinDebug\n*F\n+ 1 ExportDepthTrackComposer.kt\ncom/heytap/health/video/internal/export/gl/ExportDepthTrackComposer\n*L\n107#1:245,8\n118#1:253,8\n*E\n"})
/* loaded from: classes10.dex */
public final class v97 {

    @NotNull
    public static final v97 a = new v97();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportOverlayBandSlot.values().length];
            try {
                iArr[ExportOverlayBandSlot.BELOW_PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportOverlayBandSlot.ABOVE_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportOverlayBandSlot.BACKGROUND_TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int h(v97 v97Var, qa7 qa7Var, Bitmap bitmap, Bitmap bitmap2, int i, Function1 function1, Function1 function12, Function1 function13, Function0 function0, Bitmap bitmap3, int i2, Object obj) {
        if ((i2 & 64) != 0) {
            function13 = null;
        }
        if ((i2 & 128) != 0) {
            function0 = null;
        }
        if ((i2 & 256) != 0) {
            bitmap3 = null;
        }
        return v97Var.g(qa7Var, bitmap, bitmap2, i, function1, function12, function13, function0, bitmap3);
    }

    public static final Unit i(Function1 function1, Function0 function0, qa7 s) {
        Intrinsics.checkNotNullParameter(s, "s");
        function1.invoke(s);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Bitmap j(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, ExportOverlayBandSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        int i = a.$EnumSwitchMapping$0[slot.ordinal()];
        if (i == 1) {
            return bitmap2;
        }
        if (i == 2) {
            return bitmap3;
        }
        if (i == 3) {
            return bitmap;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int m(v97 v97Var, qa7 qa7Var, Bitmap bitmap, Bitmap bitmap2, int i, Function1 function1, Function1 function12, Function0 function0, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            function12 = null;
        }
        if ((i2 & 64) != 0) {
            function0 = null;
        }
        return v97Var.l(qa7Var, bitmap, bitmap2, i, function1, function12, function0);
    }

    public static final Unit n(qa7 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final Unit o(Function1 function1, Function0 function0, qa7 s) {
        Intrinsics.checkNotNullParameter(s, "s");
        function1.invoke(s);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Bitmap p(Bitmap bitmap, Bitmap bitmap2, ExportOverlayBandSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        int i = a.$EnumSwitchMapping$0[slot.ordinal()];
        if (i == 1) {
            return bitmap;
        }
        if (i == 2) {
            return bitmap2;
        }
        if (i == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int f(@NotNull qa7 state, @Nullable Bitmap backgroundOverlayBitmap, int overlayTexId, @NotNull Function1<? super qa7, Unit> drawBackground) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(drawBackground, "drawBackground");
        xa7 xa7Var = xa7.a;
        xa7Var.b(state);
        drawBackground.invoke(state);
        int[] iArr = {overlayTexId};
        q(state, backgroundOverlayBitmap, iArr);
        xa7Var.H();
        return iArr[0];
    }

    public final int g(@NotNull qa7 state, @Nullable final Bitmap belowOverlayBitmap, @Nullable final Bitmap aboveOverlayBitmap, int overlayTexId, @NotNull Function1<? super qa7, Unit> drawBackground, @NotNull final Function1<? super qa7, Unit> drawForeground, @Nullable Function1<? super qa7, Unit> beforeDraw, @Nullable final Function0<Unit> applyOutline, @Nullable final Bitmap backgroundOverlayBitmap) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(drawBackground, "drawBackground");
        Intrinsics.checkNotNullParameter(drawForeground, "drawForeground");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(m97.a.a);
        if (backgroundOverlayBitmap != null) {
            listCreateListBuilder.add(new m97.OverlayBand(ExportOverlayBandSlot.BACKGROUND_TRACK));
        }
        if (belowOverlayBitmap != null) {
            listCreateListBuilder.add(new m97.OverlayBand(ExportOverlayBandSlot.BELOW_PORTRAIT));
        }
        listCreateListBuilder.add(m97.b.a);
        if (aboveOverlayBitmap != null) {
            listCreateListBuilder.add(new m97.OverlayBand(ExportOverlayBandSlot.ABOVE_PORTRAIT));
        }
        return l97.a.a(state, new ExportComposePlan(CollectionsKt.build(listCreateListBuilder)), overlayTexId, new l97.StageDrawers(drawBackground, new Function1() { // from class: com.oplus.aiunit.vision.t97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v97.i(drawForeground, applyOutline, (qa7) obj);
            }
        }, beforeDraw), new Function1() { // from class: com.oplus.aiunit.vision.u97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v97.j(backgroundOverlayBitmap, belowOverlayBitmap, aboveOverlayBitmap, (ExportOverlayBandSlot) obj);
            }
        });
    }

    public final int k(@NotNull qa7 state, @Nullable Bitmap belowOverlayBitmap, @Nullable Bitmap aboveOverlayBitmap, int overlayTexId) {
        Intrinsics.checkNotNullParameter(state, "state");
        xa7 xa7Var = xa7.a;
        xa7Var.b(state);
        int[] iArr = {overlayTexId};
        r(state, belowOverlayBitmap, iArr);
        q(state, aboveOverlayBitmap, iArr);
        xa7Var.H();
        return iArr[0];
    }

    public final int l(@NotNull qa7 state, @Nullable final Bitmap belowOverlayBitmap, @Nullable final Bitmap aboveOverlayBitmap, int overlayTexId, @NotNull final Function1<? super qa7, Unit> drawForeground, @Nullable Function1<? super qa7, Unit> beforeDraw, @Nullable final Function0<Unit> applyOutline) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(drawForeground, "drawForeground");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (belowOverlayBitmap != null) {
            listCreateListBuilder.add(new m97.OverlayBand(ExportOverlayBandSlot.BELOW_PORTRAIT));
        }
        listCreateListBuilder.add(m97.b.a);
        if (aboveOverlayBitmap != null) {
            listCreateListBuilder.add(new m97.OverlayBand(ExportOverlayBandSlot.ABOVE_PORTRAIT));
        }
        return l97.a.b(state, new ExportComposePlan(CollectionsKt.build(listCreateListBuilder)), overlayTexId, new l97.StageDrawers(new Function1() { // from class: com.oplus.aiunit.vision.q97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v97.n((qa7) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.r97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v97.o(drawForeground, applyOutline, (qa7) obj);
            }
        }, beforeDraw), new Function1() { // from class: com.oplus.aiunit.vision.s97
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v97.p(belowOverlayBitmap, aboveOverlayBitmap, (ExportOverlayBandSlot) obj);
            }
        });
    }

    public final void q(@NotNull qa7 state, @Nullable Bitmap bitmap, @NotNull int[] overlayTexIdHolder) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(overlayTexIdHolder, "overlayTexIdHolder");
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        try {
            xa7.a.v(state, bitmap, overlayTexIdHolder);
        } finally {
            GLES20.glDisable(3042);
        }
    }

    public final void r(@NotNull qa7 state, @Nullable Bitmap bitmap, @NotNull int[] overlayTexIdHolder) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(overlayTexIdHolder, "overlayTexIdHolder");
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        try {
            xa7.a.v(state, bitmap, overlayTexIdHolder);
        } finally {
            GLES20.glDisable(3042);
        }
    }
}
