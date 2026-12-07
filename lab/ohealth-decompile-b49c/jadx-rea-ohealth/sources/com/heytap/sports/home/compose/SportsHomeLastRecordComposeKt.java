package com.heytap.sports.home.compose;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateUtils;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.ui.text.font.Font;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.R$font;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.home.compose.SportsHomeLastRecordComposeKt;
import com.heytap.sports.record.list.helper.DataHelper;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.sp3;
import com.oplus.aiunit.vision.svc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zvc;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003H\u0007¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00052\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018²\u0006\f\u0010\r\u001a\u00020\u00018\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/n1l;", "liveDate", "Lkotlin/Function3;", "", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "", "toDetail", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "", "currentTime", "data", "position", "o", "(JLcom/heytap/databaseengine/model/TrackMetadataStat;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroidx/compose/runtime/Composer;I)V", "startTimestamp", "Landroid/content/Context;", "context", "t", "(JJLandroid/content/Context;)Ljava/lang/String;", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeLastRecordCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeLastRecordCompose.kt\ncom/heytap/sports/home/compose/SportsHomeLastRecordComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,339:1\n154#2:340\n154#2:376\n154#2:429\n154#2:430\n154#2:438\n154#2:445\n154#2:477\n154#2:478\n154#2:514\n154#2:515\n154#2:516\n74#3,6:341\n80#3:375\n84#3:435\n74#3,6:479\n80#3:513\n84#3:521\n73#3,7:522\n80#3:557\n84#3:574\n78#4,11:347\n78#4,11:395\n91#4:427\n91#4:434\n78#4,11:485\n91#4:520\n78#4,11:529\n91#4:573\n456#5,8:358\n464#5,3:372\n456#5,8:406\n464#5,3:420\n467#5,3:424\n467#5,3:431\n25#5:450\n456#5,8:496\n464#5,3:510\n467#5,3:517\n456#5,8:540\n464#5,3:554\n467#5,3:570\n3737#6,6:366\n3737#6,6:414\n3737#6,6:504\n3737#6,6:548\n1225#7,6:377\n1225#7,6:383\n1225#7,6:439\n955#7,6:451\n1225#7,6:558\n1225#7,6:564\n87#8,6:389\n93#8:423\n97#8:428\n77#9:436\n77#9:437\n73#10,4:446\n77#10,20:457\n81#11:575\n*S KotlinDebug\n*F\n+ 1 SportsHomeLastRecordCompose.kt\ncom/heytap/sports/home/compose/SportsHomeLastRecordComposeKt\n*L\n74#1:340\n79#1:376\n126#1:429\n128#1:430\n156#1:438\n173#1:445\n284#1:477\n287#1:478\n295#1:514\n296#1:515\n302#1:516\n70#1:341,6\n70#1:375\n70#1:435\n281#1:479,6\n281#1:513\n281#1:521\n325#1:522,7\n325#1:557\n325#1:574\n70#1:347,11\n77#1:395,11\n77#1:427\n70#1:434\n281#1:485,11\n281#1:520\n325#1:529,11\n325#1:573\n70#1:358,8\n70#1:372,3\n77#1:406,8\n77#1:420,3\n77#1:424,3\n70#1:431,3\n152#1:450\n281#1:496,8\n281#1:510,3\n281#1:517,3\n325#1:540,8\n325#1:554,3\n325#1:570,3\n70#1:366,6\n77#1:414,6\n281#1:504,6\n325#1:548,6\n82#1:377,6\n83#1:383,6\n157#1:439,6\n152#1:451,6\n326#1:558,6\n335#1:564,6\n77#1:389,6\n77#1:423\n77#1:428\n143#1:436\n146#1:437\n152#1:446,4\n152#1:457,20\n69#1:575\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeLastRecordComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public b(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public c(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), this.i.getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<ConstrainScope, Unit> {
        public static final d i = new d();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(@NotNull final LiveData<SportsHomeRecordData> liveDate, @NotNull final Function3<? super String, ? super Integer, ? super TrackMetadataStat, Unit> toDetail, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(liveDate, "liveDate");
        Intrinsics.checkNotNullParameter(toDetail, "toDetail");
        Composer composerStartRestartGroup = composer.startRestartGroup(2109254044);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(liveDate) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(2109254044, i2, -1, "com.heytap.sports.home.compose.CardLastRecordItem (SportsHomeLastRecordCompose.kt:67)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(liveDate, new SportsHomeRecordData(0L, null, 3, null), composerStartRestartGroup, i2 & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(27), Dp.m4370constructorimpl(f), 0.0f, 8, null);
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
            float f2 = 8;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.g1l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsHomeLastRecordComposeKt.j();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierM558paddingqDBjuR0$default2, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_home_sports_record, composerStartRestartGroup, 0), RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null), ColorResources_androidKt.colorResource(R$color.sports_home_card_title, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131024);
            composerStartRestartGroup = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_gray_arr, composerStartRestartGroup, 0), "", hw0.b(SizeKt.wrapContentWidth$default(companion, null, false, 3, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (i(stateObserveAsState).b().isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(140239374);
                m(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(140294647);
                final List<TrackMetadataStat> listB = i(stateObserveAsState).b();
                final long currentTime = i(stateObserveAsState).getCurrentTime();
                zvc.f(new svc.a(Dp.m4370constructorimpl(321), null), listB.size(), Dp.m4370constructorimpl(f2), null, false, ComposableLambdaKt.rememberComposableLambda(1837591078, true, new Function3() { // from class: com.oplus.aiunit.vision.h1l
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SportsHomeLastRecordComposeKt.k(currentTime, listB, toDetail, ((Integer) obj).intValue(), (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196992 | svc.a.b, 24);
                composerStartRestartGroup = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i1l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsHomeLastRecordComposeKt.l(liveDate, toDetail, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final SportsHomeRecordData i(State<SportsHomeRecordData> state) {
        return state.getValue();
    }

    public static final Unit j() {
        if (iln.b()) {
            pqc.a().a("moduleid", 3).a("position1", 1).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
            u1.c().a("/sports/RecordListPage").withInt(Consistents.BUND_TAG, -2).navigation();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit k(long j, List list, Function3 function3, int i, Composer composer, int i2) throws Resources.NotFoundException {
        if ((i2 & 6) == 0) {
            i2 |= composer.changed(i) ? 4 : 2;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1837591078, i2, -1, "com.heytap.sports.home.compose.CardLastRecordItem.<anonymous>.<anonymous> (SportsHomeLastRecordCompose.kt:129)");
            }
            o(j, (TrackMetadataStat) list.get(i), i, function3, composer, (i2 << 6) & 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(LiveData liveData, Function3 function3, int i, Composer composer, int i2) {
        h(liveData, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(@Nullable Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1658771281);
        if (i == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1658771281, i, -1, "com.heytap.sports.home.compose.NoRecord (SportsHomeLastRecordCompose.kt:279)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(11), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(16)));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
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
            float f = 29;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_home_no_sport_record, composerStartRestartGroup, 0), "", SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(100)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 432, 120);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_no_sports_records, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f), 7, null), ColorResources_androidKt.colorResource(R$color.sports_home_no_data_text_color, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3120, 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m1l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsHomeLastRecordComposeKt.n(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(int i, Composer composer, int i2) {
        m(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(final long j, @NotNull final TrackMetadataStat data, final int i, @NotNull final Function3<? super String, ? super Integer, ? super TrackMetadataStat, Unit> toDetail, @Nullable Composer composer, final int i2) throws Resources.NotFoundException {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toDetail, "toDetail");
        Composer composerStartRestartGroup = composer.startRestartGroup(-791859923);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(toDetail) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-791859923, i3, -1, "com.heytap.sports.home.compose.RecordItem (SportsHomeLastRecordCompose.kt:141)");
            }
            DataHelper dataHelper = DataHelper.a;
            final Pair<String, Integer> pairG = dataHelper.g((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), data);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            dataHelper.j((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()), false, data, new Function3() { // from class: com.oplus.aiunit.vision.j1l
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SportsHomeLastRecordComposeKt.r(objectRef, obj, ((Double) obj2).doubleValue(), (String) obj3);
                }
            });
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), 0.0f, Dp.m4370constructorimpl(11), 0.0f, 0.0f, 13, null);
            boolean zChanged = ((i3 & 7168) == 2048) | ((i3 & 896) == 256) | composerStartRestartGroup.changed(pairG) | composerStartRestartGroup.changedInstance(data);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.k1l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsHomeLastRecordComposeKt.p(i, pairG, toDetail, data);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM558paddingqDBjuR0$default, null, (Function0) objRememberedValue, 1, null), ColorResources_androidKt.colorResource(R$color.sports_record_card_background, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(16)));
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue2;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue4, measurer, composerStartRestartGroup, 4544);
            composer2 = composerStartRestartGroup;
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i4 = 0;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM201backgroundbw27NRU, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.home.compose.SportsHomeLastRecordComposeKt$RecordItem$$inlined$ConstraintLayout$1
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
            }, 1, null), ComposableLambdaKt.composableLambda(composer2, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.home.compose.SportsHomeLastRecordComposeKt$RecordItem$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Composable
                public final void invoke(@Nullable Composer composer3, int i5) {
                    Integer fatMode;
                    int i6;
                    int iPushStyle;
                    if (((i5 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer3.startReplaceGroup(-990932745);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    boolean zChanged2 = composer3.changed(data);
                    Object objRememberedValue5 = composer3.rememberedValue();
                    if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        RunExtra runExtra = (RunExtra) GsonUtil.a(data.getRunExtra(), RunExtra.class);
                        objRememberedValue5 = Boolean.valueOf((runExtra == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1) ? false : true);
                        composer3.updateRememberedValue(objRememberedValue5);
                    }
                    boolean zBooleanValue = ((Boolean) objRememberedValue5).booleanValue();
                    ImageBitmap imageBitmapJ = sp3.j(((Number) pairG.getSecond()).intValue(), zBooleanValue, null, 0.0f, 0.0f, composer3, 0, 28);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    float f = 19;
                    float fM4370constructorimpl = Dp.m4370constructorimpl(f);
                    float fM4370constructorimpl2 = Dp.m4370constructorimpl(f);
                    float f2 = 16;
                    Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f2), fM4370constructorimpl, 0.0f, fM4370constructorimpl2, 4, null), Dp.m4370constructorimpl(46));
                    Object objRememberedValue6 = composer3.rememberedValue();
                    Composer.Companion companion3 = Composer.INSTANCE;
                    if (objRememberedValue6 == companion3.getEmpty()) {
                        objRememberedValue6 = SportsHomeLastRecordComposeKt.a.i;
                        composer3.updateRememberedValue(objRememberedValue6);
                    }
                    Modifier modifierH = sp3.h(constraintLayoutScope2.constrainAs(modifierM603size3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6), zBooleanValue);
                    float f3 = 4;
                    ImageKt.m258Image5hnEew(imageBitmapJ, "", PaddingKt.m554padding3ABfNKs(modifierH, Dp.m4370constructorimpl(f3)), null, null, 0.0f, null, 0, composer3, 48, 248);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 12, null), null, false, 3, null);
                    boolean zChanged3 = composer3.changed(constrainedLayoutReferenceComponent1) | composer3.changed(constrainedLayoutReferenceComponent4);
                    Object objRememberedValue7 = composer3.rememberedValue();
                    if (zChanged3 || objRememberedValue7 == companion3.getEmpty()) {
                        objRememberedValue7 = new SportsHomeLastRecordComposeKt.b(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent4);
                        composer3.updateRememberedValue(objRememberedValue7);
                    }
                    Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierWrapContentHeight$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue7);
                    composer3.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
                    composer3.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion4.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
                    if (composer3.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer3);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                    composer3.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    TextKt.m1514Text4IGK_g((String) pairG.getFirst(), (Modifier) null, ColorResources_androidKt.colorResource(R$color.sports_home_record_name, composer3, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.opposans_en_os_medium, null, 0, 0, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 3120, 120754);
                    Composer composer4 = composer3;
                    Integer numA = i2l.INSTANCE.a(data.getDeviceCategory(), (Context) composer4.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
                    if (numA == null) {
                        composer4.startReplaceGroup(-194899738);
                        composer4.endReplaceGroup();
                        i6 = 0;
                    } else {
                        composer4.startReplaceGroup(-194899737);
                        i6 = 0;
                        ImageKt.Image(PainterResources_androidKt.painterResource(numA.intValue(), composer4, 0), "", SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(14)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 432, 120);
                        composer4 = composer3;
                        Unit unit = Unit.INSTANCE;
                        composer4.endReplaceGroup();
                    }
                    composer4.endReplaceableGroup();
                    composer4.endNode();
                    composer4.endReplaceableGroup();
                    composer4.endReplaceableGroup();
                    T t = objectRef.element;
                    if (t == 0) {
                        composer4.endReplaceGroup();
                    } else {
                        Intrinsics.checkNotNull(t);
                        String string = ((Pair) t).getFirst().toString();
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        T t2 = objectRef.element;
                        Intrinsics.checkNotNull(t2);
                        String str = String.format((String) ((Pair) t2).getSecond(), Arrays.copyOf(new Object[]{string}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        String strSubstring = str.substring(i6, StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strSubstring2 = str.substring(StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null) + string.length(), str.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        String[] strArr = {strSubstring, string, strSubstring2};
                        AnnotatedString.Builder builder = new AnnotatedString.Builder(i6, 1, null);
                        for (int i7 = i6; i7 < 3; i7++) {
                            String str2 = strArr[i7];
                            if (str2.length() != 0) {
                                if (Intrinsics.areEqual(str2, string)) {
                                    long sp = TextUnitKt.getSp(22);
                                    Font[] fontArr = new Font[1];
                                    fontArr[i6] = FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null);
                                    iPushStyle = builder.pushStyle(new SpanStyle(0L, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(fontArr), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                                    try {
                                        builder.append(str2);
                                        Unit unit2 = Unit.INSTANCE;
                                    } finally {
                                    }
                                } else {
                                    long sp2 = TextUnitKt.getSp(18);
                                    Font[] fontArr2 = new Font[1];
                                    fontArr2[i6] = FontKt.m3963FontYpTlLL0$default(R$font.opposans_en_os_medium, null, 0, 0, 14, null);
                                    iPushStyle = builder.pushStyle(new SpanStyle(0L, sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(fontArr2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                                    try {
                                        builder.append(str2);
                                        Unit unit3 = Unit.INSTANCE;
                                    } finally {
                                    }
                                }
                            }
                        }
                        AnnotatedString annotatedString = builder.toAnnotatedString();
                        long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_home_record_name, composer4, i6);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 12, null);
                        boolean zChanged4 = composer4.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue8 = composer4.rememberedValue();
                        if (zChanged4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new SportsHomeLastRecordComposeKt.c(constrainedLayoutReferenceComponent2);
                            composer4.updateRememberedValue(objRememberedValue8);
                        }
                        TextKt.m1515TextIbK3jfQ(annotatedString, constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue8), jColorResource, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer3, 0, 0, 262136);
                        String strT = SportsHomeLastRecordComposeKt.t(j, data.getStartTimestamp(), (Context) composer3.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
                        long jColorResource2 = ColorResources_androidKt.colorResource(R$color.sports_home_record_date, composer3, 0);
                        long sp3 = TextUnitKt.getSp(12);
                        Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2), 0.0f, 9, null);
                        Object objRememberedValue9 = composer3.rememberedValue();
                        if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = SportsHomeLastRecordComposeKt.d.i;
                            composer3.updateRememberedValue(objRememberedValue9);
                        }
                        TextKt.m1514Text4IGK_g(strT, constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default3, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue9), jColorResource2, sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 131056);
                        composer3.endReplaceGroup();
                    }
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composer2, 48, 0);
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.l1l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsHomeLastRecordComposeKt.q(j, data, i, toDetail, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(int i, Pair pair, Function3 function3, TrackMetadataStat trackMetadataStat) {
        pqc.a().a("moduleid", 3).a("position1", Integer.valueOf(i + 2)).a("element", pair.getFirst()).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
        function3.invoke(pair.getFirst(), Integer.valueOf(i), trackMetadataStat);
        return Unit.INSTANCE;
    }

    public static final Unit q(long j, TrackMetadataStat trackMetadataStat, int i, Function3 function3, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        o(j, trackMetadataStat, i, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Pair] */
    public static final Unit r(Ref.ObjectRef objectRef, Object valueStr, double d2, String result) {
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        Intrinsics.checkNotNullParameter(result, "result");
        objectRef.element = TuplesKt.to(valueStr, result);
        return Unit.INSTANCE;
    }

    public static final String t(long j, long j2, Context context) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        String str = simpleDateFormat.format(calendar.getTime());
        calendar.setTimeInMillis(j2);
        String dateTime = Intrinsics.areEqual(str, simpleDateFormat.format(calendar.getTime())) ? DateUtils.formatDateTime(context, j2, 1) : DateUtils.formatDateTime(context, j2, 8);
        Intrinsics.checkNotNullExpressionValue(dateTime, "run(...)");
        return dateTime;
    }
}
