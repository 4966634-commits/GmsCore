package com.heytap.health.hrv.ui.achievement;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2;
import com.heytap.health.hrv.ui.achievement.e;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.gr;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.o96;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.z45;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\b\u0007\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0011\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R&\u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020605008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010;\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001d\u0010E\u001a\u0004\u0018\u00010@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010L\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006Q²\u0006\u000e\u0010O\u001a\u0002068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u0002068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchMonthDetailFragmentV2;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/hrv/ui/achievement/e;", "<init>", "()V", "Ljava/time/LocalDate;", "localDate", "", "i1", "(Ljava/time/LocalDate;)V", "e1", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "achList", "", "startDate", "endDate", "F0", "(Ljava/util/List;II)V", "Landroid/graphics/Bitmap;", "mainBitmap", "surfaceBitmap", "surfaceToMainLeft", "surfaceToMainTop", "D0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "h0", "()I", "G0", "()Ljava/time/LocalDate;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", Constants.JS_ACTION_ON_RESUME, "b1", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "n", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "o", "Landroid/view/View;", "composeView", "Landroidx/compose/runtime/MutableState;", "", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "", "q", "mDateStepPair", "r", "Ljava/time/LocalDate;", "mLocalDate", "Lkotlinx/coroutines/Job;", CmcdData.STREAMING_FORMAT_SS, "Lkotlinx/coroutines/Job;", "countJob", "", "t", "Lkotlin/Lazy;", "H0", "()Ljava/lang/Long;", "jumpDefaultTime", "u", "Z", "getForcedToday", "()Z", "c1", "(Z)V", "forcedToday", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "monthTabResumed", "monthContentMounted", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchMonthDetailFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchMonthDetailFragmentV2.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragmentV2\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,392:1\n84#2,6:393\n1#3:399\n81#4:400\n107#4,2:401\n81#4:403\n107#4,2:404\n64#5,5:406\n74#6,6:411\n80#6:445\n74#6,6:464\n80#6:498\n84#6:534\n84#6:539\n78#7,11:417\n78#7,11:470\n91#7:533\n91#7:538\n456#8,8:428\n464#8,3:442\n456#8,8:481\n464#8,3:495\n467#8,3:530\n467#8,3:535\n3737#9,6:436\n3737#9,6:489\n1225#10,6:446\n1225#10,6:452\n1225#10,6:458\n1225#10,6:500\n1225#10,6:506\n1225#10,6:512\n1225#10,6:518\n1225#10,6:524\n77#11:499\n*S KotlinDebug\n*F\n+ 1 AchMonthDetailFragmentV2.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragmentV2\n*L\n363#1:393,6\n164#1:400\n164#1:401,2\n169#1:403\n169#1:404,2\n176#1:406,5\n137#1:411,6\n137#1:445\n156#1:464,6\n156#1:498\n156#1:534\n137#1:539\n137#1:417,11\n156#1:470,11\n156#1:533\n137#1:538\n137#1:428,8\n137#1:442,3\n156#1:481,8\n156#1:495,3\n156#1:530,3\n137#1:535,3\n137#1:436,6\n156#1:489,6\n144#1:446,6\n148#1:452,6\n153#1:458,6\n164#1:500,6\n169#1:506,6\n170#1:512,6\n178#1:518,6\n191#1:524,6\n163#1:499\n*E\n"})
/* loaded from: classes10.dex */
public final class AchMonthDetailFragmentV2 extends BaseFragment implements e {
    public static final int w = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public AchievementVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public View composeView;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public LocalDate mLocalDate;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Job countJob;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy jumpDefaultTime;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean forcedToday;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public AchMonthDetailFragmentV2() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mLocalDate = gm8.INSTANCE.a();
        this.jumpDefaultTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.on
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AchMonthDetailFragmentV2.a1(this.i);
            }
        });
    }

    private final Long H0() {
        return (Long) this.jumpDefaultTime.getValue();
    }

    public static final void I0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2, Bitmap bitmap, Bitmap bitmap2, int[] iArr, int[] iArr2, e.a aVar, int i) {
        if (i == 0) {
            aVar.a(achMonthDetailFragmentV2.D0(bitmap, bitmap2, iArr[0] - iArr2[0], iArr[1] - iArr2[1]));
        } else {
            aVar.a(bitmap);
        }
    }

    public static final Unit L0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2, List list) {
        if (achMonthDetailFragmentV2.isResumed()) {
            achMonthDetailFragmentV2.i1(achMonthDetailFragmentV2.mLocalDate);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit M0(final AchMonthDetailFragmentV2 achMonthDetailFragmentV2, FragmentManager fragmentManager, Composer composer, int i) {
        int i2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        AchievementVM achievementVM;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1618513247, i, -1, "com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2.initView.<anonymous>.<anonymous> (AchMonthDetailFragmentV2.kt:136)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierG = OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null);
            composer.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierG);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            MutableState<String> mutableState = achMonthDetailFragmentV2.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(achMonthDetailFragmentV2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.pn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchMonthDetailFragmentV2.P0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(achMonthDetailFragmentV2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.qn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchMonthDetailFragmentV2.X0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = achMonthDetailFragmentV2.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(achMonthDetailFragmentV2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.rn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchMonthDetailFragmentV2.Z0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            dq3.g(mutableState, function0, function02, mutableState2, (Function0) objRememberedValue3, composer, 0, 0);
            Modifier modifierC = dv0.c(companion);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierC);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            composer.startReplaceGroup(-1441132898);
            AchievementVM achievementVM2 = achMonthDetailFragmentV2.mViewModel;
            if (achievementVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(LiveDataAdapterKt.observeAsState(achievementVM2.O(), composer, 0).getValue(), Boolean.TRUE);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objRememberedValue4 = composer.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue4 == companion4.getEmpty()) {
                i2 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)), null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            } else {
                i2 = 2;
                snapshotMutationPolicy = null;
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == companion4.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, snapshotMutationPolicy, i2, snapshotMutationPolicy);
                composer.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            boolean zChangedInstance4 = composer.changedInstance(lifecycleOwner);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue6 == companion4.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.sn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AchMonthDetailFragmentV2.S0(lifecycleOwner, mutableState3, (DisposableEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue6, composer, 0);
            Boolean boolValueOf = Boolean.valueOf(zAreEqual);
            Boolean boolValueOf2 = Boolean.valueOf(V0(mutableState3));
            boolean zChanged = composer.changed(zAreEqual);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged || objRememberedValue7 == companion4.getEmpty()) {
                achievementVM = null;
                objRememberedValue7 = new AchMonthDetailFragmentV2$initView$1$1$1$4$2$1(zAreEqual, mutableState3, mutableState4, null);
                composer.updateRememberedValue(objRememberedValue7);
            } else {
                achievementVM = null;
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) objRememberedValue7, composer, 0);
            if (Q0(mutableState4)) {
                AchievementVM achievementVM3 = achMonthDetailFragmentV2.mViewModel;
                if (achievementVM3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    achievementVM3 = achievementVM;
                }
                YearMonth yearMonthFrom = YearMonth.from((TemporalAccessor) LiveDataAdapterKt.observeAsState(achievementVM3.Q(), composer, 0).getValue());
                AchievementVM achievementVM4 = achMonthDetailFragmentV2.mViewModel;
                if (achievementVM4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    achievementVM4 = achievementVM;
                }
                Pair pair = (Pair) LiveDataAdapterKt.observeAsState(achievementVM4.R(), composer, 0).getValue();
                if (pair == null) {
                    composer.startReplaceGroup(-1439564982);
                } else {
                    composer.startReplaceGroup(-1439564981);
                    LocalDate localDate = achMonthDetailFragmentV2.mLocalDate;
                    boolean zChangedInstance5 = composer.changedInstance(achMonthDetailFragmentV2);
                    Object objRememberedValue8 = composer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue8 == companion4.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.tn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AchMonthDetailFragmentV2.U0(this.i, (Context) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue8);
                    }
                    AchMonthEnterViewKt.n(pair, localDate, fragmentManager, (Function1) objRememberedValue8, composer, 0, 0);
                    Unit unit = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                Intrinsics.checkNotNull(yearMonthFrom);
                AchievementVM achievementVM5 = achMonthDetailFragmentV2.mViewModel;
                if (achievementVM5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    achievementVM5 = achievementVM;
                }
                gr.i(yearMonthFrom, achievementVM5.P(), composer, 0, 0);
                AchievementVM achievementVM6 = achMonthDetailFragmentV2.mViewModel;
                if (achievementVM6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    achievementVM = achievementVM6;
                }
                gr.n(yearMonthFrom, achievementVM.P(), composer, 0, 0);
                composer.endReplaceGroup();
            } else {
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit P0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2) {
        LocalDate localDateMinusMonths = achMonthDetailFragmentV2.mLocalDate.minusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
        achMonthDetailFragmentV2.mLocalDate = localDateMinusMonths;
        achMonthDetailFragmentV2.i1(localDateMinusMonths);
        return Unit.INSTANCE;
    }

    public static final boolean Q0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void R0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final DisposableEffectResult S0(final LifecycleOwner lifecycleOwner, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.ln
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                AchMonthDetailFragmentV2.T0(lifecycleOwner, mutableState, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2$initView$lambda$24$lambda$23$lambda$22$lambda$21$lambda$16$lambda$15$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    public static final void T0(LifecycleOwner lifecycleOwner, MutableState mutableState, LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner2, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "<unused var>");
        W0(mutableState, lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED));
    }

    public static final FragmentContainerView U0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = achMonthDetailFragmentV2.getLayoutInflater().cloneInContext(context).inflate(R$layout.health_hrv_star_gdx_fragment_container, (ViewGroup) null, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type androidx.fragment.app.FragmentContainerView");
        return (FragmentContainerView) viewInflate;
    }

    public static final boolean V0(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final void W0(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final Unit X0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2) {
        LocalDate localDatePlusMonths = achMonthDetailFragmentV2.mLocalDate.plusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        achMonthDetailFragmentV2.mLocalDate = localDatePlusMonths;
        achMonthDetailFragmentV2.i1(localDatePlusMonths);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(AchMonthDetailFragmentV2 achMonthDetailFragmentV2) {
        achMonthDetailFragmentV2.e1();
        return Unit.INSTANCE;
    }

    public static final Long a1(AchMonthDetailFragmentV2 achMonthDetailFragmentV2) {
        return hrh.a.b(achMonthDetailFragmentV2.getArguments());
    }

    private final void e1() {
        long jK;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        List<PhysicalMentalAchievement> listF = achievementVM.F();
        List<PhysicalMentalAchievement> list = listF;
        if (list == null || list.isEmpty()) {
            gm8.Companion companion = gm8.INSTANCE;
            jK = companion.k(companion.e());
        } else {
            jK = h55.a(listF.get(0).getDate());
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new AchievementCalendarFragment(localDate, Long.valueOf(jK), new Function1() { // from class: com.oplus.aiunit.vision.un
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchMonthDetailFragmentV2.f1(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getChildFragmentManager(), getTag());
    }

    public static final Unit f1(LocalDate localDate, AchMonthDetailFragmentV2 achMonthDetailFragmentV2, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        LocalDate localDatePlusMonths = achMonthDetailFragmentV2.mLocalDate.plusMonths(ChronoUnit.MONTHS.between(z45.o(localDate), z45.o(selectDate)));
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        achMonthDetailFragmentV2.mLocalDate = localDatePlusMonths;
        achMonthDetailFragmentV2.i1(localDatePlusMonths);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    private final void i1(LocalDate localDate) {
        YearMonth yearMonthFrom = YearMonth.from(localDate);
        LocalDate localDateAtDay = yearMonthFrom.atDay(1);
        LocalDate localDateAtEndOfMonth = yearMonthFrom.atEndOfMonth();
        MutableState<String> mutableState = this.mDateTitle;
        String strD = op9.d(z45.x(localDate), "yyyyMMM");
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        mutableState.setValue(strD);
        AchievementVM achievementVM = this.mViewModel;
        AchievementVM achievementVM2 = null;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achievementVM.Q().setValue(localDateAtDay);
        AchievementVM achievementVM3 = this.mViewModel;
        if (achievementVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM3 = null;
        }
        List<PhysicalMentalAchievement> listF = achievementVM3.F();
        List<PhysicalMentalAchievement> list = listF;
        if (list != null && !list.isEmpty()) {
            Intrinsics.checkNotNull(localDateAtDay);
            int i = h55.i(z45.x(localDateAtDay));
            Intrinsics.checkNotNull(localDateAtEndOfMonth);
            int i2 = h55.i(z45.x(localDateAtEndOfMonth));
            gm8.Companion companion = gm8.INSTANCE;
            this.mDateStepPair.setValue(new Pair<>(Boolean.valueOf(z45.o(companion.g(h55.a(((PhysicalMentalAchievement) CollectionsKt.first((List) listF)).getDate()))).compareTo((ChronoLocalDate) localDateAtDay) < 0), Boolean.valueOf(z45.o(companion.g(h55.a(((PhysicalMentalAchievement) CollectionsKt.last((List) listF)).getDate()))).compareTo((ChronoLocalDate) localDateAtDay) > 0)));
            F0(listF, i, i2);
            return;
        }
        AchievementVM achievementVM4 = this.mViewModel;
        if (achievementVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            achievementVM2 = achievementVM4;
        }
        achievementVM2.R().setValue(new Pair<>(0, 0));
        MutableState<Pair<Boolean, Boolean>> mutableState2 = this.mDateStepPair;
        Boolean bool = Boolean.FALSE;
        mutableState2.setValue(new Pair<>(bool, bool));
    }

    public final Bitmap D0(Bitmap mainBitmap, Bitmap surfaceBitmap, int surfaceToMainLeft, int surfaceToMainTop) {
        int iA = o96.a(56.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(mainBitmap, 0, iA, mainBitmap.getWidth(), mainBitmap.getHeight() - iA);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
        float f = surfaceToMainLeft;
        float f2 = surfaceToMainTop - iA;
        float width = (surfaceBitmap.getWidth() / 2.0f) + f;
        float height = (surfaceBitmap.getHeight() / 2.0f) + f2;
        float fMin = Math.min(surfaceBitmap.getWidth(), surfaceBitmap.getHeight()) / 2.0f;
        Paint paint = new Paint(1);
        paint.setColor(-13816277);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(width, height, fMin, paint);
        canvas.save();
        Path path = new Path();
        path.addCircle(width, height, fMin, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawBitmap(surfaceBitmap, f, f2, (Paint) null);
        canvas.restore();
        mainBitmap.recycle();
        surfaceBitmap.recycle();
        bitmapCreateBitmap.recycle();
        return bitmapCreateBitmap2;
    }

    public final void F0(List<PhysicalMentalAchievement> achList, int startDate, int endDate) {
        int i = h55.i(System.currentTimeMillis());
        int hour = LocalDateTime.now().getHour();
        YearMonth yearMonthFrom = YearMonth.from(this.mLocalDate);
        Job job = this.countJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.countJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getDefault(), null, new AchMonthDetailFragmentV2$countAchievementAsync$1(achList, startDate, endDate, i, hour, this, yearMonthFrom, null), 2, null);
    }

    @NotNull
    /* renamed from: G0, reason: from getter */
    public final LocalDate getMLocalDate() {
        return this.mLocalDate;
    }

    public final void b1() {
        if (this.forcedToday) {
            this.mLocalDate = gm8.INSTANCE.a();
            this.forcedToday = false;
        }
    }

    public final void c1(boolean z) {
        this.forcedToday = z;
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    @NotNull
    public Bitmap e0(@NotNull View view) {
        return super.e0(view);
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    public void getScreenShot(@NotNull final e.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.composeView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            view = null;
        }
        final Bitmap bitmapE0 = e0(view);
        View view3 = this.composeView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            view3 = null;
        }
        FrameLayout frameLayout = (FrameLayout) view3.findViewById(R$id.fl_gdx);
        View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
        GLSurfaceView20 gLSurfaceView20 = childAt instanceof GLSurfaceView20 ? (GLSurfaceView20) childAt : null;
        if (gLSurfaceView20 == null || gLSurfaceView20.getWidth() == 0 || gLSurfaceView20.getHeight() == 0) {
            listener.a(bitmapE0);
            return;
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(gLSurfaceView20.getWidth(), gLSurfaceView20.getHeight(), Bitmap.Config.ARGB_8888, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        final int[] iArr = new int[2];
        View view4 = this.composeView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
        } else {
            view2 = view4;
        }
        view2.getLocationOnScreen(iArr);
        final int[] iArr2 = new int[2];
        gLSurfaceView20.getLocationOnScreen(iArr2);
        PixelCopy.request(gLSurfaceView20, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.oplus.aiunit.vision.kn
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                AchMonthDetailFragmentV2.I0(this.a, bitmapE0, bitmapCreateBitmap, iArr2, iArr, listener, i);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_base_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achievementVM.N().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.mn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchMonthDetailFragmentV2.L0(this.i, (List) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        if (H0() != null) {
            Long lH0 = H0();
            Intrinsics.checkNotNull(lH0);
            this.mLocalDate = z45.t(lH0.longValue());
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        i1(this.mLocalDate);
        ConstraintLayout constraintLayout = (ConstraintLayout) g0(R$id.hrv_base_fragment_view);
        ScrollView scrollView = new ScrollView(requireContext());
        scrollView.setHapticFeedbackEnabled(false);
        scrollView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        if (constraintLayout != null) {
            constraintLayout.addView(scrollView);
        }
        final FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        this.composeView = composeView;
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1618513247, true, new Function2() { // from class: com.oplus.aiunit.vision.nn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AchMonthDetailFragmentV2.M0(this.i, childFragmentManager, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        scrollView.addView(composeView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM != null) {
            if (achievementVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM = null;
            }
            achievementVM.K();
            i1(this.mLocalDate);
        }
    }
}
