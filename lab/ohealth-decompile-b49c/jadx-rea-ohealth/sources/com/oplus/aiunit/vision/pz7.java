package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\n\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/pz7;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "b", "J", "getBackgroundTop-0d7_KjU", "()J", "BackgroundTop", "c", "getBackgroundBottom-0d7_KjU", "BackgroundBottom", "Landroidx/compose/ui/graphics/Brush;", "d", "Landroidx/compose/ui/graphics/Brush;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroidx/compose/ui/graphics/Brush;", "BackgroundBrush", "e", "BorderColor", "Landroidx/compose/ui/unit/Dp;", "f", UserInfo.SEX_FEMALE, "()F", "BorderWidth", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatWindowDataPanelStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatWindowDataPanelStyle.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowDataPanelStyle\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,29:1\n164#2:30\n*S KotlinDebug\n*F\n+ 1 FloatWindowDataPanelStyle.kt\ncom/heytap/sports/cast/floatwindow/FloatWindowDataPanelStyle\n*L\n27#1:30\n*E\n"})
/* loaded from: classes7.dex */
public final class pz7 {

    @NotNull
    public static final pz7 a = new pz7();

    /* renamed from: b, reason: from kotlin metadata */
    public static final long BackgroundTop;

    /* renamed from: c, reason: from kotlin metadata */
    public static final long BackgroundBottom;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Brush BackgroundBrush;

    /* renamed from: e, reason: from kotlin metadata */
    public static final long BorderColor;

    /* renamed from: f, reason: from kotlin metadata */
    public static final float BorderWidth;

    static {
        long jColor = ColorKt.Color(4194304000L);
        BackgroundTop = jColor;
        long jColor2 = ColorKt.Color(3845337907L);
        BackgroundBottom = jColor2;
        BackgroundBrush = Brush.Companion.m2016verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(jColor), Color.m2049boximpl(jColor2)}), 0.0f, 0.0f, 0, 14, (Object) null);
        BorderColor = ColorKt.Color(352321535);
        BorderWidth = Dp.m4370constructorimpl((float) 0.5d);
    }

    @NotNull
    public final Brush a() {
        return BackgroundBrush;
    }

    public final long b() {
        return BorderColor;
    }

    public final float c() {
        return BorderWidth;
    }
}
