package com.oplus.aiunit.vision;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/zch;", "Lcom/oplus/aiunit/vision/qc9;", "<init>", "()V", "", TtmlNode.TAG_P, "()I", "", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/compose/runtime/Composer;I)V", "", "b", "Ljava/lang/String;", "getPageKey", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "pageKey", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPostureHelpPageCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPostureHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/RunningPostureHelpPageCompose\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,150:1\n154#2:151\n154#2:158\n1225#3,6:152\n*S KotlinDebug\n*F\n+ 1 RunningPostureHelpPageCompose.kt\ncom/heytap/sports/record/details/widget/RunningPostureHelpPageCompose\n*L\n116#1:151\n126#1:158\n118#1:152,6\n*E\n"})
/* loaded from: classes7.dex */
public final class zch extends qc9 {
    public static final int d = 8;

    @NotNull
    public static final Map<String, Integer> e;

    @NotNull
    public static final Map<String, Integer[]> f;

    @NotNull
    public static final Map<String, Integer[]> g;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String pageKey = "RunningPosture";

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("RunningPosture", Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_title));
        linkedHashMap.put("RunningPostureTouchdownBalance", Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_title));
        linkedHashMap.put("RunningPostureTouchdownTime", Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_title));
        linkedHashMap.put("RunningPostureVerticalAmplitude", Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_title));
        linkedHashMap.put("RunningPostureVerticalAmplitudeRatio", Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_title));
        linkedHashMap.put("RunningPower", Integer.valueOf(com.heytap.sports.R$string.sports_running_power_card_help_page_title));
        e = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("RunningPosture", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_explain_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_importance_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_importance_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_importance_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_feasibility_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_card_help_page_feasibility_content)});
        linkedHashMap2.put("RunningPostureTouchdownBalance", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_explain_content), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_importance_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_importance_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_importance_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_ideal_state_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_leftright_touchdown_balance_card_help_page_ideal_state_content)});
        linkedHashMap2.put("RunningPostureTouchdownTime", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_explain_content), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_importance_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_importance_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_importance_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_ideal_state_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_touchdown_time_card_help_page_ideal_state_content)});
        linkedHashMap2.put("RunningPostureVerticalAmplitude", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_explain_content), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_importance_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_importance_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_importance_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_ideal_state_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_amplitude_card_help_page_ideal_state_content)});
        linkedHashMap2.put("RunningPostureVerticalAmplitudeRatio", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_explain_content), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_importance_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_importance_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_importance_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_ideal_state_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_posture_vertical_stride_ratio_card_help_page_ideal_state_content)});
        linkedHashMap2.put("RunningPower", new Integer[]{Integer.valueOf(com.heytap.sports.R$string.sports_running_power_card_help_page_explain_title), Integer.valueOf(com.heytap.sports.R$string.sports_running_power_card_help_page_explain_content1), Integer.valueOf(com.heytap.sports.R$string.sports_running_power_card_help_page_explain_content2), Integer.valueOf(com.heytap.sports.R$string.sports_running_power_card_help_page_explain_content3)});
        f = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("RunningPosture", new Integer[]{0, 2, 5});
        linkedHashMap3.put("RunningPostureTouchdownBalance", new Integer[]{0, 2, 5});
        linkedHashMap3.put("RunningPostureTouchdownTime", new Integer[]{0, 2, 5});
        linkedHashMap3.put("RunningPostureVerticalAmplitude", new Integer[]{0, 2, 5});
        linkedHashMap3.put("RunningPostureVerticalAmplitudeRatio", new Integer[]{0, 2, 5});
        linkedHashMap3.put("RunningPower", new Integer[]{0});
        linkedHashMap3.put("RunningPowerRide", new Integer[]{0});
        g = linkedHashMap3;
    }

    public static final Unit t(final Integer[] numArr, final Integer[] numArr2, final zch zchVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, numArr.length, null, null, ComposableLambdaKt.composableLambdaInstance(1366076604, true, new Function4() { // from class: com.oplus.aiunit.vision.ych
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return zch.u(numArr2, zchVar, numArr, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit u(Integer[] numArr, zch zchVar, Integer[] numArr2, LazyItemScope items, int i, Composer composer, int i2) {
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
                ComposerKt.traceEventStart(1366076604, i3, -1, "com.heytap.sports.record.details.widget.RunningPostureHelpPageCompose.LayoutContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RunningPostureHelpPageCompose.kt:119)");
            }
            boolean zContains = ArraysKt.contains(numArr, Integer.valueOf(i));
            zchVar.i(zContains, StringResources_androidKt.stringResource(numArr2[i].intValue(), composer, 0), PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, Dp.m4370constructorimpl(zContains ? 30 : 8), 0.0f, 0.0f, 13, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(zch zchVar, int i, Composer composer, int i2) {
        zchVar.h(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.qc9
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public void h(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1940172061);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1940172061, i2, -1, "com.heytap.sports.record.details.widget.RunningPostureHelpPageCompose.LayoutContent (RunningPostureHelpPageCompose.kt:109)");
            }
            final Integer[] numArr = g.get(this.pageKey);
            if (numArr == null) {
                numArr = new Integer[0];
            }
            final Integer[] numArr2 = f.get(this.pageKey);
            if (numArr2 == null) {
                composerStartRestartGroup.startReplaceGroup(2004152652);
            } else {
                composerStartRestartGroup.startReplaceGroup(2004152653);
                float f2 = 24;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(34), 2, null), 0.0f, 1, null);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(numArr2) | composerStartRestartGroup.changedInstance(numArr) | composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.wch
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return zch.t(numArr2, numArr, this, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                LazyDslKt.LazyColumn(modifierFillMaxHeight$default, null, null, false, null, null, null, false, (Function1) objRememberedValue, composerStartRestartGroup, 6, 254);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xch
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return zch.v(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.qc9
    public int p() {
        Integer num = e.get(this.pageKey);
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final void w(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageKey = str;
    }
}
