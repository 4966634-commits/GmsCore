package com.oplus.aiunit.vision;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0014\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ]\u0010+\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\"2\b\b\u0002\u0010'\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/ib9;", "", "<init>", "()V", "", "sportMode", "version", "", "list", "hrRange", "sum", "", "showTimeMsg", "Landroidx/compose/ui/Modifier;", "modifier", "isPreview", "", "g", "(IILjava/util/List;Ljava/util/List;IZLandroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "", "j", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "", DBHealthReviewPlan.TITLE, "time", "percent", "index", "wrapTitle", "n", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLandroidx/compose/runtime/Composer;II)V", "", "progressPercent", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cornerRadius", "Landroidx/compose/ui/graphics/Color;", "progressColor", "Landroidx/compose/ui/graphics/Brush;", "progressBrush", "background", "paddingTop", "paddingBottom", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", TtmlNode.TAG_P, "(FFFJLandroidx/compose/ui/graphics/Brush;JFFLandroidx/compose/ui/graphics/drawscope/DrawScope;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateZoneBarGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateZoneBarGroup.kt\ncom/heytap/sports/record/details/widget/HeartRateZoneBarGroup\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,362:1\n11228#2:363\n11563#2,3:364\n6181#2,2:371\n13472#2,2:373\n11318#2:429\n11429#2,4:430\n6181#2,2:434\n13472#2,2:436\n37#3:367\n36#3,3:368\n74#4,6:375\n80#4:409\n84#4:422\n74#4,6:438\n80#4:472\n84#4:485\n78#5,11:381\n91#5:421\n78#5,11:444\n91#5:484\n78#5,11:493\n78#5,11:528\n91#5:561\n91#5:567\n456#6,8:392\n464#6,3:406\n467#6,3:418\n456#6,8:455\n464#6,3:469\n467#6,3:481\n456#6,8:504\n464#6,3:518\n456#6,8:539\n464#6,3:553\n467#6,3:558\n467#6,3:564\n3737#7,6:400\n3737#7,6:463\n3737#7,6:512\n3737#7,6:547\n154#8:410\n154#8:411\n154#8:473\n154#8:474\n154#8:486\n154#8:557\n154#8:563\n154#8:569\n154#8:570\n154#8:571\n1225#9,6:412\n1225#9,6:423\n1225#9,6:475\n87#10,6:487\n93#10:521\n87#10,6:522\n93#10:556\n97#10:562\n97#10:568\n*S KotlinDebug\n*F\n+ 1 HeartRateZoneBarGroup.kt\ncom/heytap/sports/record/details/widget/HeartRateZoneBarGroup\n*L\n69#1:363\n69#1:364,3\n100#1:371,2\n101#1:373,2\n180#1:429\n180#1:430,4\n206#1:434,2\n207#1:436,2\n70#1:367\n70#1:368,3\n107#1:375,6\n107#1:409\n107#1:422\n213#1:438,6\n213#1:472\n213#1:485\n107#1:381,11\n107#1:421\n213#1:444,11\n213#1:484\n257#1:493,11\n263#1:528,11\n263#1:561\n257#1:567\n107#1:392,8\n107#1:406,3\n107#1:418,3\n213#1:455,8\n213#1:469,3\n213#1:481,3\n257#1:504,8\n257#1:518,3\n263#1:539,8\n263#1:553,3\n263#1:558,3\n257#1:564,3\n107#1:400,6\n213#1:463,6\n257#1:512,6\n263#1:547,6\n108#1:410\n127#1:411\n214#1:473\n231#1:474\n261#1:486\n274#1:557\n293#1:563\n357#1:569\n134#1:570\n238#1:571\n130#1:412,6\n153#1:423,6\n234#1:475,6\n257#1:487,6\n257#1:521\n263#1:522,6\n263#1:556\n263#1:562\n257#1:568\n*E\n"})
/* loaded from: classes7.dex */
public final class ib9 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HeartRateZoneBarGroup.kt\ncom/heytap/sports/record/details/widget/HeartRateZoneBarGroup\n*L\n1#1,328:1\n100#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            float fFloatValue = ((Number) ((Pair) t).getSecond()).floatValue();
            float f = -1;
            return ComparisonsKt.compareValues(Float.valueOf(fFloatValue * f), Float.valueOf(((Number) ((Pair) t2).getSecond()).floatValue() * f));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HeartRateZoneBarGroup.kt\ncom/heytap/sports/record/details/widget/HeartRateZoneBarGroup\n*L\n1#1,328:1\n206#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            float fFloatValue = ((Number) ((Pair) t).getSecond()).floatValue();
            float f = -1;
            return ComparisonsKt.compareValues(Float.valueOf(fFloatValue * f), Float.valueOf(((Number) ((Pair) t2).getSecond()).floatValue() * f));
        }
    }

    public static final Unit h(ib9 ib9Var, float[] fArr, int i, float f, Color[] colorArr, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        q(ib9Var, fArr[i], Canvas.mo305toPx0680j_4(f), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(2)), colorArr[i].m2069unboximpl(), null, j, 0.0f, 0.0f, Canvas, 192, null);
        return Unit.INSTANCE;
    }

    public static final Unit i(ib9 ib9Var, int i, int i2, List list, List list2, int i3, boolean z, Modifier modifier, boolean z2, int i4, int i5, Composer composer, int i6) {
        ib9Var.g(i, i2, list, list2, i3, z, modifier, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
        return Unit.INSTANCE;
    }

    public static final Unit k(ib9 ib9Var, float[] fArr, int i, float f, Brush[] brushArr, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        q(ib9Var, fArr[i], Canvas.mo305toPx0680j_4(f), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(4)), Color.INSTANCE.m2094getTransparent0d7_KjU(), brushArr[i], j, 0.0f, 0.0f, Canvas, 192, null);
        return Unit.INSTANCE;
    }

    public static final Unit l(ib9 ib9Var, List list, List list2, Modifier modifier, int i, Composer composer, int i2) {
        ib9Var.j(list, list2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit m(int i, List tmp) {
        Intrinsics.checkNotNullParameter(tmp, "tmp");
        if (tmp.size() > i) {
            int size = tmp.size() - 1;
            if (i <= size) {
                while (true) {
                    tmp.remove(size);
                    if (size == i) {
                        break;
                    }
                    size--;
                }
            }
        } else {
            while (tmp.size() < i) {
                tmp.add(0);
            }
        }
        int size2 = tmp.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((Number) tmp.get(i2)).intValue() < 0) {
                tmp.set(i2, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit o(ib9 ib9Var, String str, String str2, String str3, int i, boolean z, int i2, int i3, Composer composer, int i4) {
        ib9Var.n(str, str2, str3, i, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void q(ib9 ib9Var, float f, float f2, float f3, long j, Brush brush, long j2, float f4, float f5, DrawScope drawScope, int i, Object obj) {
        if ((i & 64) != 0) {
            f4 = 0.0f;
        }
        if ((i & 128) != 0) {
            f5 = 0.0f;
        }
        ib9Var.p(f, f2, f3, j, brush, j2, f4, f5, drawScope);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026d A[LOOP:2: B:126:0x026b->B:127:0x026d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final int i, int i2, @NotNull final List<Integer> list, @NotNull final List<Integer> hrRange, int i3, final boolean z, @NotNull final Modifier modifier, final boolean z2, @Nullable Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        char c;
        ib9 ib9Var;
        int iSumOfInt;
        int i8;
        int i9;
        int i10;
        String[] strArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i15;
        final int i16;
        final int i17;
        int[] iArr;
        int i18;
        String str;
        final Color[] colorArr;
        final float f;
        final float[] fArr;
        final long j;
        int i19;
        float fIntValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(hrRange, "hrRange");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(1574523308);
        int i20 = (i4 & 6) == 0 ? (composerStartRestartGroup.changed(i) ? 4 : 2) | i4 : i4;
        int i21 = i5 & 2;
        if (i21 == 0) {
            i6 = i2;
            if ((i4 & 48) == 0) {
                i20 |= composerStartRestartGroup.changed(i6) ? 32 : 16;
            }
            if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i20 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
            }
            if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
                i20 |= composerStartRestartGroup.changedInstance(hrRange) ? 2048 : 1024;
            }
            if ((i4 & 24576) != 0) {
                if ((i5 & 16) == 0) {
                    i7 = i3;
                    int i22 = composerStartRestartGroup.changed(i7) ? 16384 : 8192;
                    i20 |= i22;
                } else {
                    i7 = i3;
                }
                i20 |= i22;
            } else {
                i7 = i3;
            }
            if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i20 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
            }
            if ((i4 & 1572864) == 0) {
                i20 |= composerStartRestartGroup.changed(modifier) ? 1048576 : 524288;
            }
            if ((i4 & 12582912) == 0) {
                i20 |= composerStartRestartGroup.changed(z2) ? 8388608 : 4194304;
            }
            int i23 = 1;
            if ((i4 & 100663296) != 0) {
                c = 4;
                ib9Var = this;
                i20 |= composerStartRestartGroup.changed(ib9Var) ? 67108864 : 33554432;
            } else {
                c = 4;
                ib9Var = this;
            }
            int i24 = 2;
            if ((i20 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i4 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i21 != 0) {
                        i6 = 0;
                    }
                    if ((i5 & 16) == 0) {
                        iSumOfInt = CollectionsKt.sumOfInt(list);
                        i20 &= -57345;
                    }
                    int i25 = i20;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1574523308, i25, -1, "com.heytap.sports.record.details.widget.HeartRateZoneBarGroup.Layout (HeartRateZoneBarGroup.kt:58)");
                    }
                    Integer[] numArr = new Integer[5];
                    i8 = 0;
                    while (i8 < 5) {
                        numArr[i8] = Integer.valueOf(i8 < list.size() ? list.get(i8).intValue() : 0);
                        i8++;
                    }
                    Color[] colorArrA = jb9.a();
                    if (z2) {
                        i9 = 3;
                        composerStartRestartGroup.startReplaceGroup(1288424557);
                        strArr = new String[5];
                        strArr[0] = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_warm_up, composerStartRestartGroup, 0);
                        strArr[1] = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_aerobics, composerStartRestartGroup, 0);
                        strArr[2] = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_stamina, composerStartRestartGroup, 0);
                        strArr[3] = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_anaerobic_exercise, composerStartRestartGroup, 0);
                        strArr[c] = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_limit, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        i10 = i6;
                    } else {
                        i9 = 3;
                        composerStartRestartGroup.startReplaceGroup(1288441466);
                        composerStartRestartGroup.endReplaceGroup();
                        Integer[] numArrT = rfa.a().t(i, i6);
                        ArrayList arrayList = new ArrayList(numArrT.length);
                        i10 = i6;
                        for (Integer num : numArrT) {
                            arrayList.add(w0h.j(num.intValue()));
                        }
                        strArr = (String[]) arrayList.toArray(new String[0]);
                    }
                    String[] strArr2 = strArr;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1287035305);
                        int iCoerceAtMost = RangesKt.coerceAtMost(hrRange.size(), strArr2.length);
                        int i26 = 0;
                        while (i26 < iCoerceAtMost) {
                            int i27 = com.heytap.sports.R$string.sports_heart_rate_zone_bar_label_format;
                            int i28 = iCoerceAtMost;
                            String str2 = strArr2[i26];
                            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                            strArr2[i26] = StringResources_androidKt.stringResource(i27, new Object[]{str2, i26 == hrRange.size() - 1 ? "≥" + c3d.h(hrRange.get(i26).intValue()) : c3d.c(hrRange.get(i26).intValue(), hrRange.get(i26 + 1).intValue() - 1)}, composerStartRestartGroup, 0);
                            i26++;
                            iCoerceAtMost = i28;
                        }
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1284198774);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    float[] fArr2 = new float[5];
                    int[] iArr2 = new int[5];
                    Pair[] pairArr = new Pair[5];
                    i12 = 0;
                    for (i11 = 5; i12 < i11; i11 = 5) {
                        pairArr[i12] = TuplesKt.to(Integer.valueOf(i12), Float.valueOf(0.0f));
                        i12++;
                    }
                    float f2 = 0.0f;
                    i13 = 0;
                    int i29 = 0;
                    while (i13 < 5) {
                        if (iSumOfInt == 0) {
                            i19 = i13;
                            fIntValue = 0.0f;
                        } else {
                            i19 = i13;
                            fIntValue = (numArr[i13].intValue() * 1.0f) / iSumOfInt;
                        }
                        fArr2[i19] = fIntValue;
                        float f3 = fIntValue * 100;
                        int i30 = (int) f3;
                        iArr2[i19] = i30;
                        pairArr[i19] = TuplesKt.to(pairArr[i19].getFirst(), Float.valueOf(f3 - i30));
                        i29 += i30;
                        Unit unit = Unit.INSTANCE;
                        i13 = i19 + 1;
                        iSumOfInt = iSumOfInt;
                    }
                    int i31 = iSumOfInt;
                    int i32 = 100 - i29;
                    ArraysKt.sortWith(pairArr, new a());
                    for (i14 = 0; i14 < 5; i14++) {
                        Pair pair = pairArr[i14];
                        if (i32 > 0 && iArr2[((Number) pair.getFirst()).intValue()] > 0) {
                            iArr2[((Number) pair.getFirst()).intValue()] = iArr2[((Number) pair.getFirst()).intValue()] + 1;
                            i32--;
                        }
                    }
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                    if (composerStartRestartGroup.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    float fM4370constructorimpl = Dp.m4370constructorimpl(12);
                    long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_heart_rate_zone_bar_bg, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1840749706);
                    i15 = 0;
                    while (i15 < 5) {
                        String str3 = "";
                        if (z) {
                            iArr = iArr2;
                            if (numArr[i15].intValue() >= 3600) {
                                str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(numArr[i15].intValue() / 3600), Integer.valueOf((numArr[i15].intValue() % 3600) / 60), Integer.valueOf(numArr[i15].intValue() % 60)}, i9));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                i18 = i24;
                            } else {
                                i18 = i24;
                                str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(numArr[i15].intValue() / 60), Integer.valueOf(numArr[i15].intValue() % 60)}, i18));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            }
                        } else {
                            iArr = iArr2;
                            i18 = i24;
                            str = "";
                        }
                        if (strArr2.length != 0 && i15 < strArr2.length) {
                            String str4 = strArr2[i15];
                            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                            str3 = str4;
                        }
                        int i33 = (i25 >> 9) & 458752;
                        Integer[] numArr2 = numArr;
                        int i34 = i25;
                        String str5 = str3;
                        Composer composer2 = composerStartRestartGroup;
                        ib9Var.n(str5, str, c3d.f(iArr[i15]), i15, false, composer2, i33, 16);
                        composerStartRestartGroup = composer2;
                        Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(i18), 0.0f, 0.0f, 13, null), f2, i23, null), fM4370constructorimpl);
                        boolean zChangedInstance = ((234881024 & i34) == 67108864) | composerStartRestartGroup.changedInstance(fArr2) | composerStartRestartGroup.changed(i15) | composerStartRestartGroup.changedInstance(colorArrA) | composerStartRestartGroup.changed(jColorResource);
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            colorArr = colorArrA;
                            f = fM4370constructorimpl;
                            fArr = fArr2;
                            j = jColorResource;
                            final int i35 = i15;
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.cb9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ib9.h(this.i, fArr, i35, f, colorArr, j, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            colorArr = colorArrA;
                            f = fM4370constructorimpl;
                            fArr = fArr2;
                            j = jColorResource;
                        }
                        CanvasKt.Canvas(modifierM589height3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                        i23 = 1;
                        i15++;
                        ib9Var = this;
                        i25 = i34;
                        numArr = numArr2;
                        i24 = i18;
                        fArr2 = fArr;
                        fM4370constructorimpl = f;
                        colorArrA = colorArr;
                        jColorResource = j;
                        iArr2 = iArr;
                        i9 = 3;
                        f2 = 0.0f;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i16 = i10;
                    i17 = i31;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i5 & 16) != 0) {
                        i20 &= -57345;
                    }
                }
                iSumOfInt = i7;
                int i252 = i20;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                Integer[] numArr3 = new Integer[5];
                i8 = 0;
                while (i8 < 5) {
                }
                Color[] colorArrA2 = jb9.a();
                if (z2) {
                }
                String[] strArr22 = strArr;
                if (z) {
                }
                composerStartRestartGroup.endReplaceGroup();
                float[] fArr22 = new float[5];
                int[] iArr22 = new int[5];
                Pair[] pairArr2 = new Pair[5];
                i12 = 0;
                while (i12 < i11) {
                }
                float f22 = 0.0f;
                i13 = 0;
                int i292 = 0;
                while (i13 < 5) {
                }
                int i312 = iSumOfInt;
                int i322 = 100 - i292;
                ArraysKt.sortWith(pairArr2, new a());
                while (i14 < 5) {
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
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
                if (composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    float fM4370constructorimpl2 = Dp.m4370constructorimpl(12);
                    long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_heart_rate_zone_bar_bg, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceGroup(-1840749706);
                    i15 = 0;
                    while (i15 < 5) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    i16 = i10;
                    i17 = i312;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i16 = i6;
                i17 = i7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.db9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ib9.i(this.i, i, i16, list, hrRange, i17, z, modifier, z2, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i20 |= 48;
        i6 = i2;
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i4 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i4 & 24576) != 0) {
        }
        if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i4 & 1572864) == 0) {
        }
        if ((i4 & 12582912) == 0) {
        }
        int i232 = 1;
        if ((i4 & 100663296) != 0) {
        }
        int i242 = 2;
        if ((i20 & 38347923) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i4 & 1) != 0) {
                if (i21 != 0) {
                }
                if ((i5 & 16) == 0) {
                    iSumOfInt = i7;
                }
                int i2522 = i20;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                Integer[] numArr32 = new Integer[5];
                i8 = 0;
                while (i8 < 5) {
                }
                Color[] colorArrA22 = jb9.a();
                if (z2) {
                }
                String[] strArr222 = strArr;
                if (z) {
                }
                composerStartRestartGroup.endReplaceGroup();
                float[] fArr222 = new float[5];
                int[] iArr222 = new int[5];
                Pair[] pairArr22 = new Pair[5];
                i12 = 0;
                while (i12 < i11) {
                }
                float f222 = 0.0f;
                i13 = 0;
                int i2922 = 0;
                while (i13 < 5) {
                }
                int i3122 = iSumOfInt;
                int i3222 = 100 - i2922;
                ArraysKt.sortWith(pairArr22, new a());
                while (i14 < 5) {
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor22 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifier);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy22, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void j(@NotNull final List<Integer> list, @NotNull final List<Integer> hrRange, @NotNull final Modifier modifier, @Nullable Composer composer, final int i) {
        String str;
        final float f;
        final Brush[] brushArr;
        final long j;
        final float[] fArr;
        String strStringResource;
        char c = 65535;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(hrRange, "hrRange");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1920042914);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(hrRange) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920042914, i2, -1, "com.heytap.sports.record.details.widget.HeartRateZoneBarGroup.LayoutFatMax (HeartRateZoneBarGroup.kt:150)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            final int i3 = 3;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.fb9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ib9.m(i3, (List) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            function1.invoke(list);
            function1.invoke(hrRange);
            Integer[] numArr = new Integer[3];
            int i4 = 0;
            while (i4 < 3) {
                char c2 = c;
                numArr[i4] = Integer.valueOf(i4 < list.size() ? list.get(i4).intValue() : 0);
                i4++;
                c = c2;
            }
            int iSumOfInt = ArraysKt.sumOfInt(numArr);
            Brush.Companion companion = Brush.INSTANCE;
            int i5 = 1;
            Brush[] brushArr2 = {Brush.Companion.m2010linearGradientmHitzGk$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294626640L)), Color.m2049boximpl(ColorKt.Color(4294624823L))}), 0L, 0L, 0, 14, (Object) null), Brush.Companion.m2010linearGradientmHitzGk$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294946099L)), Color.m2049boximpl(ColorKt.Color(4294940928L))}), 0L, 0L, 0, 14, (Object) null), Brush.Companion.m2010linearGradientmHitzGk$default(companion, CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4294933330L)), Color.m2049boximpl(ColorKt.Color(4294928184L))}), 0L, 0L, 0, 14, (Object) null)};
            composerStartRestartGroup.startReplaceGroup(1674736557);
            Integer[] numArr2 = {Integer.valueOf(com.heytap.sports.R$string.sports_fat_max_zone_low), Integer.valueOf(com.heytap.sports.R$string.sports_fat_max_zone_best), Integer.valueOf(com.heytap.sports.R$string.sports_fat_max_zone_high)};
            ArrayList arrayList = new ArrayList(3);
            int i6 = 0;
            int i7 = 0;
            while (i7 < i3) {
                int i8 = i6 + 1;
                int iIntValue = numArr2[i7].intValue();
                String strH = c3d.h(hrRange.get(i6).intValue());
                if (i6 == CollectionsKt.getLastIndex(hrRange)) {
                    composerStartRestartGroup.startReplaceGroup(392837767);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max_heart_rate_min_format, new Object[]{strH}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(392944748);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_fat_max_heart_rate_range_format, new Object[]{strH, c3d.h(hrRange.get(i8).intValue() - 1)}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                arrayList.add(StringResources_androidKt.stringResource(iIntValue, new Object[]{"\u202a" + strStringResource + "\u202c"}, composerStartRestartGroup, 0));
                i7++;
                i6 = i8;
                i3 = 3;
            }
            composerStartRestartGroup.endReplaceGroup();
            float[] fArr2 = new float[3];
            int[] iArr = new int[3];
            Pair[] pairArr = new Pair[3];
            for (int i9 = 0; i9 < 3; i9++) {
                pairArr[i9] = TuplesKt.to(Integer.valueOf(i9), Float.valueOf(0.0f));
            }
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 3; i10 < i12; i12 = 3) {
                float fIntValue = iSumOfInt == 0 ? 0.0f : (numArr[i10].intValue() * 1.0f) / iSumOfInt;
                fArr2[i10] = fIntValue;
                float f2 = fIntValue * 100;
                int i13 = (int) f2;
                iArr[i10] = i13;
                int i14 = iSumOfInt;
                pairArr[i10] = TuplesKt.to(pairArr[i10].getFirst(), Float.valueOf(f2 - i13));
                i11 += i13;
                Unit unit = Unit.INSTANCE;
                i10++;
                iSumOfInt = i14;
            }
            int i15 = 100 - i11;
            ArraysKt.sortWith(pairArr, new b());
            for (int i16 = 0; i16 < 3; i16++) {
                Pair pair = pairArr[i16];
                if (i15 > 0 && iArr[((Number) pair.getFirst()).intValue()] > 0) {
                    iArr[((Number) pair.getFirst()).intValue()] = iArr[((Number) pair.getFirst()).intValue()] + 1;
                    i15--;
                }
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float fM4370constructorimpl = Dp.m4370constructorimpl(12);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_heart_rate_zone_bar_bg, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1675194520);
            int i17 = 0;
            int i18 = 3;
            while (i17 < i18) {
                if (numArr[i17].intValue() >= 3600) {
                    str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(numArr[i17].intValue() / 3600), Integer.valueOf((numArr[i17].intValue() % 3600) / 60), Integer.valueOf(numArr[i17].intValue() % 60)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(numArr[i17].intValue() / 60), Integer.valueOf(numArr[i17].intValue() % 60)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                String str2 = str;
                String str3 = (arrayList.isEmpty() || i17 >= arrayList.size()) ? "" : (String) arrayList.get(i17);
                ArrayList arrayList2 = arrayList;
                final int i19 = i17;
                int[] iArr2 = iArr;
                n(str3, str2, c3d.f(iArr[i17]), i19, true, composerStartRestartGroup, ((i2 << 6) & 458752) | 24576, 0);
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), 0.0f, i5, null), fM4370constructorimpl);
                i2 = i2;
                boolean zChangedInstance = ((i2 & 7168) == 2048) | composerStartRestartGroup.changedInstance(fArr2) | composerStartRestartGroup.changed(i19) | composerStartRestartGroup.changedInstance(brushArr2) | composerStartRestartGroup.changed(jColorResource);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    f = fM4370constructorimpl;
                    brushArr = brushArr2;
                    j = jColorResource;
                    fArr = fArr2;
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.gb9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ib9.k(this.i, fArr, i19, f, brushArr, j, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    f = fM4370constructorimpl;
                    brushArr = brushArr2;
                    j = jColorResource;
                    fArr = fArr2;
                }
                CanvasKt.Canvas(modifierM589height3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
                i5 = 1;
                i17 = i19 + 1;
                fArr2 = fArr;
                fM4370constructorimpl = f;
                brushArr2 = brushArr;
                jColorResource = j;
                i18 = 3;
                arrayList = arrayList2;
                iArr = iArr2;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hb9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ib9.l(this.i, list, hrRange, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0240  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(final String str, final String str2, final String str3, final int i, boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        String str4;
        boolean z2;
        boolean z3;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int i5;
        float fM4370constructorimpl;
        Composer composer2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-346734940);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str4 = str2;
            i4 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                i4 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
            }
            if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                z3 = i6 == 0 ? false : z2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-346734940, i4, -1, "com.heytap.sports.record.details.widget.HeartRateZoneBarGroup.LayoutProgressText (HeartRateZoneBarGroup.kt:255)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(i != 0 ? 4 : 16), 0.0f, 0.0f, 13, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                long jColorResource = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_heart_rate_zone_text, composerStartRestartGroup, 0);
                TextOverflow.Companion companion4 = TextOverflow.INSTANCE;
                int iM4311getClipgIe3tQ8 = !z3 ? companion4.m4311getClipgIe3tQ8() : companion4.m4313getVisiblegIe3tQ8();
                long sp = TextUnitKt.getSp(14);
                FontFamily fontFamilyE = wyk.e(0, 1, null);
                TextAlign.Companion companion5 = TextAlign.INSTANCE;
                int iM4267getStarte0LSkKk = companion5.m4267getStarte0LSkKk();
                int i7 = !z3 ? Integer.MAX_VALUE : 1;
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                if (z3) {
                    i5 = 0;
                    fM4370constructorimpl = Dp.m4370constructorimpl(0);
                } else {
                    fM4370constructorimpl = Dp.m4370constructorimpl(8);
                    i5 = 0;
                }
                int i8 = i5;
                TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(modifierWeight$default2, 0.0f, 0.0f, fM4370constructorimpl, 0.0f, 11, null), jColorResource, sp, (FontStyle) null, (FontWeight) null, fontFamilyE, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4267getStarte0LSkKk), 0L, iM4311getClipgIe3tQ8, false, i7, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i4 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 120240);
                int i9 = com.heytap.sports.R$color.sports_tab_running_select_text_color;
                long jColorResource2 = ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, i8);
                TextOverflow.Companion companion6 = TextOverflow.INSTANCE;
                TextKt.m1514Text4IGK_g(str4, (Modifier) null, jColorResource2, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.e(i8, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, companion6.m4313getVisiblegIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 3120, 120754);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str3, !z3 ? SizeKt.m610widthInVpY3zN4$default(companion, Dp.m4370constructorimpl(39), 0.0f, 2, null) : SizeKt.m608width3ABfNKs(companion, Dp.m4370constructorimpl(39)), ColorResources_androidKt.colorResource(i9, composerStartRestartGroup, i8), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.e(i8, 1, null), 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion5.m4263getEnde0LSkKk()), 0L, companion6.m4313getVisiblegIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i4 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 3120, 120240);
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.eb9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ib9.o(this.i, str, str2, str3, i, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 24576;
        z2 = z;
        if ((i4 & 9363) == 9362) {
            if (i6 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier.Companion companion7 = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion7, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(i != 0 ? 4 : 16), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Horizontal start2 = arrangement2.getStart();
            Alignment.Companion companion22 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(start2, companion22.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor3 = companion32.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
            }
            composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy3, companion32.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap3, companion32.getSetResolvedCompositionLocals());
            setCompositeKeyHash = companion32.getSetCompositeKeyHash();
            if (!composerM1583constructorimpl.getInserting()) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance2, companion7, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion22.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierWeight$default3);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy22, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting()) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    long jColorResource3 = ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_heart_rate_zone_text, composerStartRestartGroup, 0);
                    TextOverflow.Companion companion42 = TextOverflow.INSTANCE;
                    if (!z3) {
                    }
                    long sp2 = TextUnitKt.getSp(14);
                    FontFamily fontFamilyE2 = wyk.e(0, 1, null);
                    TextAlign.Companion companion52 = TextAlign.INSTANCE;
                    int iM4267getStarte0LSkKk2 = companion52.m4267getStarte0LSkKk();
                    if (!z3) {
                    }
                    Modifier modifierWeight$default22 = RowScope.weight$default(rowScopeInstance2, companion7, 1.0f, false, 2, null);
                    if (z3) {
                    }
                    int i82 = i5;
                    TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(modifierWeight$default22, 0.0f, 0.0f, fM4370constructorimpl, 0.0f, 11, null), jColorResource3, sp2, (FontStyle) null, (FontWeight) null, fontFamilyE2, 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4267getStarte0LSkKk2), 0L, iM4311getClipgIe3tQ8, false, i7, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i4 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 120240);
                    int i92 = com.heytap.sports.R$color.sports_tab_running_select_text_color;
                    long jColorResource22 = ColorResources_androidKt.colorResource(i92, composerStartRestartGroup, i82);
                    TextOverflow.Companion companion62 = TextOverflow.INSTANCE;
                    TextKt.m1514Text4IGK_g(str4, (Modifier) null, jColorResource22, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.e(i82, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, companion62.m4313getVisiblegIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i4 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 3120, 120754);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(str3, !z3 ? SizeKt.m610widthInVpY3zN4$default(companion7, Dp.m4370constructorimpl(39), 0.0f, 2, null) : SizeKt.m608width3ABfNKs(companion7, Dp.m4370constructorimpl(39)), ColorResources_androidKt.colorResource(i92, composerStartRestartGroup, i82), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, wyk.e(i82, 1, null), 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion52.m4263getEnde0LSkKk()), 0L, companion62.m4313getVisiblegIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i4 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 3120, 120240);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    z4 = z3;
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public final void p(float progressPercent, float height, float cornerRadius, long progressColor, Brush progressBrush, long background, float paddingTop, float paddingBottom, DrawScope drawScope) {
        float f = (height - paddingTop) - paddingBottom;
        DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, background, 0L, androidx.compose.ui.geometry.SizeKt.Size(Size.m1887getWidthimpl(drawScope.mo2602getSizeNHjbRc()), f), CornerRadiusKt.CornerRadius$default(cornerRadius, 0.0f, 2, null), null, 0.0f, null, 0, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, null);
        float fM1887getWidthimpl = Size.m1887getWidthimpl(drawScope.mo2602getSizeNHjbRc());
        if (progressPercent <= 0.0f) {
            fM1887getWidthimpl = 0.0f;
        } else if (progressPercent < 1.0f) {
            fM1887getWidthimpl *= progressPercent;
        }
        if (progressBrush != null) {
            DrawScope.m2598drawRoundRectZuiqVtQ$default(drawScope, progressBrush, 0L, androidx.compose.ui.geometry.SizeKt.Size(fM1887getWidthimpl, f), CornerRadiusKt.CornerRadius$default(cornerRadius, 0.0f, 2, null), 0.0f, null, null, 0, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, null);
        } else {
            DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, progressColor, 0L, androidx.compose.ui.geometry.SizeKt.Size(fM1887getWidthimpl, f), CornerRadiusKt.CornerRadius$default(cornerRadius, 0.0f, 2, null), null, 0.0f, null, 0, UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE, null);
        }
    }
}
