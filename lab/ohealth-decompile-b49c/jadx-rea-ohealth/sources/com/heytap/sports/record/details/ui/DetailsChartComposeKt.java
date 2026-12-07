package com.heytap.sports.record.details.ui;

import android.graphics.Paint;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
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
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$color;
import com.heytap.health.core.widget.charts.data.RecordMsgData;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.ui.DetailsChartComposeKt;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.pqc;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a?\u0010\r\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0019\u001a\u00020\u000b2*\u0010\u0018\u001a&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n0\u00160\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a=\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0 H\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"", "Landroidx/compose/ui/graphics/Color;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(J)J", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/heytap/health/core/widget/charts/data/RecordMsgData;", "messageList", "Landroidx/compose/runtime/MutableState;", "", "isSpread", "Lkotlin/Function1;", "", "clickCallBack", "x", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "data", "", "index", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Lcom/heytap/health/core/widget/charts/data/RecordMsgData;Landroidx/compose/runtime/MutableState;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "Lkotlin/Triple;", "", "btnMsgList", "q", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "widthDp", "topPadding", "name", "type", "Lkotlin/Function0;", "clickListener", TtmlNode.TAG_P, "(FFLjava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDetailsChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsChartCompose.kt\ncom/heytap/sports/record/details/ui/DetailsChartComposeKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,337:1\n1869#2,2:338\n154#3:340\n154#3:341\n154#3:342\n154#3:374\n154#3:416\n154#3:423\n174#3:484\n154#3:485\n174#3:492\n154#3:493\n174#3:500\n154#3:501\n174#3:508\n154#3:509\n154#3:521\n154#3:522\n154#3:562\n154#3:563\n154#3:564\n164#3:565\n73#4,4:343\n77#4,20:354\n25#5:347\n456#5,8:398\n464#5,3:412\n467#5,3:437\n456#5,8:466\n464#5,3:480\n467#5,3:516\n456#5,8:539\n464#5,3:553\n467#5,3:557\n955#6,6:348\n1225#6,6:375\n1225#6,6:417\n1225#6,6:442\n1225#6,6:486\n1225#6,6:494\n1225#6,6:502\n1225#6,6:510\n87#7,6:381\n93#7:415\n97#7:441\n78#8,11:387\n91#8:440\n78#8,11:455\n91#8:519\n78#8,11:528\n91#8:560\n3737#9,6:406\n3737#9,6:474\n3737#9,6:547\n1099#10:424\n928#10,6:425\n928#10,6:431\n73#11,7:448\n80#11:483\n84#11:520\n69#12,5:523\n74#12:556\n78#12:561\n*S KotlinDebug\n*F\n+ 1 DetailsChartCompose.kt\ncom/heytap/sports/record/details/ui/DetailsChartComposeKt\n*L\n51#1:338,2\n57#1:340\n60#1:341\n68#1:342\n120#1:374\n133#1:416\n155#1:423\n215#1:484\n216#1:485\n224#1:492\n225#1:493\n235#1:500\n236#1:501\n244#1:508\n245#1:509\n273#1:521\n297#1:522\n137#1:562\n141#1:563\n146#1:564\n150#1:565\n55#1:343,4\n55#1:354,20\n55#1:347\n118#1:398,8\n118#1:412,3\n118#1:437,3\n210#1:466,8\n210#1:480,3\n210#1:516,3\n269#1:539,8\n269#1:553,3\n269#1:557,3\n55#1:348,6\n122#1:375,6\n133#1:417,6\n206#1:442,6\n219#1:486,6\n228#1:494,6\n239#1:502,6\n248#1:510,6\n118#1:381,6\n118#1:415\n118#1:441\n118#1:387,11\n118#1:440\n210#1:455,11\n210#1:519\n269#1:528,11\n269#1:560\n118#1:406,6\n210#1:474,6\n269#1:547,6\n155#1:424\n156#1:425,6\n169#1:431,6\n210#1:448,7\n210#1:483\n210#1:520\n269#1:523,5\n269#1:556\n269#1:561\n*E\n"})
/* loaded from: classes7.dex */
public final class DetailsChartComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function0<Unit> {
        public final /* synthetic */ MutableState<Boolean> i;

        public a(MutableState<Boolean> mutableState) {
            this.i = mutableState;
        }

        public final void a() {
            this.i.setValue(Boolean.valueOf(!r2.getValue().booleanValue()));
            pqc.a().a("moduleid", 1).b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final long A(long j) {
        return ColorKt.Color(j);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(@NotNull final List<RecordMsgData> messageList, @NotNull RecordMsgData recordMsgData, @NotNull final MutableState<Boolean> isSpread, final int i, @NotNull final Function1<? super RecordMsgData, Unit> clickCallBack, @Nullable Composer composer, final int i2) {
        int i3;
        int i4;
        long jColorResource;
        Composer composer2;
        final RecordMsgData data = recordMsgData;
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(isSpread, "isSpread");
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1283937526);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(messageList) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(isSpread) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 2048 : 1024;
        } else {
            i4 = i;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(clickCallBack) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1283937526, i3, -1, "com.heytap.sports.record.details.ui.ContentItemText (DetailsChartCompose.kt:116)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 13;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 5, null), 0.0f, 1, null);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(data) | composerStartRestartGroup.changedInstance(messageList) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | ((i3 & 57344) == 16384);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final int i5 = i4;
                Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.no5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DetailsChartComposeKt.o(data, messageList, i5, isSpread, clickCallBack);
                    }
                };
                data = data;
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            float f2 = 20;
            Modifier modifierM605sizeVpY3zN4 = SizeKt.m605sizeVpY3zN4(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(data);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.po5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailsChartComposeKt.m(data, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            CanvasKt.Canvas(modifierM605sizeVpY3zN4, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceGroup(-875579299);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            long sp = TextUnitKt.getSp(14);
            FontWeight bold = FontWeight.INSTANCE.getBold();
            if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                composerStartRestartGroup.startReplaceGroup(-1274916241);
                jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_white_85alpha, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1274790257);
                jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_black_85alpha, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            int iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, sp, bold, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
            try {
                builder.append(data.getMsg().getFirst());
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(R$color.lib_base_black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                try {
                    builder.append(data.getMsg().getSecond());
                    builder.pop(iPushStyle);
                    composer2 = composerStartRestartGroup;
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composer2.endReplaceGroup();
                    TextKt.m1515TextIbK3jfQ(annotatedString, modifierM558paddingqDBjuR0$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 48, 0, 262140);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qo5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailsChartComposeKt.n(messageList, data, isSpread, i, clickCallBack, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(RecordMsgData recordMsgData, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        if (recordMsgData.isSelect()) {
            float f = 2;
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4278216447L), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(20)) / f, 0L, 0.0f, null, null, 0, 124, null);
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4294967295L), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(9)) / f, 0L, 0.0f, null, null, 0, 124, null);
        } else {
            float f2 = 2;
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(1291845632), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(20)) / f2, 0L, 0.0f, null, null, 0, 124, null);
            DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, ColorKt.Color(4294967295L), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 18.7d)) / f2, 0L, 0.0f, null, null, 0, 124, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n(List list, RecordMsgData recordMsgData, MutableState mutableState, int i, Function1 function1, int i2, Composer composer, int i3) {
        l(list, recordMsgData, mutableState, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit o(RecordMsgData recordMsgData, List list, int i, MutableState mutableState, Function1 function1) {
        if (!recordMsgData.isSelect()) {
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                ((RecordMsgData) list.get(i2)).setSelect(i2 == i);
                i2++;
            }
            mutableState.setValue(Boolean.FALSE);
            function1.invoke(recordMsgData);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(final float f, final float f2, @NotNull final String name, final int i, @NotNull final Function0<Unit> clickListener, @Nullable Composer composer, final int i2) {
        int i3;
        float f3;
        long jM2094getTransparent0d7_KjU;
        long jM2096getWhite0d7_KjU;
        Composer composer2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Composer composerStartRestartGroup = composer.startRestartGroup(1729587410);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            f3 = f2;
            i3 |= composerStartRestartGroup.changed(f3) ? 32 : 16;
        } else {
            f3 = f2;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(name) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(clickListener) ? 16384 : 8192;
        }
        if ((i3 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1729587410, i3, -1, "com.heytap.sports.record.details.ui.DetailsChartBtn (DetailsChartCompose.kt:266)");
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, f3, 0.0f, 0.0f, 13, null), f), Dp.m4370constructorimpl(30));
            if (i == 0) {
                composerStartRestartGroup.startReplaceGroup(-583750737);
                composerStartRestartGroup.endReplaceGroup();
                jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
            } else if (i != 1) {
                composerStartRestartGroup.startReplaceGroup(-583275011);
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    composerStartRestartGroup.startReplaceGroup(-583228945);
                    jM2094getTransparent0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_white_16alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-583095025);
                    jM2094getTransparent0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_black_4alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-583641059);
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    composerStartRestartGroup.startReplaceGroup(-583594993);
                    jM2094getTransparent0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_white_85alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-583461073);
                    jM2094getTransparent0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_black_85alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            int i4 = i3;
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(BackgroundKt.m201backgroundbw27NRU(modifierM589height3ABfNKs, jM2094getTransparent0d7_KjU, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(16))), InteractionSourceKt.MutableInteractionSource(), null, false, null, null, clickListener, 28, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            long sp = i == 0 ? TextUnitKt.getSp(16) : TextUnitKt.getSp(12);
            if (i == 0) {
                composerStartRestartGroup.startReplaceGroup(1075148651);
                jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.INSTANCE.m2096getWhite0d7_KjU() : Color.INSTANCE.m2085getBlack0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else if (i == 1) {
                composerStartRestartGroup.startReplaceGroup(1075275627);
                jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.INSTANCE.m2085getBlack0d7_KjU() : Color.INSTANCE.m2096getWhite0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else if (i != 2) {
                composerStartRestartGroup.startReplaceGroup(1075749679);
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    composerStartRestartGroup.startReplaceGroup(1075792273);
                    jM2096getWhite0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_white_30alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1075918257);
                    jM2096getWhite0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_black_30alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1075411407);
                if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
                    composerStartRestartGroup.startReplaceGroup(1075454001);
                    jM2096getWhite0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_white_85alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1075579985);
                    jM2096getWhite0d7_KjU = ColorResources_androidKt.colorResource(R$color.lib_base_black_85alpha, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(name, (Modifier) null, jM2096getWhite0d7_KjU, sp, (FontStyle) null, i == 0 ? FontWeight.INSTANCE.getBold() : null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i4 >> 6) & 14, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.oo5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailsChartComposeKt.w(f, f2, name, i, clickListener, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(@NotNull final List<Triple<String, Integer, Function1<Boolean, Unit>>> btnMsgList, @Nullable Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(btnMsgList, "btnMsgList");
        Composer composerStartRestartGroup = composer.startRestartGroup(698907996);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(btnMsgList) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(698907996, i2, -1, "com.heytap.sports.record.details.ui.DetailsChartBtnList (DetailsChartCompose.kt:185)");
            }
            Paint paint = new Paint();
            paint.setTextSize(TextUnit.m4561getValueimpl(TextUnitKt.getSp(16)));
            List<Triple<String, Integer, Function1<Boolean, Unit>>> list = btnMsgList;
            int size = list.size();
            float f = 0.0f;
            for (int i3 = 0; i3 < size; i3++) {
                float fMeasureText = paint.measureText(btnMsgList.get(i3).getFirst());
                if (fMeasureText > f) {
                    f = fMeasureText;
                }
                if (btnMsgList.get(i3).getSecond().intValue() == 0) {
                    Triple<String, Integer, Function1<Boolean, Unit>> triple = btnMsgList.get(i3);
                    btnMsgList.remove(i3);
                    btnMsgList.add(0, triple);
                }
            }
            float f2 = f >= 56.0f ? 4 + f : 56.0f;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_btn_select_max, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            composerStartRestartGroup.startReplaceGroup(859093569);
            int size2 = list.size();
            for (final int i4 = 0; i4 < size2; i4++) {
                if (btnMsgList.get(i4).getSecond().intValue() != 4) {
                    composerStartRestartGroup.startReplaceGroup(862178240);
                    if (btnMsgList.get(i4).getSecond().intValue() == 0) {
                        composerStartRestartGroup.startReplaceGroup(862198080);
                        float fM4370constructorimpl = Dp.m4370constructorimpl(f2);
                        float fM4370constructorimpl2 = Dp.m4370constructorimpl(8);
                        String first = btnMsgList.get(i4).getFirst();
                        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.to5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DetailsChartComposeKt.r();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        p(fM4370constructorimpl, fM4370constructorimpl2, first, 0, (Function0) objRememberedValue2, composerStartRestartGroup, 27696);
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (snapshotStateList.contains(Integer.valueOf(i4))) {
                        composerStartRestartGroup.startReplaceGroup(862484954);
                        float fM4370constructorimpl3 = Dp.m4370constructorimpl(f2);
                        float fM4370constructorimpl4 = Dp.m4370constructorimpl(8);
                        String first2 = btnMsgList.get(i4).getFirst();
                        boolean zChanged = composerStartRestartGroup.changed(i4) | composerStartRestartGroup.changedInstance(btnMsgList);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.uo5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return DetailsChartComposeKt.s(snapshotStateList, i4, btnMsgList);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        p(fM4370constructorimpl3, fM4370constructorimpl4, first2, 1, (Function0) objRememberedValue3, composerStartRestartGroup, 3120);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(862856241);
                        if (snapshotStateList.size() >= 2) {
                            composerStartRestartGroup.startReplaceGroup(862896231);
                            float fM4370constructorimpl5 = Dp.m4370constructorimpl(f2);
                            float fM4370constructorimpl6 = Dp.m4370constructorimpl(8);
                            String first3 = btnMsgList.get(i4).getFirst();
                            boolean zChanged2 = composerStartRestartGroup.changed(strStringResource);
                            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.vo5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DetailsChartComposeKt.t(strStringResource);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            p(fM4370constructorimpl5, fM4370constructorimpl6, first3, 3, (Function0) objRememberedValue4, composerStartRestartGroup, 3120);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(863242005);
                            float fM4370constructorimpl7 = Dp.m4370constructorimpl(f2);
                            float fM4370constructorimpl8 = Dp.m4370constructorimpl(8);
                            String first4 = btnMsgList.get(i4).getFirst();
                            boolean zChanged3 = composerStartRestartGroup.changed(i4) | composerStartRestartGroup.changedInstance(btnMsgList);
                            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.wo5
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return DetailsChartComposeKt.u(snapshotStateList, i4, btnMsgList);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            p(fM4370constructorimpl7, fM4370constructorimpl8, first4, 2, (Function0) objRememberedValue5, composerStartRestartGroup, 3120);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(855017116);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xo5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailsChartComposeKt.v(btnMsgList, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r() {
        return Unit.INSTANCE;
    }

    public static final Unit s(SnapshotStateList snapshotStateList, int i, List list) {
        snapshotStateList.remove(Integer.valueOf(i));
        ((Function1) ((Triple) list.get(i)).getThird()).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final Unit t(String str) {
        iin.d(str);
        return Unit.INSTANCE;
    }

    public static final Unit u(SnapshotStateList snapshotStateList, int i, List list) {
        snapshotStateList.add(Integer.valueOf(i));
        ((Function1) ((Triple) list.get(i)).getThird()).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static final Unit v(List list, int i, Composer composer, int i2) {
        q(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit w(float f, float f2, String str, int i, Function0 function0, int i2, Composer composer, int i3) {
        p(f, f2, str, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(@NotNull final SnapshotStateList<RecordMsgData> messageList, @NotNull final MutableState<Boolean> isSpread, @NotNull final Function1<? super RecordMsgData, Unit> clickCallBack, @Nullable Composer composer, final int i) {
        int i2;
        final SnapshotStateList<RecordMsgData> snapshotStateList;
        final MutableState<Boolean> mutableState;
        final Function1<? super RecordMsgData, Unit> function1;
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        Intrinsics.checkNotNullParameter(isSpread, "isSpread");
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1089668096);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(messageList) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(isSpread) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(clickCallBack) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            snapshotStateList = messageList;
            mutableState = isSpread;
            function1 = clickCallBack;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1089668096, i2, -1, "com.heytap.sports.record.details.ui.HeaderList (DetailsChartCompose.kt:44)");
            }
            if (messageList.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ro5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DetailsChartComposeKt.y(messageList, isSpread, clickCallBack, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
            Iterator<RecordMsgData> it = messageList.iterator();
            while (it.hasNext()) {
                f2b.c("DetailsChartCompose", "messageList1:" + it.next());
            }
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(24), 7, null), 0.0f, 1, null), null, false, 3, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12))), zIsSystemInDarkTheme ? A(4279834905L) : A(4294967295L), null, 2, null), Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM558paddingqDBjuR0$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.record.details.ui.DetailsChartComposeKt$HeaderList$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                }
            }, 1, null);
            final int i3 = 0;
            snapshotStateList = messageList;
            mutableState = isSpread;
            function1 = clickCallBack;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.record.details.ui.DetailsChartComposeKt$HeaderList$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer2, int i4) {
                    Painter painterPainterResource;
                    if (((i4 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    composer2.startReplaceGroup(-237429106);
                    composer2.startReplaceableGroup(693286680);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion2);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    Modifier modifierWeight = RowScopeInstance.INSTANCE.weight(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 1.0f, true);
                    Modifier modifierWrapContentHeight$default = ((Boolean) isSpread.getValue()).booleanValue() ? SizeKt.wrapContentHeight$default(modifierWeight, null, false, 3, null) : SizeKt.wrapContentHeight$default(modifierWeight, null, false, 3, null);
                    boolean zChanged = composer2.changed(messageList) | composer2.changed(isSpread) | composer2.changed(clickCallBack);
                    Object objRememberedValue4 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final SnapshotStateList snapshotStateList2 = messageList;
                        final MutableState mutableState2 = isSpread;
                        final Function1 function12 = clickCallBack;
                        objRememberedValue4 = new Function1<LazyListScope, Unit>() { // from class: com.heytap.sports.record.details.ui.DetailsChartComposeKt$HeaderList$3$1$2$1
                            public final void a(LazyListScope LazyColumn) {
                                Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                                final SnapshotStateList<RecordMsgData> snapshotStateList3 = snapshotStateList2;
                                final MutableState<Boolean> mutableState3 = mutableState2;
                                final Function1<RecordMsgData, Unit> function13 = function12;
                                LazyColumn.items(snapshotStateList3.size(), null, new Function1<Integer, Object>() { // from class: com.heytap.sports.record.details.ui.DetailsChartComposeKt$HeaderList$3$1$2$1$invoke$$inlined$itemsIndexed$default$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                        return invoke(num.intValue());
                                    }

                                    @Nullable
                                    public final Object invoke(int i5) {
                                        snapshotStateList3.get(i5);
                                        return null;
                                    }
                                }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.heytap.sports.record.details.ui.DetailsChartComposeKt$HeaderList$3$1$2$1$invoke$$inlined$itemsIndexed$default$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer3, Integer num2) {
                                        invoke(lazyItemScope, num.intValue(), composer3, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    @Composable
                                    public final void invoke(@NotNull LazyItemScope lazyItemScope, int i5, @Nullable Composer composer3, int i6) {
                                        int i7;
                                        Composer composer4;
                                        if ((i6 & 14) == 0) {
                                            i7 = (composer3.changed(lazyItemScope) ? 4 : 2) | i6;
                                        } else {
                                            i7 = i6;
                                        }
                                        if ((i6 & 112) == 0) {
                                            i7 |= composer3.changed(i5) ? 32 : 16;
                                        }
                                        if ((i7 & 731) == 146 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1091073711, i7, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:183)");
                                        }
                                        int i8 = i7 & 126;
                                        RecordMsgData recordMsgData = (RecordMsgData) snapshotStateList3.get(i5);
                                        composer3.startReplaceGroup(-628576473);
                                        if (recordMsgData.getIfShow() && (i5 == 0 || ((Boolean) mutableState3.getValue()).booleanValue())) {
                                            composer3.startReplaceGroup(-628528424);
                                            composer4 = composer3;
                                            DetailsChartComposeKt.l(snapshotStateList3, recordMsgData, mutableState3, i5, function13, composer4, (i8 << 6) & 7168);
                                        } else {
                                            composer4 = composer3;
                                            composer4.startReplaceGroup(-631499991);
                                        }
                                        composer4.endReplaceGroup();
                                        composer4.endReplaceGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                                a(lazyListScope);
                                return Unit.INSTANCE;
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    LazyDslKt.LazyColumn(modifierWrapContentHeight$default, null, null, false, null, null, null, false, (Function1) objRememberedValue4, composer2, 0, 254);
                    float f = 24;
                    Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(18), 0.0f, 9, null), Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f));
                    boolean zChanged2 = composer2.changed(isSpread);
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new DetailsChartComposeKt.a(isSpread);
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM589height3ABfNKs, false, null, null, (Function0) objRememberedValue5, 7, null);
                    if (((Boolean) isSpread.getValue()).booleanValue()) {
                        composer2.startReplaceGroup(-1340285472);
                        painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sport_drop_up_icon, composer2, 0);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1340189186);
                        painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sport_drop_down_icon, composer2, 0);
                        composer2.endReplaceGroup();
                    }
                    ImageKt.Image(painterPainterResource, "", modifierM236clickableXHw0xAI$default, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.so5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailsChartComposeKt.z(snapshotStateList, mutableState, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit y(SnapshotStateList snapshotStateList, MutableState mutableState, Function1 function1, int i, Composer composer, int i2) {
        x(snapshotStateList, mutableState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit z(SnapshotStateList snapshotStateList, MutableState mutableState, Function1 function1, int i, Composer composer, int i2) {
        x(snapshotStateList, mutableState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
