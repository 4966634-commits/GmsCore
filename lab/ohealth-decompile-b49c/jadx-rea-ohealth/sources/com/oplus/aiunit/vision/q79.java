package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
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
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.core.ConfigPackage;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b*\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J#\u0010\f\u001a\u00020\u0005*\u00020\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0007J\u000f\u0010\u001e\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0017¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\"\u0010!J'\u0010$\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010#\u001a\u00020\u0014H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0007¢\u0006\u0004\b&\u0010!J'\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b.\u0010/R\"\u00105\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u00104R\"\u00109\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u00104R\"\u0010=\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00101\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u00104¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/q79;", "Lcom/oplus/aiunit/vision/qc9;", "<init>", "()V", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "q0", "(Landroidx/compose/foundation/lazy/LazyListScope;)V", "o0", "", "", "levelList", "u0", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/String;)V", "text", "Landroidx/compose/ui/Modifier;", "modifier", "i0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "g0", "", "id", "k0", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "m0", "L", DBPhysicalMentalAchievement.LEVEL, "N", "(IILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "s0", TtmlNode.TAG_P, "()I", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/compose/runtime/Composer;I)V", "X", "topDp", ExifInterface.GPS_DIRECTION_TRUE, "([Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "e0", "text1", "text2", "text3", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Z", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "b", "I", "getSportMode", "y0", "(I)V", "sportMode", "c", "getVersion", "z0", "version", "d", "getFatMode", "x0", "fatMode", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateInstructionCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateInstructionCompose.kt\ncom/heytap/sports/record/details/widget/HeartRateInstructionCompose\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,720:1\n154#2:721\n154#2:736\n154#2:743\n154#2:750\n154#2:751\n154#2:752\n154#2:753\n154#2:754\n154#2:910\n154#2:951\n154#2:952\n154#2:994\n154#2:995\n154#2:1001\n154#2:1002\n154#2:1003\n154#2:1004\n154#2:1005\n154#2:1006\n154#2:1007\n154#2:1008\n154#2:1009\n154#2:1010\n154#2:1011\n154#2:1012\n154#2:1013\n154#2:1014\n154#2:1015\n154#2:1016\n154#2:1017\n154#2:1018\n154#2:1019\n154#2:1020\n154#2:1021\n154#2:1022\n154#2:1023\n154#2:1024\n154#2:1025\n154#2:1026\n154#2:1027\n154#2:1028\n154#2:1029\n154#2:1030\n154#2:1031\n154#2:1032\n154#2:1033\n154#2:1034\n154#2:1035\n154#2:1036\n154#2:1037\n154#2:1038\n154#2:1039\n154#2:1040\n154#2:1041\n154#2:1042\n154#2:1043\n154#2:1044\n154#2:1045\n154#2:1046\n154#2:1047\n1225#3,6:722\n1225#3,6:737\n1225#3,6:744\n11228#4:728\n11563#4,3:729\n37#5:732\n36#5,3:733\n74#6,6:755\n80#6:789\n84#6:794\n74#6,6:875\n80#6:909\n84#6:915\n78#7,11:761\n91#7:793\n78#7,11:801\n91#7:833\n78#7,11:841\n91#7:873\n78#7,11:881\n91#7:914\n78#7,11:922\n91#7:956\n78#7,11:964\n91#7:999\n456#8,8:772\n464#8,3:786\n467#8,3:790\n456#8,8:812\n464#8,3:826\n467#8,3:830\n456#8,8:852\n464#8,3:866\n467#8,3:870\n456#8,8:892\n464#8,3:906\n467#8,3:911\n456#8,8:933\n464#8,3:947\n467#8,3:953\n456#8,8:975\n464#8,3:989\n467#8,3:996\n3737#9,6:780\n3737#9,6:820\n3737#9,6:860\n3737#9,6:900\n3737#9,6:941\n3737#9,6:983\n87#10,6:795\n93#10:829\n97#10:834\n87#10,6:835\n93#10:869\n97#10:874\n87#10,6:916\n93#10:950\n97#10:957\n87#10,6:958\n93#10:992\n97#10:1000\n1#11:993\n*S KotlinDebug\n*F\n+ 1 HeartRateInstructionCompose.kt\ncom/heytap/sports/record/details/widget/HeartRateInstructionCompose\n*L\n54#1:721\n73#1:736\n84#1:743\n267#1:750\n276#1:751\n286#1:752\n289#1:753\n290#1:754\n416#1:910\n437#1:951\n443#1:952\n495#1:994\n496#1:995\n99#1:1001\n104#1:1002\n109#1:1003\n114#1:1004\n119#1:1005\n124#1:1006\n129#1:1007\n134#1:1008\n148#1:1009\n156#1:1010\n170#1:1011\n177#1:1012\n184#1:1013\n191#1:1014\n203#1:1015\n214#1:1016\n222#1:1017\n229#1:1018\n247#1:1019\n254#1:1020\n371#1:1021\n517#1:1022\n524#1:1023\n531#1:1024\n538#1:1025\n545#1:1026\n552#1:1027\n559#1:1028\n566#1:1029\n573#1:1030\n580#1:1031\n588#1:1032\n596#1:1033\n604#1:1034\n612#1:1035\n620#1:1036\n627#1:1037\n634#1:1038\n641#1:1039\n648#1:1040\n655#1:1041\n662#1:1042\n670#1:1043\n678#1:1044\n686#1:1045\n694#1:1046\n702#1:1047\n56#1:722,6\n75#1:737,6\n86#1:744,6\n68#1:728\n68#1:729,3\n69#1:732\n69#1:733,3\n284#1:755,6\n284#1:789\n284#1:794\n410#1:875,6\n410#1:909\n410#1:915\n284#1:761,11\n284#1:793\n320#1:801,11\n320#1:833\n372#1:841,11\n372#1:873\n410#1:881,11\n410#1:914\n427#1:922,11\n427#1:956\n490#1:964,11\n490#1:999\n284#1:772,8\n284#1:786,3\n284#1:790,3\n320#1:812,8\n320#1:826,3\n320#1:830,3\n372#1:852,8\n372#1:866,3\n372#1:870,3\n410#1:892,8\n410#1:906,3\n410#1:911,3\n427#1:933,8\n427#1:947,3\n427#1:953,3\n490#1:975,8\n490#1:989,3\n490#1:996,3\n284#1:780,6\n320#1:820,6\n372#1:860,6\n410#1:900,6\n427#1:941,6\n490#1:983,6\n320#1:795,6\n320#1:829\n320#1:834\n372#1:835,6\n372#1:869\n372#1:874\n427#1:916,6\n427#1:950\n427#1:957\n490#1:958,6\n490#1:992\n490#1:1000\n*E\n"})
/* loaded from: classes7.dex */
public final class q79 extends qc9 {

    /* renamed from: b, reason: from kotlin metadata */
    public int sportMode = 2;

    /* renamed from: c, reason: from kotlin metadata */
    public int version;

    /* renamed from: d, reason: from kotlin metadata */
    public int fatMode;

    public static final Unit M(q79 q79Var, int i, Modifier modifier, int i2, Composer composer, int i3) {
        q79Var.L(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit O(q79 q79Var, int i, int i2, Modifier modifier, int i3, Composer composer, int i4) {
        q79Var.N(i, i2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit P(q79 q79Var, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        q79Var.q0(LazyColumn);
        LazyListScope.item$default(LazyColumn, null, null, nn3.a.f(), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q(q79 q79Var, String[] strArr, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        q79Var.o0(LazyColumn);
        q79Var.u0(LazyColumn, strArr);
        LazyListScope.item$default(LazyColumn, null, null, nn3.a.e(), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit R(q79 q79Var, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        q79Var.s0(LazyColumn);
        LazyListScope.item$default(LazyColumn, null, null, nn3.a.d(), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit S(q79 q79Var, int i, Composer composer, int i2) {
        q79Var.h(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit U(q79 q79Var, String[] strArr, int i, int i2, Composer composer, int i3) {
        q79Var.T(strArr, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit W(q79 q79Var, Modifier modifier, int i, Composer composer, int i2) {
        q79Var.V(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Y(q79 q79Var, int i, Composer composer, int i2) {
        q79Var.X(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a0(q79 q79Var, String str, int i, Composer composer, int i2) {
        q79Var.Z(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c0(q79 q79Var, String str, String str2, String str3, int i, Composer composer, int i2) {
        q79Var.b0(str, str2, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Modifier d0() {
        return PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null);
    }

    public static final Unit f0(q79 q79Var, int i, Composer composer, int i2) {
        q79Var.e0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit h0(q79 q79Var, String str, Modifier modifier, int i, Composer composer, int i2) {
        q79Var.g0(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit j0(q79 q79Var, String str, Modifier modifier, int i, Composer composer, int i2) {
        q79Var.i0(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit l0(q79 q79Var, int i, Modifier modifier, int i2, Composer composer, int i3) {
        q79Var.k0(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit n0(q79 q79Var, int i, Modifier modifier, int i2, Composer composer, int i3) {
        q79Var.m0(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final Unit p0(q79 q79Var, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-366008296, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.heartRate.<anonymous> (HeartRateInstructionCompose.kt:141)");
            }
            if (i != 0) {
                if (i != 1) {
                    composer.startReplaceGroup(1162711658);
                } else {
                    composer.startReplaceGroup(453358515);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(453347637);
                q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_sub_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Composable
    public static final Unit r0(q79 q79Var, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984544835, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.heartRateFatMax.<anonymous> (HeartRateInstructionCompose.kt:94)");
            }
            switch (i) {
                case 0:
                    composer.startReplaceGroup(1254783086);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_sub_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 1:
                    composer.startReplaceGroup(1254792332);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 2:
                    composer.startReplaceGroup(1254801521);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_best_zone_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 3:
                    composer.startReplaceGroup(1254810867);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_best_zone_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 4:
                    composer.startReplaceGroup(1254820268);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_what_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 5:
                    composer.startReplaceGroup(1254829454);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_what_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 6:
                    composer.startReplaceGroup(1254838704);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_relation_title, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 7:
                    composer.startReplaceGroup(1254848018);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_detail_instruction_fat_max_relation_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(239828831);
                    composer.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t0(q79 q79Var, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2135269684, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.heartRateV2.<anonymous> (HeartRateInstructionCompose.kt:511)");
            }
            switch (i) {
                case 0:
                    composer.startReplaceGroup(-1000199422);
                    q79Var.k0(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_sub_title, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 1:
                    composer.startReplaceGroup(-1000191072);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_content, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 2:
                    composer.startReplaceGroup(-1000182779);
                    q79Var.k0(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_zone, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 3:
                    composer.startReplaceGroup(-1000174332);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_what, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 4:
                    composer.startReplaceGroup(-1000165906);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_what_content1, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 5:
                    composer.startReplaceGroup(-1000157169);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_what_content2, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 6:
                    composer.startReplaceGroup(-1000148407);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_target_heart_rate_calculate, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 7:
                    composer.startReplaceGroup(-1000139822);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_target_heart_rate_calculate_content1, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 8:
                    composer.startReplaceGroup(-1000130957);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_target_heart_rate_calculate_content2, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 9:
                    composer.startReplaceGroup(-1000122066);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 10:
                    composer.startReplaceGroup(-1000113249);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone_content1, 1, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 11:
                    composer.startReplaceGroup(-1000102912);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone_content2, 2, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 12:
                    composer.startReplaceGroup(-1000092544);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone_content3, 3, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 13:
                    composer.startReplaceGroup(-1000082176);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone_content4, 4, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 14:
                    composer.startReplaceGroup(-1000071808);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_reserve_training_zone_content5, 5, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 15:
                    composer.startReplaceGroup(-1000061503);
                    q79Var.k0(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_zone, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(32), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 16:
                    composer.startReplaceGroup(-1000053147);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_zone_what, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 17:
                    composer.startReplaceGroup(-1000044658);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_zone_what_content, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 18:
                    composer.startReplaceGroup(-1000035893);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_zone_calculate, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 19:
                    composer.startReplaceGroup(-1000027213);
                    q79Var.L(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_zone_calculate_content, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 20:
                    composer.startReplaceGroup(-1000018294);
                    q79Var.m0(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 21:
                    composer.startReplaceGroup(-1000009605);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone_content1, 1, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 22:
                    composer.startReplaceGroup(-999999396);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone_content2, 2, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 23:
                    composer.startReplaceGroup(-999989156);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone_content3, 3, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 24:
                    composer.startReplaceGroup(-999978916);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone_content4, 4, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                case 25:
                    composer.startReplaceGroup(-999968676);
                    q79Var.N(com.heytap.sports.R$string.sports_record_detail_instruction_max_heart_rate_training_zone_content5, 5, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, 432);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(-961182002);
                    composer.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit v0(q79 q79Var, String[] strArr, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-480858340, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.heartRateZone.<anonymous> (HeartRateInstructionCompose.kt:163)");
            }
            if (i == 0) {
                composer.startReplaceGroup(1751604939);
                q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_max_heart_beat, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                composer.endReplaceGroup();
            } else if (i == 1) {
                composer.startReplaceGroup(1751615315);
                q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_max_heart_beat_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                composer.endReplaceGroup();
            } else if (i == 2) {
                composer.startReplaceGroup(1751625920);
                q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_seg, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                composer.endReplaceGroup();
            } else if (i == 3) {
                composer.startReplaceGroup(1751635944);
                q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_seg_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                composer.endReplaceGroup();
            } else if (i != 4) {
                if (i != 5) {
                    composer.startReplaceGroup(-1541816794);
                } else {
                    composer.startReplaceGroup(1751661925);
                    q79Var.T(strArr, 30, composer, 48);
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1533512607);
                new ib9().g(q79Var.sportMode, 0, CollectionsKt.listOf((Object[]) new Integer[]{20, 20, 20, 20, 20}), CollectionsKt.emptyList(), 100, false, PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), q79Var.getIsPreview(), composer, 1797504, 2);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w0(q79 q79Var, String[] strArr, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if ((i3 & NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE) == 144 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1295185869, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.heartRateZone.<anonymous> (HeartRateInstructionCompose.kt:207)");
            }
            switch (i) {
                case 0:
                    composer.startReplaceGroup(866897524);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 1:
                    composer.startReplaceGroup(866907218);
                    q79Var.X(composer, 0);
                    composer.endReplaceGroup();
                    break;
                case 2:
                    composer.startReplaceGroup(866909175);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_seg, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(30), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 3:
                    composer.startReplaceGroup(866919224);
                    q79Var.i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_heart_beat_seg_content, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 4:
                    composer.startReplaceGroup(1105031992);
                    new ib9().g(q79Var.sportMode, 0, CollectionsKt.listOf((Object[]) new Integer[]{20, 20, 20, 20, 20}), CollectionsKt.emptyList(), 100, false, SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), q79Var.getIsPreview(), composer, 1797504, 2);
                    composer.endReplaceGroup();
                    break;
                case 5:
                    composer.startReplaceGroup(866943804);
                    q79Var.i(true, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate_persent, composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(28), 0.0f, 0.0f, 13, null), composer, TemplateImageItem.DEFAULT_WIDTH);
                    composer.endReplaceGroup();
                    break;
                case 6:
                    composer.startReplaceGroup(866953755);
                    q79Var.T(strArr, 8, composer, 48);
                    composer.endReplaceGroup();
                    break;
                case 7:
                    composer.startReplaceGroup(866955915);
                    q79Var.V(PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composer, 6);
                    composer.endReplaceGroup();
                    break;
                default:
                    composer.startReplaceGroup(1095124175);
                    composer.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void L(final int i, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(558304217);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558304217, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.Content (HeartRateInstructionCompose.kt:475)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), modifier, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 112) | 199680, 0, 130960);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.M(this.i, i, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void N(final int i, final int i2, final Modifier modifier, Composer composer, final int i3) {
        int i4;
        Modifier modifier2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-342007920);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            modifier2 = modifier;
            i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-342007920, i4, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.ContentWithPoint (HeartRateInstructionCompose.kt:488)");
            }
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            Color[] colorArrA = jb9.a();
            int i5 = i2 - 1;
            float f = 8;
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(6), Dp.m4370constructorimpl(f), 0.0f, 9, null), Dp.m4370constructorimpl(f)), ((i5 < 0 || i5 >= colorArrA.length) ? Color.m2049boximpl(ColorKt.Color(0)) : colorArrA[i5]).m2069unboximpl(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.w69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.O(this.i, i, i2, modifier, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void T(@Nullable final String[] strArr, final int i, @Nullable Composer composer, final int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1230555178);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(strArr) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1230555178, i4, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.LayoutExplainSheet (HeartRateInstructionCompose.kt:282)");
            }
            float f = 8;
            float f2 = 12;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(i), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null), ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.04f, null, 16, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f))), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            e0(composerStartRestartGroup, (i4 >> 6) & 14);
            String[] strArr2 = this.version <= 0 ? new String[]{"50%-60%", "60%-70%", "70%-80%", "80%-90%", "90%-100%"} : bfk.f(this.sportMode) ? new String[]{"20%-40%", "40%-55%", "55%-70%", "70%-80%", "≥80%"} : new String[]{"30%-50%", "50%-65%", "65%-80%", "80%-90%", "≥90%"};
            String[] strArr3 = {StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_relax, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_fat_loss_max, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_increase_sta_and_sag, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_incease_no_o2_sag, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_increase_noo2_and_muscle, composerStartRestartGroup, 0)};
            if (strArr == null) {
                composerStartRestartGroup.startReplaceGroup(1843231658);
            } else {
                composerStartRestartGroup.startReplaceGroup(1843231659);
                composerStartRestartGroup.startReplaceGroup(1444933075);
                int iMin = Math.min(strArr.length, Math.min(5, strArr2.length));
                for (int i5 = 0; i5 < iMin; i5++) {
                    String str = strArr[i5];
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    String str2 = strArr2[i5];
                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                    String str3 = strArr3[i5];
                    Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                    b0(str, str2, str3, composerStartRestartGroup, (i4 << 3) & 7168);
                }
                composerStartRestartGroup.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.y69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.U(this.i, strArr, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void V(@NotNull final Modifier modifier, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1996287149);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1996287149, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.LayoutHeartBeatSegContent (HeartRateInstructionCompose.kt:408)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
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
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_heart_beat_seg_content1, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i3 << 6) & 7168) | TemplateImageItem.DEFAULT_WIDTH);
            int i4 = i3 & 112;
            Z(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_heart_beat_seg_content2, composerStartRestartGroup, 0), composerStartRestartGroup, i4);
            Z(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_heart_beat_seg_content3, composerStartRestartGroup, 0), composerStartRestartGroup, i4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.a79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.W(this.i, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void X(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(198057657);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(198057657, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.LayoutReserveHeartRateContent (HeartRateInstructionCompose.kt:261)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate_content1, composerStartRestartGroup, 0);
            int i3 = ((i2 << 9) & 7168) | TemplateImageItem.DEFAULT_WIDTH;
            i(false, strStringResource, modifierM558paddingqDBjuR0$default, composerStartRestartGroup, i3);
            int i4 = (i2 << 3) & 112;
            Z(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate_content2, composerStartRestartGroup, 0), composerStartRestartGroup, i4);
            Z(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate_content3, composerStartRestartGroup, 0), composerStartRestartGroup, i4);
            i(false, StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_reserve_heart_rate_content4, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), 0.0f, Dp.m4370constructorimpl(0), 0.0f, 0.0f, 13, null), composerStartRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.p79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.Y(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Z(@NotNull String text, @Nullable Composer composer, final int i) {
        int i2;
        final String str;
        final q79 q79Var;
        q79 q79Var2 = this;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(246832930);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(q79Var2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str = text;
            q79Var = q79Var2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(246832930, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.LayoutTextLineWithPoint (HeartRateInstructionCompose.kt:425)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 0;
            int i4 = (i3 << 6) & 7168;
            q79Var2.i(false, "•", PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentWidth$default(companion, null, false, 3, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, i4 | 438);
            q79 q79Var3 = this;
            str = text;
            q79Var3.i(false, str, PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(companion, 1.0f), Dp.m4370constructorimpl(2), Dp.m4370constructorimpl(f), 0.0f, 0.0f, 12, null), composerStartRestartGroup, ((i3 << 3) & 112) | 6 | i4);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            q79Var = q79Var3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                q79Var = q79Var3;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.a0(this.i, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void b0(@NotNull final String text1, @NotNull final String text2, @NotNull final String text3, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(text1, "text1");
        Intrinsics.checkNotNullParameter(text2, "text2");
        Intrinsics.checkNotNullParameter(text3, "text3");
        Composer composerStartRestartGroup = composer.startRestartGroup(-178999591);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(text1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(text3) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-178999591, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.SheetContent (HeartRateInstructionCompose.kt:367)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = i2 >> 3;
            int i4 = i3 & 896;
            g0(text1, RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(d0(), companion.getStart(), false, 2, null), 12.0f, false, 2, null), composerStartRestartGroup, (i2 & 14) | i4);
            g0(text2, RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(d0(), companion.getStart(), false, 2, null), 18.0f, false, 2, null), composerStartRestartGroup, i3 & 910);
            g0(text3, RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(d0(), companion.getStart(), false, 2, null), 25.0f, false, 2, null), composerStartRestartGroup, ((i2 >> 6) & 14) | i4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.c79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.c0(this.i, text1, text2, text3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void e0(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-914451863);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-914451863, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.SheetTitle (HeartRateInstructionCompose.kt:318)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierWrapContentHeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = (i2 << 6) & 896;
            i0(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_seg, composerStartRestartGroup, 0), RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(companion, null, false, 3, null), companion2.getStart(), false, 2, null), 12.0f, false, 2, null), composerStartRestartGroup, i3);
            i0(StringResources_androidKt.stringResource(this.version <= 0 ? com.heytap.sports.R$string.sports_record_heart_beat_max_percent : com.heytap.sports.R$string.sports_reserve_heart_rate_persent, composerStartRestartGroup, 0), RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(companion, null, false, 3, null), companion2.getStart(), false, 2, null), 18.0f, false, 2, null), composerStartRestartGroup, i3);
            i0(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_heart_beat_training_effect, composerStartRestartGroup, 0), RowScope.weight$default(rowScopeInstance, SizeKt.wrapContentWidth$default(SizeKt.wrapContentHeight$default(companion, null, false, 3, null), companion2.getStart(), false, 2, null), 25.0f, false, 2, null), composerStartRestartGroup, i3);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.e79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.f0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void g0(final String str, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(51903179);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(51903179, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.TextSheetContent (HeartRateInstructionCompose.kt:395)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, modifier, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_unselect_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | ConfigPackage.FRAME_SIZE_4 | (i2 & 112), 48, 128944);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.h79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.h0(this.i, str, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.qc9
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void h(@Nullable Composer composer, final int i) {
        final String[] strArr;
        Composer composerStartRestartGroup = composer.startRestartGroup(512434435);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(512434435, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.LayoutContent (HeartRateInstructionCompose.kt:48)");
            }
            if (this.fatMode == 1) {
                composerStartRestartGroup.startReplaceGroup(1620565439);
                float f = 24;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.v69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return q79.P(this.i, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default, null, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 6, 254);
                composerStartRestartGroup.endReplaceGroup();
            } else if (this.version < 2) {
                composerStartRestartGroup.startReplaceGroup(1620926341);
                if (getIsPreview()) {
                    composerStartRestartGroup.startReplaceGroup(-1471731812);
                    strArr = new String[]{StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_warm_up, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_aerobics, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_stamina, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_anaerobic_exercise, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_health_charts_heart_rate_limit, composerStartRestartGroup, 0)};
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1471713903);
                    composerStartRestartGroup.endReplaceGroup();
                    Integer[] numArrT = rfa.a().t(this.sportMode, this.version);
                    ArrayList arrayList = new ArrayList(numArrT.length);
                    for (Integer num : numArrT) {
                        arrayList.add(w0h.j(num.intValue()));
                    }
                    strArr = (String[]) arrayList.toArray(new String[0]);
                }
                float f2 = 24;
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), 0.0f, 1, null);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(strArr);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.g79
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return q79.Q(this.i, strArr, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default2, null, null, false, null, null, null, false, (Function1) objRememberedValue2, composerStartRestartGroup, 6, 254);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1621889635);
                float f3 = 24;
                Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 10, null), 0.0f, 1, null);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.i79
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return q79.R(this.i, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default3, null, null, false, null, null, null, false, (Function1) objRememberedValue3, composerStartRestartGroup, 6, 254);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.S(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void i0(final String str, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2091105548);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2091105548, i2, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.TextSheetTitle (HeartRateInstructionCompose.kt:354)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, modifier, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4313getVisiblegIe3tQ8(), false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | ConfigPackage.FRAME_SIZE_4 | (i2 & 112), 48, 128944);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.f79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.j0(this.i, str, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void k0(final int i, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1115441963);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1115441963, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.Title1 (HeartRateInstructionCompose.kt:450)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), modifier, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getW600(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 112) | 199680, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.b79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.l0(this.i, i, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void m0(final int i, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-933708714);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-933708714, i3, -1, "com.heytap.sports.record.details.widget.HeartRateInstructionCompose.Title2 (HeartRateInstructionCompose.kt:462)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), modifier, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_90alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW500(), wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 112) | 199680, 0, 130960);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.z69
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q79.n0(this.i, i, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void o0(LazyListScope lazyListScope) {
        LazyListScope.items$default(lazyListScope, 2, null, null, ComposableLambdaKt.composableLambdaInstance(-366008296, true, new Function4() { // from class: com.oplus.aiunit.vision.n79
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return q79.p0(this.i, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
    }

    @Override // com.oplus.aiunit.vision.qc9
    public int p() {
        return com.heytap.sports.R$string.sports_record_detail_instruction_heart_rate_title;
    }

    public final void q0(LazyListScope lazyListScope) {
        LazyListScope.items$default(lazyListScope, 8, null, null, ComposableLambdaKt.composableLambdaInstance(984544835, true, new Function4() { // from class: com.oplus.aiunit.vision.o79
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return q79.r0(this.i, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
    }

    public final void s0(LazyListScope lazyListScope) {
        LazyListScope.items$default(lazyListScope, 26, null, null, ComposableLambdaKt.composableLambdaInstance(2135269684, true, new Function4() { // from class: com.oplus.aiunit.vision.k79
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return q79.t0(this.i, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
    }

    public final void u0(LazyListScope lazyListScope, final String[] strArr) {
        if (this.version <= 0) {
            LazyListScope.items$default(lazyListScope, 7, null, null, ComposableLambdaKt.composableLambdaInstance(-480858340, true, new Function4() { // from class: com.oplus.aiunit.vision.l79
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return q79.v0(this.i, strArr, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 6, null);
        } else {
            LazyListScope.items$default(lazyListScope, 8, null, null, ComposableLambdaKt.composableLambdaInstance(-1295185869, true, new Function4() { // from class: com.oplus.aiunit.vision.m79
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return q79.w0(this.i, strArr, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 6, null);
        }
    }

    public final void x0(int i) {
        this.fatMode = i;
    }

    public final void y0(int i) {
        this.sportMode = i;
    }

    public final void z0(int i) {
        this.version = i;
    }
}
