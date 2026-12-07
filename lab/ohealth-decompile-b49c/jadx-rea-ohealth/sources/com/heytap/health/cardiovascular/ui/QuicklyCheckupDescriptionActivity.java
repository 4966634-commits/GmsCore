package com.heytap.health.cardiovascular.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.annotation.StringRes;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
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
import androidx.compose.ui.tooling.preview.Preview;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.WavUtil;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.eqc;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.my2;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/cardiovascular/QuicklyCheckupDescriptionActivity")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u000eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "allowViewSizeControl", "()Z", "finish", "La", "(Landroidx/compose/runtime/Composer;I)V", "Oa", "", "strId", "Landroidx/compose/ui/Modifier;", "modifier", "Ga", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "position", "Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity$a;", "item", "Ia", "(ILcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity$a;Landroidx/compose/runtime/Composer;I)V", "Ea", "", "Ya", "()Ljava/util/List;", "generateItem", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupDescriptionActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n73#2,7:270\n80#2:305\n84#2:310\n74#2,6:312\n80#2:346\n84#2:361\n74#2,6:407\n80#2:441\n84#2:449\n78#3,11:277\n91#3:309\n78#3,11:318\n91#3:360\n78#3,11:372\n91#3:404\n78#3,11:413\n91#3:448\n456#4,8:288\n464#4,3:302\n467#4,3:306\n456#4,8:329\n464#4,3:343\n467#4,3:357\n456#4,8:383\n464#4,3:397\n467#4,3:401\n456#4,8:424\n464#4,3:438\n467#4,3:445\n3737#5,6:296\n3737#5,6:337\n3737#5,6:391\n3737#5,6:432\n154#6:311\n154#6:347\n154#6:348\n154#6:349\n154#6:350\n154#6:351\n154#6:352\n154#6:353\n164#6:354\n154#6:355\n154#6:356\n154#6:362\n154#6:369\n154#6:406\n1225#7,6:363\n91#8,2:370\n93#8:400\n97#8:405\n1878#9,3:442\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupDescriptionActivity.kt\ncom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity\n*L\n81#1:270,7\n81#1:305\n81#1:310\n107#1:312,6\n107#1:346\n107#1:361\n87#1:407,6\n87#1:441\n87#1:449\n81#1:277,11\n81#1:309\n107#1:318,11\n107#1:360\n151#1:372,11\n151#1:404\n87#1:413,11\n87#1:448\n81#1:288,8\n81#1:302,3\n81#1:306,3\n107#1:329,8\n107#1:343,3\n107#1:357,3\n151#1:383,8\n151#1:397,3\n151#1:401,3\n87#1:424,8\n87#1:438,3\n87#1:445,3\n81#1:296,6\n107#1:337,6\n151#1:391,6\n87#1:432,6\n107#1:311\n108#1:347\n110#1:348\n113#1:349\n116#1:350\n119#1:351\n120#1:352\n124#1:353\n125#1:354\n129#1:355\n130#1:356\n153#1:362\n164#1:369\n266#1:406\n155#1:363,6\n151#1:370,2\n151#1:400\n151#1:405\n95#1:442,3\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupDescriptionActivity extends BaseActivity {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/cardiovascular/ui/QuicklyCheckupDescriptionActivity$a;", "", "", "strId", "Lkotlin/Function0;", "", "clickBlock", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity$a, reason: from toString */
    public static final /* data */ class DescriptionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int strId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> clickBlock;

        public DescriptionItem(@StringRes int i, @NotNull Function0<Unit> clickBlock) {
            Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
            this.strId = i;
            this.clickBlock = clickBlock;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.clickBlock;
        }

        /* renamed from: b, reason: from getter */
        public final int getStrId() {
            return this.strId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionItem)) {
                return false;
            }
            DescriptionItem descriptionItem = (DescriptionItem) other;
            return this.strId == descriptionItem.strId && Intrinsics.areEqual(this.clickBlock, descriptionItem.clickBlock);
        }

        public int hashCode() {
            return (Integer.hashCode(this.strId) * 31) + this.clickBlock.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionItem(strId=" + this.strId + ", clickBlock=" + this.clickBlock + ")";
        }
    }

    public static final Unit Fa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionActivity.Ea(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ha(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        quicklyCheckupDescriptionActivity.Ga(i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final Unit Ja(DescriptionItem descriptionItem, int i, QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        descriptionItem.a().invoke();
        String string = quicklyCheckupDescriptionActivity.getString(descriptionItem.getStrId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        u03.a.t(i + 1, string);
        return Unit.INSTANCE;
    }

    public static final Unit Ka(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, int i, DescriptionItem descriptionItem, int i2, Composer composer, int i3) {
        quicklyCheckupDescriptionActivity.Ia(i, descriptionItem, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ma(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1819717474, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.Descriptions.<anonymous>.<anonymous> (QuicklyCheckupDescriptionActivity.kt:86)");
            }
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(dv0.c(Modifier.INSTANCE), 0.0f, 1, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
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
            quicklyCheckupDescriptionActivity.Oa(composer, 0);
            composer.startReplaceGroup(-196025418);
            int i2 = 0;
            for (Object obj : quicklyCheckupDescriptionActivity.Ya()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                quicklyCheckupDescriptionActivity.Ia(i2, (DescriptionItem) obj, composer, 0);
                i2 = i3;
            }
            composer.endReplaceGroup();
            quicklyCheckupDescriptionActivity.Ea(composer, 0);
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

    public static final Unit Na(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionActivity.La(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Pa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, int i, Composer composer, int i2) {
        quicklyCheckupDescriptionActivity.Oa(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Qa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/cardiovascular/VascularDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Ra() {
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OperationWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("jumpUrl", "ecg/index.html?page=EcgExplaination");
        contextA.startActivity(intent);
        return Unit.INSTANCE;
    }

    public static final Unit Sa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/bloodoxygen/BloodOxygenDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Ta(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/hrv/StressDetailDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Ua(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        quicklyCheckupDescriptionActivity.startActivity(CardiovascularHeartRateDescriptionActivity.class);
        return Unit.INSTANCE;
    }

    public static final Unit Va(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/wrist_temperature/WristTemperatureDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Wa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/sleep/SleepScoreDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Xa(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity) {
        u1.c().a("/sleep/SleepSnoreDescriptionActivity").navigation(quicklyCheckupDescriptionActivity);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Za(QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1850509763, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.onCreate.<anonymous> (QuicklyCheckupDescriptionActivity.kt:60)");
            }
            quicklyCheckupDescriptionActivity.La(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ea(@Nullable Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-150440031);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-150440031, i, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.BottomDesText (QuicklyCheckupDescriptionActivity.kt:256)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_footer_hint_v1, composerStartRestartGroup, 0);
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_color_text_black_4D, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(12);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            float f = 24;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), 0.0f, 8, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.y8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionActivity.Fa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ga(final int i, @Nullable Modifier modifier, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-8437990);
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i4 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                Modifier modifier4 = i5 == 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-8437990, i4, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.CusContentText (QuicklyCheckupDescriptionActivity.kt:135)");
                }
                String strStringResource = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
                long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_share_info_text_color, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(12);
                Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource, modifier4, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, i4 & 112, 0, 65532);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.v8f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return QuicklyCheckupDescriptionActivity.Ha(this.i, i, modifier3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i4 & 19) == 18) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            String strStringResource2 = StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14);
            long jColorResource2 = ColorResources_androidKt.colorResource(R$color.lib_base_share_info_text_color, composerStartRestartGroup, 0);
            long sp2 = TextUnitKt.getSp(12);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(strStringResource2, modifier4, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource2, sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, i4 & 112, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ia(final int i, @NotNull final DescriptionItem item, @Nullable Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer composerStartRestartGroup = composer.startRestartGroup(1142146392);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(item) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1142146392, i3, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.DescriptionItem (QuicklyCheckupDescriptionActivity.kt:149)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(52)), 0.0f, 1, null);
            boolean zChangedInstance = ((i3 & 112) == 32) | ((i3 & 14) == 4) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.s8f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupDescriptionActivity.Ja(item, i, this);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxWidth$default, true, null, null, (Function0) objRememberedValue, 6, null), Dp.m4370constructorimpl(24), 0.0f, 2, null);
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(item.getStrId(), composerStartRestartGroup, 0);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_85alpha, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(16);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColorResource, sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composerStartRestartGroup, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            composerStartRestartGroup = composerStartRestartGroup;
            ImageKt.Image(PainterResources_androidKt.painterResource(R$mipmap.lib_base_arrow_ic, composerStartRestartGroup, 0), "detail", hw0.b(SizeKt.wrapContentSize$default(companion, null, false, 3, null)), companion2.getCenterEnd(), (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 3120, 112);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.t8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionActivity.Ka(this.i, i, item, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @Preview(showBackground = true)
    public final void La(@Nullable Composer composer, final int i) {
        int i2;
        final QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity;
        Composer composerStartRestartGroup = composer.startRestartGroup(-676379264);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            quicklyCheckupDescriptionActivity = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-676379264, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.Descriptions (QuicklyCheckupDescriptionActivity.kt:79)");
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
            String string = getString(R$string.health_cardiovascular_60s_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int i3 = i2 & 14;
            mqc.d(this, string, composerStartRestartGroup, i3);
            quicklyCheckupDescriptionActivity = this;
            eqc.e(quicklyCheckupDescriptionActivity, null, ComposableLambdaKt.rememberComposableLambda(1819717474, true, new Function2() { // from class: com.oplus.aiunit.vision.w8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionActivity.Ma(this.i, (Composer) obj, ((Integer) obj2).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.x8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupDescriptionActivity.Na(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Oa(@Nullable Composer composer, final int i) {
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj;
        float f2;
        final QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity;
        QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity2 = this;
        Composer composerStartRestartGroup = composer.startRestartGroup(1503918881);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(quicklyCheckupDescriptionActivity2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            quicklyCheckupDescriptionActivity = quicklyCheckupDescriptionActivity2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1503918881, i2, -1, "com.heytap.health.cardiovascular.ui.QuicklyCheckupDescriptionActivity.HeaderTextList (QuicklyCheckupDescriptionActivity.kt:105)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f3 = 24;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(companion, Dp.m4370constructorimpl(f3), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
            my2.e(R$string.health_cardiovascular_60s_description_label_1, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(10), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, 0);
            CardiovascularUtil cardiovascularUtil = CardiovascularUtil.a;
            if (cardiovascularUtil.i()) {
                composerStartRestartGroup.startReplaceGroup(1412549065);
                i4 = 48;
                i3 = 6;
                i5 = 9;
                i6 = 0;
                obj = null;
                f = f3;
                f2 = 0.0f;
                quicklyCheckupDescriptionActivity2.Ga(R$string.health_cardiovascular_60s_description_label_1_1, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i2 << 6) & 896) | 48, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                f = f3;
                i3 = 6;
                i4 = 48;
                i5 = 9;
                composerStartRestartGroup.startReplaceGroup(1412704344);
                if (cardiovascularUtil.e()) {
                    composerStartRestartGroup.startReplaceGroup(1412756641);
                    i6 = 0;
                    obj = null;
                    f2 = 0.0f;
                    Ga(R$string.health_cardiovascular_60s_description_label_1_2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i2 << 6) & 896) | 48, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1412912447);
                    i6 = 0;
                    obj = null;
                    f2 = 0.0f;
                    Ga(R$string.health_cardiovascular_60s_description_label_1_3, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i2 << 6) & 896) | 48, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            float f4 = 19;
            int i7 = i6;
            my2.e(R$string.health_cardiovascular_60s_description_label_2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), composerStartRestartGroup, i4, i7);
            QuicklyCheckupDescriptionActivity quicklyCheckupDescriptionActivity3 = this;
            quicklyCheckupDescriptionActivity3.Ga(R$string.health_cardiovascular_60s_description_label_2_2, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(i5), 0.0f, 0.0f, 13, null), composerStartRestartGroup, ((i2 << 6) & 896) | 48, 0);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl((float) 0.33d)), f2, 1, obj), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.fit_grey_1a00, composerStartRestartGroup, i7), null, 2, null), composerStartRestartGroup, i7);
            my2.e(R$string.health_cardiovascular_guide_more, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 48, i7);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(8)), composerStartRestartGroup, i3);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            quicklyCheckupDescriptionActivity = quicklyCheckupDescriptionActivity3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                quicklyCheckupDescriptionActivity = quicklyCheckupDescriptionActivity3;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.u8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return QuicklyCheckupDescriptionActivity.Pa(this.i, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final List<DescriptionItem> Ya() {
        List<DescriptionItem> listMutableListOf = CollectionsKt.mutableListOf(new DescriptionItem(R$string.health_cardiovascular_60s_vascular_title, new Function0() { // from class: com.oplus.aiunit.vision.z8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Qa(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_ecg_title, new Function0() { // from class: com.oplus.aiunit.vision.a9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Ra();
            }
        }), new DescriptionItem(R$string.health_cardiovascular_blood_oxygen_title, new Function0() { // from class: com.oplus.aiunit.vision.b9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Sa(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_60s_hrv_title, new Function0() { // from class: com.oplus.aiunit.vision.c9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Ta(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_heart_rate_title, new Function0() { // from class: com.oplus.aiunit.vision.d9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Ua(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_wrist_temp_title, new Function0() { // from class: com.oplus.aiunit.vision.e9f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Va(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_sleep_score_title, new Function0() { // from class: com.oplus.aiunit.vision.q8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Wa(this.i);
            }
        }), new DescriptionItem(R$string.health_cardiovascular_60s_sleep_snore_desc_title, new Function0() { // from class: com.oplus.aiunit.vision.r8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QuicklyCheckupDescriptionActivity.Xa(this.i);
            }
        }));
        if (!CardiovascularUtil.a.e()) {
            listMutableListOf.remove(1);
        }
        return listMutableListOf;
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
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-1850509763, true, new Function2() { // from class: com.oplus.aiunit.vision.p8f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return QuicklyCheckupDescriptionActivity.Za(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        u03.a.R();
    }
}
