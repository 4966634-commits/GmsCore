package com.heytap.health.sleep.description;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.sleep.R$color;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepStageDescriptionActivity;
import com.heytap.health.sleep.view.DoubleProgressView;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.b5c;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pt8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/SleepStageDescriptionActivity")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/heytap/health/sleep/description/SleepStageDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "allowViewSizeControl", "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "za", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/compose/runtime/Composer;I)V", "Ca", "xa", "Fa", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "remTop", "Landroidx/compose/runtime/MutableState;", "", "j", "Landroidx/compose/runtime/MutableState;", "scrollY", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepStageDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepStageDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepStageDescriptionActivity\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,398:1\n74#2,6:399\n80#2:433\n84#2:438\n74#2,6:467\n80#2:501\n84#2:529\n78#3,11:405\n91#3:437\n78#3,11:473\n91#3:528\n78#3,11:537\n91#3:569\n456#4,8:416\n464#4,3:430\n467#4,3:434\n456#4,8:484\n464#4,3:498\n467#4,3:525\n456#4,8:548\n464#4,3:562\n467#4,3:566\n3737#5,6:424\n3737#5,6:492\n3737#5,6:556\n154#6:439\n154#6:440\n154#6:441\n154#6:442\n154#6:443\n154#6:444\n154#6:445\n154#6:446\n154#6:447\n154#6:448\n154#6:449\n154#6:450\n154#6:451\n154#6:452\n154#6:453\n154#6:454\n154#6:455\n154#6:456\n154#6:457\n154#6:458\n154#6:459\n154#6:460\n154#6:461\n154#6:462\n154#6:463\n154#6:464\n154#6:465\n154#6:466\n154#6:503\n154#6:517\n154#6:518\n154#6:519\n154#6:520\n154#6:521\n154#6:522\n154#6:523\n154#6:524\n154#6:530\n1869#7:502\n1870#7:516\n1225#8,6:504\n1225#8,6:510\n68#9,6:531\n74#9:565\n78#9:570\n*S KotlinDebug\n*F\n+ 1 SleepStageDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepStageDescriptionActivity\n*L\n78#1:399,6\n78#1:433\n78#1:438\n247#1:467,6\n247#1:501\n247#1:529\n78#1:405,11\n78#1:437\n247#1:473,11\n247#1:528\n82#1:537,11\n82#1:569\n78#1:416,8\n78#1:430,3\n78#1:434,3\n247#1:484,8\n247#1:498,3\n247#1:525,3\n82#1:548,8\n82#1:562,3\n82#1:566,3\n78#1:424,6\n247#1:492,6\n82#1:556,6\n101#1:439\n107#1:440\n114#1:441\n120#1:442\n126#1:443\n132#1:444\n138#1:445\n144#1:446\n150#1:447\n156#1:448\n163#1:449\n169#1:450\n175#1:451\n181#1:452\n187#1:453\n194#1:454\n200#1:455\n206#1:456\n212#1:457\n219#1:458\n225#1:459\n231#1:460\n237#1:461\n243#1:462\n247#1:463\n248#1:464\n249#1:465\n250#1:466\n253#1:503\n280#1:517\n283#1:518\n290#1:519\n296#1:520\n302#1:521\n308#1:522\n317#1:523\n325#1:524\n346#1:530\n251#1:502\n251#1:516\n258#1:504,6\n266#1:510,6\n82#1:531,6\n82#1:565\n82#1:570\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepStageDescriptionActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public float remTop;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> scrollY = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Aa(SleepStageDescriptionActivity sleepStageDescriptionActivity, AppCompatActivity appCompatActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-609401041, i, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.ContentView.<anonymous>.<anonymous> (SleepStageDescriptionActivity.kt:81)");
            }
            Modifier modifierC = dv0.c(Modifier.INSTANCE);
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierC);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            sleepStageDescriptionActivity.Ca(appCompatActivity, composer, 0);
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

    public static final Unit Ba(SleepStageDescriptionActivity sleepStageDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepStageDescriptionActivity.za(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Da(SleepStageDescriptionActivity sleepStageDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepStageDescriptionActivity.Ca(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ea(MutableState mutableState, LayoutCoordinates layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        mutableState.setValue(LayoutCoordinatesKt.boundsInParent(layoutCoordinates));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, android.view.View] */
    public static final View Ga(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View viewInflate = LayoutInflater.from(it).inflate(R$layout.health_sleep_act_sleep_bar_chart_description, (ViewGroup) null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        objectRef.element = viewInflate.findViewById(R$id.progress_view_sleep1);
        objectRef2.element = viewInflate.findViewById(R$id.progress_view_sleep2);
        objectRef3.element = viewInflate.findViewById(R$id.progress_view_sleep3);
        objectRef4.element = viewInflate.findViewById(R$id.progress_view_sleep4);
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Ha(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, View view) {
        DoubleProgressView doubleProgressView = (DoubleProgressView) objectRef.element;
        if (doubleProgressView != null) {
            doubleProgressView.setOneProgressColor(ContextCompat.getColor(view.getContext(), R$color.health_sleep_3c41b0));
        }
        DoubleProgressView doubleProgressView2 = (DoubleProgressView) objectRef.element;
        if (doubleProgressView2 != null) {
            doubleProgressView2.setTwoProgressColor(ContextCompat.getColor(view.getContext(), R$color.health_sleep_cc3C41B0));
        }
        DoubleProgressView doubleProgressView3 = (DoubleProgressView) objectRef.element;
        if (doubleProgressView3 != null) {
            doubleProgressView3.setOneMinProgress(0.0f);
        }
        DoubleProgressView doubleProgressView4 = (DoubleProgressView) objectRef.element;
        if (doubleProgressView4 != null) {
            doubleProgressView4.setOneMaxProgress(30.0f);
        }
        DoubleProgressView doubleProgressView5 = (DoubleProgressView) objectRef.element;
        if (doubleProgressView5 != null) {
            doubleProgressView5.setTwoMinProgress(25.0f);
        }
        DoubleProgressView doubleProgressView6 = (DoubleProgressView) objectRef.element;
        if (doubleProgressView6 != null) {
            doubleProgressView6.setTwoMaxProgress(50.0f);
        }
        DoubleProgressView doubleProgressView7 = (DoubleProgressView) objectRef2.element;
        if (doubleProgressView7 != null) {
            doubleProgressView7.setOneMinProgress(0.0f);
        }
        DoubleProgressView doubleProgressView8 = (DoubleProgressView) objectRef2.element;
        if (doubleProgressView8 != null) {
            doubleProgressView8.setOneMaxProgress(25.0f);
        }
        DoubleProgressView doubleProgressView9 = (DoubleProgressView) objectRef2.element;
        if (doubleProgressView9 != null) {
            doubleProgressView9.setTwoMinProgress(25.0f);
        }
        DoubleProgressView doubleProgressView10 = (DoubleProgressView) objectRef2.element;
        if (doubleProgressView10 != null) {
            doubleProgressView10.setTwoMaxProgress(50.0f);
        }
        DoubleProgressView doubleProgressView11 = (DoubleProgressView) objectRef3.element;
        if (doubleProgressView11 != null) {
            doubleProgressView11.setOneMinProgress(0.0f);
        }
        DoubleProgressView doubleProgressView12 = (DoubleProgressView) objectRef3.element;
        if (doubleProgressView12 != null) {
            doubleProgressView12.setOneMaxProgress(15.0f);
        }
        DoubleProgressView doubleProgressView13 = (DoubleProgressView) objectRef3.element;
        if (doubleProgressView13 != null) {
            doubleProgressView13.setTwoMinProgress(30.0f);
        }
        DoubleProgressView doubleProgressView14 = (DoubleProgressView) objectRef3.element;
        if (doubleProgressView14 != null) {
            doubleProgressView14.setTwoMaxProgress(50.0f);
        }
        DoubleProgressView doubleProgressView15 = (DoubleProgressView) objectRef4.element;
        if (doubleProgressView15 != null) {
            doubleProgressView15.setOneMinProgress(0.0f);
        }
        DoubleProgressView doubleProgressView16 = (DoubleProgressView) objectRef4.element;
        if (doubleProgressView16 != null) {
            doubleProgressView16.setOneMaxProgress(60.0f);
        }
        DoubleProgressView doubleProgressView17 = (DoubleProgressView) objectRef4.element;
        if (doubleProgressView17 != null) {
            doubleProgressView17.setTwoMinProgress(30.0f);
        }
        DoubleProgressView doubleProgressView18 = (DoubleProgressView) objectRef4.element;
        if (doubleProgressView18 != null) {
            doubleProgressView18.setTwoMaxProgress(50.0f);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ia(SleepStageDescriptionActivity sleepStageDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepStageDescriptionActivity.Fa(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ja(SleepStageDescriptionActivity sleepStageDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-909083975, i, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.onCreate.<anonymous> (SleepStageDescriptionActivity.kt:53)");
            }
            sleepStageDescriptionActivity.za(sleepStageDescriptionActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ya(SleepStageDescriptionActivity sleepStageDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepStageDescriptionActivity.xa(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ca(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Iterator it;
        int i3;
        float f;
        String str;
        float f2;
        String str2;
        float f3;
        String str3;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(1061154183);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1061154183, i2, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.Description (SleepStageDescriptionActivity.kt:89)");
            }
            ArrayList arrayList = new ArrayList();
            String string = attachedActivity.getString(R$string.health_sleep_stage_description_desc1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            long sp = TextUnitKt.getSp(14);
            int i4 = com.heytap.health.health_base.R$color.health_base_black_55alpha;
            arrayList.add(new b5c(string, sp, 0.0f, ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), null, 20, null));
            String string2 = attachedActivity.getString(R$string.health_sleep_stage_description_desc2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            float f4 = 12;
            int i5 = 16;
            DefaultConstructorMarker defaultConstructorMarker = null;
            FontFamily fontFamily = null;
            arrayList.add(new b5c(string2, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily, i5, defaultConstructorMarker));
            String string3 = attachedActivity.getString(R$string.health_sleep_stage_description_desc4);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            arrayList.add(new b5c(string3, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily, i5, defaultConstructorMarker));
            String string4 = attachedActivity.getString(R$string.health_sleep_stage_description_desc6);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            long sp2 = TextUnitKt.getSp(16);
            int i6 = com.heytap.health.health_base.R$color.health_base_black;
            long jColorResource = ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0);
            String str4 = SysFontMode.SYS_OPPO_SANS_MEDIUM;
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            String str5 = "create(...)";
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            float f5 = 30;
            arrayList.add(new b5c(string4, sp2, Dp.m4370constructorimpl(f5), jColorResource, FontFamily, null));
            String string5 = attachedActivity.getString(R$string.health_sleep_stage_description_desc7);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            float f6 = 8;
            int i7 = 16;
            FontFamily fontFamily2 = null;
            arrayList.add(new b5c(string5, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f6), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string6 = attachedActivity.getString(R$string.health_sleep_stage_description_desc11);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new b5c(string6, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string7 = attachedActivity.getString(R$string.health_sleep_stage_description_desc8);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            arrayList.add(new b5c(string7, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string8 = attachedActivity.getString(R$string.health_sleep_stage_description_desc9);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            arrayList.add(new b5c(string8, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string9 = attachedActivity.getString(R$string.health_sleep_stage_description_desc10);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            arrayList.add(new b5c(string9, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string10 = attachedActivity.getString(R$string.health_sleep_stage_description_desc12);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            arrayList.add(new b5c(string10, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily2, i7, defaultConstructorMarker));
            String string11 = attachedActivity.getString(R$string.health_sleep_deep_prop_title_v2);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            long sp3 = TextUnitKt.getSp(16);
            long jColorResource2 = ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0);
            float fM4370constructorimpl = Dp.m4370constructorimpl(f5);
            Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            arrayList.add(new b5c(string11, sp3, fM4370constructorimpl, jColorResource2, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), null));
            String string12 = attachedActivity.getString(R$string.health_sleep_stage_description_desc14);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            int i8 = 16;
            FontFamily fontFamily3 = null;
            arrayList.add(new b5c(string12, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f6), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily3, i8, defaultConstructorMarker));
            String string13 = attachedActivity.getString(R$string.health_sleep_stage_description_desc15_1);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
            arrayList.add(new b5c(string13, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily3, i8, defaultConstructorMarker));
            String string14 = attachedActivity.getString(R$string.health_sleep_stage_description_desc16);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
            arrayList.add(new b5c(string14, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily3, i8, defaultConstructorMarker));
            String string15 = attachedActivity.getString(R$string.health_sleep_stage_description_desc17);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
            arrayList.add(new b5c(string15, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily3, i8, defaultConstructorMarker));
            String string16 = attachedActivity.getString(R$string.health_sleep_lightly_prop_title_v2);
            Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
            long sp4 = TextUnitKt.getSp(16);
            long jColorResource3 = ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0);
            float fM4370constructorimpl2 = Dp.m4370constructorimpl(f5);
            Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
            arrayList.add(new b5c(string16, sp4, fM4370constructorimpl2, jColorResource3, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), null));
            String string17 = attachedActivity.getString(R$string.health_sleep_stage_description_desc_v1);
            Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
            int i9 = 16;
            FontFamily fontFamily4 = null;
            arrayList.add(new b5c(string17, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f6), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily4, i9, defaultConstructorMarker));
            String string18 = attachedActivity.getString(R$string.health_sleep_stage_description_desc_v2);
            Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
            arrayList.add(new b5c(string18, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily4, i9, defaultConstructorMarker));
            String string19 = attachedActivity.getString(R$string.health_sleep_stage_description_desc21);
            Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
            arrayList.add(new b5c(string19, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily4, i9, defaultConstructorMarker));
            String string20 = attachedActivity.getString(R$string.health_sleep_stage_description_desc22);
            Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
            long sp5 = TextUnitKt.getSp(16);
            long jColorResource4 = ColorResources_androidKt.colorResource(i6, composerStartRestartGroup, 0);
            float fM4370constructorimpl3 = Dp.m4370constructorimpl(f5);
            Typeface typefaceCreate4 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
            arrayList.add(new b5c(string20, sp5, fM4370constructorimpl3, jColorResource4, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), null));
            String string21 = attachedActivity.getString(R$string.health_sleep_stage_description_desc23);
            Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
            int i10 = 16;
            FontFamily fontFamily5 = null;
            arrayList.add(new b5c(string21, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f6), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily5, i10, defaultConstructorMarker));
            String string22 = attachedActivity.getString(R$string.health_sleep_stage_description_desc24);
            Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
            arrayList.add(new b5c(string22, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily5, i10, defaultConstructorMarker));
            String string23 = attachedActivity.getString(R$string.health_sleep_stage_description_desc25);
            Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
            arrayList.add(new b5c(string23, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily5, i10, defaultConstructorMarker));
            String string24 = attachedActivity.getString(R$string.health_sleep_stage_description_desc26);
            Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
            arrayList.add(new b5c(string24, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily5, i10, defaultConstructorMarker));
            String string25 = attachedActivity.getString(R$string.health_sleep_stage_description_desc27);
            Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
            arrayList.add(new b5c(string25, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f4), ColorResources_androidKt.colorResource(i4, composerStartRestartGroup, 0), fontFamily5, i10, defaultConstructorMarker));
            float f7 = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(Modifier.INSTANCE, Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(40));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            String str6 = "getString(...)";
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1332675928);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                b5c b5cVar = (b5c) it2.next();
                if (Intrinsics.areEqual(b5cVar.getText(), attachedActivity.getString(R$string.health_sleep_stage_description_desc22))) {
                    composerStartRestartGroup.startReplaceGroup(-1294474839);
                    if (Dp.m4375equalsimpl0(b5cVar.getMarginTop(), Dp.m4370constructorimpl(0))) {
                        composerStartRestartGroup.startReplaceGroup(-1306346134);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1294458006);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, b5cVar.getMarginTop()), composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    Composer.Companion companion2 = Composer.INSTANCE;
                    if (objRememberedValue == companion2.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Rect.INSTANCE.getZero(), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue;
                    float f8 = f4;
                    long jC = b5cVar.getAndroidx.media3.extractor.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String();
                    String strE = b5cVar.getText();
                    int i11 = i2;
                    long jA = b5cVar.getColor();
                    float f9 = f5;
                    FontFamily fontFamilyB = b5cVar.getAndroidx.media3.extractor.text.ttml.TtmlNode.ATTR_TTS_FONT_FAMILY java.lang.String();
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    it = it2;
                    if (objRememberedValue2 == companion2.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ydj
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SleepStageDescriptionActivity.Ea(mutableState, (LayoutCoordinates) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion3, (Function1) objRememberedValue2);
                    Composer composer3 = composerStartRestartGroup;
                    f2 = f9;
                    f3 = f6;
                    f = f8;
                    i3 = i11;
                    str2 = str5;
                    TextKt.m1514Text4IGK_g(strE, modifierOnGloballyPositioned, jA, jC, (FontStyle) null, (FontWeight) null, fontFamilyB, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 48, 0, 130992);
                    composerStartRestartGroup = composer3;
                    this.remTop = ((Rect) mutableState.getValue()).getTop();
                    f2b.c("SleepStageDescriptionActivity", "left:" + ((Rect) mutableState.getValue()).getLeft() + " ,top:" + ((Rect) mutableState.getValue()).getTop() + " ,right:" + ((Rect) mutableState.getValue()).getRight() + " ,bottom:" + ((Rect) mutableState.getValue()).getBottom() + " ,width:" + ((Rect) mutableState.getValue()).getWidth() + " ,height:" + ((Rect) mutableState.getValue()).getHeight());
                    composerStartRestartGroup.endReplaceGroup();
                    str = str4;
                    str3 = str6;
                } else {
                    it = it2;
                    i3 = i2;
                    f = f4;
                    str = str4;
                    f2 = f5;
                    str2 = str5;
                    f3 = f6;
                    str3 = str6;
                    composerStartRestartGroup.startReplaceGroup(-1293420467);
                    pt8.r(b5cVar, composerStartRestartGroup, b5c.f);
                    composerStartRestartGroup.endReplaceGroup();
                }
                str6 = str3;
                str4 = str;
                it2 = it;
                f5 = f2;
                f6 = f3;
                f4 = f;
                i2 = i3;
                str5 = str2;
            }
            int i12 = i2;
            float f10 = f4;
            String str7 = str4;
            float f11 = f5;
            String str8 = str5;
            float f12 = f6;
            String str9 = str6;
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f10)), composerStartRestartGroup, 6);
            int i13 = i12 & 126;
            xa(attachedActivity, composerStartRestartGroup, i13);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f11)), composerStartRestartGroup, 6);
            String string26 = attachedActivity.getString(R$string.health_sleep_awake);
            Intrinsics.checkNotNullExpressionValue(string26, str9);
            long sp6 = TextUnitKt.getSp(16);
            int i14 = com.heytap.health.health_base.R$color.health_base_black;
            long jColorResource5 = ColorResources_androidKt.colorResource(i14, composerStartRestartGroup, 0);
            Typeface typefaceCreate5 = Typeface.create(str7, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate5, str8);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(string26, (Modifier) null, jColorResource5, sp6, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f12)), composer2, 6);
            String string27 = attachedActivity.getString(R$string.health_sleep_stage_description_desc31);
            Intrinsics.checkNotNullExpressionValue(string27, str9);
            long sp7 = TextUnitKt.getSp(14);
            int i15 = com.heytap.health.health_base.R$color.health_base_black_55alpha;
            TextKt.m1514Text4IGK_g(string27, (Modifier) null, ColorResources_androidKt.colorResource(i15, composer2, 0), sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f10)), composer2, 6);
            String string28 = attachedActivity.getString(R$string.health_sleep_stage_description_desc32);
            Intrinsics.checkNotNullExpressionValue(string28, str9);
            TextKt.m1514Text4IGK_g(string28, (Modifier) null, ColorResources_androidKt.colorResource(i15, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f10)), composer2, 6);
            String string29 = attachedActivity.getString(R$string.health_sleep_stage_description_desc33);
            Intrinsics.checkNotNullExpressionValue(string29, str9);
            TextKt.m1514Text4IGK_g(string29, (Modifier) null, ColorResources_androidKt.colorResource(i15, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f10)), composer2, 6);
            String string30 = attachedActivity.getString(R$string.health_sleep_stage_description_desc34);
            Intrinsics.checkNotNullExpressionValue(string30, str9);
            TextKt.m1514Text4IGK_g(string30, (Modifier) null, ColorResources_androidKt.colorResource(i15, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            Fa(attachedActivity, composer2, i13);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f11)), composer2, 6);
            String string31 = attachedActivity.getString(R$string.health_sleep_stage_description_desc47);
            Intrinsics.checkNotNullExpressionValue(string31, str9);
            long sp8 = TextUnitKt.getSp(16);
            long jColorResource6 = ColorResources_androidKt.colorResource(i14, composer2, 0);
            Typeface typefaceCreate6 = Typeface.create(str7, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate6, str8);
            TextKt.m1514Text4IGK_g(string31, (Modifier) null, jColorResource6, sp8, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate6), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion4, Dp.m4370constructorimpl(f12)), composer2, 6);
            String string32 = attachedActivity.getString(R$string.health_sleep_stage_description_desc48);
            Intrinsics.checkNotNullExpressionValue(string32, str9);
            TextKt.m1514Text4IGK_g(string32, (Modifier) null, ColorResources_androidKt.colorResource(i15, composer2, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zdj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepStageDescriptionActivity.Da(this.i, attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Fa(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1043176864);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1043176864, i2, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.SleepStage (SleepStageDescriptionActivity.kt:344)");
            }
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(30)), composerStartRestartGroup, 6);
            String string = attachedActivity.getString(R$string.health_sleep_stage_description_desc35);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            long sp = TextUnitKt.getSp(16);
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.health_base.R$color.health_base_black, composerStartRestartGroup, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(string, (Modifier) null, jColorResource, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            AndroidView_androidKt.AndroidView(new Function1() { // from class: com.oplus.aiunit.vision.bej
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepStageDescriptionActivity.Ga(objectRef, objectRef2, objectRef3, objectRef4, (Context) obj);
                }
            }, null, new Function1() { // from class: com.oplus.aiunit.vision.cej
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SleepStageDescriptionActivity.Ha(objectRef, objectRef2, objectRef3, objectRef4, (View) obj);
                }
            }, composer2, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dej
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepStageDescriptionActivity.Ia(this.i, attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-909083975, true, new Function2() { // from class: com.oplus.aiunit.vision.vdj
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepStageDescriptionActivity.Ja(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (getIntent().getIntExtra("sleep_show_index", -1) == 4) {
            f2b.o("SleepStageDescriptionActivity", "ScrollView is notNull, remTop:" + this.remTop);
            this.scrollY.setValue(Integer.valueOf((int) this.remTop));
        }
    }

    @Composable
    public final void xa(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-531724236);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-531724236, i, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.ClickableText (SleepStageDescriptionActivity.kt:337)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.aej
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepStageDescriptionActivity.ya(this.i, attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void za(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        final AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-329151227);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            appCompatActivity = attachedActivity;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-329151227, i2, -1, "com.heytap.health.sleep.description.SleepStageDescriptionActivity.ContentView (SleepStageDescriptionActivity.kt:76)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = attachedActivity.getString(R$string.health_sleep_stage);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pt8.n(attachedActivity, true, string, composerStartRestartGroup, (i2 & 14) | 48);
            appCompatActivity = attachedActivity;
            pt8.i(this.scrollY, appCompatActivity, ComposableLambdaKt.rememberComposableLambda(-609401041, true, new Function2() { // from class: com.oplus.aiunit.vision.wdj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepStageDescriptionActivity.Aa(this.i, attachedActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.xdj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepStageDescriptionActivity.Ba(this.i, appCompatActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
