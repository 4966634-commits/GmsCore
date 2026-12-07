package com.oplus.aiunit.vision;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.compose.scope.BorderSide;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/unit/Dp;", "borderWidth", "Lcom/heytap/sporthealth/blib/compose/scope/BorderSide;", "side", "", "b", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLcom/heytap/sporthealth/blib/compose/scope/BorderSide;)V", "dashWidth", "dashGap", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLcom/heytap/sporthealth/blib/compose/scope/BorderSide;)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class rk6 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BorderSide.values().length];
            try {
                iArr[BorderSide.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BorderSide.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BorderSide.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BorderSide.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a(@NotNull DrawScope drawRectBorder, long j, float f, float f2, float f3, @NotNull BorderSide side) {
        Intrinsics.checkNotNullParameter(drawRectBorder, "$this$drawRectBorder");
        Intrinsics.checkNotNullParameter(side, "side");
        float fMo305toPx0680j_4 = drawRectBorder.mo305toPx0680j_4(f);
        float fMo305toPx0680j_42 = drawRectBorder.mo305toPx0680j_4(f2);
        float fMo305toPx0680j_43 = drawRectBorder.mo305toPx0680j_4(f3);
        float fM1887getWidthimpl = Size.m1887getWidthimpl(drawRectBorder.mo2602getSizeNHjbRc());
        float fM1884getHeightimpl = Size.m1884getHeightimpl(drawRectBorder.mo2602getSizeNHjbRc());
        int i = a.$EnumSwitchMapping$0[side.ordinal()];
        if (i == 1) {
            Path Path = AndroidPath_androidKt.Path();
            Path.moveTo(0.0f, 0.0f);
            Path.lineTo(fM1887getWidthimpl, 0.0f);
            DrawScope.m2593drawPathLG529CI$default(drawRectBorder, Path, j, 0.0f, new Stroke(fMo305toPx0680j_4, 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{fMo305toPx0680j_42, fMo305toPx0680j_43}, 0.0f), 14, null), null, 0, 52, null);
            return;
        }
        if (i == 2) {
            Path Path2 = AndroidPath_androidKt.Path();
            Path2.moveTo(0.0f, fM1884getHeightimpl);
            Path2.lineTo(fM1887getWidthimpl, fM1884getHeightimpl);
            DrawScope.m2593drawPathLG529CI$default(drawRectBorder, Path2, j, 0.0f, new Stroke(fMo305toPx0680j_4, 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{fMo305toPx0680j_42, fMo305toPx0680j_43}, 0.0f), 14, null), null, 0, 52, null);
            return;
        }
        if (i == 3) {
            Path Path3 = AndroidPath_androidKt.Path();
            Path3.moveTo(0.0f, 0.0f);
            Path3.lineTo(0.0f, fM1884getHeightimpl);
            DrawScope.m2593drawPathLG529CI$default(drawRectBorder, Path3, j, 0.0f, new Stroke(fMo305toPx0680j_4, 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{fMo305toPx0680j_42, fMo305toPx0680j_43}, 0.0f), 14, null), null, 0, 52, null);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Path Path4 = AndroidPath_androidKt.Path();
        Path4.moveTo(fM1887getWidthimpl, 0.0f);
        Path4.lineTo(fM1887getWidthimpl, fM1884getHeightimpl);
        DrawScope.m2593drawPathLG529CI$default(drawRectBorder, Path4, j, 0.0f, new Stroke(fMo305toPx0680j_4, 0.0f, 0, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{fMo305toPx0680j_42, fMo305toPx0680j_43}, 0.0f), 14, null), null, 0, 52, null);
    }

    public static final void b(@NotNull DrawScope drawRectBorder, long j, float f, @NotNull BorderSide side) {
        Intrinsics.checkNotNullParameter(drawRectBorder, "$this$drawRectBorder");
        Intrinsics.checkNotNullParameter(side, "side");
        float fMo305toPx0680j_4 = drawRectBorder.mo305toPx0680j_4(f);
        float fM1887getWidthimpl = Size.m1887getWidthimpl(drawRectBorder.mo2602getSizeNHjbRc());
        float fM1884getHeightimpl = Size.m1884getHeightimpl(drawRectBorder.mo2602getSizeNHjbRc());
        int i = a.$EnumSwitchMapping$0[side.ordinal()];
        if (i == 1) {
            DrawScope.m2597drawRectnJ9OG0$default(drawRectBorder, j, OffsetKt.Offset(0.0f, 0.0f), SizeKt.Size(fM1887getWidthimpl, fMo305toPx0680j_4), 0.0f, null, null, 0, 120, null);
            return;
        }
        if (i == 2) {
            DrawScope.m2597drawRectnJ9OG0$default(drawRectBorder, j, OffsetKt.Offset(0.0f, fM1884getHeightimpl - fMo305toPx0680j_4), SizeKt.Size(fM1887getWidthimpl, fMo305toPx0680j_4), 0.0f, null, null, 0, 120, null);
        } else if (i == 3) {
            DrawScope.m2597drawRectnJ9OG0$default(drawRectBorder, j, OffsetKt.Offset(0.0f, 0.0f), SizeKt.Size(fMo305toPx0680j_4, fM1884getHeightimpl), 0.0f, null, null, 0, 120, null);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            DrawScope.m2597drawRectnJ9OG0$default(drawRectBorder, j, OffsetKt.Offset(fM1887getWidthimpl - fMo305toPx0680j_4, 0.0f), SizeKt.Size(fMo305toPx0680j_4, fM1884getHeightimpl), 0.0f, null, null, 0, 120, null);
        }
    }
}
