package com.heytap.health.sleep.description;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.b5c;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.pt8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sleep/SleepBreathRateDescriptionActivity")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/sleep/description/SleepBreathRateDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "xa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "allowViewSizeControl", "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "sa", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/compose/runtime/Composer;I)V", "va", "(Landroidx/compose/runtime/Composer;I)V", "", "Lcom/oplus/aiunit/vision/b5c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "getMessageList", "()Ljava/util/List;", "messageList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepBreathRateDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepBreathRateDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepBreathRateDescriptionActivity\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n154#2:137\n154#2:138\n154#2:139\n154#2:140\n154#2:141\n154#2:142\n154#2:143\n154#2:185\n154#2:186\n154#2:187\n154#2:188\n73#3,7:144\n80#3:179\n84#3:184\n74#3,6:189\n80#3:223\n84#3:230\n78#4,11:151\n91#4:183\n78#4,11:195\n91#4:229\n456#5,8:162\n464#5,3:176\n467#5,3:180\n456#5,8:206\n464#5,3:220\n467#5,3:226\n3737#6,6:170\n3737#6,6:214\n1869#7,2:224\n*S KotlinDebug\n*F\n+ 1 SleepBreathRateDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepBreathRateDescriptionActivity\n*L\n58#1:137\n65#1:138\n73#1:139\n80#1:140\n87#1:141\n94#1:142\n101#1:143\n126#1:185\n127#1:186\n128#1:187\n129#1:188\n115#1:144,7\n115#1:179\n115#1:184\n126#1:189,6\n126#1:223\n126#1:230\n115#1:151,11\n115#1:183\n126#1:195,11\n126#1:229\n115#1:162,8\n115#1:176,3\n115#1:180,3\n126#1:206,8\n126#1:220,3\n126#1:226,3\n115#1:170,6\n126#1:214,6\n130#1:224,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepBreathRateDescriptionActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<b5c> messageList = new ArrayList();

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ta(SleepBreathRateDescriptionActivity sleepBreathRateDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1437667479, i, -1, "com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity.ContentView.<anonymous>.<anonymous> (SleepBreathRateDescriptionActivity.kt:118)");
            }
            sleepBreathRateDescriptionActivity.va(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ua(SleepBreathRateDescriptionActivity sleepBreathRateDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepBreathRateDescriptionActivity.sa(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit wa(SleepBreathRateDescriptionActivity sleepBreathRateDescriptionActivity, int i, Composer composer, int i2) {
        sleepBreathRateDescriptionActivity.va(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private final void xa() {
        this.messageList.clear();
        List<b5c> list = this.messageList;
        String string = getString(R$string.health_sleep_breath_rate_description_desc1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        long sp = TextUnitKt.getSp(16);
        Resources resources = getResources();
        int i = R$color.health_base_black;
        long jColor = ColorKt.Color(resources.getColor(i, getTheme()));
        Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        list.add(new b5c(string, sp, 0.0f, jColor, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 4, null));
        List<b5c> list2 = this.messageList;
        String string2 = getString(R$string.health_sleep_breath_rate_description_desc2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        long sp2 = TextUnitKt.getSp(14);
        Resources resources2 = getResources();
        int i2 = R$color.health_base_black_55alpha;
        long jColor2 = ColorKt.Color(resources2.getColor(i2, getTheme()));
        float f = 8;
        int i3 = 16;
        DefaultConstructorMarker defaultConstructorMarker = null;
        FontFamily fontFamily = null;
        list2.add(new b5c(string2, sp2, Dp.m4370constructorimpl(f), jColor2, fontFamily, i3, defaultConstructorMarker));
        List<b5c> list3 = this.messageList;
        String string3 = getString(R$string.health_sleep_breath_rate_description_desc3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        float f2 = 12;
        list3.add(new b5c(string3, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i2, getTheme())), fontFamily, i3, defaultConstructorMarker));
        List<b5c> list4 = this.messageList;
        String string4 = getString(R$string.health_sleep_breath_rate_description_desc4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        long sp3 = TextUnitKt.getSp(16);
        long jColor3 = ColorKt.Color(getResources().getColor(i, getTheme()));
        Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
        list4.add(new b5c(string4, sp3, Dp.m4370constructorimpl(30), jColor3, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), null));
        List<b5c> list5 = this.messageList;
        String string5 = getString(R$string.health_sleep_breath_rate_description_desc5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        int i4 = 16;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        FontFamily fontFamily2 = null;
        list5.add(new b5c(string5, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i2, getTheme())), fontFamily2, i4, defaultConstructorMarker2));
        List<b5c> list6 = this.messageList;
        String string6 = getString(R$string.health_sleep_breath_rate_description_desc6);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        list6.add(new b5c(string6, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i2, getTheme())), fontFamily2, i4, defaultConstructorMarker2));
        List<b5c> list7 = this.messageList;
        String string7 = getString(R$string.health_sleep_breath_rate_description_desc7);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        list7.add(new b5c(string7, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i2, getTheme())), fontFamily2, i4, defaultConstructorMarker2));
        List<b5c> list8 = this.messageList;
        String string8 = getString(R$string.health_sleep_breath_rate_description_desc8);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        list8.add(new b5c(string8, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i2, getTheme())), fontFamily2, i4, defaultConstructorMarker2));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ya(SleepBreathRateDescriptionActivity sleepBreathRateDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1536605811, i, -1, "com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity.onCreate.<anonymous> (SleepBreathRateDescriptionActivity.kt:39)");
            }
            sleepBreathRateDescriptionActivity.sa(sleepBreathRateDescriptionActivity, composer, 0);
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
        xa();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1536605811, true, new Function2() { // from class: com.oplus.aiunit.vision.zui
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepBreathRateDescriptionActivity.ya(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void sa(@NotNull AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        final AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2057412161);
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
                ComposerKt.traceEventStart(-2057412161, i2, -1, "com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity.ContentView (SleepBreathRateDescriptionActivity.kt:113)");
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
            String string = attachedActivity.getString(R$string.health_sleep_breath_rate);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pt8.n(attachedActivity, true, string, composerStartRestartGroup, (i2 & 14) | 48);
            appCompatActivity = attachedActivity;
            pt8.i(null, appCompatActivity, ComposableLambdaKt.rememberComposableLambda(-1437667479, true, new Function2() { // from class: com.oplus.aiunit.vision.avi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepBreathRateDescriptionActivity.ta(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | RendererCapabilities.DECODER_SUPPORT_MASK, 1);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bvi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepBreathRateDescriptionActivity.ua(this.i, appCompatActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void va(@Nullable Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1528076703);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1528076703, i2, -1, "com.heytap.health.sleep.description.SleepBreathRateDescriptionActivity.Description (SleepBreathRateDescriptionActivity.kt:124)");
            }
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(dv0.c(Modifier.INSTANCE), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(40));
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
            composerStartRestartGroup.startReplaceGroup(996236114);
            Iterator<T> it = this.messageList.iterator();
            while (it.hasNext()) {
                pt8.r((b5c) it.next(), composerStartRestartGroup, b5c.f);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cvi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepBreathRateDescriptionActivity.wa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
