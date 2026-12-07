package com.oplus.aiunit.vision;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.cwk;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001d\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"", DBHealthReviewPlan.TITLE, "contentStr", "", "proportion", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "time", "calorie", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "progressColor", "o", "(Landroidx/compose/ui/Modifier;IJLandroidx/compose/runtime/Composer;I)V", "", "thisTime", "thisMonth", "bestInHistory", "g", "(JJJLandroidx/compose/runtime/Composer;I)V", "barContent", "barColor", "barTitle", "", "percent", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;JLjava/lang/String;FLandroidx/compose/runtime/Composer;I)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningAdvancedCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAdvancedCompose.kt\ncom/heytap/sports/record/details/cards/widget/RunningAdvancedComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 12 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,474:1\n154#2:475\n154#2:546\n154#2:557\n154#2:628\n154#2:665\n154#2:735\n154#2:736\n154#2:795\n154#2:796\n154#2:797\n154#2:833\n154#2:834\n154#2:835\n154#2:841\n154#2:912\n154#2:913\n154#2:914\n154#2:925\n154#2:926\n154#2:975\n154#2:1011\n154#2:1052\n154#2:1063\n154#2:1064\n154#2:1100\n154#2:1313\n154#2:1314\n154#2:1315\n154#2:1316\n154#2:1317\n154#2:1318\n87#3,6:476\n93#3:510\n97#3:556\n87#3,6:558\n93#3:592\n87#3,6:629\n93#3:663\n97#3:724\n97#3:734\n87#3,6:842\n93#3:876\n97#3:924\n87#3,6:976\n93#3:1010\n97#3:1057\n78#4,11:482\n78#4,11:517\n91#4:550\n91#4:555\n78#4,11:564\n78#4,11:599\n78#4,11:635\n78#4,11:672\n91#4:717\n91#4:723\n91#4:728\n91#4:733\n78#4,11:742\n91#4:793\n78#4,11:804\n91#4:839\n78#4,11:848\n78#4,11:883\n91#4:918\n91#4:923\n78#4,11:938\n78#4,11:982\n78#4,11:1018\n91#4:1050\n91#4:1056\n91#4:1061\n78#4,11:1071\n91#4:1104\n78#4,11:1113\n78#4,11:1148\n91#4:1186\n78#4,11:1194\n91#4:1226\n78#4,11:1234\n91#4:1266\n78#4,11:1274\n91#4:1306\n91#4:1311\n456#5,8:493\n464#5,3:507\n456#5,8:528\n464#5,3:542\n467#5,3:547\n467#5,3:552\n456#5,8:575\n464#5,3:589\n456#5,8:610\n464#5,3:624\n456#5,8:646\n464#5,3:660\n456#5,8:683\n464#5,3:697\n467#5,3:714\n467#5,3:720\n467#5,3:725\n467#5,3:730\n456#5,8:753\n464#5,3:767\n467#5,3:790\n456#5,8:815\n464#5,3:829\n467#5,3:836\n456#5,8:859\n464#5,3:873\n456#5,8:894\n464#5,3:908\n467#5,3:915\n467#5,3:920\n456#5,8:949\n464#5,3:963\n456#5,8:993\n464#5,3:1007\n456#5,8:1029\n464#5,3:1043\n467#5,3:1047\n467#5,3:1053\n467#5,3:1058\n456#5,8:1082\n464#5,3:1096\n467#5,3:1101\n456#5,8:1124\n464#5,3:1138\n456#5,8:1159\n464#5,3:1173\n467#5,3:1183\n456#5,8:1205\n464#5,3:1219\n467#5,3:1223\n456#5,8:1245\n464#5,3:1259\n467#5,3:1263\n456#5,8:1285\n464#5,3:1299\n467#5,3:1303\n467#5,3:1308\n3737#6,6:501\n3737#6,6:536\n3737#6,6:583\n3737#6,6:618\n3737#6,6:654\n3737#6,6:691\n3737#6,6:761\n3737#6,6:823\n3737#6,6:867\n3737#6,6:902\n3737#6,6:957\n3737#6,6:1001\n3737#6,6:1037\n3737#6,6:1090\n3737#6,6:1132\n3737#6,6:1167\n3737#6,6:1213\n3737#6,6:1253\n3737#6,6:1293\n74#7,6:511\n80#7:545\n84#7:551\n74#7,6:593\n80#7:627\n74#7,6:666\n80#7:700\n84#7:718\n84#7:729\n74#7,6:798\n80#7:832\n84#7:840\n74#7,6:1012\n80#7:1046\n84#7:1051\n73#7,7:1106\n80#7:1141\n84#7:1312\n1869#8:664\n1870#8:719\n1099#9:701\n928#9,6:702\n928#9,6:708\n1099#9:771\n928#9,6:772\n928#9,6:778\n69#10,5:737\n74#10:770\n78#10:794\n68#10,6:877\n74#10:911\n78#10:919\n69#10,5:933\n74#10:966\n78#10:1062\n68#10,6:1065\n74#10:1099\n78#10:1105\n68#10,6:1142\n74#10:1176\n78#10:1187\n68#10,6:1188\n74#10:1222\n78#10:1227\n68#10,6:1228\n74#10:1262\n78#10:1267\n68#10,6:1268\n74#10:1302\n78#10:1307\n1225#11,6:784\n1225#11,6:927\n1225#11,6:968\n1225#11,6:1177\n77#12:967\n77#12:974\n*S KotlinDebug\n*F\n+ 1 RunningAdvancedCompose.kt\ncom/heytap/sports/record/details/cards/widget/RunningAdvancedComposeKt\n*L\n77#1:475\n89#1:546\n112#1:557\n122#1:628\n131#1:665\n173#1:735\n174#1:736\n232#1:795\n235#1:796\n239#1:797\n250#1:833\n264#1:834\n278#1:835\n298#1:841\n304#1:912\n311#1:913\n321#1:914\n349#1:925\n350#1:926\n381#1:975\n390#1:1011\n409#1:1052\n423#1:1063\n424#1:1064\n431#1:1100\n202#1:1313\n204#1:1314\n207#1:1315\n208#1:1316\n217#1:1317\n218#1:1318\n74#1:476,6\n74#1:510\n74#1:556\n109#1:558,6\n109#1:592\n122#1:629,6\n122#1:663\n122#1:724\n109#1:734\n295#1:842,6\n295#1:876\n295#1:924\n380#1:976,6\n380#1:1010\n380#1:1057\n74#1:482,11\n79#1:517,11\n79#1:550\n74#1:555\n109#1:564,11\n114#1:599,11\n122#1:635,11\n131#1:672,11\n131#1:717\n122#1:723\n114#1:728\n109#1:733\n171#1:742,11\n171#1:793\n230#1:804,11\n230#1:839\n295#1:848,11\n300#1:883,11\n300#1:918\n295#1:923\n345#1:938,11\n380#1:982,11\n388#1:1018,11\n388#1:1050\n380#1:1056\n345#1:1061\n421#1:1071,11\n421#1:1104\n439#1:1113,11\n440#1:1148,11\n440#1:1186\n449#1:1194,11\n449#1:1226\n459#1:1234,11\n459#1:1266\n464#1:1274,11\n464#1:1306\n439#1:1311\n74#1:493,8\n74#1:507,3\n79#1:528,8\n79#1:542,3\n79#1:547,3\n74#1:552,3\n109#1:575,8\n109#1:589,3\n114#1:610,8\n114#1:624,3\n122#1:646,8\n122#1:660,3\n131#1:683,8\n131#1:697,3\n131#1:714,3\n122#1:720,3\n114#1:725,3\n109#1:730,3\n171#1:753,8\n171#1:767,3\n171#1:790,3\n230#1:815,8\n230#1:829,3\n230#1:836,3\n295#1:859,8\n295#1:873,3\n300#1:894,8\n300#1:908,3\n300#1:915,3\n295#1:920,3\n345#1:949,8\n345#1:963,3\n380#1:993,8\n380#1:1007,3\n388#1:1029,8\n388#1:1043,3\n388#1:1047,3\n380#1:1053,3\n345#1:1058,3\n421#1:1082,8\n421#1:1096,3\n421#1:1101,3\n439#1:1124,8\n439#1:1138,3\n440#1:1159,8\n440#1:1173,3\n440#1:1183,3\n449#1:1205,8\n449#1:1219,3\n449#1:1223,3\n459#1:1245,8\n459#1:1259,3\n459#1:1263,3\n464#1:1285,8\n464#1:1299,3\n464#1:1303,3\n439#1:1308,3\n74#1:501,6\n79#1:536,6\n109#1:583,6\n114#1:618,6\n122#1:654,6\n131#1:691,6\n171#1:761,6\n230#1:823,6\n295#1:867,6\n300#1:902,6\n345#1:957,6\n380#1:1001,6\n388#1:1037,6\n421#1:1090,6\n439#1:1132,6\n440#1:1167,6\n449#1:1213,6\n459#1:1253,6\n464#1:1293,6\n79#1:511,6\n79#1:545\n79#1:551\n114#1:593,6\n114#1:627\n131#1:666,6\n131#1:700\n131#1:718\n114#1:729\n230#1:798,6\n230#1:832\n230#1:840\n388#1:1012,6\n388#1:1046\n388#1:1051\n439#1:1106,7\n439#1:1141\n439#1:1312\n130#1:664\n130#1:719\n141#1:701\n142#1:702,6\n151#1:708,6\n177#1:771\n178#1:772,6\n187#1:778,6\n171#1:737,5\n171#1:770\n171#1:794\n300#1:877,6\n300#1:911\n300#1:919\n345#1:933,5\n345#1:966\n345#1:1062\n421#1:1065,6\n421#1:1099\n421#1:1105\n440#1:1142,6\n440#1:1176\n440#1:1187\n449#1:1188,6\n449#1:1222\n449#1:1227\n459#1:1228,6\n459#1:1262\n459#1:1267\n464#1:1268,6\n464#1:1302\n464#1:1307\n199#1:784,6\n353#1:927,6\n363#1:968,6\n447#1:1177,6\n361#1:967\n366#1:974\n*E\n"})
/* loaded from: classes7.dex */
public final class ibh {
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void g(final long j, final long j2, final long j3, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2091438222);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j3) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2091438222, i2, -1, "com.heytap.sports.record.details.cards.widget.AvgPaceCompCard (RunningAdvancedCompose.kt:228)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            float f2 = 12;
            float f3 = 14;
            Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20)), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_record_detail_card, composerStartRestartGroup, 0), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f3))), 0.0f, 1, null), null, false, 3, null), Dp.m4370constructorimpl(f));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM554padding3ABfNKs);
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
            String strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_data_details_avg_pace_comp, composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            int i3 = com.heytap.health.ui.R$color.black_85alpha;
            long jColorResource = ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, jColorResource, sp, (FontStyle) null, companion3.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            float f4 = 8;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_data_details_this_time, composerStartRestartGroup, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 131056);
            String strP = yyk.p(j);
            Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
            TextKt.m1514Text4IGK_g(strP, (Modifier) null, ColorResources_androidKt.colorResource(i3, composerStartRestartGroup, 0), TextUnitKt.getSp(30), (FontStyle) null, companion3.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 199680, 0, 131026);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
            String strP2 = yyk.p(j2);
            Intrinsics.checkNotNullExpressionValue(strP2, "transformPace(...)");
            m(modifierM558paddingqDBjuR0$default, strP2, ColorKt.Color(4280929640L), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_data_details_this_month, composerStartRestartGroup, 0), 1.0f, composerStartRestartGroup, 24966);
            float fA = j2 > 0 ? nv8.a(j3) / nv8.a(j2) : 0.0f;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 13, null);
            String strP3 = yyk.p(j3);
            Intrinsics.checkNotNullExpressionValue(strP3, "transformPace(...)");
            m(modifierM558paddingqDBjuR0$default2, strP3, ColorKt.Color(4294937625L), StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_data_details_best_in_history, composerStartRestartGroup, 0), fA, composerStartRestartGroup, TemplateImageItem.DEFAULT_WIDTH);
            composer2 = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cbh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ibh.h(j, j2, j3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit h(long j, long j2, long j3, int i, Composer composer, int i2) {
        g(j, j2, j3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(@NotNull final String title, @NotNull String contentStr, int i, @Nullable Composer composer, final int i2) {
        int i3;
        Composer composer2;
        final String str;
        final int i4;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentStr, "contentStr");
        Composer composerStartRestartGroup = composer.startRestartGroup(1798349495);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(contentStr) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str = contentStr;
            i4 = i;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1798349495, i3, -1, "com.heytap.sports.record.details.cards.widget.BurnFatHeadCard (RunningAdvancedCompose.kt:72)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(title, (Modifier) companion, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_black_ap_50, composerStartRestartGroup, 0), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 3120, 0, 131056);
            int i5 = i3 >> 3;
            TextKt.m1514Text4IGK_g(contentStr, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_black_ap_85, composer2, 0), TextUnitKt.getSp(32), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i5 & 14) | 199728, 0, 131024);
            str = contentStr;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            i4 = i;
            o(companion, i4, ColorKt.Color(4294947584L), composer2, (i5 & 112) | TemplateImageItem.DEFAULT_WIDTH);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ebh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ibh.j(title, str, i4, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j(String str, String str2, int i, int i2, Composer composer, int i3) {
        i(str, str2, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@NotNull final String title, @NotNull final String time, @NotNull final String calorie, final int i, @Nullable Composer composer, final int i2) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(calorie, "calorie");
        Composer composerStartRestartGroup = composer.startRestartGroup(1248040127);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changed(title) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(time) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(calorie) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1248040127, i3, -1, "com.heytap.sports.record.details.cards.widget.FatReduceHeadCard (RunningAdvancedCompose.kt:107)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = i3;
            TextKt.m1514Text4IGK_g(title, (Modifier) companion, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composerStartRestartGroup, 0), TextUnitKt.getSp(24), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | 199728, 0, 131024);
            Composer composer3 = composerStartRestartGroup;
            int i5 = 12;
            float f2 = 12;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 13, null);
            composer3.startReplaceableGroup(693286680);
            int i6 = 0;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion2.getTop(), composer3, 0);
            int i7 = -1323940314;
            composer3.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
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
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
            int i8 = 2058660585;
            composer3.startReplaceableGroup(2058660585);
            composer3.startReplaceGroup(-431181449);
            Triple triple = new Triple(Integer.valueOf(com.heytap.sports.R$string.sports_health_record_fat_reduce_time_long), time, "");
            Integer numValueOf = Integer.valueOf(com.heytap.sports.R$string.sports_stat_calorie);
            String strF = fwk.f(calorie);
            cwk.Companion companion4 = cwk.INSTANCE;
            Integer intOrNull = StringsKt.toIntOrNull(calorie);
            for (Triple triple2 : CollectionsKt.listOf((Object[]) new Triple[]{triple, new Triple(numValueOf, strF, companion4.b(intOrNull != null ? intOrNull.intValue() : 0))})) {
                Modifier.Companion companion5 = Modifier.INSTANCE;
                Modifier modifierM610widthInVpY3zN4$default = SizeKt.m610widthInVpY3zN4$default(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null), 0.0f, Dp.m4370constructorimpl(110), 1, null);
                composer3.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, i6);
                composer3.startReplaceableGroup(i7);
                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer3, i6);
                int i9 = i5;
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor4 = companion6.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM610widthInVpY3zN4$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyColumnMeasurePolicy2, companion6.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion6.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = companion6.getSetCompositeKeyHash();
                if (composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, Integer.valueOf(i6));
                composer3.startReplaceableGroup(i8);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                String strStringResource = StringResources_androidKt.stringResource(((Number) triple2.getFirst()).intValue(), composer3, i6);
                FontWeight.Companion companion7 = FontWeight.INSTANCE;
                Composer composer4 = composer3;
                int i10 = i6;
                float f3 = f2;
                TextKt.m1514Text4IGK_g(strStringResource, (Modifier) companion5, ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_black_ap_50, composer3, i6), TextUnitKt.getSp(i9), (FontStyle) null, companion7.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 199728, 0, 131024);
                composer4.startReplaceGroup(-1909497845);
                AnnotatedString.Builder builder = new AnnotatedString.Builder(i10, 1, null);
                int iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_color_black, composer4, i10), TextUnitKt.getSp(18), companion7.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
                try {
                    builder.append((String) triple2.getSecond());
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(com.heytap.sports.R$color.sports_black_ap_85, composer4, i10), TextUnitKt.getSp(i9), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        builder.append((String) triple2.getThird());
                        builder.pop(iPushStyle);
                        AnnotatedString annotatedString = builder.toAnnotatedString();
                        composer4.endReplaceGroup();
                        TextKt.m1515TextIbK3jfQ(annotatedString, companion5, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer4, 48, 0, 262140);
                        composer4.endReplaceableGroup();
                        composer4.endNode();
                        composer4.endReplaceableGroup();
                        composer4.endReplaceableGroup();
                        i5 = i9;
                        i6 = i10;
                        composer3 = composer4;
                        f2 = f3;
                        i8 = 2058660585;
                        i7 = -1323940314;
                    } finally {
                    }
                } finally {
                }
            }
            composer2 = composer3;
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            o(Modifier.INSTANCE, i, ColorKt.Color(4284996259L), composer3, ((i4 >> 6) & 112) | TemplateImageItem.DEFAULT_WIDTH);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dbh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ibh.l(title, time, calorie, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit l(String str, String str2, String str3, int i, int i2, Composer composer, int i3) {
        k(str, str2, str3, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void m(@NotNull final Modifier modifier, @NotNull final String barContent, final long j, @NotNull final String barTitle, final float f, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(barContent, "barContent");
        Intrinsics.checkNotNullParameter(barTitle, "barTitle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-157408022);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(barContent) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & ConfigPackage.FRAME_SIZE_4) == 0) {
            i2 |= composerStartRestartGroup.changed(barTitle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-157408022, i2, -1, "com.heytap.sports.record.details.cards.widget.PaceBar (RunningAdvancedCompose.kt:293)");
            }
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4370constructorimpl(20));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion = Alignment.INSTANCE;
            int i3 = i2;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion.getTop(), composerStartRestartGroup, 0);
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion3, 0.77f, false, 2, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierWeight$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            float f2 = 4;
            BoxKt.Box(boxScopeInstance.align(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), ColorKt.Color(167772160), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), companion.getCenterStart()), composerStartRestartGroup, 0);
            BoxKt.Box(boxScopeInstance.align(BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(companion3, f), 0.0f, 1, null), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), companion.getCenterStart()), composerStartRestartGroup, 0);
            long sp = TextUnitKt.getSp(14);
            long jM2096getWhite0d7_KjU = Color.INSTANCE.m2096getWhite0d7_KjU();
            TextAlign.Companion companion4 = TextAlign.INSTANCE;
            TextKt.m1514Text4IGK_g(barContent, PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(9), 0.0f, 0.0f, 0.0f, 14, null), jM2096getWhite0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion4.m4267getStarte0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ((i3 >> 3) & 14) | 3504, ConfigPackage.FRAME_SIZE_4, 122352);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(barTitle, rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, companion3, 0.23f, false, 2, null), companion.getCenterVertically()), ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.black_55alpha, composerStartRestartGroup, 0), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(companion4.m4263getEnde0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 9) & 14) | ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 122352);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fbh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ibh.n(modifier, barContent, j, barTitle, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(Modifier modifier, String str, long j, String str2, float f, int i, Composer composer, int i2) {
        m(modifier, str, j, str2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(@NotNull final Modifier modifier, final int i, final long j, @Nullable Composer composer, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1026935234);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 = i;
            i3 |= composerStartRestartGroup.changed(i4) ? 32 : 16;
        } else {
            i4 = i;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026935234, i3, -1, "com.heytap.sports.record.details.cards.widget.ProgressLoop (RunningAdvancedCompose.kt:169)");
            }
            float f = 87;
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.m608width3ABfNKs(modifier, Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(f));
            Alignment center = Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            composerStartRestartGroup.startReplaceGroup(849960855);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            long sp = TextUnitKt.getSp(24);
            int i5 = com.heytap.sports.R$color.sports_color_d9000000;
            long jColorResource = ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            int iPushStyle = builder.pushStyle(new SpanStyle(jColorResource, sp, companion2.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
            try {
                builder.append(c3d.h(i4));
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), TextUnitKt.getSp(12), companion2.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null));
                try {
                    builder.append("%");
                    builder.pop(iPushStyle);
                    AnnotatedString annotatedString = builder.toAnnotatedString();
                    composerStartRestartGroup.endReplaceGroup();
                    TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composerStartRestartGroup, 0, 0, 262142);
                    composer2 = composerStartRestartGroup;
                    final long jColor = DarkThemeKt.isSystemInDarkTheme(composer2, 0) ? ColorKt.Color(352321535) : ColorKt.Color(4294178038L);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    boolean zChanged = composer2.changed(jColor) | ((i3 & 896) == 256) | ((i3 & 112) == 32);
                    Object objRememberedValue = composer2.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.gbh
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ibh.p(jColor, j, i, (DrawScope) obj);
                            }
                        };
                        composer2.updateRememberedValue(function1);
                        objRememberedValue = function1;
                    }
                    CanvasKt.Canvas(companion3, (Function1) objRememberedValue, composer2, 6);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hbh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ibh.q(modifier, i, j, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(long j, long j2, int i, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = 35;
        float f2 = 16;
        DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, j, Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f)), Canvas.mo2601getCenterF1C5BW0(), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2)), 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        float f3 = 70;
        DrawScope.m2582drawArcyD3GUKo$default(Canvas, j2, 270.0f, (i * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) / 100, false, OffsetKt.Offset(Offset.m1818getXimpl(Canvas.mo2601getCenterF1C5BW0()) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f)), Offset.m1819getYimpl(Canvas.mo2601getCenterF1C5BW0()) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f))), androidx.compose.ui.geometry.SizeKt.Size(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)), Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3))), 0.0f, new Stroke(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2)), 0.0f, 0, 0, null, 30, null), null, 0, 832, null);
        return Unit.INSTANCE;
    }

    public static final Unit q(Modifier modifier, int i, long j, int i2, Composer composer, int i3) {
        o(modifier, i, j, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
