package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.router.UnitSystem;
import com.heytap.health.cardiovascular.model.UserBodyInfo;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u001aC\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/cardiovascular/model/UserBodyInfo;", "userInfo", "", "", "riskStrList", "Lkotlin/Function0;", "Lkotlin/Pair;", "nameToAvatarProvider", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/cardiovascular/model/UserBodyInfo;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "percent", DBHealthReviewPlan.TITLE, DataCollection.CONTENT, CmcdData.STREAM_TYPE_LIVE, "(FLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "f", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupUserInfoCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupUserInfoCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupUserInfoComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n154#2:292\n154#2:293\n154#2:329\n154#2:330\n154#2:366\n154#2:367\n154#2:380\n154#2:416\n154#2:510\n154#2:552\n154#2:553\n154#2:554\n154#2:561\n154#2:567\n154#2:603\n154#2:604\n154#2:610\n154#2:611\n154#2:653\n154#2:654\n154#2:655\n74#3,6:294\n80#3:328\n74#3,6:381\n80#3:415\n84#3:421\n84#3:566\n78#4,11:300\n78#4,11:337\n78#4,11:387\n91#4:420\n91#4:425\n78#4,11:433\n91#4:466\n78#4,11:474\n91#4:508\n78#4,11:522\n91#4:559\n91#4:565\n78#4,11:574\n91#4:608\n78#4,11:623\n91#4:660\n456#5,8:311\n464#5,3:325\n456#5,8:348\n464#5,3:362\n456#5,8:398\n464#5,3:412\n467#5,3:417\n467#5,3:422\n456#5,8:444\n464#5,3:458\n467#5,3:463\n456#5,8:485\n464#5,3:499\n467#5,3:505\n456#5,8:533\n464#5,3:547\n467#5,3:556\n467#5,3:562\n456#5,8:585\n464#5,3:599\n467#5,3:605\n456#5,8:634\n464#5,3:648\n467#5,3:657\n3737#6,6:319\n3737#6,6:356\n3737#6,6:406\n3737#6,6:452\n3737#6,6:493\n3737#6,6:541\n3737#6,6:593\n3737#6,6:642\n87#7,6:331\n93#7:365\n97#7:426\n87#7,6:427\n93#7:461\n97#7:467\n87#7,6:468\n93#7:502\n97#7:509\n87#7,6:568\n93#7:602\n97#7:609\n1225#8,6:368\n1225#8,6:374\n77#9:462\n77#9:503\n1#10:504\n62#11,11:511\n73#11:550\n77#11:560\n62#11,11:612\n73#11:651\n77#11:661\n1869#12:551\n1870#12:555\n1869#12:652\n1870#12:656\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupUserInfoCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupUserInfoComposeKt\n*L\n86#1:292\n87#1:293\n91#1:329\n92#1:330\n95#1:366\n96#1:367\n110#1:380\n118#1:416\n197#1:510\n209#1:552\n213#1:553\n215#1:554\n220#1:561\n230#1:567\n232#1:603\n239#1:604\n255#1:610\n267#1:611\n279#1:653\n283#1:654\n285#1:655\n84#1:294,6\n84#1:328\n110#1:381,6\n110#1:415\n110#1:421\n84#1:566\n84#1:300,11\n89#1:337,11\n110#1:387,11\n110#1:420\n89#1:425\n127#1:433,11\n127#1:466\n151#1:474,11\n151#1:508\n194#1:522,11\n194#1:559\n84#1:565\n227#1:574,11\n227#1:608\n264#1:623,11\n264#1:660\n84#1:311,8\n84#1:325,3\n89#1:348,8\n89#1:362,3\n110#1:398,8\n110#1:412,3\n110#1:417,3\n89#1:422,3\n127#1:444,8\n127#1:458,3\n127#1:463,3\n151#1:485,8\n151#1:499,3\n151#1:505,3\n194#1:533,8\n194#1:547,3\n194#1:556,3\n84#1:562,3\n227#1:585,8\n227#1:599,3\n227#1:605,3\n264#1:634,8\n264#1:648,3\n264#1:657,3\n84#1:319,6\n89#1:356,6\n110#1:406,6\n127#1:452,6\n151#1:493,6\n194#1:541,6\n227#1:593,6\n264#1:642,6\n89#1:331,6\n89#1:365\n89#1:426\n127#1:427,6\n127#1:461\n127#1:467\n151#1:468,6\n151#1:502\n151#1:509\n227#1:568,6\n227#1:602\n227#1:609\n96#1:368,6\n101#1:374,6\n138#1:462\n155#1:503\n194#1:511,11\n194#1:550\n194#1:560\n264#1:612,11\n264#1:651\n264#1:661\n199#1:551\n199#1:555\n269#1:652\n269#1:656\n*E\n"})
/* loaded from: classes8.dex */
public final class egf {
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void f(@Nullable final List<String> list, @Nullable Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1187920893);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i : i;
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1187920893, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.ShareHeaderItem (QuicklyCheckupUserInfoCompose.kt:249)");
            }
            List<String> list2 = list;
            String str = "create(...)";
            String str2 = SysFontMode.SYS_OPPO_SANS_MEDIUM;
            boolean z = 0;
            if (list2 == null || list2.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1179044550);
                String strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_records_normal_content, composerStartRestartGroup, 0);
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(8), 0.0f, 0.0f, 12, null);
                long sp = TextUnitKt.getSp(20);
                Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                composer2 = composerStartRestartGroup;
                TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1178534662);
                float f = 4;
                float f2 = 8;
                float f3 = 12;
                Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2));
                composerStartRestartGroup.startReplaceableGroup(1098475987);
                Arrangement arrangement = Arrangement.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(arrangement.getStart(), arrangement.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 0);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurementHelper, companion.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                FlowRowScopeInstance flowRowScopeInstance = FlowRowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-397603587);
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    String str3 = (String) it.next();
                    f2b.b("UserBodyInfoCard() flowLayout text=" + str3);
                    long jColor = ColorKt.Color(4294928184L);
                    long sp2 = TextUnitKt.getSp(14);
                    Typeface typefaceCreate2 = Typeface.create(str2, (int) z);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate2, str);
                    float f4 = f3;
                    Composer composer3 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(str3, PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), 0.0f, 8, null), null, z, 3, null), ColorKt.Color(452945720), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14))), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColor, sp2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer3, 0, 0, 65532);
                    z = z;
                    str2 = str2;
                    str = str;
                    composerStartRestartGroup = composer3;
                    f = f;
                    f2 = f2;
                    f3 = f4;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return egf.g(list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g(List list, int i, Composer composer, int i2) {
        f(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void h(@Nullable final UserBodyInfo userBodyInfo, @Nullable final List<String> list, @NotNull final Function0<Pair<String, String>> nameToAvatarProvider, @Nullable Composer composer, final int i) {
        String strStringResource;
        String strStringResource2;
        String strStringResource3;
        String strStringResource4;
        Intrinsics.checkNotNullParameter(nameToAvatarProvider, "nameToAvatarProvider");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1993840524);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(userBodyInfo) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(nameToAvatarProvider) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1993840524, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.UserBodyInfoCard (QuicklyCheckupUserInfoCompose.kt:60)");
            }
            f2b.c("UserBodyInfoCard", "UserBodyInfoCard() onRecompose()");
            String deviceName = userBodyInfo != null ? userBodyInfo.getDeviceName() : null;
            Integer sex = userBodyInfo != null ? userBodyInfo.getSex() : null;
            Float height = userBodyInfo != null ? userBodyInfo.getHeight() : null;
            Float weight = userBodyInfo != null ? userBodyInfo.getWeight() : null;
            Pair<String, String> pairInvoke = nameToAvatarProvider.invoke();
            String strComponent1 = pairInvoke.component1();
            final String strComponent2 = pairInvoke.component2();
            long jColorResource = ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 8;
            float f2 = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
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
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(PaddingKt.m556paddingVpY3zN4$default(companion, 0.0f, Dp.m4370constructorimpl(f), 1, null), Dp.m4370constructorimpl(64));
            Alignment.Vertical centerVertically = companion2.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            float f3 = 16;
            Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(36));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue == companion4.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.agf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return egf.i((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChanged = composerStartRestartGroup.changed(strComponent2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion4.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.bgf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return egf.j(strComponent2, (COUIRoundImageView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView(function1, modifierM603size3ABfNKs, (Function1) objRememberedValue2, composerStartRestartGroup, 54, 0);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 0.0f, 14, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            long sp = TextUnitKt.getSp(16);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            int i3 = com.heytap.health.ui.R$color.lib_ui_black;
            TextKt.m1514Text4IGK_g(strComponent1, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(3), 0.0f, 0.0f, 13, null);
            int i4 = com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_checkup_device;
            String str = "--";
            if (deviceName == null) {
                deviceName = "--";
            }
            String strStringResource5 = StringResources_androidKt.stringResource(i4, new Object[]{deviceName}, composerStartRestartGroup, 0);
            long sp2 = TextUnitKt.getSp(12);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(strStringResource5, modifierM558paddingqDBjuR0$default2, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (sex != null && sex.intValue() == 1) {
                composerStartRestartGroup.startReplaceGroup(313185643);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_sex_man, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (sex != null && sex.intValue() == 2) {
                composerStartRestartGroup.startReplaceGroup(313188653);
                strStringResource = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_sex_women, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1119011129);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource = "--";
            }
            l(0.5f, StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_sex, composerStartRestartGroup, 0), strStringResource, composerStartRestartGroup, 6);
            if (height == null || height.floatValue() <= 0.0f) {
                composerStartRestartGroup.startReplaceGroup(1119823131);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource2 = "--";
            } else {
                composerStartRestartGroup.startReplaceGroup(1119234658);
                if (r1o.a.d((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext())) == UnitSystem.METRIC_SYSTEM) {
                    composerStartRestartGroup.startReplaceGroup(1119374685);
                    strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_height_unit, new Object[]{height.toString()}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1119514836);
                    int iB = fwk.B(new BigDecimal(height.toString()).multiply(new BigDecimal(10)).intValue());
                    strStringResource2 = StringResources_androidKt.stringResource(com.heytap.health.settings.R$string.settings_n_foot_n_inch, new Object[]{Integer.valueOf(iB / 12), Integer.valueOf(iB % 12)}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            l(1.0f, StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_height, composerStartRestartGroup, 0), strStringResource2, composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy3, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            if (weight == null || weight.floatValue() <= 0.0f) {
                composerStartRestartGroup.startReplaceGroup(759214620);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource3 = "--";
            } else {
                composerStartRestartGroup.startReplaceGroup(758386858);
                UnitSystem unitSystemG = r1o.a.g((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
                if (unitSystemG == UnitSystem.METRIC_SYSTEM) {
                    composerStartRestartGroup.startReplaceGroup(758542974);
                    strStringResource3 = StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_weight_unit, new Object[]{weight.toString()}, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (unitSystemG == UnitSystem.BRITISH_SYSTEM) {
                    composerStartRestartGroup.startReplaceGroup(758738522);
                    int iIntValue = new BigDecimal(weight.toString()).multiply(new BigDecimal(1000)).intValue();
                    strStringResource3 = new BigDecimal(fwk.s(iIntValue)).setScale(1, RoundingMode.DOWN) + StringResources_androidKt.stringResource(com.heytap.health.settings.R$string.settings_weight_unit_british, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(759151380);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource3 = "--";
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            l(0.5f, StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_weight, composerStartRestartGroup, 0), strStringResource3, composerStartRestartGroup, 6);
            if (height == null || weight == null || height.floatValue() <= 0.0f || weight.floatValue() <= 0.0f) {
                composerStartRestartGroup.startReplaceGroup(760315740);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(759499510);
                float fFloatValue = height.floatValue() / 100.0f;
                float fFloatValue2 = new BigDecimal(String.valueOf(weight.floatValue() / (fFloatValue * fFloatValue))).setScale(1, RoundingMode.HALF_UP).floatValue();
                Integer numValueOf = fFloatValue2 < 18.5f ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_low) : (fFloatValue2 < 18.5f || fFloatValue2 >= 24.0f) ? (fFloatValue2 < 24.0f || fFloatValue2 >= 28.0f) ? fFloatValue2 >= 28.0f ? Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_fat) : null : Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_high) : Integer.valueOf(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi_normal);
                if (numValueOf == null) {
                    composerStartRestartGroup.startReplaceGroup(760222336);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource4 = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(760222337);
                    strStringResource4 = StringResources_androidKt.stringResource(numValueOf.intValue(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (strStringResource4 == null) {
                    strStringResource4 = "";
                }
                str = fFloatValue2 + " (" + strStringResource4 + ")";
                composerStartRestartGroup.endReplaceGroup();
            }
            l(1.0f, StringResources_androidKt.stringResource(com.heytap.health.cardiovascular.R$string.health_cardiovascular_60s_userinfo_bmi, composerStartRestartGroup, 0), str, composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-501440605);
                SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(f2)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-502547956);
                float f4 = 4;
                Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.wrapContentHeight$default(companion, null, false, 3, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3));
                composerStartRestartGroup.startReplaceableGroup(1098475987);
                MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(arrangement.getStart(), arrangement.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor6 = companion3.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor6);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM1583constructorimpl6 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurementHelper, companion3.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion3.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = companion3.getSetCompositeKeyHash();
                if (composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                FlowRowScopeInstance flowRowScopeInstance = FlowRowScopeInstance.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(-23843601);
                for (String str2 : list) {
                    f2b.b("UserBodyInfoCard() flowLayout text=" + str2);
                    long jColor = ColorKt.Color(4294928184L);
                    long sp3 = TextUnitKt.getSp(14);
                    Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                    Composer composer2 = composerStartRestartGroup;
                    TextKt.m1514Text4IGK_g(str2, PaddingKt.m555paddingVpY3zN4(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentHeight$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f4), 0.0f, 8, null), null, false, 3, null), ColorKt.Color(452945720), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(14))), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f4)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(jColor, sp3, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777180, (DefaultConstructorMarker) null), composer2, 0, 0, 65532);
                    composerStartRestartGroup = composer2;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cgf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return egf.k(userBodyInfo, list, nameToAvatarProvider, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final COUIRoundImageView i(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        COUIRoundImageView cOUIRoundImageView = new COUIRoundImageView(it);
        cOUIRoundImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        cOUIRoundImageView.setType(0);
        return cOUIRoundImageView;
    }

    public static final Unit j(String str, COUIRoundImageView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        xyg xygVar = new xyg();
        int i = com.heytap.health.base.R$drawable.lib_base_avatar_def;
        xyg xygVarO0 = xygVar.d0(i).j(i).o0(true);
        Intrinsics.checkNotNullExpressionValue(xygVarO0, "skipMemoryCache(...)");
        m3a.g(it.getContext(), str, it, xygVarO0);
        return Unit.INSTANCE;
    }

    public static final Unit k(UserBodyInfo userBodyInfo, List list, Function0 function0, int i, Composer composer, int i2) {
        h(userBodyInfo, list, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void l(final float f, String str, String str2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final String str3;
        final String str4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-194141770);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str;
            str4 = str2;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-194141770, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.UserInfoItem (QuicklyCheckupUserInfoCompose.kt:225)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth(companion, f), Dp.m4370constructorimpl(36));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM589height3ABfNKs);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 0.0f, 14, null);
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            int i3 = com.heytap.health.ui.R$color.lib_ui_black;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str, modifierM558paddingqDBjuR0$default, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i2 >> 3) & 14) | 3120, 0, 130992);
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null);
            long sp2 = TextUnitKt.getSp(14);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            str3 = str;
            str4 = str2;
            TextKt.m1514Text4IGK_g(str4, modifierM558paddingqDBjuR0$default2, ColorResources_androidKt.colorResource(i3, composer2, 0), sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i2 >> 6) & 14) | 3120, 0, 130992);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dgf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return egf.m(f, str3, str4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m(float f, String str, String str2, int i, Composer composer, int i2) {
        l(f, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
