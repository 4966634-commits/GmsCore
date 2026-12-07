package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.icu.util.ULocale;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.main.view.MenstrualBackgroundState;
import com.heytap.health.main.view.MenstrualDayState;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.gyb;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a3\u0010\u000b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u0014\u001a\u00020\u0005*\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u001a\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010%\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001d¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001d¢\u0006\u0004\b'\u0010&\u001a\u001f\u0010)\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001d2\b\b\u0002\u0010(\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*\u001a#\u0010+\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b+\u0010,\u001a#\u0010-\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b-\u0010.\"\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101\"\u0014\u00106\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"", "Lcom/oplus/aiunit/vision/xh4;", "cycles", "Landroidx/compose/ui/Modifier;", "modifier", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Ljava/time/LocalDate;", "days", "today", "f", "(Ljava/util/List;Ljava/util/List;Ljava/time/LocalDate;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/Function1;", "", "", "itemCenterX", "radius", "centerY", "o", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;FF)V", "startIndex", "endIndex", "Lcom/heytap/health/main/view/MenstrualBackgroundState;", "state", "n", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;IILcom/heytap/health/main/view/MenstrualBackgroundState;Lkotlin/jvm/functions/Function1;FF)V", "date", "Lcom/heytap/health/main/view/MenstrualDayState;", "", "isToday", "j", "(Ljava/time/LocalDate;Lcom/heytap/health/main/view/MenstrualDayState;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", TtmlNode.TAG_P, "(Lcom/heytap/health/main/view/MenstrualBackgroundState;)J", "t", "(Lcom/heytap/health/main/view/MenstrualDayState;)J", "u", "isDot", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/main/view/MenstrualDayState;Z)J", "q", "(Ljava/time/LocalDate;Ljava/util/List;)Lcom/heytap/health/main/view/MenstrualBackgroundState;", "r", "(Ljava/time/LocalDate;Ljava/util/List;)Lcom/heytap/health/main/view/MenstrualDayState;", "Landroidx/compose/ui/unit/Dp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "CardContentHorizontalPadding", "b", "DotSize", "c", "RowHeight", "Ljava/time/DayOfWeek;", "d", "Ljava/time/DayOfWeek;", "FIRST_DAY_OF_WEEK", "health_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleView.kt\ncom/heytap/health/main/view/MenstrualCycleViewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,397:1\n1225#2,3:398\n1228#2,3:405\n1225#2,6:408\n1225#2,6:446\n1563#3:401\n1634#3,3:402\n1869#3,2:483\n1869#3,2:571\n1869#3,2:573\n78#4,11:414\n91#4:445\n78#4,11:454\n91#4:488\n78#4,11:495\n78#4,11:529\n91#4:564\n91#4:569\n456#5,8:425\n464#5,6:439\n456#5,8:465\n464#5,3:479\n467#5,3:485\n456#5,8:506\n464#5,3:520\n456#5,8:540\n464#5,3:554\n467#5,3:561\n467#5,3:566\n3737#6,6:433\n3737#6,6:473\n3737#6,6:514\n3737#6,6:548\n91#7,2:452\n93#7:482\n97#7:489\n69#8,5:490\n74#8:523\n69#8,5:524\n74#8:557\n78#8:565\n78#8:570\n77#9:558\n77#9:559\n154#10:560\n154#10:575\n154#10:576\n154#10:577\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleView.kt\ncom/heytap/health/main/view/MenstrualCycleViewKt\n*L\n75#1:398,3\n75#1:405,3\n101#1:408,6\n130#1:446,6\n76#1:401\n76#1:402,3\n152#1:483,2\n355#1:571,2\n386#1:573,2\n81#1:414,11\n81#1:445\n126#1:454,11\n126#1:488\n239#1:495,11\n246#1:529,11\n246#1:564\n239#1:569\n81#1:425,8\n81#1:439,6\n126#1:465,8\n126#1:479,3\n126#1:485,3\n239#1:506,8\n239#1:520,3\n246#1:540,8\n246#1:554,3\n246#1:561,3\n239#1:566,3\n81#1:433,6\n126#1:473,6\n239#1:514,6\n246#1:548,6\n126#1:452,2\n126#1:482\n126#1:489\n239#1:490,5\n239#1:523\n246#1:524,5\n246#1:557\n246#1:565\n239#1:570\n253#1:558\n262#1:559\n263#1:560\n48#1:575\n50#1:576\n52#1:577\n*E\n"})
/* loaded from: classes10.dex */
public final class gyb {
    public static final float a;
    public static final float c;
    public static final float b = Dp.m4370constructorimpl(8);

    @NotNull
    public static final DayOfWeek d = DayOfWeek.SUNDAY;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenstrualCycleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleView.kt\ncom/heytap/health/main/view/MenstrualCycleViewKt$MenstrualCycleView$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1563#2:398\n1634#2,3:399\n1869#2,2:403\n1#3:402\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleView.kt\ncom/heytap/health/main/view/MenstrualCycleViewKt$MenstrualCycleView$1$1\n*L\n102#1:398\n102#1:399,3\n109#1:403,2\n*E\n"})
    public static final class a implements MeasurePolicy {
        public static final a a = new a();

        public static final Unit b(List list, Placeable.PlacementScope layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Iterator it = list.iterator();
            int height = 0;
            while (it.hasNext()) {
                Placeable placeable = (Placeable) it.next();
                Placeable.PlacementScope placementScope = layout;
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, height, 0.0f, 4, null);
                height += placeable.getHeight();
                layout = placementScope;
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        /* renamed from: measure-3p2s80s */
        public final MeasureResult mo31measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            List<? extends Measurable> list = measurables;
            final ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                long j2 = j;
                arrayList.add(((Measurable) it.next()).mo3323measureBRTryo0(Constraints.m4317copyZbe2FdA$default(j2, 0, 0, 0, 0, 11, null)));
                j = j2;
            }
            int iM4326getMaxWidthimpl = Constraints.m4326getMaxWidthimpl(j);
            Iterator it2 = arrayList.iterator();
            int height = 0;
            while (it2.hasNext()) {
                height += ((Placeable) it2.next()).getHeight();
            }
            return MeasureScope.layout$default(Layout, iM4326getMaxWidthimpl, height, null, new Function1() { // from class: com.oplus.aiunit.vision.fyb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return gyb.a.b(arrayList, (Placeable.PlacementScope) obj);
                }
            }, 4, null);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
            return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MenstrualBackgroundState.values().length];
            try {
                iArr[MenstrualBackgroundState.Period.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MenstrualBackgroundState.PredictPeriod.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MenstrualBackgroundState.Ovulation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MenstrualBackgroundState.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MenstrualDayState.values().length];
            try {
                iArr2[MenstrualDayState.Period.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MenstrualDayState.PredictPeriod.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MenstrualDayState.OvulationDay.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MenstrualDayState.Ovulation.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[MenstrualDayState.None.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        float f = 14;
        a = Dp.m4370constructorimpl(f);
        c = Dp.m4370constructorimpl(f);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void f(@NotNull final List<LocalDate> days, @NotNull final List<Cycle> cycles, @NotNull final LocalDate today, @Nullable Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(cycles, "cycles");
        Intrinsics.checkNotNullParameter(today, "today");
        Composer composerStartRestartGroup = composer.startRestartGroup(992083791);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(days) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(cycles) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(today) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(992083791, i2, -1, "com.heytap.health.main.view.CycleWeekRow (MenstrualCycleView.kt:124)");
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), c);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(days) | composerStartRestartGroup.changedInstance(cycles);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.zxb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return gyb.h(days, cycles, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierM589height3ABfNKs, (Function1) objRememberedValue);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierDrawBehind);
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
            composerStartRestartGroup.startReplaceGroup(-428530414);
            for (LocalDate localDate : days) {
                j(localDate, r(localDate, cycles), Intrinsics.areEqual(localDate, today), SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(Modifier.INSTANCE, b), c), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.byb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gyb.g(days, cycles, today, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g(List list, List list2, LocalDate localDate, int i, Composer composer, int i2) {
        f(list, list2, localDate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit h(List list, List list2, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float fMo305toPx0680j_4 = drawBehind.mo305toPx0680j_4(b);
        float f = 2;
        final float f2 = fMo305toPx0680j_4 / f;
        float fM1884getHeightimpl = Size.m1884getHeightimpl(drawBehind.mo2602getSizeNHjbRc()) / f;
        final float fM1887getWidthimpl = list.size() > 1 ? (Size.m1887getWidthimpl(drawBehind.mo2602getSizeNHjbRc()) - fMo305toPx0680j_4) / (r1 - 1) : 0.0f;
        o(drawBehind, list, list2, new Function1() { // from class: com.oplus.aiunit.vision.dyb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(gyb.i(f2, fM1887getWidthimpl, ((Integer) obj).intValue()));
            }
        }, f2, fM1884getHeightimpl);
        return Unit.INSTANCE;
    }

    public static final float i(float f, float f2, int i) {
        return f + (i * f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@NotNull final LocalDate date, @NotNull final MenstrualDayState state, final boolean z, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Composer composer2;
        final Modifier modifier3;
        String strH;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1319640343);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(date) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(state.ordinal()) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1319640343, i3, -1, "com.heytap.health.main.view.DayItem (MenstrualCycleView.kt:237)");
                }
                Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(modifier4, null, true, 1, null);
                Alignment.Companion companion = Alignment.INSTANCE;
                Alignment center = companion.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                if (z) {
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier4;
                    composer2.startReplaceGroup(1463337965);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(Modifier.INSTANCE, b), RoundedCornerShapeKt.getCircleShape()), s(state, true), null, 2, null), composer2, 0);
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1462101561);
                    Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m595requiredSize3ABfNKs(Modifier.INSTANCE, c), RoundedCornerShapeKt.getCircleShape()), t(state), null, 2, null);
                    Alignment center2 = companion.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center2, false, composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    Locale locale = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).getLocales().get(0);
                    if (Intrinsics.areEqual(locale != null ? locale.getLanguage() : null, "zh") && Intrinsics.areEqual(ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript(), "Hans")) {
                        composerStartRestartGroup.startReplaceGroup(-2120848383);
                        strH = StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_today_short_text, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2120731513);
                        composerStartRestartGroup.endReplaceGroup();
                        strH = c3d.h(date.getDayOfMonth());
                    }
                    Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                    long jMo308toSpkPz2Gy4 = density.mo308toSpkPz2Gy4(Math.min(density.mo304toPxR2X_6o(TextUnitKt.getSp(8)), density.mo305toPx0680j_4(Dp.m4370constructorimpl(10))));
                    modifier3 = modifier4;
                    TextKt.m1514Text4IGK_g(strH, (Modifier) null, u(state), jMo308toSpkPz2Gy4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, ConfigPackage.FRAME_SIZE_4, 122354);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.eyb
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return gyb.k(date, state, z, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= ConfigPackage.FRAME_SIZE_4;
        modifier2 = modifier;
        if ((i3 & 1171) == 1170) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier modifierWrapContentSize$default2 = SizeKt.wrapContentSize$default(modifier4, null, true, 1, null);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment center3 = companion3.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center3, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion22.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy3, companion22.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion22.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion22.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                if (z) {
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit k(LocalDate localDate, MenstrualDayState menstrualDayState, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        j(localDate, menstrualDayState, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@NotNull final List<Cycle> cycles, @Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        boolean zChanged;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(cycles, "cycles");
        Composer composerStartRestartGroup = composer.startRestartGroup(349915617);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cycles) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                modifier3 = i4 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(349915617, i3, -1, "com.heytap.health.main.view.MenstrualCycleView (MenstrualCycleView.kt:65)");
                }
                LocalDate localDateNow = LocalDate.now();
                LocalDate localDateMinusDays = localDateNow.minusDays(((localDateNow.getDayOfWeek().getValue() - d.getValue()) + 7) % 7);
                zChanged = composerStartRestartGroup.changed(localDateMinusDays);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    Object obj = objRememberedValue;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        IntRange intRangeUntil = RangesKt.until(0, 21);
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                        Iterator<Integer> it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            arrayList.add(localDateMinusDays.plusDays(((IntIterator) it).nextInt()));
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayList);
                        obj = arrayList;
                    }
                    List list = (List) obj;
                    Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), a, 0.0f, 2, null);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = a.a;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicy, companion.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    List listSubList = list.subList(0, 7);
                    Intrinsics.checkNotNull(localDateNow);
                    int i5 = (i3 << 3) & 112;
                    f(listSubList, cycles, localDateNow, composerStartRestartGroup, i5);
                    f(list.subList(7, 14), cycles, localDateNow, composerStartRestartGroup, i5);
                    f(list.subList(14, 21), cycles, localDateNow, composerStartRestartGroup, i5);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xxb
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return gyb.m(cycles, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
            if (i4 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            LocalDate localDateNow2 = LocalDate.now();
            LocalDate localDateMinusDays2 = localDateNow2.minusDays(((localDateNow2.getDayOfWeek().getValue() - d.getValue()) + 7) % 7);
            zChanged = composerStartRestartGroup.changed(localDateMinusDays2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit m(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        l(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void n(DrawScope drawScope, int i, int i2, MenstrualBackgroundState menstrualBackgroundState, Function1<? super Integer, Float> function1, float f, float f2) {
        float fFloatValue = function1.invoke(Integer.valueOf(i)).floatValue();
        float fFloatValue2 = function1.invoke(Integer.valueOf(i2)).floatValue();
        long jP = p(menstrualBackgroundState);
        long jOffset = OffsetKt.Offset(fFloatValue - f, f2 - f);
        float f3 = fFloatValue2 - fFloatValue;
        float f4 = 2 * f;
        DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, jP, jOffset, androidx.compose.ui.geometry.SizeKt.Size(f3 + f4, f4), CornerRadiusKt.CornerRadius(f, f), null, 0.0f, null, 0, 240, null);
    }

    public static final void o(DrawScope drawScope, List<LocalDate> list, List<Cycle> list2, Function1<? super Integer, Float> function1, float f, float f2) {
        int size = list.size();
        int i = size - 1;
        int[] iArr = new int[i];
        int size2 = list.size() - 1;
        int i2 = 0;
        while (i2 < size2) {
            MenstrualBackgroundState menstrualBackgroundStateQ = q(list.get(i2), list2);
            int i3 = i2 + 1;
            MenstrualBackgroundState menstrualBackgroundStateQ2 = q(list.get(i3), list2);
            if (menstrualBackgroundStateQ != menstrualBackgroundStateQ2 || menstrualBackgroundStateQ == MenstrualBackgroundState.None) {
                MenstrualBackgroundState menstrualBackgroundState = MenstrualBackgroundState.Period;
                menstrualBackgroundStateQ = ((menstrualBackgroundStateQ == menstrualBackgroundState && menstrualBackgroundStateQ2 == MenstrualBackgroundState.PredictPeriod) || (menstrualBackgroundStateQ == MenstrualBackgroundState.PredictPeriod && menstrualBackgroundStateQ2 == menstrualBackgroundState)) ? menstrualBackgroundState : MenstrualBackgroundState.None;
            }
            iArr[i2] = menstrualBackgroundStateQ.ordinal();
            i2 = i3;
        }
        int i4 = 0;
        while (i4 < i) {
            int i5 = iArr[i4];
            int i6 = i4;
            while (i6 < size - 2) {
                int i7 = i6 + 1;
                if (iArr[i7] == i5) {
                    i6 = i7;
                }
            }
            int i8 = i6 + 1;
            n(drawScope, i4, i8, MenstrualBackgroundState.values()[i5], function1, f, f2);
            i4 = i8;
        }
    }

    public static final long p(@NotNull MenstrualBackgroundState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Context contextA = jf8.a();
        int i = b.$EnumSwitchMapping$0[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_state_ovulation_bg));
            }
            if (i == 4) {
                return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_state_none_bg));
            }
            throw new NoWhenBranchMatchedException();
        }
        return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_state_period_bg));
    }

    @NotNull
    public static final MenstrualBackgroundState q(@NotNull LocalDate date, @NotNull List<Cycle> cycles) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(cycles, "cycles");
        for (Cycle cycle : cycles) {
            zzd ovulation = cycle.getOvulation();
            if (ovulation != null) {
                LocalDate localDateT = z45.t(ovulation.getStartDate());
                LocalDate localDateT2 = z45.t(ovulation.getEndDate());
                if (!date.isBefore(localDateT) && !date.isAfter(localDateT2)) {
                    return MenstrualBackgroundState.Ovulation;
                }
            }
            for (Period period : cycle.e()) {
                LocalDate localDateT3 = z45.t(period.getStartDate());
                LocalDate localDateT4 = z45.t(period.getEndDate());
                if (!date.isBefore(localDateT3) && !date.isAfter(localDateT4)) {
                    return period.getCloseStatus() == PeriodCloseStatus.PREDICT ? MenstrualBackgroundState.PredictPeriod : MenstrualBackgroundState.Period;
                }
            }
        }
        return MenstrualBackgroundState.None;
    }

    @NotNull
    public static final MenstrualDayState r(@NotNull LocalDate date, @NotNull List<Cycle> cycles) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(cycles, "cycles");
        for (Cycle cycle : cycles) {
            zzd ovulation = cycle.getOvulation();
            if (ovulation != null) {
                Long ovulationDay = ovulation.getOvulationDay();
                if (ovulationDay != null && date.isEqual(z45.t(ovulationDay.longValue()))) {
                    return MenstrualDayState.OvulationDay;
                }
                LocalDate localDateT = z45.t(ovulation.getStartDate());
                LocalDate localDateT2 = z45.t(ovulation.getEndDate());
                if (!date.isBefore(localDateT) && !date.isAfter(localDateT2)) {
                    return MenstrualDayState.Ovulation;
                }
            }
            for (Period period : cycle.e()) {
                LocalDate localDateT3 = z45.t(period.getStartDate());
                LocalDate localDateT4 = z45.t(period.getEndDate());
                if (!date.isBefore(localDateT3) && !date.isAfter(localDateT4)) {
                    return period.getCloseStatus() == PeriodCloseStatus.PREDICT ? MenstrualDayState.PredictPeriod : MenstrualDayState.Period;
                }
            }
        }
        return MenstrualDayState.None;
    }

    public static final long s(@NotNull MenstrualDayState state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        Context contextA = jf8.a();
        int i = b.$EnumSwitchMapping$1[state.ordinal()];
        if (i == 1) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_period_bg));
        }
        if (i == 2) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_predict_period_bg));
        }
        if (i == 3) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_ovulation_day_bg));
        }
        if (i == 4) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_ovulation_bg));
        }
        if (i == 5) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_none_bg));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final long t(@NotNull MenstrualDayState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Context contextA = jf8.a();
        int i = b.$EnumSwitchMapping$1[state.ordinal()];
        if (i == 1) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_period_bg));
        }
        if (i == 2) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_predict_period_bg));
        }
        if (i == 3) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_ovulation_day_bg));
        }
        if (i == 4) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_ovulation_bg));
        }
        if (i == 5) {
            return ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_menstrual_none_bg));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final long u(@NotNull MenstrualDayState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Context contextA = jf8.a();
        int i = b.$EnumSwitchMapping$1[state.ordinal()];
        return (i == 1 || i == 3) ? ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_color_cursor_white2)) : ColorKt.Color(contextA.getColor(com.heytap.health.health.impl.R$color.health_color_black));
    }
}
