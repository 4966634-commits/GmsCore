package com.oplus.aiunit.vision;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0010\t\n\u0002\b\u0004\u001a×\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00152\u001a\b\u0002\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00170\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aM\u0010$\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0003¢\u0006\u0004\b$\u0010%\u001aM\u0010(\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0003¢\u0006\u0004\b(\u0010)\"\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"", "data", "Landroidx/compose/ui/unit/Dp;", "barHeight", "Landroidx/compose/ui/unit/TextUnit;", "textSize", "Landroidx/compose/ui/graphics/Color;", "textColor", "", "textUseLevelColor", "textPadding", "cursorWidth", "cursorHeight", "cursorColor", "Landroidx/compose/ui/Modifier;", "modifier", "numLabelShow", "numLabelUnderBar", "Lkotlin/Function1;", "", "colorArrInt", "", "levelArr", "", "desArr", "Lkotlin/Function2;", "numLabelFormat", "", "n", "(FFJJZFFFJLandroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;[Ljava/lang/Float;[Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "numLabel", DataCollection.COUNT, "Landroidx/compose/foundation/layout/PaddingValues;", "paddingValues", "textArr", "colorArr", "k", "(ZIJLandroidx/compose/foundation/layout/PaddingValues;[Ljava/lang/String;[Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;I)V", "selectedIndex", "percent", "g", "(IFFFFJ[Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;I)V", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "defaultColorArr", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportLevelProgressBarCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportLevelProgressBarCompose.kt\ncom/heytap/sports/record/details/widget/SportLevelProgressBarComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,328:1\n154#2:329\n154#2:330\n154#2:331\n154#2:332\n154#2:425\n154#2:432\n154#2:473\n154#2:474\n1225#3,6:333\n1225#3,6:339\n1225#3,6:426\n74#4,6:345\n80#4:379\n84#4:384\n74#4,6:433\n80#4:467\n84#4:472\n78#5,11:351\n91#5:383\n78#5,11:391\n91#5:423\n78#5,11:439\n91#5:471\n456#6,8:362\n464#6,3:376\n467#6,3:380\n456#6,8:402\n464#6,3:416\n467#6,3:420\n456#6,8:450\n464#6,3:464\n467#6,3:468\n3737#7,6:370\n3737#7,6:410\n3737#7,6:458\n87#8,6:385\n93#8:419\n97#8:424\n*S KotlinDebug\n*F\n+ 1 SportLevelProgressBarCompose.kt\ncom/heytap/sports/record/details/widget/SportLevelProgressBarComposeKt\n*L\n42#1:329\n46#1:330\n47#1:331\n48#1:332\n179#1:425\n262#1:432\n190#1:473\n234#1:474\n53#1:333,6\n56#1:339,6\n184#1:426,6\n119#1:345,6\n119#1:379\n119#1:384\n257#1:433,6\n257#1:467\n257#1:472\n119#1:351,11\n119#1:383\n146#1:391,11\n146#1:423\n257#1:439,11\n257#1:471\n119#1:362,8\n119#1:376,3\n119#1:380,3\n146#1:402,8\n146#1:416,3\n146#1:420,3\n257#1:450,8\n257#1:464,3\n257#1:468,3\n119#1:370,6\n146#1:410,6\n257#1:458,6\n146#1:385,6\n146#1:419\n146#1:424\n*E\n"})
/* loaded from: classes7.dex */
public final class dek {

    @NotNull
    public static final List<Long> a = CollectionsKt.mutableListOf(4293672510L, 4294804262L, 4294951694L, 4287027230L, 4280929640L, 4280708085L);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Integer, Color> {
        public static final a i = new a();

        public final long a(int i2) {
            return ColorKt.Color(((Number) dek.a.get(i2)).longValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Color invoke(Integer num) {
            return Color.m2049boximpl(a(num.intValue()));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g(final int i, final float f, final float f2, final float f3, final float f4, final long j, final Color[] colorArr, Composer composer, final int i2) {
        int i3;
        int i4;
        final float f5;
        final float f6;
        float f7;
        Composer composerStartRestartGroup = composer.startRestartGroup(-702443192);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = (composerStartRestartGroup.changed(i3) ? 4 : 2) | i2;
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            f5 = f;
            i4 |= composerStartRestartGroup.changed(f5) ? 32 : 16;
        } else {
            f5 = f;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            f6 = f2;
            i4 |= composerStartRestartGroup.changed(f6) ? 256 : 128;
        } else {
            f6 = f2;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            f7 = f3;
            i4 |= composerStartRestartGroup.changed(f7) ? 2048 : 1024;
        } else {
            f7 = f3;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(colorArr) ? 1048576 : 524288;
        }
        if ((i4 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-702443192, i4, -1, "com.heytap.sports.record.details.widget.DrawBar (SportLevelProgressBarCompose.kt:177)");
            }
            final float fM4370constructorimpl = Dp.m4370constructorimpl(1);
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f4);
            boolean zChangedInstance = ((i4 & 458752) == 131072) | ((i4 & 14) == 4) | composerStartRestartGroup.changedInstance(colorArr) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((i4 & 896) == 256);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final int i5 = i3;
                final float f8 = f7;
                Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.bek
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return dek.h(colorArr, fM4370constructorimpl, i5, f5, f8, f4, f6, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            CanvasKt.Canvas(modifierM589height3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cek
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dek.j(i, f, f2, f3, f4, j, colorArr, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.Path, java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker] */
    public static final Unit h(Color[] colorArr, float f, int i, float f2, float f3, float f4, float f5, long j, DrawScope Canvas) {
        Color[] colorArr2 = colorArr;
        float f6 = f;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        int length = colorArr2.length;
        int i2 = length - 1;
        float fM1887getWidthimpl = (Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - (Canvas.mo305toPx0680j_4(f6) * i2)) / length;
        Object obj = null;
        int i3 = 1;
        Path androidPath = new AndroidPath(null, 1, null);
        float f7 = 2;
        Rect rectM1858Recttz77jQw = RectKt.m1858Recttz77jQw(OffsetKt.Offset(((i * (fM1887getWidthimpl + Canvas.mo305toPx0680j_4(f6))) + (f2 >= 1.0f ? fM1887getWidthimpl + (Canvas.mo305toPx0680j_4(f6) / 2) : fM1887getWidthimpl * f2)) - (Canvas.mo305toPx0680j_4(f3) / f7), 0.0f), androidx.compose.ui.geometry.SizeKt.Size(Canvas.mo305toPx0680j_4(f3), Canvas.mo305toPx0680j_4(f4)));
        AndroidPath androidPath2 = new AndroidPath(null, 1, null);
        androidPath2.addRect(rectM1858Recttz77jQw);
        int length2 = colorArr2.length;
        int i4 = 0;
        while (i4 < length2) {
            long jOffset = OffsetKt.Offset(i4 * (fM1887getWidthimpl + Canvas.mo305toPx0680j_4(f6)), (Canvas.mo305toPx0680j_4(f4) - Canvas.mo305toPx0680j_4(f5)) / f7);
            androidPath.addRoundRect(new RoundRect(Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset), Offset.m1818getXimpl(jOffset) + fM1887getWidthimpl, Offset.m1819getYimpl(jOffset) + Canvas.mo305toPx0680j_4(f5), i(Canvas, i4 == 0 ? i3 : 0), i(Canvas, i4 == i2 ? i3 : 0), i(Canvas, i4 == i2 ? i3 : 0), i(Canvas, i4 == 0 ? i3 : 0), null));
            androidPath.mo1951opN5in7k0(androidPath, androidPath2, PathOperation.INSTANCE.m2349getDifferenceb3I0S0c());
            DrawScope.m2593drawPathLG529CI$default(Canvas, androidPath, colorArr2[i4].m2069unboximpl(), 0.0f, null, null, 0, 60, null);
            androidPath.reset();
            i4++;
            obj = obj;
            i3 = i3;
            androidPath2 = androidPath2;
            length2 = length2;
            f7 = f7;
            colorArr2 = colorArr;
            f6 = f;
        }
        ?? r02 = obj;
        AndroidPath androidPath3 = new AndroidPath(r02, i3, r02);
        androidPath3.addRoundRect(RoundRectKt.m1872RoundRectgG7oq9Y(rectM1858Recttz77jQw.getLeft() + (rectM1858Recttz77jQw.getWidth() * 0.15f), rectM1858Recttz77jQw.getTop(), rectM1858Recttz77jQw.getRight() - (rectM1858Recttz77jQw.getWidth() * 0.15f), rectM1858Recttz77jQw.getBottom(), CornerRadiusKt.CornerRadius$default(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(3)), 0.0f, 2, r02)));
        DrawScope.m2593drawPathLG529CI$default(Canvas, androidPath3, j, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final long i(DrawScope drawScope, boolean z) {
        return z ? CornerRadiusKt.CornerRadius$default(drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(3)), 0.0f, 2, null) : CornerRadius.INSTANCE.m1803getZerokKHJgLs();
    }

    public static final Unit j(int i, float f, float f2, float f3, float f4, long j, Color[] colorArr, int i2, Composer composer, int i3) {
        g(i, f, f2, f3, f4, j, colorArr, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(final boolean z, final int i, final long j, final PaddingValues paddingValues, final String[] strArr, final Color[] colorArr, Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1977215562);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        long j2 = j;
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(paddingValues) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(strArr) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(colorArr) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1977215562, i3, -1, "com.heytap.sports.record.details.widget.LayoutLabelText (SportLevelProgressBarCompose.kt:143)");
            }
            if (i <= 0 || strArr == null || strArr.length == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.zdk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return dek.l(z, i, j, paddingValues, strArr, colorArr, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), paddingValues);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierPadding);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            boolean z2 = 3;
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-877680728);
            int i4 = 0;
            while (i4 < i) {
                String str = strArr[i4];
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                Composer composer3 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, (!z || i4 == 0 || i4 == i + (-1)) ? 1.0f : 2.0f, false, 2, null), colorArr[i4 % colorArr.length].m2069unboximpl(), j2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(z ? i4 == 0 ? TextAlign.INSTANCE.m4267getStarte0LSkKk() : i4 == i + (-1) ? TextAlign.INSTANCE.m4263getEnde0LSkKk() : TextAlign.INSTANCE.m4262getCentere0LSkKk() : TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, (i3 << 3) & 7168, 0, 130544);
                i4++;
                j2 = j;
                z2 = z2;
                composerStartRestartGroup = composer3;
                rowScopeInstance = rowScopeInstance;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.aek
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dek.m(z, i, j, paddingValues, strArr, colorArr, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit l(boolean z, int i, long j, PaddingValues paddingValues, String[] strArr, Color[] colorArr, int i2, Composer composer, int i3) {
        k(z, i, j, paddingValues, strArr, colorArr, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit m(boolean z, int i, long j, PaddingValues paddingValues, String[] strArr, Color[] colorArr, int i2, Composer composer, int i3) {
        k(z, i, j, paddingValues, strArr, colorArr, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03c3 A[LOOP:0: B:244:0x03c1->B:245:0x03c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0137  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final float f, float f2, long j, long j2, boolean z, float f3, float f4, float f5, long j3, @NotNull final Modifier modifier, boolean z2, boolean z3, @Nullable Function1<? super Integer, Color> function1, @Nullable Float[] fArr, @Nullable String[] strArr, @Nullable Function2<? super Integer, ? super Float, String> function2, @Nullable Composer composer, final int i, final int i2, final int i3) {
        int i4;
        long sp;
        int i5;
        long jColor;
        int i6;
        float fM4370constructorimpl;
        int i7;
        float fM4370constructorimpl2;
        int i8;
        float fM4370constructorimpl3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String[] strArr2;
        int i19;
        float fM4370constructorimpl4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i20;
        Function1<? super Integer, Color> function12;
        final Float[] fArr2;
        Function1<? super Integer, Color> function13;
        long j4;
        String[] strArr3;
        long j5;
        int i21;
        int i22;
        Function2<? super Integer, ? super Float, String> function22;
        long j6;
        Function1<? super Integer, Color> function14;
        Float[] fArr3;
        boolean z7;
        int i23;
        int length;
        int i24;
        Ref.IntRef intRef;
        int iIndexOf;
        Color[] colorArr;
        float fFloatValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        long j7;
        Float[] fArr4;
        Function2<? super Integer, ? super Float, String> function23;
        Composer composer2;
        String[] strArr4;
        final Function2<? super Integer, ? super Float, String> function24;
        final Function1<? super Integer, Color> function15;
        final float f6;
        final boolean z8;
        final float f7;
        final Float[] fArr5;
        final boolean z9;
        final long j8;
        final long j9;
        final String[] strArr5;
        final boolean z10;
        final float f8;
        final float f9;
        final long j10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(2117326841);
        int i25 = (i & 6) == 0 ? i | (composerStartRestartGroup.changed(f) ? 4 : 2) : i;
        int i26 = i3 & 2;
        if (i26 != 0) {
            i25 |= 48;
        } else if ((i & 48) == 0) {
            i25 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        int i27 = i25;
        int i28 = i3 & 4;
        if (i28 != 0) {
            i27 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            i4 = 6;
            sp = j;
        } else {
            i4 = 6;
            sp = j;
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i27 |= composerStartRestartGroup.changed(sp) ? 256 : 128;
            }
        }
        int i29 = i3 & 8;
        if (i29 != 0) {
            i27 |= ConfigPackage.FRAME_SIZE_4;
            i5 = i29;
            jColor = j2;
        } else {
            i5 = i29;
            jColor = j2;
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                i27 |= composerStartRestartGroup.changed(jColor) ? 2048 : 1024;
            }
        }
        int i30 = i3 & 16;
        if (i30 != 0) {
            i27 |= 24576;
        } else {
            if ((i & 24576) == 0) {
                i27 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
            }
            i6 = i3 & 32;
            if (i6 == 0) {
                i27 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fM4370constructorimpl = f3;
            } else {
                fM4370constructorimpl = f3;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i27 |= composerStartRestartGroup.changed(fM4370constructorimpl) ? 131072 : 65536;
                }
            }
            i7 = i3 & 64;
            if (i7 == 0) {
                i27 |= 1572864;
                fM4370constructorimpl2 = f4;
            } else {
                fM4370constructorimpl2 = f4;
                if ((i & 1572864) == 0) {
                    i27 |= composerStartRestartGroup.changed(fM4370constructorimpl2) ? 1048576 : 524288;
                }
            }
            i8 = i3 & 128;
            if (i8 == 0) {
                i27 |= 12582912;
                fM4370constructorimpl3 = f5;
            } else {
                fM4370constructorimpl3 = f5;
                if ((i & 12582912) == 0) {
                    i27 |= composerStartRestartGroup.changed(fM4370constructorimpl3) ? 8388608 : 4194304;
                }
            }
            i9 = i3 & 256;
            if (i9 == 0) {
                i27 |= 100663296;
            } else {
                if ((i & 100663296) == 0) {
                    i10 = i9;
                    i27 |= composerStartRestartGroup.changed(j3) ? 67108864 : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i27 |= composerStartRestartGroup.changed(modifier) ? 536870912 : 268435456;
                }
                i11 = i3 & 1024;
                if (i11 != 0) {
                    i12 = i11;
                    i13 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    i13 = i2 | (composerStartRestartGroup.changed(z2) ? 4 : 2);
                    i12 = i11;
                } else {
                    i12 = i11;
                    i13 = i2;
                }
                i14 = i3 & 2048;
                if (i14 != 0) {
                    i13 |= 48;
                } else if ((i2 & 48) == 0) {
                    i13 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
                }
                int i31 = i13;
                i15 = i3 & 4096;
                if (i15 != 0) {
                    i16 = i31 | RendererCapabilities.DECODER_SUPPORT_MASK;
                } else {
                    i16 = i31;
                    if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                        i16 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
                    }
                }
                if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    i17 = i15;
                    i16 |= ((i3 & 8192) == 0 && composerStartRestartGroup.changedInstance(fArr)) ? 2048 : 1024;
                } else {
                    i17 = i15;
                }
                int i32 = i16;
                i18 = i3 & 16384;
                if (i18 == 0) {
                    if ((i2 & 24576) == 0) {
                        strArr2 = strArr;
                        i32 |= composerStartRestartGroup.changedInstance(strArr2) ? 16384 : 8192;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i19 = i18;
                            int i33 = composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
                            i32 |= i33;
                        } else {
                            i19 = i18;
                        }
                        i32 |= i33;
                    } else {
                        i19 = i18;
                    }
                    if ((i27 & 306783379) != 306783378 && (74899 & i32) == 74898 && composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        f8 = f2;
                        z8 = z3;
                        function15 = function1;
                        fArr5 = fArr;
                        function24 = function2;
                        composer2 = composerStartRestartGroup;
                        strArr5 = strArr2;
                        f9 = fM4370constructorimpl2;
                        j10 = j3;
                        j8 = jColor;
                        j9 = sp;
                        f6 = fM4370constructorimpl;
                        f7 = fM4370constructorimpl3;
                        z9 = z;
                        z10 = z2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            fM4370constructorimpl4 = i26 == 0 ? Dp.m4370constructorimpl(12) : f2;
                            if (i28 != 0) {
                                sp = TextUnitKt.getSp(12);
                            }
                            if (i5 != 0) {
                                jColor = ColorKt.Color(1291845632);
                            }
                            z4 = i30 == 0 ? false : z;
                            if (i6 != 0) {
                                fM4370constructorimpl = Dp.m4370constructorimpl(12);
                            }
                            if (i7 != 0) {
                                fM4370constructorimpl2 = Dp.m4370constructorimpl(i4);
                            }
                            if (i8 != 0) {
                                fM4370constructorimpl3 = Dp.m4370constructorimpl(20);
                            }
                            long jColor2 = i10 == 0 ? ColorKt.Color(4278190080L) : j3;
                            boolean z11 = i12 == 0 ? true : z2;
                            z5 = i14 == 0 ? true : z3;
                            if (i17 == 0) {
                                i20 = 0;
                                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                                z6 = z11;
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = a.i;
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                function12 = (Function1) objRememberedValue;
                            } else {
                                z6 = z11;
                                i20 = 0;
                                function12 = function1;
                            }
                            if ((8192 & i3) == 0) {
                                fArr2 = new Float[7];
                                fArr2[i20] = Float.valueOf(0.0f);
                                fArr2[1] = Float.valueOf(1.0f);
                                fArr2[2] = Float.valueOf(2.0f);
                                fArr2[3] = Float.valueOf(3.0f);
                                fArr2[4] = Float.valueOf(4.0f);
                                fArr2[5] = Float.valueOf(5.0f);
                                fArr2[6] = Float.valueOf(6.0f);
                                i32 &= -7169;
                            } else {
                                fArr2 = fArr;
                            }
                            String[] strArr6 = i19 == 0 ? null : strArr;
                            if ((i3 & 32768) == 0) {
                                boolean zChangedInstance = composerStartRestartGroup.changedInstance(fArr2);
                                function13 = function12;
                                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (zChangedInstance) {
                                    i23 = i32;
                                } else {
                                    i23 = i32;
                                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    }
                                    j4 = sp;
                                    strArr3 = strArr6;
                                    i21 = 2117326841;
                                    function22 = (Function2) objRememberedValue2;
                                    i22 = i23 & (-458753);
                                    j5 = jColor2;
                                }
                                objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.xdk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return dek.r(fArr2, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                j4 = sp;
                                strArr3 = strArr6;
                                i21 = 2117326841;
                                function22 = (Function2) objRememberedValue2;
                                i22 = i23 & (-458753);
                                j5 = jColor2;
                            } else {
                                function13 = function12;
                                j4 = sp;
                                strArr3 = strArr6;
                                j5 = jColor2;
                                i21 = 2117326841;
                                i22 = i32;
                                function22 = function2;
                            }
                            j6 = jColor;
                            function14 = function13;
                            fArr3 = fArr2;
                            z7 = z6;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((8192 & i3) != 0) {
                                i32 &= -7169;
                            }
                            if ((i3 & 32768) != 0) {
                                i32 &= -458753;
                            }
                            z4 = z;
                            z7 = z2;
                            z5 = z3;
                            j6 = jColor;
                            j4 = sp;
                            strArr3 = strArr2;
                            i20 = 0;
                            i21 = 2117326841;
                            fM4370constructorimpl4 = f2;
                            function14 = function1;
                            fArr3 = fArr;
                            function22 = function2;
                            i22 = i32;
                            j5 = j3;
                        }
                        composerStartRestartGroup.endDefaults();
                        long j11 = j5;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(i21, i27, i22, "com.heytap.sports.record.details.widget.SportLevelProgressBar (SportLevelProgressBarCompose.kt:58)");
                        }
                        length = fArr3.length - 1;
                        Color[] colorArr2 = new Color[length];
                        for (i24 = i20; i24 < length; i24++) {
                            colorArr2[i24] = Color.m2049boximpl(function14.invoke(Integer.valueOf(i24)).m2069unboximpl());
                        }
                        intRef = new Ref.IntRef();
                        iIndexOf = ArraysKt.indexOf(fArr3, Float.valueOf(f));
                        intRef.element = iIndexOf;
                        if (iIndexOf == -1) {
                            int length2 = fArr3.length - 2;
                            while (true) {
                                if (-1 >= length2) {
                                    break;
                                }
                                if (f > fArr3[length2].floatValue()) {
                                    intRef.element = length2;
                                    break;
                                }
                                length2--;
                            }
                        }
                        if (intRef.element < 0) {
                            intRef.element = i20;
                        }
                        if (f - fArr3[intRef.element].floatValue() >= 0.0f) {
                            colorArr = colorArr2;
                            fFloatValue = 0.0f;
                        } else {
                            colorArr = colorArr2;
                            fFloatValue = (f - fArr3[intRef.element].floatValue()) / (fArr3[intRef.element + 1].floatValue() - fArr3[intRef.element].floatValue());
                        }
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        Ref.IntRef intRef2 = intRef;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        float f10 = fFloatValue;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
                        boolean z12 = z7;
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                        if (composerStartRestartGroup.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.useNode();
                        } else {
                            composerStartRestartGroup.createNode(constructor);
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        if (z5) {
                            j7 = j11;
                            fArr4 = fArr3;
                            function23 = function22;
                            String[] strArr7 = strArr3;
                            composerStartRestartGroup.startReplaceGroup(-1614639851);
                            if (z12) {
                                composerStartRestartGroup.startReplaceGroup(-1614613408);
                                long j12 = j4;
                                long j13 = j6;
                                Color[] colorArr3 = colorArr;
                                boolean z13 = z4;
                                q(fArr4, function23, z13, intRef2, colorArr3, j13, j12, PaddingKt.m551PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, fM4370constructorimpl, 7, null), composerStartRestartGroup, 0);
                                z4 = z13;
                                intRef2 = intRef2;
                                colorArr = colorArr3;
                                j6 = j13;
                                j4 = j12;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1619004589);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            o(intRef2, f10, fM4370constructorimpl4, fM4370constructorimpl2, fM4370constructorimpl3, j7, colorArr, composerStartRestartGroup, 0);
                            if (strArr7 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1614486402);
                                composerStartRestartGroup.endReplaceGroup();
                                composer2 = composerStartRestartGroup;
                                strArr4 = strArr7;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1614486401);
                                composer2 = composerStartRestartGroup;
                                strArr4 = strArr7;
                                p(fArr4, z4, intRef2, colorArr, j6, j4, strArr4, PaddingKt.m551PaddingValuesa9UjIt4$default(0.0f, fM4370constructorimpl, 0.0f, 0.0f, 13, null), composer2, 0);
                                Unit unit = Unit.INSTANCE;
                                composer2.endReplaceGroup();
                            }
                            composer2.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1614835306);
                            fArr4 = fArr3;
                            p(fArr4, z4, intRef2, colorArr, j6, j4, strArr3, PaddingKt.m551PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, fM4370constructorimpl, 7, null), composerStartRestartGroup, 0);
                            String[] strArr8 = strArr3;
                            o(intRef2, f10, fM4370constructorimpl4, fM4370constructorimpl2, fM4370constructorimpl3, j11, colorArr, composerStartRestartGroup, 0);
                            j7 = j11;
                            if (z12) {
                                composerStartRestartGroup.startReplaceGroup(1610480575);
                                long j14 = j4;
                                long j15 = j6;
                                boolean z14 = z4;
                                Function2<? super Integer, ? super Float, String> function25 = function22;
                                q(fArr4, function25, z14, intRef2, colorArr, j15, j14, PaddingKt.m551PaddingValuesa9UjIt4$default(0.0f, fM4370constructorimpl, 0.0f, 0.0f, 13, null), composerStartRestartGroup, 0);
                                function23 = function25;
                                z4 = z14;
                                j6 = j15;
                                j4 = j14;
                            } else {
                                function23 = function22;
                                composerStartRestartGroup.startReplaceGroup(-1619004589);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                            composer2 = composerStartRestartGroup;
                            strArr4 = strArr8;
                        }
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function24 = function23;
                        function15 = function14;
                        f6 = fM4370constructorimpl;
                        z8 = z5;
                        f7 = fM4370constructorimpl3;
                        fArr5 = fArr4;
                        z9 = z4;
                        j8 = j6;
                        j9 = j4;
                        strArr5 = strArr4;
                        z10 = z12;
                        f8 = fM4370constructorimpl4;
                        f9 = fM4370constructorimpl2;
                        j10 = j7;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup == null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ydk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return dek.s(f, f8, j9, j8, z9, f6, f9, f7, j10, modifier, z10, z8, function15, fArr5, strArr5, function24, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i32 |= 24576;
                strArr2 = strArr;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                }
                if ((i27 & 306783379) != 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i26 == 0) {
                        }
                        if (i28 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i30 == 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i8 != 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i12 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i17 == 0) {
                        }
                        if ((8192 & i3) == 0) {
                        }
                        if (i19 == 0) {
                        }
                        if ((i3 & 32768) == 0) {
                        }
                        j6 = jColor;
                        function14 = function13;
                        fArr3 = fArr2;
                        z7 = z6;
                        composerStartRestartGroup.endDefaults();
                        long j112 = j5;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        length = fArr3.length - 1;
                        Color[] colorArr22 = new Color[length];
                        while (i24 < length) {
                        }
                        intRef = new Ref.IntRef();
                        iIndexOf = ArraysKt.indexOf(fArr3, Float.valueOf(f));
                        intRef.element = iIndexOf;
                        if (iIndexOf == -1) {
                        }
                        if (intRef.element < 0) {
                        }
                        if (f - fArr3[intRef.element].floatValue() >= 0.0f) {
                        }
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        Ref.IntRef intRef22 = intRef;
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        float f102 = fFloatValue;
                        Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                        boolean z122 = z7;
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy2, companion2.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl.getInserting()) {
                            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            if (z5) {
                            }
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function24 = function23;
                            function15 = function14;
                            f6 = fM4370constructorimpl;
                            z8 = z5;
                            f7 = fM4370constructorimpl3;
                            fArr5 = fArr4;
                            z9 = z4;
                            j8 = j6;
                            j9 = j4;
                            strArr5 = strArr4;
                            z10 = z122;
                            f8 = fM4370constructorimpl4;
                            f9 = fM4370constructorimpl2;
                            j10 = j7;
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                }
            }
            i10 = i9;
            if ((i & 805306368) == 0) {
            }
            i11 = i3 & 1024;
            if (i11 != 0) {
            }
            i14 = i3 & 2048;
            if (i14 != 0) {
            }
            int i312 = i13;
            i15 = i3 & 4096;
            if (i15 != 0) {
            }
            if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            int i322 = i16;
            i18 = i3 & 16384;
            if (i18 == 0) {
            }
            strArr2 = strArr;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            }
            if ((i27 & 306783379) != 306783378) {
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
            }
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        i7 = i3 & 64;
        if (i7 == 0) {
        }
        i8 = i3 & 128;
        if (i8 == 0) {
        }
        i9 = i3 & 256;
        if (i9 == 0) {
        }
        i10 = i9;
        if ((i & 805306368) == 0) {
        }
        i11 = i3 & 1024;
        if (i11 != 0) {
        }
        i14 = i3 & 2048;
        if (i14 != 0) {
        }
        int i3122 = i13;
        i15 = i3 & 4096;
        if (i15 != 0) {
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        int i3222 = i16;
        i18 = i3 & 16384;
        if (i18 == 0) {
        }
        strArr2 = strArr;
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
        }
        if ((i27 & 306783379) != 306783378) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(Ref.IntRef intRef, float f, float f2, float f3, float f4, long j, Color[] colorArr, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-748502422, i, -1, "com.heytap.sports.record.details.widget.SportLevelProgressBar.LayoutBar (SportLevelProgressBarCompose.kt:108)");
        }
        g(intRef.element, f, f2, f3, f4, j, colorArr, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(Float[] fArr, boolean z, Ref.IntRef intRef, Color[] colorArr, long j, long j2, String[] strArr, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1653582318, i, -1, "com.heytap.sports.record.details.widget.SportLevelProgressBar.LayoutDesLabel (SportLevelProgressBarCompose.kt:94)");
        }
        int length = fArr.length - 1;
        int length2 = fArr.length - 1;
        Color[] colorArr2 = new Color[length2];
        int i3 = 0;
        while (i3 < length2) {
            colorArr2[i3] = Color.m2049boximpl((z && (i2 = intRef.element) == i3 && i2 < colorArr.length) ? colorArr[i2].m2069unboximpl() : j);
            i3++;
        }
        k(false, length, j2, paddingValues, strArr, colorArr2, composer, ((i << 9) & 7168) | 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(Float[] fArr, Function2<? super Integer, ? super Float, String> function2, boolean z, Ref.IntRef intRef, Color[] colorArr, long j, long j2, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-526424698, i, -1, "com.heytap.sports.record.details.widget.SportLevelProgressBar.LayoutNumLabel (SportLevelProgressBarCompose.kt:80)");
        }
        int length = fArr.length;
        int length2 = fArr.length;
        String[] strArr = new String[length2];
        int i3 = 0;
        for (int i4 = 0; i4 < length2; i4++) {
            strArr[i4] = function2.invoke(Integer.valueOf(i4), fArr[i4]);
        }
        int length3 = fArr.length;
        Color[] colorArr2 = new Color[length3];
        while (i3 < length3) {
            colorArr2[i3] = Color.m2049boximpl((z && (i2 = intRef.element) == i3 && i2 < colorArr.length) ? colorArr[i2].m2069unboximpl() : j);
            i3++;
        }
        k(true, length, j2, paddingValues, strArr, colorArr2, composer, ((i << 9) & 7168) | 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final String r(Float[] fArr, int i, float f) {
        return (i == 0 || i == fArr.length + (-1) || i > fArr.length + (-1)) ? "" : c3d.g(f);
    }

    public static final Unit s(float f, float f2, long j, long j2, boolean z, float f3, float f4, float f5, long j3, Modifier modifier, boolean z2, boolean z3, Function1 function1, Float[] fArr, String[] strArr, Function2 function2, int i, int i2, int i3, Composer composer, int i4) {
        n(f, f2, j, j2, z, f3, f4, f5, j3, modifier, z2, z3, function1, fArr, strArr, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
