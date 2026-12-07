package com.heytap.sports.record.stat.card;

import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.camera.video.AudioStats;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$plurals;
import com.heytap.health.health_base.R$string;
import com.heytap.sporthealth.blib.compose.composable.PieChartKt;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.record.stat.card.AllSportModeStatChartCardKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.AllSportModeChatBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.zpk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Typography;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u0011\u001a\u00020\u00052 \u0010\r\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\t\u0018\u00010\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006$²\u0006\u000e\u0010!\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/v80;", "data", "Landroidx/compose/runtime/MutableState;", "", "defaultGroupByIndex", "", "w", "(Lcom/oplus/aiunit/vision/v80;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/Composer;I)V", "", "Lkotlin/Triple;", "", "Landroidx/compose/ui/graphics/Color;", "", "sportList", "percentList", "emptyColor", "bgColor", "n", "(Ljava/util/List;Ljava/util/List;JJLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "text", "", "select", "Lkotlin/Function0;", "clickCallBack", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "percent", "lineColor", "itemTitle", "r", "(FJLjava/lang/String;Landroidx/compose/runtime/Composer;I)V", "selectIndex", "percentPre", "percentReal", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAllSportModeStatChartCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllSportModeStatChartCard.kt\ncom/heytap/sports/record/stat/card/AllSportModeStatChartCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,510:1\n154#2:511\n154#2:588\n154#2:659\n154#2:660\n154#2:672\n154#2:679\n154#2:701\n154#2:703\n154#2:715\n154#2:716\n154#2:763\n164#2:764\n164#2:765\n154#2:766\n164#2:767\n154#2:768\n154#2:775\n154#2:821\n154#2:822\n154#2:829\n154#2:864\n154#2:958\n154#2:959\n154#2:960\n74#3,6:512\n80#3:546\n74#3,6:553\n80#3:587\n84#3:695\n84#3:708\n74#3,6:776\n80#3:810\n84#3:815\n73#3,7:870\n80#3:905\n84#3:1004\n78#4,11:518\n78#4,11:559\n78#4,11:595\n78#4,11:630\n91#4:664\n91#4:689\n91#4:694\n91#4:707\n78#4,11:728\n78#4,11:782\n91#4:814\n91#4:819\n78#4,11:835\n91#4:868\n78#4,11:877\n78#4,11:924\n91#4:956\n78#4,11:966\n91#4:998\n91#4:1003\n456#5,8:529\n464#5,3:543\n456#5,8:570\n464#5,3:584\n456#5,8:606\n464#5,3:620\n456#5,8:641\n464#5,3:655\n467#5,3:661\n467#5,3:686\n467#5,3:691\n467#5,3:704\n456#5,8:739\n464#5,3:753\n456#5,8:793\n464#5,3:807\n467#5,3:811\n467#5,3:816\n456#5,8:846\n464#5,3:860\n467#5,3:865\n456#5,8:888\n464#5,3:902\n456#5,8:935\n464#5,3:949\n467#5,3:953\n456#5,8:977\n464#5,3:991\n467#5,3:995\n467#5,3:1000\n3737#6,6:537\n3737#6,6:578\n3737#6,6:614\n3737#6,6:649\n3737#6,6:747\n3737#6,6:801\n3737#6,6:854\n3737#6,6:896\n3737#6,6:943\n3737#6,6:985\n1225#7,6:547\n1225#7,6:666\n1225#7,6:673\n1225#7,6:680\n1225#7,6:709\n1225#7,6:717\n1225#7,6:757\n1225#7,6:769\n1225#7,6:823\n1225#7,6:906\n1225#7,6:912\n87#8,6:589\n93#8:623\n87#8,6:624\n93#8:658\n97#8:665\n97#8:690\n87#8,6:918\n93#8:952\n97#8:957\n1#9:696\n1869#10,2:697\n1878#10,2:699\n1880#10:702\n69#11,5:723\n74#11:756\n78#11:820\n69#11,5:830\n74#11:863\n78#11:869\n69#11,5:961\n74#11:994\n78#11:999\n81#12:1005\n107#12,2:1006\n81#12:1008\n107#12,2:1009\n81#12:1011\n*S KotlinDebug\n*F\n+ 1 AllSportModeStatChartCard.kt\ncom/heytap/sports/record/stat/card/AllSportModeStatChartCardKt\n*L\n143#1:511\n205#1:588\n230#1:659\n247#1:660\n263#1:672\n270#1:679\n314#1:701\n337#1:703\n360#1:715\n362#1:716\n376#1:763\n377#1:764\n378#1:765\n379#1:766\n380#1:767\n382#1:768\n393#1:775\n435#1:821\n437#1:822\n443#1:829\n449#1:864\n496#1:958\n498#1:959\n499#1:960\n138#1:512,6\n138#1:546\n194#1:553,6\n194#1:587\n194#1:695\n138#1:708\n391#1:776,6\n391#1:810\n391#1:815\n462#1:870,7\n462#1:905\n462#1:1004\n138#1:518,11\n194#1:559,11\n202#1:595,11\n208#1:630,11\n208#1:664\n202#1:689\n194#1:694\n138#1:707\n358#1:728,11\n391#1:782,11\n391#1:814\n358#1:819\n433#1:835,11\n433#1:868\n462#1:877,11\n474#1:924,11\n474#1:956\n494#1:966,11\n494#1:998\n462#1:1003\n138#1:529,8\n138#1:543,3\n194#1:570,8\n194#1:584,3\n202#1:606,8\n202#1:620,3\n208#1:641,8\n208#1:655,3\n208#1:661,3\n202#1:686,3\n194#1:691,3\n138#1:704,3\n358#1:739,8\n358#1:753,3\n391#1:793,8\n391#1:807,3\n391#1:811,3\n358#1:816,3\n433#1:846,8\n433#1:860,3\n433#1:865,3\n462#1:888,8\n462#1:902,3\n474#1:935,8\n474#1:949,3\n474#1:953,3\n494#1:977,8\n494#1:991,3\n494#1:995,3\n462#1:1000,3\n138#1:537,6\n194#1:578,6\n202#1:614,6\n208#1:649,6\n358#1:747,6\n391#1:801,6\n433#1:854,6\n462#1:896,6\n474#1:943,6\n494#1:985,6\n145#1:547,6\n256#1:666,6\n263#1:673,6\n270#1:680,6\n354#1:709,6\n363#1:717,6\n369#1:757,6\n387#1:769,6\n438#1:823,6\n463#1:906,6\n470#1:912,6\n202#1:589,6\n202#1:623\n208#1:624,6\n208#1:658\n208#1:665\n202#1:690\n474#1:918,6\n474#1:952\n474#1:957\n286#1:697,2\n312#1:699,2\n312#1:702\n358#1:723,5\n358#1:756\n358#1:820\n433#1:830,5\n433#1:863\n433#1:869\n494#1:961,5\n494#1:994\n494#1:999\n145#1:1005\n145#1:1006,2\n463#1:1008\n463#1:1009,2\n466#1:1011\n*E\n"})
/* loaded from: classes7.dex */
public final class AllSportModeStatChartCardKt {
    public static final Unit A(MutableState mutableState) {
        pqc.a().a("moduleid", 5).a("position1", 3).b();
        B(mutableState, 2);
        return Unit.INSTANCE;
    }

    public static final void B(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    public static final Unit C(AllSportModeChatBean allSportModeChatBean, MutableState mutableState, int i, Composer composer, int i2) throws Resources.NotFoundException {
        w(allSportModeChatBean, mutableState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(Modifier modifier, final String str, final boolean z, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1901953693);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1901953693, i3, -1, "com.heytap.sports.record.stat.card.ModeTypeButton (AllSportModeStatChartCard.kt:429)");
            }
            long jColor = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4294967295L) : ColorKt.Color(4278190080L);
            long jColor2 = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color(4278190080L) : ColorKt.Color(4294967295L);
            Modifier modifierM610widthInVpY3zN4$default = SizeKt.m610widthInVpY3zN4$default(SizeKt.wrapContentWidth$default(SizeKt.m589height3ABfNKs(modifier4, Dp.m4370constructorimpl(26)), null, false, 3, null), Dp.m4370constructorimpl(52), 0.0f, 2, null);
            boolean z2 = (i3 & 7168) == 2048;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.c90
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AllSportModeStatChartCardKt.l(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifierM610widthInVpY3zN4$default, null, (Function0) objRememberedValue, 1, null), z ? jColor : Color.m2058copywmQWz5c$default(jColor, 0.04f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14)));
            Alignment center = Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(1), 0.0f, 2, null);
            long sp = TextUnitKt.getSp(12);
            if (!z) {
                jColor2 = Color.m2058copywmQWz5c$default(jColor, 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            long j = jColor2;
            Modifier modifier5 = modifier4;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, modifierM556paddingVpY3zN4$default, j, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 3) & 14) | 3120, 0, 130992);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.d90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AllSportModeStatChartCardKt.m(modifier3, str, z, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit m(Modifier modifier, String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        k(modifier, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void n(final List<Triple<Float, Color, String>> list, List<Float> list2, final long j, final long j2, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        final List<Float> list3;
        Composer composer2;
        Triple triple;
        Float f;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1796064745);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            list3 = list2;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1796064745, i2, -1, "com.heytap.sports.record.stat.card.PieChartBox (AllSportModeStatChartCard.kt:347)");
            }
            f2b.c("PieChartBox", "PieChartBox() recompose");
            long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 4294967295L : 4278190080L);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(5), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(208));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.e90
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AllSportModeStatChartCardKt.o(mutableState2, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM589height3ABfNKs, (Function1) objRememberedValue2);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment center = companion3.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierOnSizeChanged);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.startMovableGroup(-719554613, list);
            float fM4370constructorimpl = Dp.m4370constructorimpl(80);
            float fM4370constructorimpl2 = Dp.m4370constructorimpl((float) 30.5d);
            float fM4370constructorimpl3 = Dp.m4370constructorimpl((float) 2.3d);
            float fM4370constructorimpl4 = Dp.m4370constructorimpl(6);
            float fM4370constructorimpl5 = Dp.m4370constructorimpl((float) 1.2d);
            float fM4370constructorimpl6 = Dp.m4370constructorimpl(0);
            int iIntValue = ((Number) mutableState2.getValue()).intValue();
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                mutableState = mutableState3;
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.f90
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AllSportModeStatChartCardKt.p(mutableState, ((Integer) obj).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState = mutableState3;
            }
            MutableState mutableState4 = mutableState;
            PieChartKt.o(list, fM4370constructorimpl, fM4370constructorimpl2, fM4370constructorimpl3, fM4370constructorimpl4, fM4370constructorimpl5, true, fM4370constructorimpl6, iIntValue, mutableState4, j2, j, 0.0f, (Function1) objRememberedValue4, composerStartRestartGroup, (i2 & 14) | 819686832, ((i2 >> 9) & 14) | ConfigPackage.FRAME_SIZE_4 | ((i2 >> 3) & 112), 4096);
            composerStartRestartGroup.endMovableGroup();
            Modifier modifierM608width3ABfNKs = SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(90));
            Alignment.Horizontal centerHorizontally = companion3.getCenterHorizontally();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM608width3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            List<Triple<Float, Color, String>> list4 = list;
            if (list4 == null || list4.isEmpty()) {
                list3 = list2;
                composerStartRestartGroup.startReplaceGroup(-1487192259);
                String strStringResource = StringResources_androidKt.stringResource(R$string.health_base_no_data, composerStartRestartGroup, 0);
                long sp = TextUnitKt.getSp(14);
                Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColor, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130482);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1486771496);
                list3 = list2;
                String str = "\u202a" + c3d.g((list3 == null || (f = (Float) CollectionsKt.getOrNull(list3, ((Number) mutableState4.getValue()).intValue())) == null) ? 0.0f : f.floatValue()) + "%\u202c";
                long sp2 = TextUnitKt.getSp(20);
                TextAlign.Companion companion5 = TextAlign.INSTANCE;
                int iM4262getCentere0LSkKk = companion5.m4262getCentere0LSkKk();
                Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                TextKt.m1514Text4IGK_g(str, (Modifier) null, jColor, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130482);
                String strStringResource2 = (list == null || (triple = (Triple) CollectionsKt.getOrNull(list, ((Number) mutableState4.getValue()).intValue())) == null) ? null : (String) triple.getThird();
                if (strStringResource2 == null) {
                    composerStartRestartGroup.startReplaceGroup(921885511);
                    strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_sport_mode, composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(921883899);
                }
                composerStartRestartGroup.endReplaceGroup();
                String str2 = strStringResource2;
                long sp3 = TextUnitKt.getSp(14);
                int iM4262getCentere0LSkKk2 = companion5.m4262getCentere0LSkKk();
                int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                Typeface typefaceCreate3 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(str2, (Modifier) null, jColor, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, TextAlign.m4255boximpl(iM4262getCentere0LSkKk2), 0L, iM4312getEllipsisgIe3tQ8, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 3120, 120242);
                composerStartRestartGroup.endReplaceGroup();
            }
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AllSportModeStatChartCardKt.q(list, list3, j, j2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit o(MutableState mutableState, IntSize intSize) {
        mutableState.setValue(Integer.valueOf(IntSize.m4540getWidthimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    public static final Unit p(MutableState mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit q(List list, List list2, long j, long j2, int i, Composer composer, int i2) {
        n(list, list2, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void r(final float f, final long j, final String str, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(311522714);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(311522714, i2, -1, "com.heytap.sports.record.stat.card.SportPercentItem (AllSportModeStatChartCard.kt:458)");
            }
            long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 4294967295L : 4278190080L);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            int i3 = i2;
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(s(mutableState), AnimationSpecKt.tween$default(750, 0, new CubicBezierEasing(0.2f, 0.0f, 0.2f, 1.0f), 2, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
            Unit unit = Unit.INSTANCE;
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new AllSportModeStatChartCardKt$SportPercentItem$1$1$1(f, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Modifier modifierAlignByBaseline = rowScopeInstance.alignByBaseline(companion);
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(str, modifierAlignByBaseline, jColor, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 6) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130992);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            String str2 = "\u202a" + c3d.g(f) + "%\u202c";
            Modifier modifierAlignByBaseline2 = rowScopeInstance.alignByBaseline(companion);
            long sp2 = TextUnitKt.getSp(14);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(str2, modifierAlignByBaseline2, jColor, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), 0.0f, 1, null), Dp.m4370constructorimpl(10)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(2))), Color.m2058copywmQWz5c$default(jColor, 0.06f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Alignment centerStart = companion2.getCenterStart();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(centerStart, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(companion, u(stateAnimateFloatAsState) / 100.0f), 0.0f, 1, null), j, null, 2, null), composerStartRestartGroup, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.h90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AllSportModeStatChartCardKt.v(f, j, str, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float s(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    public static final void t(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    public static final float u(State<Float> state) {
        return state.getValue().floatValue();
    }

    public static final Unit v(float f, long j, String str, int i, Composer composer, int i2) {
        r(f, j, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void w(final AllSportModeChatBean allSportModeChatBean, final MutableState<Integer> mutableState, Composer composer, final int i) throws Resources.NotFoundException {
        int i2;
        MutableState mutableState2;
        Long lValueOf;
        String strStringResource;
        String strStringResource2;
        Composer.Companion companion;
        long value;
        List<Triple<Float, Color, String>> list;
        long j;
        final MutableState mutableState3;
        Double dValueOf;
        float f;
        Composer composer2;
        ArrayList arrayList;
        Iterator it;
        char c;
        String str;
        String strStringResource3;
        Long lValueOf2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1484716927);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(allSportModeChatBean) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableState) ? 32 : 16;
        }
        int i3 = i2;
        int i4 = 20;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1484716927, i3, -1, "com.heytap.sports.record.stat.card.SportStatChartCard (AllSportModeStatChartCard.kt:133)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
            long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 4294967295L : 4278190080L);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null), jColorResource, null, 2, null), Dp.m4370constructorimpl(16), 0.0f, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion5 = Composer.INSTANCE;
            if (objRememberedValue == companion5.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(mutableState);
                objRememberedValue = mutableState;
            }
            MutableState mutableState4 = (MutableState) objRememberedValue;
            int iX = x(mutableState4);
            AllSportModeChatBean.a countData = iX != 0 ? iX != 1 ? allSportModeChatBean.getCountData() : allSportModeChatBean.getCaloriesData() : allSportModeChatBean.getDurationData();
            composerStartRestartGroup.startMovableGroup(505950238, countData);
            if (countData != null) {
                mutableState2 = mutableState4;
                lValueOf = Long.valueOf((long) zpk.INSTANCE.b(countData.getValue(), countData.getType()));
            } else {
                mutableState2 = mutableState4;
                lValueOf = null;
            }
            composerStartRestartGroup.endMovableGroup();
            int iX2 = x(mutableState2);
            if (iX2 == 0) {
                composerStartRestartGroup.startReplaceGroup(505959076);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.fit_his_static_total_duration, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (iX2 != 1) {
                composerStartRestartGroup.startReplaceGroup(505964660);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sport.R$string.fit_his_static_counts, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(505961557);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.sport.R$string.fit_his_static_consume, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            int iX3 = x(mutableState2);
            if (iX3 == 0) {
                composerStartRestartGroup.startReplaceGroup(505969460);
                strStringResource2 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (iX3 != 1) {
                composerStartRestartGroup.startReplaceGroup(-1494667587);
                strStringResource2 = eq3.b(R$plurals.lib_base_unit_times, (int) (lValueOf != null ? lValueOf.longValue() : 0L), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(505971866);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource2 = cwk.INSTANCE.b((int) (lValueOf != null ? lValueOf.longValue() : 0L));
            }
            AllSportModeChatBean.a aVar = countData;
            if (x(mutableState2) != 0 || aVar == null) {
                companion = companion5;
                composerStartRestartGroup.startReplaceGroup(-1501437863);
                composerStartRestartGroup.endReplaceGroup();
                value = 0;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1494380682);
                companion = companion5;
                value = (long) (aVar.getValue() / 60000);
                if (value < 60) {
                    composerStartRestartGroup.startReplaceGroup(-1494278010);
                    String strStringResource4 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composerStartRestartGroup, 0);
                    Long lValueOf3 = Long.valueOf(value);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource2 = strStringResource4;
                    lValueOf = lValueOf3;
                } else {
                    if (value == 60) {
                        composerStartRestartGroup.startReplaceGroup(-1494137766);
                        strStringResource3 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time_unit_hour, composerStartRestartGroup, 0);
                        lValueOf2 = Long.valueOf(value / 60);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1493974489);
                        strStringResource3 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composerStartRestartGroup, 0);
                        lValueOf2 = Long.valueOf(value % 60);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    strStringResource2 = strStringResource3;
                    lValueOf = lValueOf2;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, Color.m2058copywmQWz5c$default(jColor, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 131058);
            Composer composer3 = composerStartRestartGroup;
            float f2 = 4;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composer3.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composer3, 48);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
            Long l = lValueOf;
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer3);
            long j2 = value;
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null);
            composer3.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composer3, 0);
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
            if (composer3.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor4);
            } else {
                composer3.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer3);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            composer3.startReplaceableGroup(2058660585);
            if (aVar == null) {
                composer3.startReplaceGroup(547737764);
                String strStringResource5 = StringResources_androidKt.stringResource(R$string.health_base_no_data, composer3, 0);
                long sp = TextUnitKt.getSp(20);
                long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                list = null;
                TextKt.m1514Text4IGK_g(strStringResource5, (Modifier) null, jM2058copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                composer3.endReplaceGroup();
            } else {
                list = null;
                composer3.startReplaceGroup(548221984);
                if (x(mutableState2) != 0 || j2 <= 60) {
                    j = jColor;
                    composer3.startReplaceGroup(539547223);
                } else {
                    composer3.startReplaceGroup(548256456);
                    String strI = c3d.i(j2 / 60);
                    Modifier modifierAlignByBaseline = rowScopeInstance.alignByBaseline(companion2);
                    long sp2 = TextUnitKt.getSp(34);
                    long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                    Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                    TextKt.m1514Text4IGK_g(strI, modifierAlignByBaseline, jM2058copywmQWz5c$default2, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    String strStringResource6 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time_unit_hour, composer3, 0);
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion2), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
                    long sp3 = TextUnitKt.getSp(14);
                    long jM2058copywmQWz5c$default3 = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                    j = jColor;
                    Typeface typefaceCreate3 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                    TextKt.m1514Text4IGK_g(strStringResource6, modifierM558paddingqDBjuR0$default2, jM2058copywmQWz5c$default3, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                }
                composer3.endReplaceGroup();
                String strI2 = c3d.i(l != null ? l.longValue() : 0L);
                Modifier modifierAlignByBaseline2 = rowScopeInstance.alignByBaseline(companion2);
                long sp4 = TextUnitKt.getSp(34);
                long j3 = j;
                long jM2058copywmQWz5c$default4 = Color.m2058copywmQWz5c$default(j3, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                Typeface typefaceCreate4 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
                TextKt.m1514Text4IGK_g(strI2, modifierAlignByBaseline2, jM2058copywmQWz5c$default4, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion2), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
                long sp5 = TextUnitKt.getSp(14);
                long jM2058copywmQWz5c$default5 = Color.m2058copywmQWz5c$default(j3, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                Typeface typefaceCreate5 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
                TextKt.m1514Text4IGK_g(strStringResource2, modifierM558paddingqDBjuR0$default3, jM2058copywmQWz5c$default5, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composer3 = composer3;
                composer3.endReplaceGroup();
            }
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            String strStringResource7 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_time_duration, composer3, 0);
            boolean z = x(mutableState2) == 0;
            Object objRememberedValue2 = composer3.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                mutableState3 = mutableState2;
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.y80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AllSportModeStatChartCardKt.y(mutableState3);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            } else {
                mutableState3 = mutableState2;
            }
            k(null, strStringResource7, z, (Function0) objRememberedValue2, composer3, ConfigPackage.FRAME_SIZE_4, 1);
            float f3 = 6;
            Modifier modifierM558paddingqDBjuR0$default4 = PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null);
            String strStringResource8 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_day_cal_title, composer3, 0);
            boolean z2 = x(mutableState3) == 1;
            Object objRememberedValue3 = composer3.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.z80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AllSportModeStatChartCardKt.z(mutableState3);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue3);
            }
            k(modifierM558paddingqDBjuR0$default4, strStringResource8, z2, (Function0) objRememberedValue3, composer3, 3078, 0);
            Modifier modifierM558paddingqDBjuR0$default5 = PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null);
            String strStringResource9 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time, composer3, 0);
            boolean z3 = x(mutableState3) == 2;
            Object objRememberedValue4 = composer3.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.a90
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AllSportModeStatChartCardKt.A(mutableState3);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue4);
            }
            Composer composer4 = composer3;
            k(modifierM558paddingqDBjuR0$default5, strStringResource9, z3, (Function0) objRememberedValue4, composer4, 3078, 0);
            composer4.endReplaceableGroup();
            composer4.endNode();
            composer4.endReplaceableGroup();
            composer4.endReplaceableGroup();
            composer4.endReplaceableGroup();
            composer4.endNode();
            composer4.endReplaceableGroup();
            composer4.endReplaceableGroup();
            List<Triple<Float, Color, String>> listA = aVar != null ? aVar.a() : list;
            if (listA != null) {
                Iterator<T> it2 = listA.iterator();
                double dFloatValue = AudioStats.AUDIO_AMPLITUDE_NONE;
                while (it2.hasNext()) {
                    dFloatValue += ((Number) ((Triple) it2.next()).getFirst()).floatValue();
                }
                dValueOf = Double.valueOf(dFloatValue);
            } else {
                dValueOf = list;
            }
            ArrayList arrayList2 = new ArrayList();
            if (listA != null) {
                Iterator it3 = listA.iterator();
                f = 0.0f;
                while (it3.hasNext()) {
                    Iterator it4 = it3;
                    float fFloatValue = new BigDecimal(String.valueOf((100 * ((Number) ((Triple) it3.next()).getFirst()).floatValue()) / (dValueOf != 0 ? dValueOf.doubleValue() : 1.0d))).setScale(1, RoundingMode.HALF_UP).floatValue();
                    f += fFloatValue;
                    arrayList2.add(Float.valueOf(fFloatValue));
                    it3 = it4;
                }
                Unit unit = Unit.INSTANCE;
            } else {
                f = 0.0f;
            }
            int iFloatValue = ((int) (new BigDecimal(String.valueOf(f)).setScale(1, RoundingMode.HALF_UP).floatValue() * 10)) - 1000;
            while (iFloatValue != 0) {
                int i5 = -arrayList2.size();
                if (iFloatValue > arrayList2.size() || i5 > iFloatValue) {
                    break;
                }
                if (iFloatValue > 0) {
                    int i6 = iFloatValue - 1;
                    arrayList2.set(i6, Float.valueOf(new BigDecimal(String.valueOf(((Number) arrayList2.get(i6)).floatValue() - 0.1f)).setScale(1, RoundingMode.HALF_UP).floatValue()));
                    iFloatValue--;
                } else {
                    iFloatValue++;
                    int lastIndex = CollectionsKt.getLastIndex(arrayList2) + iFloatValue;
                    arrayList2.set(lastIndex, Float.valueOf(new BigDecimal(String.valueOf(((Number) arrayList2.get(lastIndex)).floatValue() + 0.1f)).setScale(1, RoundingMode.HALF_UP).floatValue()));
                }
            }
            n(listA, arrayList2, ((Color) CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(4293392338L)), Color.m2049boximpl(ColorKt.Color(4294959575L)), Color.m2049boximpl(ColorKt.Color(4292537599L))}).get(x(mutableState3))).m2069unboximpl(), jColorResource, composer4, 0);
            List<Triple<Float, Color, String>> list2 = listA;
            ArrayList arrayList3 = arrayList2;
            composer2 = composer4;
            if (list2 == null) {
                composer2.startReplaceGroup(-1488212148);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1488212147);
                Iterator it5 = list2.iterator();
                int i7 = 0;
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Triple triple = (Triple) next;
                    if (i7 != 0) {
                        composer2.startReplaceGroup(-567003679);
                        SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(i4)), composer2, 6);
                    } else {
                        composer2.startReplaceGroup(-580251126);
                    }
                    composer2.endReplaceGroup();
                    long jB = (long) zpk.INSTANCE.b(((Number) triple.getFirst()).floatValue(), aVar.getType());
                    String str2 = triple.getThird() + " " + c3d.i(jB) + ((Object) strStringResource2);
                    Float f4 = (Float) CollectionsKt.getOrNull(arrayList3, i7);
                    float fFloatValue2 = f4 != null ? f4.floatValue() : 0.0f;
                    if (aVar.getType() == 600030) {
                        composer2.startReplaceGroup(-566571849);
                        arrayList = arrayList3;
                        it = it5;
                        int iFloatValue2 = (int) (((Number) triple.getFirst()).floatValue() / 3600000);
                        float fFloatValue3 = ((Number) triple.getFirst()).floatValue() / 60000;
                        c = Typography.less;
                        int i9 = (int) (fFloatValue3 % 60);
                        if (iFloatValue2 <= 0) {
                            composer2.startReplaceGroup(-566339721);
                            String strStringResource10 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_recovery_time_unit_min, composer2, 0);
                            Object third = triple.getThird();
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str3 = String.format(strStringResource10, Arrays.copyOf(new Object[]{c3d.h(i9)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            str = third + " " + str3;
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-566123496);
                            String strStringResource11 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_record_recovery_time_unit_hour_min, composer2, 0);
                            Object third2 = triple.getThird();
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            String str4 = String.format(strStringResource11, Arrays.copyOf(new Object[]{c3d.h(iFloatValue2), c3d.h(i9)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            str = third2 + " " + str4;
                            composer2.endReplaceGroup();
                        }
                        str2 = str;
                        composer2.endReplaceGroup();
                    } else {
                        arrayList = arrayList3;
                        it = it5;
                        c = Typography.less;
                        composer2.startReplaceGroup(-580251126);
                        composer2.endReplaceGroup();
                    }
                    String str5 = str2;
                    composer2.startMovableGroup(-1819368898, Float.valueOf(fFloatValue2));
                    r(fFloatValue2, list2.get(0).getSecond().m2069unboximpl(), str5, composer2, 0);
                    composer2.endMovableGroup();
                    i7 = i8;
                    arrayList3 = arrayList;
                    it5 = it;
                    i4 = 20;
                }
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (list2 != null) {
                composer2.startReplaceGroup(-1486906024);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(Modifier.INSTANCE, Dp.m4370constructorimpl(24)), composer2, 6);
            } else {
                composer2.startReplaceGroup(-1501437863);
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.b90
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AllSportModeStatChartCardKt.C(allSportModeChatBean, mutableState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int x(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final Unit y(MutableState mutableState) {
        pqc.a().a("moduleid", 5).a("position1", 1).b();
        B(mutableState, 0);
        return Unit.INSTANCE;
    }

    public static final Unit z(MutableState mutableState) {
        pqc.a().a("moduleid", 5).a("position1", 2).b();
        B(mutableState, 1);
        return Unit.INSTANCE;
    }
}
