package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.BadmintonRacketSpeedIndexCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.xt7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/record/details/cards/BadmintonRacketSpeedIndexCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "preview", "J", "(Lcom/heytap/databaseengine/model/RunExtra;ZLandroidx/compose/runtime/Composer;II)V", "", "index", UserInfo.SEX_OTHER, "(I)I", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBadmintonRacketSpeedIndexCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonRacketSpeedIndexCard.kt\ncom/heytap/sports/record/details/cards/BadmintonRacketSpeedIndexCard\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,145:1\n86#2,7:146\n93#2:181\n97#2:186\n78#3,11:153\n91#3:185\n456#4,8:164\n464#4,3:178\n467#4,3:182\n3737#5,6:172\n1225#6,6:187\n1225#6,6:193\n1225#6,6:199\n*S KotlinDebug\n*F\n+ 1 BadmintonRacketSpeedIndexCard.kt\ncom/heytap/sports/record/details/cards/BadmintonRacketSpeedIndexCard\n*L\n66#1:146,7\n66#1:181\n66#1:186\n66#1:153,11\n66#1:185\n66#1:164,8\n66#1:178,3\n66#1:182,3\n66#1:172,6\n83#1:187,6\n92#1:193,6\n93#1:199,6\n*E\n"})
/* loaded from: classes7.dex */
public final class BadmintonRacketSpeedIndexCard extends e0 {
    public static final int v = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    public BadmintonRacketSpeedIndexCard(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
    }

    public static final String K(float f, int i, double d) {
        return c3d.h((int) (i * f));
    }

    public static final String L(int i, double d) {
        return c3d.h((int) Math.ceil(d));
    }

    public static final Unit M(BadmintonRacketSpeedIndexCard badmintonRacketSpeedIndexCard, RunExtra runExtra, boolean z, int i, int i2, Composer composer, int i3) throws Resources.NotFoundException {
        badmintonRacketSpeedIndexCard.J(runExtra, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit P(final BadmintonRacketSpeedIndexCard badmintonRacketSpeedIndexCard, final RunExtra runExtra, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(969051926, i, -1, "com.heytap.sports.record.details.cards.BadmintonRacketSpeedIndexCard.renderView.<anonymous>.<anonymous> (BadmintonRacketSpeedIndexCard.kt:51)");
            }
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1853341245, true, new Function3() { // from class: com.oplus.aiunit.vision.a11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BadmintonRacketSpeedIndexCard.Q(this.i, runExtra, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q(BadmintonRacketSpeedIndexCard badmintonRacketSpeedIndexCard, RunExtra runExtra, ColumnScope LayoutCardRoot, Composer composer, int i) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1853341245, i, -1, "com.heytap.sports.record.details.cards.BadmintonRacketSpeedIndexCard.renderView.<anonymous>.<anonymous>.<anonymous> (BadmintonRacketSpeedIndexCard.kt:52)");
            }
            badmintonRacketSpeedIndexCard.J(runExtra, false, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x034f A[LOOP:0: B:90:0x034d->B:91:0x034f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x037e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(@Nullable RunExtra runExtra, boolean z, @Nullable Composer composer, final int i, final int i2) throws Resources.NotFoundException {
        final RunExtra runExtra2;
        int i3;
        boolean z2;
        RunExtra runExtra3;
        int i4;
        boolean z3;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        List<Integer> bsBadmintonSpeed;
        final float f;
        float fA0;
        boolean zChanged;
        Object objRememberedValue;
        Object objRememberedValue2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(41695875);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                runExtra2 = runExtra;
                int i5 = composerStartRestartGroup.changedInstance(runExtra2) ? 4 : 2;
                i3 = i5 | i;
            } else {
                runExtra2 = runExtra;
            }
            i3 = i5 | i;
        } else {
            runExtra2 = runExtra;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 1) == 0) {
                        runExtra3 = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0L, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0L, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);
                        i3 &= -15;
                    } else {
                        runExtra3 = runExtra2;
                    }
                    i4 = i3;
                    if (i6 == 0) {
                        z3 = false;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(41695875, i4, -1, "com.heytap.sports.record.details.cards.BadmintonRacketSpeedIndexCard.SwingSpeedCard (BadmintonRacketSpeedIndexCard.kt:59)");
                    }
                    SportCardComposeKt.h0(R$string.sports_record_tennis_speed_card_title, null, composerStartRestartGroup, 0, 2);
                    int iN = fwk.n(Math.min(runExtra3.getMaxSwingSpeed(), 510));
                    String strH = cwk.INSTANCE.h(iN);
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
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
                    composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    SportCardComposeKt.O(RowScopeInstance.INSTANCE, StringResources_androidKt.stringResource(R$string.sports_badminton_max_swing, composerStartRestartGroup, 0), String.valueOf(iN), strH, null, composerStartRestartGroup, 6, 8);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    ArrayList arrayList = new ArrayList();
                    boolean zL = fwk.L();
                    bsBadmintonSpeed = !zL ? runExtra3.getBsBadmintonSpeed() : runExtra3.getBadmintonSpeed();
                    f = !zL ? 30.0f : 50.0f;
                    float f2 = !zL ? 6.0f : 10.0f;
                    if (bsBadmintonSpeed == null) {
                        composerStartRestartGroup.startReplaceGroup(1415063680);
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new BadmintonRacketSpeedIndexCard$SwingSpeedCard$yAxisMaxNumber$1$1(this);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        fA0 = SportCardComposeKt.A0(bsBadmintonSpeed, arrayList, f2, (Function1) objRememberedValue3);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(917366747);
                        composerStartRestartGroup.endReplaceGroup();
                        fA0 = 0.0f;
                    }
                    float f3 = fA0;
                    float[] fArr = new float[5];
                    for (int i7 = 0; i7 < 5; i7++) {
                        fArr[i7] = i7 * f;
                    }
                    zChanged = composerStartRestartGroup.changed(f);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.b11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BadmintonRacketSpeedIndexCard.K(f, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Function2 function2 = (Function2) objRememberedValue;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.c11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BadmintonRacketSpeedIndexCard.L(((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    boolean z5 = z3;
                    SportCardComposeKt.r0(z5, arrayList, fArr, f3, f, function2, (Function2) objRememberedValue2, composerStartRestartGroup, ((i4 >> 3) & 14) | 1572864);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                    runExtra2 = runExtra3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                    runExtra3 = runExtra2;
                    i4 = i3;
                }
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                SportCardComposeKt.h0(R$string.sports_record_tennis_speed_card_title, null, composerStartRestartGroup, 0, 2);
                int iN2 = fwk.n(Math.min(runExtra3.getMaxSwingSpeed(), 510));
                String strH2 = cwk.INSTANCE.h(iN2);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion22 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion22.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion3);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy2, companion22.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap2, companion22.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion22.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    SportCardComposeKt.O(RowScopeInstance.INSTANCE, StringResources_androidKt.stringResource(R$string.sports_badminton_max_swing, composerStartRestartGroup, 0), String.valueOf(iN2), strH2, null, composerStartRestartGroup, 6, 8);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    ArrayList arrayList2 = new ArrayList();
                    boolean zL2 = fwk.L();
                    if (!zL2) {
                    }
                    f = !zL2 ? 30.0f : 50.0f;
                    if (!zL2) {
                    }
                    if (bsBadmintonSpeed == null) {
                    }
                    float f32 = fA0;
                    float[] fArr2 = new float[5];
                    while (i7 < 5) {
                    }
                    zChanged = composerStartRestartGroup.changed(f);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function2() { // from class: com.oplus.aiunit.vision.b11
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BadmintonRacketSpeedIndexCard.K(f, ((Integer) obj).intValue(), ((Double) obj2).doubleValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        Function2 function22 = (Function2) objRememberedValue;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        }
                        boolean z52 = z3;
                        SportCardComposeKt.r0(z52, arrayList2, fArr2, f32, f, function22, (Function2) objRememberedValue2, composerStartRestartGroup, ((i4 >> 3) & 14) | 1572864);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        z4 = z52;
                        runExtra2 = runExtra3;
                    }
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BadmintonRacketSpeedIndexCard.M(this.i, runExtra2, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        z2 = z;
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
        }
        if ((i3 & 147) == 146) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if ((i2 & 1) == 0) {
                }
                i4 = i3;
                if (i6 == 0) {
                    z3 = z2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                SportCardComposeKt.h0(R$string.sports_record_tennis_speed_card_title, null, composerStartRestartGroup, 0, 2);
                int iN22 = fwk.n(Math.min(runExtra3.getMaxSwingSpeed(), 510));
                String strH22 = cwk.INSTANCE.h(iN22);
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Modifier.Companion companion32 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion222 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor22 = companion222.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(companion32);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy22, companion222.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap22, companion222.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion222.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting()) {
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public final int O(int index) {
        if (index >= 0 && index < 5) {
            return xt7.b(R$color.sports_29CD68);
        }
        if (5 <= index && index < 10) {
            return xt7.b(R$color.sports_86D81E);
        }
        if (10 <= index && index < 15) {
            return xt7.b(R$color.sports_health_charts_stride);
        }
        if (15 <= index && index < 20) {
            return xt7.b(R$color.sports_FF8C19);
        }
        if (index == 20) {
            return xt7.b(R$color.sports_F13B3B);
        }
        return 0;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        ComposeView composeView = (ComposeView) cardView;
        if (composeView != null) {
            SportChartDataViewModel viewModel = getViewModel();
            List<Integer> badmintonSpeed = null;
            final RunExtra runExtraX = viewModel != null ? viewModel.X(this.oneTimeSport) : null;
            if (fwk.L()) {
                if (runExtraX != null) {
                    badmintonSpeed = runExtraX.getBsBadmintonSpeed();
                }
            } else if (runExtraX != null) {
                badmintonSpeed = runExtraX.getBadmintonSpeed();
            }
            if (runExtraX == null || badmintonSpeed == null) {
                composeView.setVisibility(8);
                f2b.o("BadmintonRacket", "BadmintonRacketSpeedIndexCard no data ");
                return;
            }
            f2b.o("BadmintonRacket", " runExtra = " + runExtraX);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(969051926, true, new Function2() { // from class: com.oplus.aiunit.vision.z01
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BadmintonRacketSpeedIndexCard.P(this.i, runExtraX, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }
}
