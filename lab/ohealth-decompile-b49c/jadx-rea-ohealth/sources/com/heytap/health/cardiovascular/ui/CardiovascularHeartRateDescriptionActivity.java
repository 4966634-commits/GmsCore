package com.heytap.health.cardiovascular.ui;

import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.ui.CardiovascularHeartRateDescriptionActivity;
import com.heytap.health.cardiovascular.ui.e;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.eqc;
import com.oplus.aiunit.vision.mqc;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/CardiovascularHeartRateDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "finish", "ra", "(Landroidx/compose/runtime/Composer;I)V", "", "Lcom/heytap/health/cardiovascular/ui/e;", "ua", "()Ljava/util/List;", "descriptionTextList", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularHeartRateDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularHeartRateDescriptionActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularHeartRateDescriptionActivity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n73#2,7:102\n80#2:137\n84#2:142\n74#2,6:144\n80#2:178\n84#2:186\n78#3,11:109\n91#3:141\n78#3,11:150\n91#3:185\n456#4,8:120\n464#4,3:134\n467#4,3:138\n456#4,8:161\n464#4,3:175\n467#4,3:182\n3737#5,6:128\n3737#5,6:169\n154#6:143\n154#6:181\n1869#7,2:179\n*S KotlinDebug\n*F\n+ 1 CardiovascularHeartRateDescriptionActivity.kt\ncom/heytap/health/cardiovascular/ui/CardiovascularHeartRateDescriptionActivity\n*L\n54#1:102,7\n54#1:137\n54#1:142\n60#1:144,6\n60#1:178\n60#1:186\n54#1:109,11\n54#1:141\n60#1:150,11\n60#1:185\n54#1:120,8\n54#1:134,3\n54#1:138,3\n60#1:161,8\n60#1:175,3\n60#1:182,3\n54#1:128,6\n60#1:169,6\n64#1:143\n70#1:181\n67#1:179,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CardiovascularHeartRateDescriptionActivity extends BaseActivity {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit sa(CardiovascularHeartRateDescriptionActivity cardiovascularHeartRateDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2035878943, i, -1, "com.heytap.health.cardiovascular.ui.CardiovascularHeartRateDescriptionActivity.HeartRateDescription.<anonymous>.<anonymous> (CardiovascularHeartRateDescriptionActivity.kt:59)");
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxHeight$default(dv0.c(Modifier.INSTANCE), 0.0f, 1, null), Dp.m4370constructorimpl(18), 0.0f, 2, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer.startReplaceGroup(-469494743);
            Iterator<T> it = cardiovascularHeartRateDescriptionActivity.ua().iterator();
            while (it.hasNext()) {
                ((e) it.next()).b(composer, 0);
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(26)), composer, 6);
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

    public static final Unit ta(CardiovascularHeartRateDescriptionActivity cardiovascularHeartRateDescriptionActivity, int i, Composer composer, int i2) {
        cardiovascularHeartRateDescriptionActivity.ra(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit va(CardiovascularHeartRateDescriptionActivity cardiovascularHeartRateDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1862663653, i, -1, "com.heytap.health.cardiovascular.ui.CardiovascularHeartRateDescriptionActivity.onCreate.<anonymous> (CardiovascularHeartRateDescriptionActivity.kt:36)");
            }
            cardiovascularHeartRateDescriptionActivity.ra(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1862663653, true, new Function2() { // from class: com.oplus.aiunit.vision.qy2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CardiovascularHeartRateDescriptionActivity.va(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview
    public final void ra(@Nullable Composer composer, final int i) {
        int i2;
        final CardiovascularHeartRateDescriptionActivity cardiovascularHeartRateDescriptionActivity;
        Composer composerStartRestartGroup = composer.startRestartGroup(98703549);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            cardiovascularHeartRateDescriptionActivity = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(98703549, i2, -1, "com.heytap.health.cardiovascular.ui.CardiovascularHeartRateDescriptionActivity.HeartRateDescription (CardiovascularHeartRateDescriptionActivity.kt:52)");
            }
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
            String string = getString(R$string.health_cardiovascular_description_heart_rate);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i3 = i2 & 14;
            mqc.d(this, string, composerStartRestartGroup, i3);
            cardiovascularHeartRateDescriptionActivity = this;
            eqc.e(cardiovascularHeartRateDescriptionActivity, null, ComposableLambdaKt.rememberComposableLambda(2035878943, true, new Function2() { // from class: com.oplus.aiunit.vision.ry2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularHeartRateDescriptionActivity.sa(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i3 | RendererCapabilities.DECODER_SUPPORT_MASK, 2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.sy2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CardiovascularHeartRateDescriptionActivity.ta(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final List<e> ua() {
        e.b bVar = new e.b(R$string.health_cardiovascular_heart_rate_des_1, 10);
        e.a aVar = new e.a(R$string.health_cardiovascular_heart_rate_des_1_1, 9);
        e.b bVar2 = new e.b(R$string.health_cardiovascular_heart_rate_des_2, 21);
        e.a aVar2 = new e.a(R$string.health_cardiovascular_heart_rate_des_2_1, 9);
        e.a aVar3 = new e.a(R$string.health_cardiovascular_heart_rate_des_2_2, 9);
        e.a aVar4 = new e.a(R$string.health_cardiovascular_heart_rate_des_2_3, 9);
        e.b bVar3 = new e.b(R$string.health_cardiovascular_heart_rate_des_3, 21);
        e.a aVar5 = new e.a(R$string.health_cardiovascular_heart_rate_des_3_1, 9);
        e.a aVar6 = new e.a(R$string.health_cardiovascular_heart_rate_des_3_2, 9);
        e.a aVar7 = new e.a(R$string.health_cardiovascular_heart_rate_des_3_3, 9);
        int i = R$string.health_cardiovascular_heart_rate_des_3_4;
        return CollectionsKt.listOf((Object[]) new e[]{bVar, aVar, bVar2, aVar2, aVar3, aVar4, bVar3, aVar5, aVar6, aVar7, new e.a(i, 9), new e.b(R$string.health_cardiovascular_heart_rate_des_4, 21), new e.a(R$string.health_cardiovascular_heart_rate_des_4_1, 9), new e.a(R$string.health_cardiovascular_heart_rate_des_4_2, 9), new e.a(R$string.health_cardiovascular_heart_rate_des_4_3, 9), new e.a(i, 9)});
    }
}
