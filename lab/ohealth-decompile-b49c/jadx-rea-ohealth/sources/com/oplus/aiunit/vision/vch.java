package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/compose/ui/Modifier;Landroid/content/Context;)Landroidx/compose/ui/Modifier;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureCard.kt\ncom/heytap/sports/record/details/running/card/RunningPostureCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,39:1\n154#2:40\n154#2:41\n154#2:42\n*S KotlinDebug\n*F\n+ 1 RunningPostureCard.kt\ncom/heytap/sports/record/details/running/card/RunningPostureCardKt\n*L\n32#1:40\n37#1:41\n39#1:42\n*E\n"})
/* loaded from: classes7.dex */
public final class vch {
    @NotNull
    public static final Modifier a(@NotNull Modifier modifier, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        float f = 16;
        Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null);
        long jColor = ColorKt.Color(context.getColor(com.heytap.sports.R$color.sports_step_card_card_view_bg));
        float f2 = 14;
        return modifier.then(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(modifierWrapContentHeight$default, jColor, RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(f)));
    }
}
