package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.sporthealth.blib.compose.composable.PieChartKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.RunningAdvancedPage;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ni7;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.v1;
import com.oplus.aiunit.vision.wyk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010!\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00042\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0002\b\u001c2\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00070\u001b¢\u0006\u0002\b\u001c2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0002\b\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0003¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00040C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010D¨\u0006G"}, d2 = {"Lcom/heytap/sports/record/details/cards/j;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "kcal", "g", "", "d0", "(IILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "value", "e0", "(Landroid/content/Context;F)Ljava/lang/String;", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "S", "(Landroidx/compose/runtime/Composer;I)V", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "evaluate", "Landroidx/compose/ui/graphics/Color;", "evaluateColor", "click", "Q", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "centiGrams", "c0", "(I)F", "reportLabel", "i0", "(Ljava/lang/String;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/SportMetaData;", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "Lcom/heytap/databaseengine/model/RunExtra;", "v", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "w", "Z", "isConsumeUnitIsBritish", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/record/details/cards/j$b;", "x", "Landroidx/compose/runtime/MutableState;", "uiData", "", "", "y", "Ljava/util/Map;", "detailPageParams", "", "Ljava/util/List;", "pagesFromAdvancedCard", "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxAnalysisCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxAnalysisCard.kt\ncom/heytap/sports/record/details/cards/FatMaxAnalysisCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,431:1\n1225#2,6:432\n1225#2,6:438\n1225#2,6:444\n1225#2,6:579\n87#3,6:450\n93#3:484\n97#3:572\n87#3,6:585\n93#3:619\n97#3:861\n78#4,11:456\n78#4,11:491\n91#4:525\n78#4,11:533\n91#4:565\n91#4:571\n78#4,11:591\n78#4,11:627\n78#4,11:663\n91#4:709\n78#4,11:719\n91#4:765\n91#4:770\n78#4,11:779\n78#4,11:818\n91#4:850\n91#4:855\n91#4:860\n456#5,8:467\n464#5,3:481\n456#5,8:502\n464#5,3:516\n467#5,3:522\n456#5,8:544\n464#5,3:558\n467#5,3:562\n467#5,3:568\n456#5,8:602\n464#5,3:616\n456#5,8:638\n464#5,3:652\n456#5,8:674\n464#5,3:688\n467#5,3:706\n456#5,8:730\n464#5,3:744\n467#5,3:762\n467#5,3:767\n456#5,8:790\n464#5,3:804\n456#5,8:829\n464#5,3:843\n467#5,3:847\n467#5,3:852\n467#5,3:857\n3737#6,6:475\n3737#6,6:510\n3737#6,6:552\n3737#6,6:610\n3737#6,6:646\n3737#6,6:682\n3737#6,6:738\n3737#6,6:798\n3737#6,6:837\n74#7,6:485\n80#7:519\n84#7:526\n73#7,7:620\n80#7:655\n73#7,7:656\n80#7:691\n84#7:710\n73#7,7:712\n80#7:747\n84#7:766\n84#7:771\n74#7,6:812\n80#7:846\n84#7:851\n154#8:520\n154#8:521\n154#8:567\n154#8:578\n154#8:705\n154#8:711\n154#8:761\n154#8:772\n154#8:808\n154#8:809\n154#8:810\n154#8:811\n154#8:862\n164#8:863\n68#9,6:527\n74#9:561\n78#9:566\n68#9,6:773\n74#9:807\n78#9:856\n77#10:573\n77#10:574\n774#11:575\n865#11,2:576\n1099#12:692\n928#12,6:693\n928#12,6:699\n1099#12:748\n928#12,6:749\n928#12,6:755\n*S KotlinDebug\n*F\n+ 1 FatMaxAnalysisCard.kt\ncom/heytap/sports/record/details/cards/FatMaxAnalysisCard\n*L\n146#1:432,6\n154#1:438,6\n324#1:444,6\n177#1:579,6\n318#1:450,6\n318#1:484\n318#1:572\n171#1:585,6\n171#1:619\n171#1:861\n318#1:456,11\n329#1:491,11\n329#1:525\n358#1:533,11\n358#1:565\n318#1:571\n171#1:591,11\n180#1:627,11\n181#1:663,11\n181#1:709\n205#1:719,11\n205#1:765\n180#1:770\n230#1:779,11\n250#1:818,11\n250#1:850\n230#1:855\n171#1:860\n318#1:467,8\n318#1:481,3\n329#1:502,8\n329#1:516,3\n329#1:522,3\n358#1:544,8\n358#1:558,3\n358#1:562,3\n318#1:568,3\n171#1:602,8\n171#1:616,3\n180#1:638,8\n180#1:652,3\n181#1:674,8\n181#1:688,3\n181#1:706,3\n205#1:730,8\n205#1:744,3\n205#1:762,3\n180#1:767,3\n230#1:790,8\n230#1:804,3\n250#1:829,8\n250#1:843,3\n250#1:847,3\n230#1:852,3\n171#1:857,3\n318#1:475,6\n329#1:510,6\n358#1:552,6\n171#1:610,6\n180#1:646,6\n181#1:682,6\n205#1:738,6\n230#1:798,6\n250#1:837,6\n329#1:485,6\n329#1:519\n329#1:526\n180#1:620,7\n180#1:655\n181#1:656,7\n181#1:691\n181#1:710\n205#1:712,7\n205#1:747\n205#1:766\n180#1:771\n250#1:812,6\n250#1:846\n250#1:851\n343#1:520\n354#1:521\n380#1:567\n173#1:578\n201#1:705\n204#1:711\n225#1:761\n232#1:772\n241#1:808\n242#1:809\n243#1:810\n252#1:811\n285#1:862\n286#1:863\n358#1:527,6\n358#1:561\n358#1:566\n230#1:773,6\n230#1:807\n230#1:856\n396#1:573\n402#1:574\n159#1:575\n159#1:576,2\n190#1:692\n191#1:693,6\n194#1:699,6\n214#1:748\n215#1:749,6\n218#1:755,6\n*E\n"})
/* loaded from: classes7.dex */
public final class j extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public SportMetaData metaData;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public RunExtra runExtra;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean isConsumeUnitIsBritish;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<UIData> uiData = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new UIData(false, 0, 0, 0, 0, 0, 0, 0), null, 2, null);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> detailPageParams = new LinkedHashMap();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public List<Integer> pagesFromAdvancedCard = new ArrayList();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function2<Composer, Integer, Color> {
        public a() {
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(509540797);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(509540797, i, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.MyCard.<anonymous>.<anonymous> (FatMaxAnalysisCard.kt:295)");
            }
            int fatBurningEfficiency = ((UIData) j.this.uiData.getValue()).getFatBurningEfficiency();
            long jColor = fatBurningEfficiency < 50 ? ColorKt.Color(4294804262L) : fatBurningEfficiency < 70 ? ColorKt.Color(4294951694L) : fatBurningEfficiency < 90 ? ColorKt.Color(4287027230L) : ColorKt.Color(4280929640L);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/heytap/sports/record/details/cards/j$b;", "", "", "fatMode", "", "totalConsume", "fatConsumeCal", "fatConsumeG", "sugarConsumeCal", "sugarConsumeG", "fatBurningEfficiency", "fatBurningRatio", "<init>", "(ZIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "d", "()Z", "b", "I", "g", "c", "e", "f", CmcdData.STREAMING_FORMAT_HLS, "getFatBurningRatio", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.cards.j$b, reason: from toString */
    public static final /* data */ class UIData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean fatMode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int totalConsume;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int fatConsumeCal;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int fatConsumeG;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int sugarConsumeCal;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int sugarConsumeG;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int fatBurningEfficiency;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int fatBurningRatio;

        public UIData(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.fatMode = z;
            this.totalConsume = i;
            this.fatConsumeCal = i2;
            this.fatConsumeG = i3;
            this.sugarConsumeCal = i4;
            this.sugarConsumeG = i5;
            this.fatBurningEfficiency = i6;
            this.fatBurningRatio = i7;
        }

        /* renamed from: a, reason: from getter */
        public final int getFatBurningEfficiency() {
            return this.fatBurningEfficiency;
        }

        /* renamed from: b, reason: from getter */
        public final int getFatConsumeCal() {
            return this.fatConsumeCal;
        }

        /* renamed from: c, reason: from getter */
        public final int getFatConsumeG() {
            return this.fatConsumeG;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getFatMode() {
            return this.fatMode;
        }

        /* renamed from: e, reason: from getter */
        public final int getSugarConsumeCal() {
            return this.sugarConsumeCal;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIData)) {
                return false;
            }
            UIData uIData = (UIData) other;
            return this.fatMode == uIData.fatMode && this.totalConsume == uIData.totalConsume && this.fatConsumeCal == uIData.fatConsumeCal && this.fatConsumeG == uIData.fatConsumeG && this.sugarConsumeCal == uIData.sugarConsumeCal && this.sugarConsumeG == uIData.sugarConsumeG && this.fatBurningEfficiency == uIData.fatBurningEfficiency && this.fatBurningRatio == uIData.fatBurningRatio;
        }

        /* renamed from: f, reason: from getter */
        public final int getSugarConsumeG() {
            return this.sugarConsumeG;
        }

        /* renamed from: g, reason: from getter */
        public final int getTotalConsume() {
            return this.totalConsume;
        }

        public int hashCode() {
            return (((((((((((((Boolean.hashCode(this.fatMode) * 31) + Integer.hashCode(this.totalConsume)) * 31) + Integer.hashCode(this.fatConsumeCal)) * 31) + Integer.hashCode(this.fatConsumeG)) * 31) + Integer.hashCode(this.sugarConsumeCal)) * 31) + Integer.hashCode(this.sugarConsumeG)) * 31) + Integer.hashCode(this.fatBurningEfficiency)) * 31) + Integer.hashCode(this.fatBurningRatio);
        }

        @NotNull
        public String toString() {
            return "UIData(fatMode=" + this.fatMode + ", totalConsume=" + this.totalConsume + ", fatConsumeCal=" + this.fatConsumeCal + ", fatConsumeG=" + this.fatConsumeG + ", sugarConsumeCal=" + this.sugarConsumeCal + ", sugarConsumeG=" + this.sugarConsumeG + ", fatBurningEfficiency=" + this.fatBurningEfficiency + ", fatBurningRatio=" + this.fatBurningRatio + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit R(j jVar, int i, Function2 function2, Function2 function22, Function2 function23, Function0 function0, int i2, Composer composer, int i3) {
        jVar.Q(i, function2, function22, function23, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit T(j jVar, List list, String title, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        jVar.i0(title);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        List<Integer> list2 = jVar.pagesFromAdvancedCard;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (!list.contains(Integer.valueOf(((Number) obj).intValue()))) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        jVar.detailPageParams.put("intent_key_page_index_list", CollectionsKt.toIntArray(arrayList));
        jVar.detailPageParams.put("intent_key_page_index", Integer.valueOf(arrayList.indexOf(Integer.valueOf(i))));
        v1.a.a("/sports/RunningAdvancedActivity", jVar.detailPageParams);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v39, types: [T, java.lang.String] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U(final j jVar, long j, final Function2 function2, long j2, long j3, ColumnScope LayoutCardRoot, Composer composer, int i) throws Resources.NotFoundException {
        int i2;
        String strStringResource;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(717428196, i, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.MyCard.<anonymous> (FatMaxAnalysisCard.kt:168)");
            }
            int i3 = R$string.sports_record_fat_max_analysis_card_title;
            SportCardComposeKt.h0(i3, null, composer, 0, 2);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = StringResources_androidKt.stringResource(i3, composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, new Function0() { // from class: com.oplus.aiunit.vision.bg7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.j.V(function2, objectRef);
                }
            }, 28, null);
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Arrangement.HorizontalOrVertical center = arrangement.getCenter();
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, companion2.getStart(), composer, 6);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_consumption_fat_consume, composer, 0), (Modifier) companion, Color.m2058copywmQWz5c$default(j, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
            composer.startReplaceGroup(1851297590);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(30), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
            try {
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jVar.c0(jVar.uiData.getValue().getFatConsumeG()))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                builder.append(str);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                composer.startReplaceGroup(1851306643);
                iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                try {
                    builder.append(jVar.d0(jVar.uiData.getValue().getFatConsumeCal(), jVar.uiData.getValue().getFatConsumeG(), composer, 0));
                    builder.pop(iPushStyle);
                    composer.endReplaceGroup();
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composer.endReplaceGroup();
                    float f2 = 4;
                    TextKt.m1515TextIbK3jfQ(annotatedString, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), ColorKt.Color(4294947584L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 432, 0, 262136);
                    composer.endReplaceableGroup();
                    composer.endNode();
                    composer.endReplaceableGroup();
                    composer.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composer, 6);
                    composer.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
                    composer.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion);
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor4);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer);
                    Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy3, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                        composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                        composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                    composer.startReplaceableGroup(2058660585);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_advanced_burn_fat_consumption_sugar_consume, composer, 0), (Modifier) companion, Color.m2058copywmQWz5c$default(j, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
                    composer.startReplaceGroup(-1905116301);
                    builder = new AnnotatedString.Builder(0, 1, null);
                    iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(30), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.a(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                    try {
                        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(jVar.c0(jVar.uiData.getValue().getSugarConsumeG()))}, 1));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        builder.append(str2);
                        builder.pop(iPushStyle);
                        composer.startReplaceGroup(-1905107186);
                        iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, wyk.c(0, 1, null), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                        try {
                            builder.append(jVar.d0(jVar.uiData.getValue().getSugarConsumeCal(), jVar.uiData.getValue().getSugarConsumeG(), composer, 0));
                            builder.pop(iPushStyle);
                            composer.endReplaceGroup();
                            AnnotatedString annotatedString2 = builder.toAnnotatedString();
                            composer.endReplaceGroup();
                            TextKt.m1515TextIbK3jfQ(annotatedString2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null), ColorKt.Color(4294924066L), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 432, 0, 262136);
                            composer.endReplaceableGroup();
                            composer.endNode();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endNode();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composer, 0);
                            Modifier modifierAlign = rowScopeInstance.align(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(102)), companion2.getCenterVertically());
                            composer.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
                            composer.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierAlign);
                            if (composer.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor5);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                            composer.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            PieChartKt.p(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(jVar.uiData.getValue().getFatConsumeCal()), Color.m2049boximpl(j2)), TuplesKt.to(Float.valueOf(jVar.uiData.getValue().getSugarConsumeCal()), Color.m2049boximpl(j3))}), Dp.m4370constructorimpl(51), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(2), ColorResources_androidKt.colorResource(R$color.sports_record_detail_card, composer, 0), Color.INSTANCE.m2094getTransparent0d7_KjU(), 0.0f, false, composer, 12783024, 64);
                            Modifier modifierAlign2 = boxScopeInstance.align(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(34), 0.0f, 0.0f, 13, null), companion2.getTopCenter());
                            Alignment.Horizontal centerHorizontally = companion2.getCenterHorizontally();
                            composer.startReplaceableGroup(-483455358);
                            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composer, 48);
                            composer.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor6 = companion3.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierAlign2);
                            if (composer.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor6);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer);
                            Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyColumnMeasurePolicy4, companion3.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion3.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion3.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                                composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                            }
                            function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                            composer.startReplaceableGroup(2058660585);
                            TextKt.m1514Text4IGK_g(String.valueOf(jVar.uiData.getValue().getTotalConsume()), (Modifier) companion, Color.m2058copywmQWz5c$default(j, 0.9f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(24), (FontStyle) null, (FontWeight) null, wyk.a(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
                            if (jVar.isConsumeUnitIsBritish) {
                                composer.startReplaceGroup(-1763195101);
                                strStringResource = eq3.d(composer, 0).getQuantityString(R$plurals.sports_stat_kj_unit, jVar.uiData.getValue().getTotalConsume());
                                composer.endReplaceGroup();
                                i2 = 0;
                            } else {
                                composer.startReplaceGroup(-1762944559);
                                i2 = 0;
                                strStringResource = StringResources_androidKt.stringResource(R$string.sports_stat_cal_unit, composer, 0);
                                composer.endReplaceGroup();
                            }
                            Intrinsics.checkNotNull(strStringResource);
                            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) companion, Color.m2058copywmQWz5c$default(j, 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.e(i2, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
                            composer.endReplaceableGroup();
                            composer.endNode();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endNode();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            composer.endNode();
                            composer.endReplaceableGroup();
                            composer.endReplaceableGroup();
                            if (jVar.uiData.getValue().getFatBurningEfficiency() >= 0) {
                                composer.startReplaceGroup(1151756981);
                                BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(14)), Dp.m4370constructorimpl((float) 0.33d)), Color.m2058copywmQWz5c$default(j, 0.08f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composer, 0);
                                int i4 = R$string.sports_record_burn_fat_efficiency;
                                objectRef.element = StringResources_androidKt.stringResource(i4, composer, 0);
                                jVar.Q(i4, new Function2() { // from class: com.oplus.aiunit.vision.cg7
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return com.heytap.sports.record.details.cards.j.W(this.i, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, new Function2() { // from class: com.oplus.aiunit.vision.dg7
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return com.heytap.sports.record.details.cards.j.X(this.i, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, jVar.new a(), new Function0() { // from class: com.oplus.aiunit.vision.tf7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return com.heytap.sports.record.details.cards.j.Y(function2, objectRef);
                                    }
                                }, composer, 0);
                            } else {
                                composer.startReplaceGroup(1139140446);
                            }
                            composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit V(Function2 function2, Ref.ObjectRef objectRef) {
        function2.invoke(objectRef.element, Integer.valueOf(RunningAdvancedPage.BURN_FAT_RATIO.getIndex()));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final String W(j jVar, Composer composer, int i) {
        composer.startReplaceGroup(948038837);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(948038837, i, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.MyCard.<anonymous>.<anonymous> (FatMaxAnalysisCard.kt:292)");
        }
        String str = jVar.uiData.getValue().getFatBurningEfficiency() + "%";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final String X(j jVar, Composer composer, int i) {
        composer.startReplaceGroup(-1092636268);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1092636268, i, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.MyCard.<anonymous>.<anonymous> (FatMaxAnalysisCard.kt:293)");
        }
        String strStringResource = StringResources_androidKt.stringResource(ni7.a.a(jVar.uiData.getValue().getFatBurningEfficiency()), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit Y(Function2 function2, Ref.ObjectRef objectRef) {
        function2.invoke(objectRef.element, Integer.valueOf(RunningAdvancedPage.BURN_FAT_EFFICIENCY.getIndex()));
        return Unit.INSTANCE;
    }

    public static final Unit Z(j jVar, int i, Composer composer, int i2) {
        jVar.S(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a0(j jVar, int i, Composer composer, int i2) {
        jVar.S(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Composable
    private final String d0(int i, int i2, Composer composer, int i3) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-937377325, i3, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.getConsumeUnitString (FatMaxAnalysisCard.kt:394)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        String quantityString = this.isConsumeUnitIsBritish ? context.getResources().getQuantityString(R$plurals.sports_stat_kj_unit, i) : context.getString(R$string.sports_stat_cal_unit);
        Intrinsics.checkNotNull(quantityString);
        String str = e0((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), c0(i2)) + " (" + i + " " + quantityString + ")";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return str;
    }

    private final String e0(Context context, float value) {
        String quantityString;
        Resources resources = context.getResources();
        return (resources == null || (quantityString = resources.getQuantityString(R$plurals.sports_record_weight_g, (int) value, "")) == null) ? "" : quantityString;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit f0(j jVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1205187116, i, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.initCompose.<anonymous> (FatMaxAnalysisCard.kt:135)");
            }
            jVar.S(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit g0(j jVar, OneTimeSport oneTimeSport) {
        UIData uIData;
        boolean z;
        String runExtra;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        jVar.oneTimeSport = oneTimeSport;
        String clientDataId = oneTimeSport.getClientDataId();
        if (clientDataId != null) {
            jVar.detailPageParams.put("EXTRA_KEY_RECORD_SPORT", clientDataId);
        }
        String metaData = oneTimeSport.getMetaData();
        String str = "";
        if (metaData == null) {
            metaData = "";
        }
        SportMetaData sportMetaData = (SportMetaData) nk8.a(metaData, SportMetaData.class);
        if (sportMetaData != null) {
            jVar.metaData = sportMetaData;
        }
        SportMetaData sportMetaData2 = jVar.metaData;
        if (sportMetaData2 != null && (runExtra = sportMetaData2.getRunExtra()) != null) {
            str = runExtra;
        }
        RunExtra runExtra2 = (RunExtra) nk8.a(str, RunExtra.class);
        if (runExtra2 != null) {
            jVar.runExtra = runExtra2;
        }
        MutableState<UIData> mutableState = jVar.uiData;
        RunExtra runExtra3 = jVar.runExtra;
        if (runExtra3 != null) {
            Integer fatMode = runExtra3.getFatMode();
            if (fatMode == null) {
                z = false;
                boolean z2 = z;
                int iE = fwk.e(runExtra3.getTotalCal());
                int iE2 = fwk.e((int) runExtra3.getFatBurningCal());
                int fatBurning = runExtra3.getFatBurning();
                int iE3 = fwk.e((int) runExtra3.getSugarConsumptionCal());
                int sugarConsumption = runExtra3.getSugarConsumption();
                ni7 ni7Var = ni7.a;
                SportMetaData sportMetaData3 = jVar.metaData;
                uIData = new UIData(z2, iE, iE2, fatBurning, iE3, sugarConsumption, ni7Var.b(runExtra3, sportMetaData3 == null ? sportMetaData3.getTotalTime() : 0L, -1), runExtra3.getFatBurningRatio());
            } else {
                z = true;
                if (fatMode.intValue() != 1) {
                }
                boolean z22 = z;
                int iE4 = fwk.e(runExtra3.getTotalCal());
                int iE22 = fwk.e((int) runExtra3.getFatBurningCal());
                int fatBurning2 = runExtra3.getFatBurning();
                int iE32 = fwk.e((int) runExtra3.getSugarConsumptionCal());
                int sugarConsumption2 = runExtra3.getSugarConsumption();
                ni7 ni7Var2 = ni7.a;
                SportMetaData sportMetaData32 = jVar.metaData;
                uIData = new UIData(z22, iE4, iE22, fatBurning2, iE32, sugarConsumption2, ni7Var2.b(runExtra3, sportMetaData32 == null ? sportMetaData32.getTotalTime() : 0L, -1), runExtra3.getFatBurningRatio());
            }
        } else {
            uIData = new UIData(false, 0, 0, 0, 0, 0, 0, 0);
        }
        mutableState.setValue(uIData);
        return Unit.INSTANCE;
    }

    public static final Unit h0(j jVar, int[] iArr) {
        Intrinsics.checkNotNull(iArr);
        jVar.pagesFromAdvancedCard = ArraysKt.toMutableList(iArr);
        return Unit.INSTANCE;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public final void Q(final int i, final Function2<? super Composer, ? super Integer, String> function2, final Function2<? super Composer, ? super Integer, String> function22, final Function2<? super Composer, ? super Integer, Color> function23, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Function0<Unit> function02;
        Modifier.Companion companion;
        RowScopeInstance rowScopeInstance;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(140246526);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function02 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function02) ? 16384 : 8192;
        } else {
            function02 = function0;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(140246526, i3, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.ItemAdvance (FatMaxAnalysisCard.kt:316)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function02, 28, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion3.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14);
            String strInvoke = function2.invoke(composerStartRestartGroup, Integer.valueOf((i3 >> 3) & 14));
            Modifier modifierAlign = rowScopeInstance2.align(RowScope.weight$default(rowScopeInstance2, companion2, Math.max(strStringResource.length(), strInvoke.length()), false, 2, null), companion3.getCenterVertically());
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.55f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.55f, null, 16, null);
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            float f = 16;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), jColor$default, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            long jColor$default2 = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            long sp2 = TextUnitKt.getSp(16);
            Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(strInvoke, PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(2), 0.0f, 0.0f, 12, null), jColor$default2, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            Composer composer3 = composerStartRestartGroup;
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            String strInvoke2 = function22.invoke(composer3, Integer.valueOf((i3 >> 6) & 14));
            if (strInvoke2.length() > 0) {
                composer3.startReplaceGroup(1152165908);
                Modifier modifierAlign2 = rowScopeInstance2.align(RowScope.weight$default(rowScopeInstance2, companion2, strInvoke2.length(), false, 2, null), companion3.getCenterVertically());
                composer3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer3, 0);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierAlign2);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                long jM2069unboximpl = function23.invoke(composer3, Integer.valueOf((i3 >> 9) & 14)).m2069unboximpl();
                long sp3 = TextUnitKt.getSp(14);
                Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate3);
                Modifier modifierAlign3 = boxScopeInstance.align(companion2, companion3.getCenterEnd());
                companion = companion2;
                rowScopeInstance = rowScopeInstance2;
                TextKt.m1514Text4IGK_g(strInvoke2, modifierAlign3, jM2069unboximpl, sp3, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composer3 = composer3;
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            } else {
                companion = companion2;
                rowScopeInstance = rowScopeInstance2;
                composer3.startReplaceGroup(1341583808);
            }
            composer3.endReplaceGroup();
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composer3, 0), "", PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion, companion3.getCenterVertically()), 0.0f, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 11, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
            composer2 = composer3;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uf7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.j.R(this.i, i, function2, function22, function23, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(Composer composer, final int i) {
        int i2;
        final j jVar;
        Composer composerStartRestartGroup = composer.startRestartGroup(-204978069);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            jVar = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-204978069, i2, -1, "com.heytap.sports.record.details.cards.FatMaxAnalysisCard.MyCard (FatMaxAnalysisCard.kt:140)");
            }
            if (!this.uiData.getValue().getFatMode()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xf7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return com.heytap.sports.record.details.cards.j.a0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            final long jColor = ColorKt.Color(4294947328L);
            final long jColor2 = ColorKt.Color(4294928184L);
            boolean zChanged = composerStartRestartGroup.changed((UIData) this.uiData.getValue());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                Object obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(RunningAdvancedPage.BURN_FAT_RATIO.getIndex()));
                    if (this.uiData.getValue().getFatBurningEfficiency() >= 0) {
                        arrayList.add(Integer.valueOf(RunningAdvancedPage.BURN_FAT_EFFICIENCY.getIndex()));
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayList);
                    obj = arrayList;
                }
                final List list = (List) obj;
                boolean zChanged2 = composerStartRestartGroup.changed((UIData) this.uiData.getValue());
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.yf7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return com.heytap.sports.record.details.cards.j.T(this.i, list, (String) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final Function2 function2 = (Function2) objRememberedValue2;
                jVar = this;
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(717428196, true, new Function3() { // from class: com.oplus.aiunit.vision.zf7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return com.heytap.sports.record.details.cards.j.U(this.i, jColorResource, function2, jColor, jColor2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ag7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return com.heytap.sports.record.details.cards.j.Z(this.i, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final float c0(int centiGrams) {
        return (centiGrams / 10) / 10.0f;
    }

    public final void i0(String reportLabel) {
        pqc.a().a("moduleid", 9).a("position1", 2).a("element", reportLabel).b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        MutableLiveData<int[]> mutableLiveDataL;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        this.isConsumeUnitIsBritish = fwk.K();
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner != null) {
            SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
            if (mSportRecordViewModel != null && (mutableLiveDataP = mSportRecordViewModel.P()) != null) {
                mutableLiveDataP.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.vf7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.record.details.cards.j.g0(this.i, (OneTimeSport) obj);
                    }
                }));
            }
            SportRecordViewModel mSportRecordViewModel2 = getMSportRecordViewModel();
            if (mSportRecordViewModel2 == null || (mutableLiveDataL = mSportRecordViewModel2.L()) == null) {
                return;
            }
            mutableLiveDataL.observe(lifecycleOwner, new c(new Function1() { // from class: com.oplus.aiunit.vision.wf7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.j.h0(this.i, (int[]) obj);
                }
            }));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1205187116, true, new Function2() { // from class: com.oplus.aiunit.vision.sf7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.j.f0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
