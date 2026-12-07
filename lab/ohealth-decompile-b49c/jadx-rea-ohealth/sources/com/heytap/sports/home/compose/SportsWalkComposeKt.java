package com.heytap.sports.home.compose;

import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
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
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.R$font;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.home.compose.SportsWalkComposeKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.svc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import com.oplus.aiunit.vision.zvc;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aU\u0010\r\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0010\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u001a\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u0014\u0010\u001d\u001a\n \u001c*\u0004\u0018\u00010\u00000\u00008\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"", "Landroidx/compose/ui/graphics/Color;", "u", "(J)J", "Landroidx/lifecycle/MutableLiveData;", "liveData", "", "unitChanged", "Lkotlin/Function0;", "", "startClickBlock", "settingClickBlock", "goalClickBlock", "k", "(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "clickBlock", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/n1l;", "liveDate", "Lkotlin/Function3;", "", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "toDetail", TtmlNode.TAG_P, "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "kotlin.jvm.PlatformType", "data", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsWalkCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,332:1\n154#2:333\n154#2:334\n154#2:335\n154#2:407\n154#2:427\n154#2:469\n154#2:511\n154#2:517\n154#2:553\n154#2:595\n154#2:601\n154#2:602\n154#2:603\n154#2:604\n68#3,6:336\n74#3:370\n78#3:468\n78#4,11:342\n78#4,11:378\n91#4:462\n91#4:467\n78#4,11:482\n91#4:515\n78#4,11:524\n78#4,11:566\n91#4:599\n91#4:608\n456#5,8:353\n464#5,3:367\n456#5,8:389\n464#5,3:403\n25#5:432\n467#5,3:459\n467#5,3:464\n456#5,8:493\n464#5,3:507\n467#5,3:512\n456#5,8:535\n464#5,3:549\n456#5,8:577\n464#5,3:591\n467#5,3:596\n467#5,3:605\n3737#6,6:361\n3737#6,6:397\n3737#6,6:501\n3737#6,6:543\n3737#6,6:585\n73#7,7:371\n80#7:406\n84#7:463\n74#7,6:518\n80#7:552\n84#7:609\n1099#8:408\n928#8,6:409\n928#8,6:415\n1225#9,6:421\n955#9,6:433\n1225#9,6:470\n1225#9,6:554\n73#10,4:428\n77#10,20:439\n87#11,6:476\n93#11:510\n97#11:516\n87#11,6:560\n93#11:594\n97#11:600\n81#12:610\n81#12:611\n81#12:612\n*S KotlinDebug\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt\n*L\n92#1:333\n93#1:334\n94#1:335\n108#1:407\n154#1:427\n236#1:469\n250#1:511\n265#1:517\n270#1:553\n291#1:595\n304#1:601\n313#1:602\n315#1:603\n323#1:604\n89#1:336,6\n89#1:370\n89#1:468\n89#1:342,11\n106#1:378,11\n106#1:462\n89#1:467\n234#1:482,11\n234#1:515\n261#1:524,11\n268#1:566,11\n268#1:599\n261#1:608\n89#1:353,8\n89#1:367,3\n106#1:389,8\n106#1:403,3\n151#1:432\n106#1:459,3\n89#1:464,3\n234#1:493,8\n234#1:507,3\n234#1:512,3\n261#1:535,8\n261#1:549,3\n268#1:577,8\n268#1:591,3\n268#1:596,3\n261#1:605,3\n89#1:361,6\n106#1:397,6\n234#1:501,6\n261#1:543,6\n268#1:585,6\n106#1:371,7\n106#1:406\n106#1:463\n261#1:518,6\n261#1:552\n261#1:609\n109#1:408\n110#1:409,6\n119#1:415,6\n129#1:421,6\n151#1:433,6\n237#1:470,6\n271#1:554,6\n151#1:428,4\n151#1:439,20\n234#1:476,6\n234#1:510\n234#1:516\n268#1:560,6\n268#1:594\n268#1:600\n85#1:610\n86#1:611\n260#1:612\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsWalkComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public b(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public c(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsWalkCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt$WalkHeadCard$1$1$3$5$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,332:1\n154#2:333\n*S KotlinDebug\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt$WalkHeadCard$1$1$3$5$1\n*L\n193#1:333\n*E\n"})
    public static final class d implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public d(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), this.i.getStart(), Dp.m4370constructorimpl(32), 0.0f, 4, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function0<Unit> {
        public final /* synthetic */ Function0<Unit> i;

        public e(Function0<Unit> function0) {
            this.i = function0;
        }

        public final void a() {
            this.i.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportsWalkCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt$WalkHeadCard$1$1$3$8$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,332:1\n154#2:333\n*S KotlinDebug\n*F\n+ 1 SportsWalkCompose.kt\ncom/heytap/sports/home/compose/SportsWalkComposeKt$WalkHeadCard$1$1$3$8$1\n*L\n216#1:333\n*E\n"})
    public static final class f implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public f(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.i.getEnd(), Dp.m4370constructorimpl(32), 0.0f, 4, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-721135737);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-721135737, i2, -1, "com.heytap.sports.home.compose.MoreLayout (SportsWalkCompose.kt:232)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(6), 0.0f, 0.0f, 12, null);
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.n3l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsWalkComposeKt.i(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default, false, null, null, (Function0) objRememberedValue, 7, null);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_cumulative_walk, composerStartRestartGroup, 0), (Modifier) null, u(2583691263L), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_white_arr, composer2, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.o3l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsWalkComposeKt.j(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit j(Function0 function0, int i, Composer composer, int i2) {
        h(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@NotNull final MutableLiveData<Long> liveData, @NotNull final MutableLiveData<Boolean> unitChanged, @NotNull final Function0<Unit> startClickBlock, @NotNull final Function0<Unit> settingClickBlock, @NotNull final Function0<Unit> goalClickBlock, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(unitChanged, "unitChanged");
        Intrinsics.checkNotNullParameter(startClickBlock, "startClickBlock");
        Intrinsics.checkNotNullParameter(settingClickBlock, "settingClickBlock");
        Intrinsics.checkNotNullParameter(goalClickBlock, "goalClickBlock");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1851813095);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(liveData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(unitChanged) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(startClickBlock) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(settingClickBlock) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(goalClickBlock) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1851813095, i2, -1, "com.heytap.sports.home.compose.WalkHeadCard (SportsWalkCompose.kt:82)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, 0L, composerStartRestartGroup, (i2 & 14) | 48);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(unitChanged, composerStartRestartGroup, (i2 >> 3) & 14);
            Long l = l(stateObserveAsState);
            Intrinsics.checkNotNullExpressionValue(l, "WalkHeadCard$lambda$0(...)");
            String strS = yyk.s(l.longValue());
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(240)), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierClip);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_running_outdoors_bg, composerStartRestartGroup, 0), "", SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 25008, 104);
            composerStartRestartGroup.startMovableGroup(-1522401407, m(stateObserveAsState2));
            String strC = cwk.INSTANCE.c();
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(24), 0.0f, 0.0f, 12, null);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            long sp = TextUnitKt.getSp(36);
            Color.Companion companion4 = Color.INSTANCE;
            int iPushStyle = builder.pushStyle(new SpanStyle(companion4.m2096getWhite0d7_KjU(), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
            try {
                Intrinsics.checkNotNull(strS);
                builder.append(strS);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(companion4.m2096getWhite0d7_KjU(), TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                try {
                    builder.append(strC);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), modifierM558paddingqDBjuR0$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 48, 0, 262140);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion5 = Composer.INSTANCE;
                    if (objRememberedValue == companion5.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.i3l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SportsWalkComposeKt.n();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    h((Function0) objRememberedValue, composerStartRestartGroup, 6);
                    BoxKt.Box(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(20), 7, null);
                    composerStartRestartGroup.startReplaceableGroup(-270267587);
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == companion5.getEmpty()) {
                        objRememberedValue2 = new Measurer();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final Measurer measurer = (Measurer) objRememberedValue2;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion5.getEmpty()) {
                        objRememberedValue3 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                    composerStartRestartGroup.startReplaceableGroup(-3687241);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == companion5.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue4, measurer, composerStartRestartGroup, 4544);
                    composerStartRestartGroup = composerStartRestartGroup;
                    MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                    final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                    final int i3 = 6;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM558paddingqDBjuR0$default2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.home.compose.SportsWalkComposeKt$WalkHeadCard$lambda$18$lambda$17$$inlined$ConstraintLayout$1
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
                    }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.home.compose.SportsWalkComposeKt$WalkHeadCard$lambda$18$lambda$17$$inlined$ConstraintLayout$2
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
                            if (((i4 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer2.startReplaceGroup(-1130449310);
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(72)), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            Object objRememberedValue5 = composer2.rememberedValue();
                            Composer.Companion companion7 = Composer.INSTANCE;
                            if (objRememberedValue5 == companion7.getEmpty()) {
                                objRememberedValue5 = SportsWalkComposeKt.a.i;
                                composer2.updateRememberedValue(objRememberedValue5);
                            }
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue5);
                            boolean zChanged = composer2.changed(startClickBlock);
                            Object objRememberedValue6 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue6 == companion7.getEmpty()) {
                                objRememberedValue6 = new SportsWalkComposeKt.b(startClickBlock);
                                composer2.updateRememberedValue(objRememberedValue6);
                            }
                            Modifier modifierF = AnimateButtonClickModifierKt.f(modifierConstrainAs, null, (Function0) objRememberedValue6, 1, null);
                            Alignment.Companion companion8 = Alignment.INSTANCE;
                            Alignment center = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor3 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierF);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_go, composer2, 0), "", (Modifier) null, (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer2, 24624, 108);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            float f3 = 56;
                            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(f3));
                            boolean zChanged2 = composer2.changed(settingClickBlock);
                            Object objRememberedValue7 = composer2.rememberedValue();
                            if (zChanged2 || objRememberedValue7 == companion7.getEmpty()) {
                                objRememberedValue7 = new SportsWalkComposeKt.c(settingClickBlock);
                                composer2.updateRememberedValue(objRememberedValue7);
                            }
                            Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM603size3ABfNKs, null, (Function0) objRememberedValue7, 1, null), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue8 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue8 == companion7.getEmpty()) {
                                objRememberedValue8 = new SportsWalkComposeKt.d(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue8);
                            }
                            Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue8);
                            Alignment center2 = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(center2, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor4 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierConstrainAs2);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor4);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_settings, composer2, 0), "", (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 124);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            Modifier modifierM603size3ABfNKs2 = SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(f3));
                            boolean zChanged4 = composer2.changed(goalClickBlock);
                            Object objRememberedValue9 = composer2.rememberedValue();
                            if (zChanged4 || objRememberedValue9 == companion7.getEmpty()) {
                                objRememberedValue9 = new SportsWalkComposeKt.e(goalClickBlock);
                                composer2.updateRememberedValue(objRememberedValue9);
                            }
                            Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM603size3ABfNKs2, null, (Function0) objRememberedValue9, 1, null), ColorKt.Color(4281809471L), RoundedCornerShapeKt.getCircleShape());
                            boolean zChanged5 = composer2.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue10 = composer2.rememberedValue();
                            if (zChanged5 || objRememberedValue10 == companion7.getEmpty()) {
                                objRememberedValue10 = new SportsWalkComposeKt.f(constrainedLayoutReferenceComponent1);
                                composer2.updateRememberedValue(objRememberedValue10);
                            }
                            Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU3, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue10);
                            Alignment center3 = companion8.getCenter();
                            composer2.startReplaceableGroup(733328855);
                            MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(center3, false, composer2, 6);
                            composer2.startReplaceableGroup(-1323940314);
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor5 = companion9.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierConstrainAs3);
                            if (composer2.getApplier() == null) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor5);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRememberBoxMeasurePolicy4, companion9.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion9.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion9.getSetCompositeKeyHash();
                            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_icon_goal, composer2, 0), "", (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 124);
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
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.j3l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsWalkComposeKt.o(liveData, unitChanged, startClickBlock, settingClickBlock, goalClickBlock, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Long l(State<Long> state) {
        return state.getValue();
    }

    public static final Boolean m(State<Boolean> state) {
        return state.getValue();
    }

    public static final Unit n() {
        if (iln.b()) {
            pqc.a().a("moduleid", 2).a("position1", 5).a("position2", 1).a("sport_card_name", w0h.d().getString(R$string.sports_index_tab_walk)).b();
            u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_SPORT_TYPE", 101).withInt("KEY_INTENT_DEFAULT_TAB", 3).navigation();
        }
        return Unit.INSTANCE;
    }

    public static final Unit o(MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
        k(mutableLiveData, mutableLiveData2, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void p(@NotNull final LiveData<SportsHomeRecordData> liveDate, @NotNull final Function3<? super String, ? super Integer, ? super TrackMetadataStat, Unit> toDetail, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(liveDate, "liveDate");
        Intrinsics.checkNotNullParameter(toDetail, "toDetail");
        Composer composerStartRestartGroup = composer.startRestartGroup(1566976045);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(liveDate) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(toDetail) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1566976045, i2, -1, "com.heytap.sports.home.compose.WalkRecordCompose (SportsWalkCompose.kt:258)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(liveDate, new SportsHomeRecordData(0L, null, 3, null), composerStartRestartGroup, i2 & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(27), Dp.m4370constructorimpl(f2), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f3 = 8;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 10, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.k3l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsWalkComposeKt.r();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierM558paddingqDBjuR0$default2, false, null, null, (Function0) objRememberedValue, 7, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sport.R$string.fit_his_record_titles_walk, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            long jColorResource = ColorResources_androidKt.colorResource(R$color.black_85alpha, composerStartRestartGroup, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), jColorResource, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_gray_arr, composerStartRestartGroup, 0), "", hw0.b(SizeKt.wrapContentWidth$default(companion, null, false, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (q(stateObserveAsState).b().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(730066752);
                SportsHomeLastRecordComposeKt.m(composerStartRestartGroup, 0);
                BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(2)), 0.0f, 1, null), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(730260285);
                final List<TrackMetadataStat> listB = q(stateObserveAsState).b();
                final long currentTime = q(stateObserveAsState).getCurrentTime();
                zvc.f(new svc.a(Dp.m4370constructorimpl(321), null), listB.size(), Dp.m4370constructorimpl(f3), null, false, ComposableLambdaKt.rememberComposableLambda(-1744152093, true, new Function3() { // from class: com.oplus.aiunit.vision.l3l
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SportsWalkComposeKt.s(currentTime, listB, toDetail, ((Integer) obj).intValue(), (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, svc.a.b | 196992, 24);
                if (listB.size() == 1) {
                    composerStartRestartGroup.startReplaceGroup(730804862);
                    BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(95)), 0.0f, 1, null), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(718462987);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m3l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsWalkComposeKt.t(liveDate, toDetail, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final SportsHomeRecordData q(State<SportsHomeRecordData> state) {
        return state.getValue();
    }

    public static final Unit r() {
        if (iln.b()) {
            pqc.a().a("moduleid", 15).a("position1", 1).b();
            u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, 101).navigation();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit s(long j, List list, Function3 function3, int i, Composer composer, int i2) throws Resources.NotFoundException {
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(i) ? 4 : 2;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1744152093, i2, -1, "com.heytap.sports.home.compose.WalkRecordCompose.<anonymous>.<anonymous> (SportsWalkCompose.kt:316)");
            }
            SportsHomeLastRecordComposeKt.o(j, (TrackMetadataStat) list.get(i), i, function3, composer, (i2 << 6) & 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(LiveData liveData, Function3 function3, int i, Composer composer, int i2) {
        p(liveData, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final long u(long j) {
        return ColorKt.Color(j);
    }
}
