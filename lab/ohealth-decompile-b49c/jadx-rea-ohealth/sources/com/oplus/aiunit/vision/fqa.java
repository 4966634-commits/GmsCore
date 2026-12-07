package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.ClickableTextKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.sports.record.details.cards.SportCardComposeKt;
import com.oplus.aiunit.vision.fqa;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 $2\u00020\u0001:\u0003\u0013\u0017\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR!\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/fqa;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "k", "(Lcom/heytap/databaseengine/model/RunExtra;)V", "Lcom/oplus/aiunit/vision/m68;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/m68;", "g", "()Lcom/oplus/aiunit/vision/m68;", "j", "(Lcom/oplus/aiunit/vision/m68;)V", "fragmentScroll", "Landroidx/compose/runtime/MutableState;", "", "b", "Landroidx/compose/runtime/MutableState;", "isBritish", "", "c", "hrValue", "d", "paceValue", "e", "errCode", "", "f", "Ljava/util/Map;", "errDesc", "", "Lcom/heytap/sports/record/details/cards/e0;", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "list", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLactateThresholdsCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/LactateThresholdsCards\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,364:1\n73#2,7:365\n80#2:400\n84#2:450\n78#3,11:372\n78#3,11:410\n91#3:443\n91#3:449\n456#4,8:383\n464#4,3:397\n456#4,8:421\n464#4,3:435\n467#4,3:440\n467#4,3:446\n3737#5,6:391\n3737#5,6:429\n1878#6,2:401\n1880#6:445\n154#7:403\n154#7:439\n87#8,6:404\n93#8:438\n97#8:444\n*S KotlinDebug\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/LactateThresholdsCards\n*L\n334#1:365,7\n334#1:400\n334#1:450\n334#1:372,11\n342#1:410,11\n342#1:443\n334#1:449\n334#1:383,8\n334#1:397,3\n342#1:421,8\n342#1:435,3\n342#1:440,3\n334#1:446,3\n334#1:391,6\n342#1:429,6\n341#1:401,2\n341#1:445\n345#1:403\n355#1:439\n342#1:404,6\n342#1:438\n342#1:444\n*E\n"})
/* loaded from: classes7.dex */
public final class fqa {
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public m68 fragmentScroll;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isBritish = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> hrValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> paceValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> errCode = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Integer> errDesc = MapsKt.mapOf(TuplesKt.to(-11, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_11)), TuplesKt.to(-12, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_12)), TuplesKt.to(-13, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_13)), TuplesKt.to(-14, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_14)), TuplesKt.to(-15, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_15)), TuplesKt.to(-16, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_16)), TuplesKt.to(-17, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_17)), TuplesKt.to(-18, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_18)), TuplesKt.to(-19, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_19)), TuplesKt.to(-20, Integer.valueOf(com.heytap.sports.R$string.sports_record_advanced_lactate_err_20)));

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy list = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eqa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return fqa.i(this.i);
        }
    });

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/fqa$b;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "(Lcom/oplus/aiunit/vision/fqa;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "P", "(Landroidx/compose/runtime/Composer;I)V", "", "titleId", "N", "(ILandroidx/compose/runtime/Composer;I)V", "", "data", DBIndicatorStat.UNIT, "L", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "clickableStr", DBHealthReviewPlan.DESC, "Landroidx/compose/ui/text/AnnotatedString;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "t", "Ljava/lang/String;", "clickTag", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLactateThresholdsCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/LactateThresholdsCards$DataCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,364:1\n1225#2,6:365\n1225#2,6:371\n1225#2,6:377\n1225#2,6:396\n1225#2,6:555\n1099#3:383\n928#3,6:384\n928#3,6:390\n1099#3:402\n928#3,6:403\n928#3,6:409\n928#3,6:415\n928#3,6:421\n928#3,6:561\n1#4:427\n154#5:428\n154#5:429\n154#5:500\n154#5:541\n154#5:552\n164#5:553\n154#5:554\n87#6,6:430\n93#6:464\n97#6:551\n78#7,11:436\n78#7,11:471\n91#7:504\n78#7,11:512\n91#7:545\n91#7:550\n456#8,8:447\n464#8,3:461\n456#8,8:482\n464#8,3:496\n467#8,3:501\n456#8,8:523\n464#8,3:537\n467#8,3:542\n467#8,3:547\n3737#9,6:455\n3737#9,6:490\n3737#9,6:531\n74#10,6:465\n80#10:499\n84#10:505\n74#10,6:506\n80#10:540\n84#10:546\n*S KotlinDebug\n*F\n+ 1 LactateThresholdsCards.kt\ncom/heytap/sports/record/details/cards/LactateThresholdsCards$DataCard\n*L\n115#1:365,6\n116#1:371,6\n117#1:377,6\n229#1:396,6\n177#1:555,6\n199#1:383\n200#1:384,6\n207#1:390,6\n234#1:402\n237#1:403,6\n239#1:409,6\n242#1:415,6\n244#1:421,6\n231#1:561,6\n121#1:428\n122#1:429\n126#1:500\n134#1:541\n156#1:552\n158#1:553\n170#1:554\n119#1:430,6\n119#1:464\n119#1:551\n119#1:436,11\n124#1:471,11\n124#1:504\n132#1:512,11\n132#1:545\n119#1:550\n119#1:447,8\n119#1:461,3\n124#1:482,8\n124#1:496,3\n124#1:501,3\n132#1:523,8\n132#1:537,3\n132#1:542,3\n119#1:547,3\n119#1:455,6\n124#1:490,6\n132#1:531,6\n124#1:465,6\n124#1:499\n124#1:505\n132#1:506,6\n132#1:540\n132#1:546\n*E\n"})
    public final class b extends com.heytap.sports.record.details.cards.e0 {

        /* renamed from: t, reason: from kotlin metadata */
        @NotNull
        public final String clickTag = "to_instruction";

        public b() {
        }

        public static final Unit M(b bVar, String str, String str2, int i, Composer composer, int i2) {
            bVar.L(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        public static final Unit O(b bVar, int i, int i2, Composer composer, int i3) {
            bVar.N(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
            return Unit.INSTANCE;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public static final Unit Q(final fqa fqaVar, final b bVar, ColumnScope LayoutCardRoot, Composer composer, int i) {
            long jIntValue;
            String strStringResource;
            Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(518133753, i, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.MyContent.<anonymous> (LactateThresholdsCards.kt:118)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f), 0.0f, 2, null), 0.0f, Dp.m4370constructorimpl(20), 0.0f, 0.0f, 13, null);
                composer.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                composer.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                bVar.N(com.heytap.sports.R$string.sports_record_advanced_run_lactate_hr_title, composer, 0);
                float f2 = 4;
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer, 6);
                if (((Number) fqaVar.hrValue.getValue()).intValue() > 0) {
                    composer.startReplaceGroup(-2050101881);
                    bVar.L(String.valueOf(((Number) fqaVar.hrValue.getValue()).intValue()), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_running_avg_hr_unit, composer, 0), composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-2050096088);
                    bVar.L("--", "", composer, 54);
                    composer.endReplaceGroup();
                }
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
                composer.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWeight$default2);
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                bVar.N(com.heytap.sports.R$string.sports_record_advanced_run_lactate_pace_title, composer, 0);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composer, 6);
                if (((Number) fqaVar.paceValue.getValue()).intValue() > 0) {
                    composer.startReplaceGroup(-285916338);
                    if (((Boolean) fqaVar.isBritish.getValue()).booleanValue()) {
                        composer.startReplaceGroup(-285790540);
                        jIntValue = fwk.D(((Number) fqaVar.paceValue.getValue()).intValue());
                        strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_running_avg_pace_mile_unit, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-285559466);
                        jIntValue = ((Number) fqaVar.paceValue.getValue()).intValue();
                        strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_running_avg_pace_unit, composer, 0);
                        composer.endReplaceGroup();
                    }
                    long j = 60;
                    String str = String.format("%1$d'%2$02d\"", Arrays.copyOf(new Object[]{Long.valueOf(jIntValue / j), Long.valueOf(jIntValue % j)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    bVar.L(str, strStringResource, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-286292449);
                    bVar.L("--", "", composer, 54);
                    composer.endReplaceGroup();
                }
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                composer.endNode();
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                if (((Number) fqaVar.hrValue.getValue()).intValue() > 0 || ((Number) fqaVar.paceValue.getValue()).intValue() > 0) {
                    composer.startReplaceGroup(-394244567);
                } else {
                    composer.startReplaceGroup(-387914894);
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f), 0.0f, 8, null), 0.0f, 1, null), Dp.m4370constructorimpl((float) 0.33d)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_divide_0a, composer, 0), null, 2, null), composer, 0);
                    String strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_advanced_run_lactate_pace_to_instruction, composer, 0);
                    Integer num = (Integer) fqaVar.errDesc.get(fqaVar.errCode.getValue());
                    final AnnotatedString annotatedStringT = bVar.T(strStringResource2, StringResources_androidKt.stringResource(num != null ? num.intValue() : com.heytap.sports.R$string.sports_record_advanced_run_lactate_pace_requirement, new Object[]{strStringResource2}, composer, 0), composer, 0);
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f), 0.0f, 8, null);
                    TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getW400(), (FontStyle) null, (FontSynthesis) null, wyk.e(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777177, (DefaultConstructorMarker) null);
                    boolean zChanged = composer.changed(annotatedStringT) | composer.changedInstance(bVar) | composer.changedInstance(fqaVar);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.jqa
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return fqa.b.R(annotatedStringT, bVar, fqaVar, ((Integer) obj).intValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ClickableTextKt.m836ClickableText4YKlhWE(annotatedStringT, modifierM558paddingqDBjuR0$default2, textStyle, false, 0, 0, null, (Function1) objRememberedValue, composer, 0, 120);
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        public static final Unit R(AnnotatedString annotatedString, b bVar, fqa fqaVar, int i) {
            m68 fragmentScroll;
            if (((AnnotatedString.Range) CollectionsKt.firstOrNull((List) annotatedString.getStringAnnotations(bVar.clickTag, i, i))) != null && (fragmentScroll = fqaVar.getFragmentScroll()) != null) {
                fragmentScroll.a();
            }
            return Unit.INSTANCE;
        }

        public static final Unit S(b bVar, int i, Composer composer, int i2) {
            bVar.P(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        public static final Unit U(b bVar, String str, AnnotatedString.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "<this>");
            builder.pushStringAnnotation(bVar.clickTag, "");
            int iPushStyle = builder.pushStyle(new SpanStyle(ColorKt.Color(4280708085L), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
            try {
                builder.append(str);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                builder.pop();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                builder.pop(iPushStyle);
                throw th;
            }
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public static final Unit V(b bVar, Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(776630914, i, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.initCompose.<anonymous> (LactateThresholdsCards.kt:110)");
                }
                bVar.P(composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void L(final String str, final String str2, Composer composer, final int i) {
            int i2;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(240821154);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(240821154, i2, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.DataAndUnit (LactateThresholdsCards.kt:196)");
                }
                AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                long sp = TextUnitKt.getSp(30);
                FontWeight.Companion companion = FontWeight.INSTANCE;
                int iPushStyle = builder.pushStyle(new SpanStyle(0L, sp, companion.getW700(), (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65497, (DefaultConstructorMarker) null));
                try {
                    builder.append(str);
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(14), companion.getW400(), (FontStyle) null, (FontSynthesis) null, wyk.e(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65497, (DefaultConstructorMarker) null));
                    try {
                        builder.append(" ");
                        builder.append(str2);
                        builder.pop(iPushStyle);
                        composer2 = composerStartRestartGroup;
                        TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), null, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_tab_running_select_text_color, composerStartRestartGroup, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 0, 0, 262138);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.lqa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return fqa.b.M(this.i, str, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void N(final int i, Composer composer, final int i2) {
            int i3;
            Composer composer2;
            Composer composerStartRestartGroup = composer.startRestartGroup(75460162);
            if ((i2 & 6) == 0) {
                i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
            } else {
                i3 = i2;
            }
            if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(75460162, i3, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.DataTitle (LactateThresholdsCards.kt:185)");
                }
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), (Modifier) null, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.kqa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return fqa.b.O(this.i, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void P(@Nullable Composer composer, final int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(179085248);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(179085248, i2, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.MyContent (LactateThresholdsCards.kt:113)");
                }
                fqa fqaVar = fqa.this;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(fqaVar.hrValue);
                }
                fqa fqaVar2 = fqa.this;
                if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(fqaVar2.paceValue);
                }
                fqa fqaVar3 = fqa.this;
                if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                    composerStartRestartGroup.updateRememberedValue(fqaVar3.isBritish);
                }
                final fqa fqaVar4 = fqa.this;
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(518133753, true, new Function3() { // from class: com.oplus.aiunit.vision.hqa
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return fqa.b.Q(fqaVar4, this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.iqa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return fqa.b.S(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @Composable
        public final AnnotatedString T(final String str, String str2, Composer composer, int i) {
            int iPushStyle;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1476593649, i, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.DataCard.buildClickableStr (LactateThresholdsCards.kt:225)");
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{str}, false, 0, 6, (Object) null);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_55alpha, composer, 0);
            boolean zChangedInstance = ((((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4) | composer.changedInstance(this);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.mqa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return fqa.b.U(this.i, str, (AnnotatedString.Builder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            if (((CharSequence) CollectionsKt.first(listSplit$default)).length() == 0) {
                function1.invoke(builder);
                iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    builder.append((String) CollectionsKt.last(listSplit$default));
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            } else if (((CharSequence) CollectionsKt.last(listSplit$default)).length() == 0) {
                iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    builder.append((String) CollectionsKt.first(listSplit$default));
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    function1.invoke(builder);
                } finally {
                }
            } else {
                iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                try {
                    builder.append((String) CollectionsKt.first(listSplit$default));
                    Unit unit3 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    function1.invoke(builder);
                    iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE, (DefaultConstructorMarker) null));
                    try {
                        builder.append((String) CollectionsKt.last(listSplit$default));
                    } finally {
                    }
                } finally {
                }
            }
            AnnotatedString annotatedString = builder.toAnnotatedString();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return annotatedString;
        }

        @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
        public void k(@Nullable Context context, @Nullable View cardView) {
            super.k(context, cardView);
            fqa.this.isBritish.setValue(Boolean.valueOf(fwk.L()));
        }

        @Override // com.heytap.sports.record.details.cards.e0
        public void z(@NotNull ComposeView composeView) {
            Intrinsics.checkNotNullParameter(composeView, "<this>");
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(776630914, true, new Function2() { // from class: com.oplus.aiunit.vision.gqa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return fqa.b.V(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/fqa$c;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "(Lcom/oplus/aiunit/vision/fqa;)V", "Landroidx/compose/ui/platform/ComposeView;", "", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "G", "(Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends com.heytap.sports.record.details.cards.e0 {
        public c() {
        }

        public static final Unit H(c cVar, int i, Composer composer, int i2) {
            cVar.G(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public static final Unit I(c cVar, Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(434407834, i, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.InstructionCard.initCompose.<anonymous> (LactateThresholdsCards.kt:251)");
                }
                cVar.G(composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void G(@Nullable Composer composer, final int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(-1464952164);
            if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1464952164, i, -1, "com.heytap.sports.record.details.cards.LactateThresholdsCards.InstructionCard.MyContent (LactateThresholdsCards.kt:254)");
                }
                SportCardComposeKt.X(tn3.a.d(), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oqa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return fqa.c.H(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @Override // com.heytap.sports.record.details.cards.e0
        public void z(@NotNull ComposeView composeView) {
            Intrinsics.checkNotNullParameter(composeView, "<this>");
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(434407834, true, new Function2() { // from class: com.oplus.aiunit.vision.nqa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return fqa.c.I(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    public static final List i(fqa fqaVar) {
        return CollectionsKt.listOf((Object[]) new com.heytap.sports.record.details.cards.e0[]{fqaVar.new b(), fqaVar.new c()});
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final m68 getFragmentScroll() {
        return this.fragmentScroll;
    }

    @NotNull
    public final List<com.heytap.sports.record.details.cards.e0> h() {
        return (List) this.list.getValue();
    }

    public final void j(@Nullable m68 m68Var) {
        this.fragmentScroll = m68Var;
    }

    public final void k(@NotNull RunExtra runExtra) {
        Intrinsics.checkNotNullParameter(runExtra, "runExtra");
        Integer lactateDataCheck = runExtra.getLactateDataCheck();
        if (lactateDataCheck != null && lactateDataCheck.intValue() == 1) {
            this.hrValue.setValue(Integer.valueOf(runExtra.getLactateHrm()));
            this.paceValue.setValue(Integer.valueOf(runExtra.getLactatePace()));
        } else {
            this.hrValue.setValue(0);
            this.paceValue.setValue(0);
        }
        MutableState<Integer> mutableState = this.errCode;
        Integer lactateDataCheck2 = runExtra.getLactateDataCheck();
        mutableState.setValue(Integer.valueOf(lactateDataCheck2 != null ? lactateDataCheck2.intValue() : 0));
        f2b.o("LactateThresholdsCards", "lactateDataCheck = " + runExtra.getLactateDataCheck());
    }
}
