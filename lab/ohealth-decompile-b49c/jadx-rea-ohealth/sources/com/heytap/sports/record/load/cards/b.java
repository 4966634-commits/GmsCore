package com.heytap.sports.record.load.cards;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.record.load.ExerciseLoadPage;
import com.heytap.sports.record.load.ExerciseLoadViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rlo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 =2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0019H\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0006R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010.\u001a\u0004\b/\u00100R4\u0010;\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020403028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/sports/record/load/cards/b;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "x", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "z", "()Z", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "q", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "b", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "o", "Lcom/heytap/sports/record/load/ExerciseLoadPage;", "u", "()Lcom/heytap/sports/record/load/ExerciseLoadPage;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/sports/record/load/ExerciseLoadPage;)V", "page", TtmlNode.TAG_P, "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "Lcom/heytap/sports/record/load/ExerciseLoadViewModel;", "Lkotlin/Lazy;", "w", "()Lcom/heytap/sports/record/load/ExerciseLoadViewModel;", "vm", "Landroidx/compose/runtime/MutableState;", "Lkotlin/Pair;", "", "r", "Landroidx/compose/runtime/MutableState;", "v", "()Landroidx/compose/runtime/MutableState;", "setSizeDpState", "(Landroidx/compose/runtime/MutableState;)V", "sizeDpState", "Landroidx/fragment/app/Fragment;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/fragment/app/Fragment;", "currentFrag", "Landroidx/fragment/app/FragmentManager;", "t", "()Landroidx/fragment/app/FragmentManager;", "frgManger", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadBaseCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadBaseCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadBaseCard\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,105:1\n154#2:106\n154#2:107\n174#2:148\n68#3,6:108\n74#3:142\n78#3:147\n78#4,11:114\n91#4:146\n456#5,8:125\n464#5,3:139\n467#5,3:143\n3737#6,6:133\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadBaseCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadBaseCard\n*L\n90#1:106\n94#1:107\n75#1:148\n87#1:108,6\n87#1:142\n87#1:147\n87#1:114,11\n87#1:146\n87#1:125,8\n87#1:139,3\n87#1:143,3\n87#1:133,6\n*E\n"})
/* loaded from: classes7.dex */
public class b extends com.heytap.health.base.view.recyclercard.a {
    public static final int t = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Context mContext;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public MutableState<Pair<Float, Float>> sizeDpState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public ExerciseLoadPage page = ExerciseLoadPage.WEEK;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return com.heytap.sports.record.load.cards.b.B(this.i);
        }
    });

    public b() {
        Float fValueOf = Float.valueOf(0.0f);
        this.sizeDpState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TuplesKt.to(fValueOf, fValueOf), null, 2, null);
    }

    public static final ExerciseLoadViewModel B(b bVar) {
        Fragment fragmentFindFragmentByTag = bVar.t().findFragmentByTag("f" + bVar.page.getI());
        Intrinsics.checkNotNull(fragmentFindFragmentByTag);
        f2b.o("ExerciseLoadBaseCard", "page: " + ExerciseLoadPage.INSTANCE.a(fragmentFindFragmentByTag.requireArguments().getInt("page_key")));
        return (ExerciseLoadViewModel) new ViewModelProvider(fragmentFindFragmentByTag).get(ExerciseLoadViewModel.class);
    }

    public static final Unit r(b bVar, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        bVar.q(modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y(b bVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-26033434, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadBaseCard.initCompose.<anonymous> (ExerciseLoadBaseCard.kt:74)");
            }
            BoxKt.Box(SizeKt.m605sizeVpY3zN4(Modifier.INSTANCE, Dp.m4370constructorimpl(bVar.sizeDpState.getValue().getFirst().floatValue()), Dp.m4370constructorimpl(bVar.sizeDpState.getValue().getSecond().floatValue())), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void A(@NotNull ExerciseLoadPage exerciseLoadPage) {
        Intrinsics.checkNotNullParameter(exerciseLoadPage, "<set-?>");
        this.page = exerciseLoadPage;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int b() {
        return getClass().getName().hashCode();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_exercise_load_detail_card;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        BaseViewSizeControl baseViewSizeControl;
        super.k(context, cardView);
        this.mContext = context;
        View viewA = a(cardView, R$id.compose_view);
        ComposeView composeView = viewA instanceof ComposeView ? (ComposeView) viewA : null;
        if (composeView != null) {
            x(composeView);
        }
        if (z()) {
            if (cardView != null) {
                cardView.setBackgroundResource(R$color.lib_base_card_white_bg);
            }
            baseViewSizeControl = context instanceof BaseViewSizeControl ? (BaseViewSizeControl) context : null;
            if (baseViewSizeControl != null) {
                rlo.d(baseViewSizeControl, viewA);
                return;
            }
            return;
        }
        if (cardView != null) {
            cardView.setBackgroundResource(com.support.appcompat.R$color.coui_transparence);
        }
        baseViewSizeControl = context instanceof BaseViewSizeControl ? (BaseViewSizeControl) context : null;
        if (baseViewSizeControl != null) {
            f2b.c("ExerciseLoadBaseCard", "renderView viewSizeControl");
            rlo.d(baseViewSizeControl, cardView);
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public final void q(@Nullable Modifier modifier, @NotNull final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1508924483);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1508924483, i3, -1, "com.heytap.sports.record.load.cards.ExerciseLoadBaseCard.RoundedCard (ExerciseLoadBaseCard.kt:85)");
            }
            float f = 16;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4370constructorimpl(f), 0.0f, 2, null), null, false, 3, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_detail_card, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
            int i5 = (i3 << 6) & 7168;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            content.invoke(BoxScopeInstance.INSTANCE, composerStartRestartGroup, Integer.valueOf(((i5 >> 6) & 112) | 6));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.v47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.load.cards.b.r(this.i, modifier2, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final Fragment s() {
        Fragment fragmentFindFragmentByTag = t().findFragmentByTag("f" + this.page.getI());
        Intrinsics.checkNotNull(fragmentFindFragmentByTag);
        return fragmentFindFragmentByTag;
    }

    public final FragmentManager t() {
        Context context = this.mContext;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final ExerciseLoadPage getPage() {
        return this.page;
    }

    @NotNull
    public final MutableState<Pair<Float, Float>> v() {
        return this.sizeDpState;
    }

    @NotNull
    public final ExerciseLoadViewModel w() {
        return (ExerciseLoadViewModel) this.vm.getValue();
    }

    public void x(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-26033434, true, new Function2() { // from class: com.oplus.aiunit.vision.t47
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.load.cards.b.y(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public boolean z() {
        return false;
    }
}
