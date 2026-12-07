package com.heytap.sports.record.list.ui;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.material.IconKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ChainStyle;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$font;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.record.list.bean.SportModeValueType;
import com.heytap.sports.record.list.ui.SportRecordListComposeKt;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.SportItemUiInfo;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fek;
import com.oplus.aiunit.vision.sp3;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/fek;", "headerInfo", "", "showClickItem", "Lkotlin/Function0;", "", "onStatisticsClick", "o", "(Lcom/oplus/aiunit/vision/fek;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "month", "value", "onMonthClick", "u", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lcom/oplus/aiunit/vision/qdk;", "sportUiInfo", "onItemClick", "j", "(Lcom/oplus/aiunit/vision/qdk;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroid/graphics/Bitmap;", "bitmap", "r", "(Lcom/oplus/aiunit/vision/qdk;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/TextUnit;", TtmlNode.ATTR_TTS_FONT_SIZE, "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordListCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordListCompose.kt\ncom/heytap/sports/record/list/ui/SportRecordListComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 11 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,682:1\n154#2:683\n154#2:684\n154#2:719\n154#2:755\n154#2:756\n154#2:757\n164#2:758\n164#2:759\n154#2:760\n154#2:761\n154#2:768\n154#2:818\n154#2:819\n154#2:867\n164#2:880\n154#2:886\n154#2:887\n154#2:894\n154#2:930\n154#2:931\n154#2:932\n154#2:933\n154#2:1035\n154#2:1041\n154#2:1077\n164#2:1078\n154#2:1079\n154#2:1080\n154#2:1081\n164#2:1082\n154#2:1083\n154#2:1084\n154#2:1085\n164#2:1086\n154#2:1087\n154#2:1103\n154#2:1104\n154#2:1111\n154#2:1147\n154#2:1183\n154#2:1184\n154#2:1185\n154#2:1186\n154#2:1187\n154#2:1188\n154#2:1264\n154#2:1265\n154#2:1266\n154#2:1267\n154#2:1268\n154#2:1269\n154#2:1270\n154#2:1276\n154#2:1332\n154#2:1368\n164#2:1369\n154#2:1370\n154#2:1371\n154#2:1372\n164#2:1373\n154#2:1374\n154#2:1375\n154#2:1376\n164#2:1377\n154#2:1378\n75#3,5:685\n80#3:718\n84#3:817\n75#3,5:934\n80#3:967\n84#3:1097\n75#3,5:1194\n80#3:1227\n84#3:1388\n78#4,11:690\n78#4,11:726\n78#4,11:774\n91#4:806\n91#4:811\n91#4:816\n78#4,11:826\n91#4:884\n78#4,11:901\n78#4,11:939\n78#4,11:975\n91#4:1039\n78#4,11:1048\n91#4:1091\n91#4:1096\n91#4:1101\n78#4,11:1118\n78#4,11:1154\n91#4:1192\n78#4,11:1199\n78#4,11:1235\n91#4:1274\n78#4,11:1283\n91#4:1330\n78#4,11:1339\n91#4:1382\n91#4:1387\n91#4:1392\n456#5,8:701\n464#5,3:715\n456#5,8:737\n464#5,3:751\n456#5,8:785\n464#5,3:799\n467#5,3:803\n467#5,3:808\n467#5,3:813\n456#5,8:837\n464#5,3:851\n467#5,3:881\n456#5,8:912\n464#5,3:926\n456#5,8:950\n464#5,3:964\n456#5,8:986\n464#5,3:1000\n25#5:1008\n467#5,3:1036\n456#5,8:1059\n464#5,3:1073\n467#5,3:1088\n467#5,3:1093\n467#5,3:1098\n456#5,8:1129\n464#5,3:1143\n456#5,8:1165\n464#5,3:1179\n467#5,3:1189\n456#5,8:1210\n464#5,3:1224\n456#5,8:1246\n464#5,3:1260\n467#5,3:1271\n456#5,8:1294\n464#5,3:1308\n467#5,3:1327\n456#5,8:1350\n464#5,3:1364\n467#5,3:1379\n467#5,3:1384\n467#5,3:1389\n3737#6,6:709\n3737#6,6:745\n3737#6,6:793\n3737#6,6:845\n3737#6,6:920\n3737#6,6:958\n3737#6,6:994\n3737#6,6:1067\n3737#6,6:1137\n3737#6,6:1173\n3737#6,6:1218\n3737#6,6:1254\n3737#6,6:1302\n3737#6,6:1358\n87#7,6:720\n93#7:754\n97#7:812\n87#7,6:820\n93#7:854\n97#7:885\n87#7,6:895\n93#7:929\n86#7,7:968\n93#7:1003\n97#7:1040\n87#7,6:1042\n93#7:1076\n97#7:1092\n97#7:1102\n87#7,6:1112\n93#7:1146\n86#7,7:1228\n93#7:1263\n97#7:1275\n87#7,6:1277\n93#7:1311\n97#7:1331\n87#7,6:1333\n93#7:1367\n97#7:1383\n97#7:1393\n1225#8,6:762\n1225#8,6:855\n1225#8,6:861\n1225#8,6:868\n1225#8,6:874\n1225#8,6:888\n955#8,6:1009\n1225#8,6:1105\n69#9,5:769\n74#9:802\n78#9:807\n68#9,6:1148\n74#9:1182\n78#9:1193\n73#10,4:1004\n77#10,20:1015\n1099#11:1312\n928#11,6:1314\n928#11,6:1320\n13472#12:1313\n13473#12:1326\n81#13:1394\n107#13,2:1395\n*S KotlinDebug\n*F\n+ 1 SportRecordListCompose.kt\ncom/heytap/sports/record/list/ui/SportRecordListComposeKt\n*L\n125#1:683\n129#1:684\n137#1:719\n155#1:755\n172#1:756\n181#1:757\n183#1:758\n184#1:759\n186#1:760\n187#1:761\n192#1:768\n223#1:818\n226#1:819\n246#1:867\n253#1:880\n281#1:886\n283#1:887\n287#1:894\n293#1:930\n297#1:931\n298#1:932\n301#1:933\n381#1:1035\n390#1:1041\n398#1:1077\n399#1:1078\n407#1:1079\n418#1:1080\n419#1:1081\n420#1:1082\n428#1:1083\n440#1:1084\n441#1:1085\n442#1:1086\n450#1:1087\n476#1:1103\n478#1:1104\n482#1:1111\n486#1:1147\n501#1:1183\n502#1:1184\n503#1:1185\n516#1:1186\n517#1:1187\n518#1:1188\n551#1:1264\n552#1:1265\n565#1:1266\n567#1:1267\n568#1:1268\n569#1:1269\n570#1:1270\n575#1:1276\n610#1:1332\n618#1:1368\n619#1:1369\n627#1:1370\n638#1:1371\n639#1:1372\n640#1:1373\n648#1:1374\n660#1:1375\n661#1:1376\n662#1:1377\n670#1:1378\n123#1:685,5\n123#1:718\n123#1:817\n304#1:934,5\n304#1:967\n304#1:1097\n535#1:1194,5\n535#1:1227\n535#1:1388\n123#1:690,11\n139#1:726,11\n179#1:774,11\n179#1:806\n139#1:811\n123#1:816\n220#1:826,11\n220#1:884\n278#1:901,11\n304#1:939,11\n306#1:975,11\n306#1:1039\n389#1:1048,11\n389#1:1091\n304#1:1096\n278#1:1101\n473#1:1118,11\n484#1:1154,11\n484#1:1192\n535#1:1199,11\n537#1:1235,11\n537#1:1274\n575#1:1283,11\n575#1:1330\n610#1:1339,11\n610#1:1382\n535#1:1387\n473#1:1392\n123#1:701,8\n123#1:715,3\n139#1:737,8\n139#1:751,3\n179#1:785,8\n179#1:799,3\n179#1:803,3\n139#1:808,3\n123#1:813,3\n220#1:837,8\n220#1:851,3\n220#1:881,3\n278#1:912,8\n278#1:926,3\n304#1:950,8\n304#1:964,3\n306#1:986,8\n306#1:1000,3\n309#1:1008\n306#1:1036,3\n389#1:1059,8\n389#1:1073,3\n389#1:1088,3\n304#1:1093,3\n278#1:1098,3\n473#1:1129,8\n473#1:1143,3\n484#1:1165,8\n484#1:1179,3\n484#1:1189,3\n535#1:1210,8\n535#1:1224,3\n537#1:1246,8\n537#1:1260,3\n537#1:1271,3\n575#1:1294,8\n575#1:1308,3\n575#1:1327,3\n610#1:1350,8\n610#1:1364,3\n610#1:1379,3\n535#1:1384,3\n473#1:1389,3\n123#1:709,6\n139#1:745,6\n179#1:793,6\n220#1:845,6\n278#1:920,6\n304#1:958,6\n306#1:994,6\n389#1:1067,6\n473#1:1137,6\n484#1:1173,6\n535#1:1218,6\n537#1:1254,6\n575#1:1302,6\n610#1:1358,6\n139#1:720,6\n139#1:754\n139#1:812\n220#1:820,6\n220#1:854\n220#1:885\n278#1:895,6\n278#1:929\n306#1:968,7\n306#1:1003\n306#1:1040\n389#1:1042,6\n389#1:1076\n389#1:1092\n278#1:1102\n473#1:1112,6\n473#1:1146\n537#1:1228,7\n537#1:1263\n537#1:1275\n575#1:1277,6\n575#1:1311\n575#1:1331\n610#1:1333,6\n610#1:1367\n610#1:1383\n473#1:1393\n188#1:762,6\n236#1:855,6\n237#1:861,6\n249#1:868,6\n250#1:874,6\n284#1:888,6\n309#1:1009,6\n479#1:1105,6\n179#1:769,5\n179#1:802\n179#1:807\n484#1:1148,6\n484#1:1182\n484#1:1193\n309#1:1004,4\n309#1:1015,20\n585#1:1312\n589#1:1314,6\n596#1:1320,6\n586#1:1313\n586#1:1326\n313#1:1394\n313#1:1395,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordListComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public a(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), this.i.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 60, (Object) null);
            ConstrainScope.m4630linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getTop(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getPreferredWrapContent());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<TextLayoutResult, Unit> {
        public final /* synthetic */ MutableState<TextUnit> i;

        public b(MutableState<TextUnit> mutableState) {
            this.i = mutableState;
        }

        public final void a(TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getHasVisualOverflow()) {
                SportRecordListComposeKt.m(this.i, TextUnitKt.getSp(14));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            a(textLayoutResult);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public c(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            ConstrainScope.m4630linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getTop(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getWrapContent());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03c0  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@NotNull final SportItemUiInfo sportUiInfo, @Nullable Function0<Unit> function0, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function02;
        final Function0<Unit> function03;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        Object objRememberedValue2;
        Composer.Companion companion;
        Object objRememberedValue3;
        Object objRememberedValue4;
        char c2;
        final SportItemUiInfo sportItemUiInfo;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        int i4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(sportUiInfo, "sportUiInfo");
        final Composer composerStartRestartGroup = composer.startRestartGroup(483749403);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(sportUiInfo) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function02 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                function03 = i5 == 0 ? null : function02;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(483749403, i3, -1, "com.heytap.sports.record.list.ui.CommonSportDetailItem (SportRecordListCompose.kt:271)");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                f2b.c("SportRecordListCompose", "SportDetailItem() : onRecompose()");
                int i6 = i3;
                final long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_record_card_background, composerStartRestartGroup, 0);
                final long jColor = ColorKt.Color(!DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 2583691263L : 2566914048L);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion2), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null), Dp.m4370constructorimpl(84));
                Boolean boolValueOf = Boolean.valueOf(function03 == null);
                z = (i6 & 112) != 32;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportRecordListComposeKt.k(function03);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.e(modifierM589height3ABfNKs, boolValueOf, (Function0) objRememberedValue), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion3.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ImageBitmap imageBitmapJ = sp3.j(sportUiInfo.getImageId(), sportUiInfo.getIsFatMode(), null, Dp.m4370constructorimpl(42), 0.0f, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 20);
                float f2 = 12;
                Modifier modifierM554padding3ABfNKs = PaddingKt.m554padding3ABfNKs(sp3.h(rowScopeInstance.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null), Dp.m4370constructorimpl(46)), companion3.getCenterVertically()), sportUiInfo.getIsFatMode()), Dp.m4370constructorimpl(3));
                ContentScale.Companion companion5 = ContentScale.INSTANCE;
                ImageKt.m258Image5hnEew(imageBitmapJ, "", modifierM554padding3ABfNKs, null, companion5.getFit(), 0.0f, null, 0, composerStartRestartGroup, 24624, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE);
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(companion2, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center = arrangement.getCenter();
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, companion3.getStart(), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Alignment.Vertical centerVertically = companion3.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(companion2);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor3);
                }
                composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy2, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                composerStartRestartGroup.startMovableGroup(2132845716, sportUiInfo);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null);
                composerStartRestartGroup.startReplaceableGroup(-270267587);
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Measurer();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final Measurer measurer = (Measurer) objRememberedValue2;
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                composerStartRestartGroup.startReplaceableGroup(-3687241);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 != companion.getEmpty()) {
                    c2 = 2;
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    c2 = 2;
                }
                composerStartRestartGroup.endReplaceableGroup();
                Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue4, measurer, composerStartRestartGroup, 4544);
                MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierWeight$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.record.list.ui.SportRecordListComposeKt$CommonSportDetailItem$lambda$27$lambda$26$lambda$24$$inlined$ConstraintLayout$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        ToolingUtilsKt.setDesignInfoProvider(semantics, measurer);
                    }
                }, 1, null);
                final int i7 = 0;
                Function0<Unit> function04 = function03;
                Function2<Composer, Integer, Unit> function2 = new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.record.list.ui.SportRecordListComposeKt$CommonSportDetailItem$lambda$27$lambda$26$lambda$24$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    @Composable
                    public final void invoke(@Nullable Composer composer2, int i8) {
                        Modifier.Companion companion6;
                        Composer composer3;
                        Composer composer4;
                        if (((i8 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composerStartRestartGroup.startReplaceGroup(2028828828);
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        constraintLayoutScope2.createHorizontalChain(new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2}, ChainStyle.INSTANCE.getPacked());
                        Composer composer5 = composerStartRestartGroup;
                        Object objRememberedValue5 = composer5.rememberedValue();
                        Composer.Companion companion7 = Composer.INSTANCE;
                        if (objRememberedValue5 == companion7.getEmpty()) {
                            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TextUnit.m4551boximpl(TextUnitKt.getSp(16)), null, 2, null);
                            composer5.updateRememberedValue(objRememberedValue5);
                        }
                        MutableState mutableState = (MutableState) objRememberedValue5;
                        String itemName = sportUiInfo.getItemName();
                        long jL = SportRecordListComposeKt.l(mutableState);
                        int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                        long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
                        Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                        FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
                        Modifier.Companion companion8 = Modifier.INSTANCE;
                        Composer composer6 = composerStartRestartGroup;
                        boolean zChanged = composer6.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue6 = composer6.rememberedValue();
                        if (zChanged || objRememberedValue6 == companion7.getEmpty()) {
                            objRememberedValue6 = new SportRecordListComposeKt.a(constrainedLayoutReferenceComponent2);
                            composer6.updateRememberedValue(objRememberedValue6);
                        }
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(companion8, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                        Composer composer7 = composerStartRestartGroup;
                        Object objRememberedValue7 = composer7.rememberedValue();
                        if (objRememberedValue7 == companion7.getEmpty()) {
                            objRememberedValue7 = new SportRecordListComposeKt.b(mutableState);
                            composer7.updateRememberedValue(objRememberedValue7);
                        }
                        TextKt.m1514Text4IGK_g(itemName, modifierConstrainAs, jColorResource2, jL, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) objRememberedValue7, (TextStyle) null, composerStartRestartGroup, 0, 199728, 87984);
                        Composer composer8 = composerStartRestartGroup;
                        boolean zChanged2 = composer8.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue8 = composer8.rememberedValue();
                        if (zChanged2 || objRememberedValue8 == companion7.getEmpty()) {
                            objRememberedValue8 = new SportRecordListComposeKt.c(constrainedLayoutReferenceComponent1);
                            composer8.updateRememberedValue(objRememberedValue8);
                        }
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(companion8, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue8);
                        Alignment.Companion companion9 = Alignment.INSTANCE;
                        Alignment.Vertical centerVertically2 = companion9.getCenterVertically();
                        Composer composer9 = composerStartRestartGroup;
                        composer9.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer9, 48);
                        composer9.startReplaceableGroup(-1323940314);
                        int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer9, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer9.getCurrentCompositionLocalMap();
                        ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor4 = companion10.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierConstrainAs2);
                        if (composer9.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                        }
                        composer9.startReusableNode();
                        if (composer9.getInserting()) {
                            composer9.createNode(constructor4);
                        } else {
                            composer9.useNode();
                        }
                        Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer9);
                        Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy3, companion10.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap4, companion10.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion10.getSetCompositeKeyHash();
                        if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                            composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                            composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer9)), composer9, 0);
                        composer9.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        if (sportUiInfo.getDeviceImageId() != null) {
                            composerStartRestartGroup.startReplaceGroup(1642902611);
                            companion6 = companion8;
                            ImageKt.Image(PainterResources_androidKt.painterResource(sportUiInfo.getDeviceImageId().intValue(), composerStartRestartGroup, 0), "", rowScopeInstance2.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion6, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(14)), companion9.getCenterVertically()), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                            composer3 = composerStartRestartGroup;
                        } else {
                            companion6 = companion8;
                            composerStartRestartGroup.startReplaceGroup(1629012255);
                            composer3 = composerStartRestartGroup;
                        }
                        composer3.endReplaceGroup();
                        if (sportUiInfo.getIsRepeatRecord()) {
                            composerStartRestartGroup.startReplaceGroup(1643598530);
                            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_repeat_record, composerStartRestartGroup, 0);
                            long sp = TextUnitKt.getSp(10);
                            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                            FontFamily FontFamily2 = AndroidTypeface_androidKt.FontFamily(typefaceCreate2);
                            float f3 = 3;
                            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentSize$default(PaddingKt.m558paddingqDBjuR0$default(companion6, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), null, false, 3, null), jColor, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(4))), Dp.m4370constructorimpl(1)), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), Dp.m4370constructorimpl(f3), 0.0f, 2, null), jColor, sp, (FontStyle) null, (FontWeight) null, FontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                            composer4 = composerStartRestartGroup;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1629012255);
                            composer4 = composerStartRestartGroup;
                        }
                        composer4.endReplaceGroup();
                        composer9.endReplaceableGroup();
                        composer9.endNode();
                        composer9.endReplaceableGroup();
                        composer9.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            function0Component2.invoke();
                        }
                    }
                };
                sportItemUiInfo = sportUiInfo;
                LayoutKt.MultiMeasureLayout(modifierSemantics$default, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, function2), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endMovableGroup();
                String string = DateFormat.format("MM/dd", sportItemUiInfo.getStartTime()).toString();
                float f3 = 4;
                Modifier.Companion companion6 = companion2;
                Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f3), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), null, false, 3, null);
                long sp = TextUnitKt.getSp(12);
                Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                TextKt.m1514Text4IGK_g(string, modifierWrapContentWidth$default, jColor, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion6, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 13, null);
                Alignment.Vertical centerVertically2 = companion3.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically2, composerStartRestartGroup, 48);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor4);
                }
                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy3, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion4.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion4.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                float f4 = 14;
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_his_item_time, composerStartRestartGroup, 0), "", rowScopeInstance.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(companion6, Dp.m4370constructorimpl(f4)), Dp.m4370constructorimpl((float) 1.3d)), companion3.getCenterVertically()), (Alignment) null, companion5.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                String sportDuration = sportItemUiInfo.getSportDuration();
                float f5 = 2;
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion6), Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 0.0f, 14, null);
                long sp2 = TextUnitKt.getSp(12);
                Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                TextKt.m1514Text4IGK_g(sportDuration, modifierM558paddingqDBjuR0$default2, jColor, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                if (sportItemUiInfo.getHighLevelValue() != null || sportItemUiInfo.getHighLevelImage() == null) {
                    composerStartRestartGroup = composerStartRestartGroup;
                    i4 = -15922276;
                    composerStartRestartGroup.startReplaceGroup(-15922276);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1442033);
                    Painter painterPainterResource = PainterResources_androidKt.painterResource(sportItemUiInfo.getHighLevelImage().intValue(), composerStartRestartGroup, 0);
                    Modifier modifierAlign = rowScopeInstance.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion6, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f4)), Dp.m4370constructorimpl((float) 1.6d)), companion3.getCenterVertically());
                    companion6 = companion6;
                    i4 = -15922276;
                    ImageKt.Image(painterPainterResource, "", modifierAlign, (Alignment) null, companion5.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                    String highLevelValue = sportItemUiInfo.getHighLevelValue();
                    Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion6), Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 0.0f, 14, null);
                    long sp3 = TextUnitKt.getSp(12);
                    Typeface typefaceCreate3 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                    TextKt.m1514Text4IGK_g(highLevelValue, modifierM558paddingqDBjuR0$default3, jColor, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composerStartRestartGroup = composerStartRestartGroup;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (sportItemUiInfo.getCalories() == null) {
                    composerStartRestartGroup.startReplaceGroup(2447022);
                    Composer composer2 = composerStartRestartGroup;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_his_item_calories, composerStartRestartGroup, 0), "", rowScopeInstance.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion6, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f4)), Dp.m4370constructorimpl((float) 1.6d)), companion3.getCenterVertically()), (Alignment) null, companion5.getFit(), 0.0f, (ColorFilter) null, composer2, 24624, 104);
                    String calories = sportItemUiInfo.getCalories();
                    Modifier modifierM558paddingqDBjuR0$default4 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion6), Dp.m4370constructorimpl(f5), 0.0f, 0.0f, 0.0f, 14, null);
                    long sp4 = TextUnitKt.getSp(12);
                    Typeface typefaceCreate4 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
                    TextKt.m1514Text4IGK_g(calories, modifierM558paddingqDBjuR0$default4, jColor, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composerStartRestartGroup = composer2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(i4);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                f2b.c("SportRecordListCompose", "SportRecordListCompose() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function02 = function04;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                sportItemUiInfo = sportUiInfo;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wlk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordListComposeKt.n(sportItemUiInfo, function02, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= 48;
        function02 = function0;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            f2b.c("SportRecordListCompose", "SportDetailItem() : onRecompose()");
            int i62 = i3;
            final long jColorResource2 = ColorResources_androidKt.colorResource(R$color.sports_record_card_background, composerStartRestartGroup, 0);
            final long jColor2 = ColorKt.Color(!DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 2583691263L : 2566914048L);
            Modifier.Companion companion22 = Modifier.INSTANCE;
            float f6 = 16;
            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion22), Dp.m4370constructorimpl(f6), 0.0f, Dp.m4370constructorimpl(f6), 0.0f, 10, null), 0.0f, 1, null), Dp.m4370constructorimpl(84));
            Boolean boolValueOf2 = Boolean.valueOf(function03 == null);
            if ((i62 & 112) != 32) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListComposeKt.k(function03);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.e(modifierM589height3ABfNKs2, boolValueOf2, (Function0) objRememberedValue), jColorResource2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6)));
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.Horizontal start2 = arrangement2.getStart();
                Alignment.Companion companion32 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(start2, companion32.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion42 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor5 = companion42.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy4, companion42.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap5, companion42.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion42.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ImageBitmap imageBitmapJ2 = sp3.j(sportUiInfo.getImageId(), sportUiInfo.getIsFatMode(), null, Dp.m4370constructorimpl(42), 0.0f, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 20);
                    float f22 = 12;
                    Modifier modifierM554padding3ABfNKs2 = PaddingKt.m554padding3ABfNKs(sp3.h(rowScopeInstance2.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion22, Dp.m4370constructorimpl(f6), 0.0f, Dp.m4370constructorimpl(f22), 0.0f, 10, null), Dp.m4370constructorimpl(46)), companion32.getCenterVertically()), sportUiInfo.getIsFatMode()), Dp.m4370constructorimpl(3));
                    ContentScale.Companion companion52 = ContentScale.INSTANCE;
                    ImageKt.m258Image5hnEew(imageBitmapJ2, "", modifierM554padding3ABfNKs2, null, companion52.getFit(), 0.0f, null, 0, composerStartRestartGroup, 24624, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE);
                    Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(companion22, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical center2 = arrangement2.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center2, companion32.getStart(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion42.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion42.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion42.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion42.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        Alignment.Vertical centerVertically3 = companion32.getCenterVertically();
                        composerStartRestartGroup.startReplaceableGroup(693286680);
                        MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically3, composerStartRestartGroup, 48);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor32 = companion42.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(companion22);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRowMeasurePolicy22, companion42.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion42.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion42.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting()) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            composerStartRestartGroup.startMovableGroup(2132845716, sportUiInfo);
                            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, companion22, 1.0f, false, 2, null);
                            composerStartRestartGroup.startReplaceableGroup(-270267587);
                            composerStartRestartGroup.startReplaceableGroup(-3687241);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            companion = Composer.INSTANCE;
                            if (objRememberedValue2 == companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final Measurer measurer2 = (Measurer) objRememberedValue2;
                            composerStartRestartGroup.startReplaceableGroup(-3687241);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objRememberedValue3;
                            composerStartRestartGroup.startReplaceableGroup(-3687241);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 != companion.getEmpty()) {
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy2 = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope2, (MutableState<Boolean>) objRememberedValue4, measurer2, composerStartRestartGroup, 4544);
                            MeasurePolicy measurePolicyComponent12 = pairRememberConstraintLayoutMeasurePolicy2.component1();
                            final Function0 function0Component22 = pairRememberConstraintLayoutMeasurePolicy2.component2();
                            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierWeight$default2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.record.list.ui.SportRecordListComposeKt$CommonSportDetailItem$lambda$27$lambda$26$lambda$24$$inlined$ConstraintLayout$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull SemanticsPropertyReceiver semantics) {
                                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                                    ToolingUtilsKt.setDesignInfoProvider(semantics, measurer2);
                                }
                            }, 1, null);
                            final int i72 = 0;
                            Function0<Unit> function042 = function03;
                            Function2<Composer, Integer, Unit> function22 = new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.record.list.ui.SportRecordListComposeKt$CommonSportDetailItem$lambda$27$lambda$26$lambda$24$$inlined$ConstraintLayout$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer22, Integer num) {
                                    invoke(composer22, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                @Composable
                                public final void invoke(@Nullable Composer composer22, int i8) {
                                    Modifier.Companion companion62;
                                    Composer composer3;
                                    Composer composer4;
                                    if (((i8 & 11) ^ 2) == 0 && composer22.getSkipping()) {
                                        composer22.skipToGroupEnd();
                                        return;
                                    }
                                    int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                                    constraintLayoutScope2.reset();
                                    ConstraintLayoutScope constraintLayoutScope22 = constraintLayoutScope2;
                                    composerStartRestartGroup.startReplaceGroup(2028828828);
                                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope22.createRefs();
                                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                                    constraintLayoutScope22.createHorizontalChain(new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2}, ChainStyle.INSTANCE.getPacked());
                                    Composer composer5 = composerStartRestartGroup;
                                    Object objRememberedValue5 = composer5.rememberedValue();
                                    Composer.Companion companion7 = Composer.INSTANCE;
                                    if (objRememberedValue5 == companion7.getEmpty()) {
                                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TextUnit.m4551boximpl(TextUnitKt.getSp(16)), null, 2, null);
                                        composer5.updateRememberedValue(objRememberedValue5);
                                    }
                                    MutableState mutableState = (MutableState) objRememberedValue5;
                                    String itemName = sportUiInfo.getItemName();
                                    long jL = SportRecordListComposeKt.l(mutableState);
                                    int iM4312getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m4312getEllipsisgIe3tQ8();
                                    long jColorResource22 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
                                    Typeface typefaceCreate5 = Typeface.create(C.SANS_SERIF_NAME, 0);
                                    Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
                                    FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate5);
                                    Modifier.Companion companion8 = Modifier.INSTANCE;
                                    Composer composer6 = composerStartRestartGroup;
                                    boolean zChanged = composer6.changed(constrainedLayoutReferenceComponent2);
                                    Object objRememberedValue6 = composer6.rememberedValue();
                                    if (zChanged || objRememberedValue6 == companion7.getEmpty()) {
                                        objRememberedValue6 = new SportRecordListComposeKt.a(constrainedLayoutReferenceComponent2);
                                        composer6.updateRememberedValue(objRememberedValue6);
                                    }
                                    Modifier modifierConstrainAs = constraintLayoutScope22.constrainAs(companion8, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                                    Composer composer7 = composerStartRestartGroup;
                                    Object objRememberedValue7 = composer7.rememberedValue();
                                    if (objRememberedValue7 == companion7.getEmpty()) {
                                        objRememberedValue7 = new SportRecordListComposeKt.b(mutableState);
                                        composer7.updateRememberedValue(objRememberedValue7);
                                    }
                                    TextKt.m1514Text4IGK_g(itemName, modifierConstrainAs, jColorResource22, jL, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM4312getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) objRememberedValue7, (TextStyle) null, composerStartRestartGroup, 0, 199728, 87984);
                                    Composer composer8 = composerStartRestartGroup;
                                    boolean zChanged2 = composer8.changed(constrainedLayoutReferenceComponent1);
                                    Object objRememberedValue8 = composer8.rememberedValue();
                                    if (zChanged2 || objRememberedValue8 == companion7.getEmpty()) {
                                        objRememberedValue8 = new SportRecordListComposeKt.c(constrainedLayoutReferenceComponent1);
                                        composer8.updateRememberedValue(objRememberedValue8);
                                    }
                                    Modifier modifierConstrainAs2 = constraintLayoutScope22.constrainAs(companion8, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue8);
                                    Alignment.Companion companion9 = Alignment.INSTANCE;
                                    Alignment.Vertical centerVertically22 = companion9.getCenterVertically();
                                    Composer composer9 = composerStartRestartGroup;
                                    composer9.startReplaceableGroup(693286680);
                                    MeasurePolicy measurePolicyRowMeasurePolicy32 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically22, composer9, 48);
                                    composer9.startReplaceableGroup(-1323940314);
                                    int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer9, 0);
                                    CompositionLocalMap currentCompositionLocalMap42 = composer9.getCurrentCompositionLocalMap();
                                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor42 = companion10.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierConstrainAs2);
                                    if (composer9.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer9.startReusableNode();
                                    if (composer9.getInserting()) {
                                        composer9.createNode(constructor42);
                                    } else {
                                        composer9.useNode();
                                    }
                                    Composer composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer9);
                                    Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy32, companion10.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap42, companion10.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = companion10.getSetCompositeKeyHash();
                                    if (composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                        composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                        composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                    }
                                    function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer9)), composer9, 0);
                                    composer9.startReplaceableGroup(2058660585);
                                    RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                                    if (sportUiInfo.getDeviceImageId() != null) {
                                        composerStartRestartGroup.startReplaceGroup(1642902611);
                                        companion62 = companion8;
                                        ImageKt.Image(PainterResources_androidKt.painterResource(sportUiInfo.getDeviceImageId().intValue(), composerStartRestartGroup, 0), "", rowScopeInstance22.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion62, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(14)), companion9.getCenterVertically()), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                                        composer3 = composerStartRestartGroup;
                                    } else {
                                        companion62 = companion8;
                                        composerStartRestartGroup.startReplaceGroup(1629012255);
                                        composer3 = composerStartRestartGroup;
                                    }
                                    composer3.endReplaceGroup();
                                    if (sportUiInfo.getIsRepeatRecord()) {
                                        composerStartRestartGroup.startReplaceGroup(1643598530);
                                        String strStringResource = StringResources_androidKt.stringResource(R$string.sports_repeat_record, composerStartRestartGroup, 0);
                                        long sp5 = TextUnitKt.getSp(10);
                                        Typeface typefaceCreate22 = Typeface.create(C.SANS_SERIF_NAME, 0);
                                        Intrinsics.checkNotNullExpressionValue(typefaceCreate22, "create(...)");
                                        FontFamily FontFamily2 = AndroidTypeface_androidKt.FontFamily(typefaceCreate22);
                                        float f32 = 3;
                                        TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentSize$default(PaddingKt.m558paddingqDBjuR0$default(companion62, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), null, false, 3, null), jColor2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(4))), Dp.m4370constructorimpl(1)), jColorResource2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f32))), Dp.m4370constructorimpl(f32), 0.0f, 2, null), jColor2, sp5, (FontStyle) null, (FontWeight) null, FontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                                        composer4 = composerStartRestartGroup;
                                    } else {
                                        composerStartRestartGroup.startReplaceGroup(1629012255);
                                        composer4 = composerStartRestartGroup;
                                    }
                                    composer4.endReplaceGroup();
                                    composer9.endReplaceableGroup();
                                    composer9.endNode();
                                    composer9.endReplaceableGroup();
                                    composer9.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceGroup();
                                    if (constraintLayoutScope2.getHelpersHashCode() != helpersHashCode) {
                                        function0Component22.invoke();
                                    }
                                }
                            };
                            sportItemUiInfo = sportUiInfo;
                            LayoutKt.MultiMeasureLayout(modifierSemantics$default2, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, function22), measurePolicyComponent12, composerStartRestartGroup, 48, 0);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endMovableGroup();
                            String string2 = DateFormat.format("MM/dd", sportItemUiInfo.getStartTime()).toString();
                            float f32 = 4;
                            Modifier.Companion companion62 = companion22;
                            Modifier modifierWrapContentWidth$default2 = SizeKt.wrapContentWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion22, Dp.m4370constructorimpl(f32), 0.0f, Dp.m4370constructorimpl(f6), 0.0f, 10, null), null, false, 3, null);
                            long sp5 = TextUnitKt.getSp(12);
                            Typeface typefaceCreate5 = Typeface.create(C.SANS_SERIF_NAME, 0);
                            Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
                            TextKt.m1514Text4IGK_g(string2, modifierWrapContentWidth$default2, jColor2, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            Modifier modifierM558paddingqDBjuR0$default5 = PaddingKt.m558paddingqDBjuR0$default(companion62, 0.0f, Dp.m4370constructorimpl(f32), 0.0f, 0.0f, 13, null);
                            Alignment.Vertical centerVertically22 = companion32.getCenterVertically();
                            composerStartRestartGroup.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy32 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically22, composerStartRestartGroup, 48);
                            composerStartRestartGroup.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap42 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor42 = companion42.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default5);
                            if (composerStartRestartGroup.getApplier() == null) {
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                            }
                            composerM1583constructorimpl4 = Updater.m1583constructorimpl(composerStartRestartGroup);
                            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy32, companion42.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion42.getSetResolvedCompositionLocals());
                            setCompositeKeyHash4 = companion42.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl4.getInserting()) {
                                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                                composerStartRestartGroup.startReplaceableGroup(2058660585);
                                float f42 = 14;
                                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_his_item_time, composerStartRestartGroup, 0), "", rowScopeInstance2.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(companion62, Dp.m4370constructorimpl(f42)), Dp.m4370constructorimpl((float) 1.3d)), companion32.getCenterVertically()), (Alignment) null, companion52.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                                String sportDuration2 = sportItemUiInfo.getSportDuration();
                                float f52 = 2;
                                Modifier modifierM558paddingqDBjuR0$default22 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance2.alignByBaseline(companion62), Dp.m4370constructorimpl(f52), 0.0f, 0.0f, 0.0f, 14, null);
                                long sp22 = TextUnitKt.getSp(12);
                                Typeface typefaceCreate22 = Typeface.create(C.SANS_SERIF_NAME, 0);
                                Intrinsics.checkNotNullExpressionValue(typefaceCreate22, "create(...)");
                                TextKt.m1514Text4IGK_g(sportDuration2, modifierM558paddingqDBjuR0$default22, jColor2, sp22, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate22), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                                if (sportItemUiInfo.getHighLevelValue() != null) {
                                    composerStartRestartGroup = composerStartRestartGroup;
                                    i4 = -15922276;
                                    composerStartRestartGroup.startReplaceGroup(-15922276);
                                    composerStartRestartGroup.endReplaceGroup();
                                    if (sportItemUiInfo.getCalories() == null) {
                                    }
                                    composerStartRestartGroup.endReplaceGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endNode();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    composerStartRestartGroup.endReplaceableGroup();
                                    f2b.c("SportRecordListCompose", "SportRecordListCompose() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    function02 = function042;
                                }
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit k(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final long l(MutableState<TextUnit> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    public static final void m(MutableState<TextUnit> mutableState, long j) {
        mutableState.setValue(TextUnit.m4551boximpl(j));
    }

    public static final Unit n(SportItemUiInfo sportItemUiInfo, Function0 function0, int i, int i2, Composer composer, int i3) {
        j(sportItemUiInfo, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void o(@NotNull final fek headerInfo, final boolean z, @NotNull final Function0<Unit> onStatisticsClick, @Nullable Composer composer, final int i) {
        int i2;
        String str;
        long jLongValue;
        String str2;
        String str3;
        String str4;
        String str5;
        Modifier.Companion companion;
        String str6;
        String str7;
        String strI;
        String strStringResource;
        Intrinsics.checkNotNullParameter(headerInfo, "headerInfo");
        Intrinsics.checkNotNullParameter(onStatisticsClick, "onStatisticsClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-516171984);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(headerInfo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onStatisticsClick) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-516171984, i2, -1, "com.heytap.sports.record.list.ui.PageHeader (SportRecordListCompose.kt:87)");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.c("SportRecordListCompose", "PageHeader() : onRecompose()");
            long jColor = ColorKt.Color(4278190080L);
            String strStringResource2 = StringResources_androidKt.stringResource(headerInfo.getTitleId(), composerStartRestartGroup, 0);
            String unitString = headerInfo.getUnitString() != null ? headerInfo.getUnitString() : "";
            if (headerInfo.getValueType() != SportModeValueType.Duration || headerInfo.getDuration() == null) {
                str = strStringResource2;
                composerStartRestartGroup.startReplaceGroup(-1295479429);
                composerStartRestartGroup.endReplaceGroup();
                String valueString = headerInfo.getValueString();
                String str8 = valueString != null ? valueString : "";
                jLongValue = 0;
                str2 = unitString;
                str3 = str8;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1296007948);
                jLongValue = headerInfo.getDuration().longValue() / 60000;
                if (jLongValue < 60) {
                    composerStartRestartGroup.startReplaceGroup(-1295909864);
                    strI = c3d.i(jLongValue);
                    String strStringResource3 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    str = strStringResource2;
                    strStringResource = strStringResource3;
                } else if (jLongValue == 60) {
                    composerStartRestartGroup.startReplaceGroup(-1295763420);
                    strI = c3d.i(jLongValue / 60);
                    String strStringResource4 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time_unit_hour, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    strStringResource = strStringResource4;
                    str = strStringResource2;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1295617007);
                    str = strStringResource2;
                    strI = c3d.i(jLongValue % 60);
                    strStringResource = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_minute, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                str2 = strStringResource;
                str3 = strI;
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            long j = jLongValue;
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(dv0.c(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion2, Dp.m4370constructorimpl(98)), 0.0f, 1, null), ColorResources_androidKt.colorResource(R$color.sports_his_list_head_bg, composerStartRestartGroup, 0), null, 2, null)), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), 2, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical bottom = arrangement.getBottom();
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(bottom, companion3.getStart(), composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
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
            long sp = TextUnitKt.getSp(12);
            long jM2058copywmQWz5c$default = Color.m2058copywmQWz5c$default(jColor, 0.55f, 0.0f, 0.0f, 0.0f, 14, null);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            float f2 = 4;
            int i3 = i2;
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 7, null), jM2058copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3504, 0, 130992);
            Composer composer2 = composerStartRestartGroup;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            composer2.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composer2, 48);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (j > 60) {
                composer2.startReplaceGroup(1087358525);
                String strI2 = c3d.i(j / 60);
                Modifier modifierAlignByBaseline = rowScopeInstance.alignByBaseline(companion2);
                long sp2 = TextUnitKt.getSp(46);
                long jM2058copywmQWz5c$default2 = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                str4 = str3;
                FontFamily FontFamily2 = FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null));
                str6 = SysFontMode.SYS_OPPO_SANS_MEDIUM;
                companion = companion2;
                TextKt.m1514Text4IGK_g(strI2, modifierAlignByBaseline, jM2058copywmQWz5c$default2, sp2, (FontStyle) null, (FontWeight) null, FontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 130992);
                String strStringResource5 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.sports_stat_time_unit_hour, composer2, 0);
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
                long sp3 = TextUnitKt.getSp(12);
                long jM2058copywmQWz5c$default3 = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
                str5 = str2;
                Typeface typefaceCreate2 = Typeface.create(str6, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                FontFamily FontFamily3 = AndroidTypeface_androidKt.FontFamily(typefaceCreate2);
                str7 = "create(...)";
                TextKt.m1514Text4IGK_g(strStringResource5, modifierM558paddingqDBjuR0$default2, jM2058copywmQWz5c$default3, sp3, (FontStyle) null, (FontWeight) null, FontFamily3, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 130992);
                composer2 = composer2;
            } else {
                str4 = str3;
                str5 = str2;
                companion = companion2;
                str6 = SysFontMode.SYS_OPPO_SANS_MEDIUM;
                str7 = "create(...)";
                composer2.startReplaceGroup(1081694360);
            }
            composer2.endReplaceGroup();
            Composer composer3 = composer2;
            TextKt.m1514Text4IGK_g(str4, rowScopeInstance.alignByBaseline(companion), Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(46), (FontStyle) null, (FontWeight) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3456, 0, 130992);
            Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null);
            long sp4 = TextUnitKt.getSp(12);
            long jM2058copywmQWz5c$default4 = Color.m2058copywmQWz5c$default(jColor, 0.85f, 0.0f, 0.0f, 0.0f, 14, null);
            Typeface typefaceCreate3 = Typeface.create(str6, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate3, str7);
            TextKt.m1514Text4IGK_g(str5, modifierM558paddingqDBjuR0$default3, jM2058copywmQWz5c$default4, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3456, 0, 130992);
            composerStartRestartGroup = composer3;
            Modifier.Companion companion5 = companion;
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion5, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1088881834);
                float f3 = 19;
                Modifier modifierM213borderxT4_qwU = BorderKt.m213borderxT4_qwU(ClipKt.clip(SizeKt.m589height3ABfNKs(SizeKt.m610widthInVpY3zN4$default(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(7), 7, null), Dp.m4370constructorimpl((float) 83.3d), 0.0f, 2, null), Dp.m4370constructorimpl((float) 37.3d)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3))), Dp.m4370constructorimpl(1), jColor, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f3)));
                boolean z2 = (i3 & 896) == 256;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.cmk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportRecordListComposeKt.p(onStatisticsClick);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(AnimateButtonClickModifierKt.f(modifierM213borderxT4_qwU, null, (Function0) objRememberedValue, 1, null), Dp.m4370constructorimpl(f), 0.0f, 2, null);
                Alignment center = companion3.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM556paddingVpY3zN4$default);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                String strStringResource6 = StringResources_androidKt.stringResource(com.heytap.sports.R$string.fit_record_run_statistics, composerStartRestartGroup, 0);
                long sp5 = TextUnitKt.getSp(14);
                Typeface typefaceCreate4 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate4, str7);
                TextKt.m1514Text4IGK_g(strStringResource6, (Modifier) null, jColor, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3456, ConfigPackage.FRAME_SIZE_4, 122802);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1081694360);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            f2b.c("SportRecordListCompose", "PageHeader() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dmk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordListComposeKt.q(headerInfo, z, onStatisticsClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit q(fek fekVar, boolean z, Function0 function0, int i, Composer composer, int i2) {
        o(fekVar, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0b2c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03a6  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@NotNull final SportItemUiInfo sportUiInfo, @Nullable final Bitmap bitmap, @Nullable Function0<Unit> function0, @Nullable Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function02;
        boolean z;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        int i4;
        int i5;
        Composer composer2;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        int currentCompositeKeyHash4;
        Composer composerM1583constructorimpl4;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4;
        Composer composer3;
        Modifier.Companion companion;
        long j;
        Modifier.Companion companion2;
        int i6;
        int currentCompositeKeyHash5;
        Composer composerM1583constructorimpl5;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5;
        int i7;
        Modifier.Companion companion3;
        Composer composer4;
        Alignment.Companion companion4;
        int currentCompositeKeyHash6;
        Composer composerM1583constructorimpl6;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6;
        Modifier.Companion companion5;
        Alignment.Companion companion6;
        final Function0<Unit> function03;
        int iPushStyle;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(sportUiInfo, "sportUiInfo");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1474714884);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(sportUiInfo) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                function02 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    function02 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1474714884, i3, -1, "com.heytap.sports.record.list.ui.RunSportDetailItem (SportRecordListCompose.kt:466)");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                f2b.c("SportRecordListCompose", "RunSportDetailItem() : onRecompose()");
                int i9 = i3;
                long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_record_card_background, composerStartRestartGroup, 0);
                long jColor = ColorKt.Color(!DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 2583691263L : 2566914048L);
                Modifier.Companion companion7 = Modifier.INSTANCE;
                float f = 16;
                Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion7), Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null), Dp.m4370constructorimpl(104));
                Boolean boolValueOf = Boolean.valueOf(function02 == null);
                z = (i9 & 896) != 256;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.xlk
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SportRecordListComposeKt.s(function02);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.e(modifierM589height3ABfNKs, boolValueOf, (Function0) objRememberedValue), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f)));
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Horizontal start = arrangement.getStart();
                Alignment.Companion companion8 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion8.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion9.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor);
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion9.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion9.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion9.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion7, Dp.m4370constructorimpl(100)), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion8.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = companion9.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default);
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.useNode();
                } else {
                    composerStartRestartGroup.createNode(constructor2);
                }
                composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                Function0<Unit> function04 = function02;
                Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion9.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion9.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = companion9.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i10 = !bfk.b.contains(Integer.valueOf(sportUiInfo.getSportMode())) ? R$drawable.sports_his_item_indoor_running : R$drawable.sports_his_item_outdoor_running;
                f2b.c("SportRecordListCompose", "RunSportDetailItem() : bitmap = " + bitmap);
                if (bitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(-1325322229);
                    i5 = -1323940314;
                    ImageKt.Image(PainterResources_androidKt.painterResource(i10, composerStartRestartGroup, 0), (String) null, ClipKt.clip(SizeKt.m603size3ABfNKs(PaddingKt.m557paddingqDBjuR0(companion7, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(72)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(8))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                    i4 = 12;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1324920283);
                    i4 = 12;
                    i5 = -1323940314;
                    ImageKt.m258Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmap), null, BackgroundKt.m202backgroundbw27NRU$default(ClipKt.clip(SizeKt.m603size3ABfNKs(PaddingKt.m557paddingqDBjuR0(companion7, Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(12), Dp.m4370constructorimpl(f)), Dp.m4370constructorimpl(72)), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(8))), ColorResources_androidKt.colorResource(R$color.sports_tracks_icon_bg, composerStartRestartGroup, 0), null, 2, null), null, null, 0.0f, ColorFilter.Companion.m2100tintxETnrds$default(ColorFilter.INSTANCE, sportUiInfo.getIsFatMode() ? ColorKt.Color(4294940928L) : ColorKt.Color(4280804712L), 0, 2, null), 0, composerStartRestartGroup, 48, 184);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(companion7, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center = arrangement.getCenter();
                composer2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, companion8.getStart(), composer2, 6);
                composer2.startReplaceableGroup(i5);
                currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion9.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default2);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.useNode();
                } else {
                    composer2.createNode(constructor3);
                }
                composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion9.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion9.getSetResolvedCompositionLocals());
                setCompositeKeyHash3 = companion9.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composer2.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion8.getTop(), composer2, 0);
                composer2.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = companion9.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(companion7);
                if (composer2.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.useNode();
                } else {
                    composer2.createNode(constructor4);
                }
                composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy2, companion9.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap4, companion9.getSetResolvedCompositionLocals());
                setCompositeKeyHash4 = companion9.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                    composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                composer2.startReplaceableGroup(2058660585);
                String string = DateFormat.format("MM/dd", sportUiInfo.getStartTime()).toString();
                String str = sportUiInfo.getSportName() + " | " + string;
                long sp = TextUnitKt.getSp(i4);
                Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                Composer composer5 = composer2;
                TextKt.m1514Text4IGK_g(str, (Modifier) null, jColor, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer5, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                composer3 = composer5;
                if (sportUiInfo.getDeviceImageId() == null) {
                    composer3.startReplaceGroup(677751088);
                    companion = companion7;
                    j = jColor;
                    ImageKt.Image(PainterResources_androidKt.painterResource(sportUiInfo.getDeviceImageId().intValue(), composer3, 0), "", rowScopeInstance.align(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion7, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(14)), companion8.getCenterVertically()), (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer3, 24624, 104);
                    composer3 = composer3;
                } else {
                    companion = companion7;
                    j = jColor;
                    composer3.startReplaceGroup(654821380);
                }
                composer3.endReplaceGroup();
                if (sportUiInfo.getIsRepeatRecord()) {
                    companion2 = companion;
                    i6 = 3;
                    composer3.startReplaceGroup(654821380);
                } else {
                    composer3.startReplaceGroup(678296223);
                    String strStringResource = StringResources_androidKt.stringResource(R$string.sports_repeat_record, composer3, 0);
                    long sp2 = TextUnitKt.getSp(10);
                    Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                    Modifier.Companion companion10 = companion;
                    companion2 = companion10;
                    float f2 = 3;
                    Composer composer6 = composer3;
                    i6 = 3;
                    TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m201backgroundbw27NRU(PaddingKt.m554padding3ABfNKs(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentSize$default(PaddingKt.m558paddingqDBjuR0$default(companion10, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null), null, false, 3, null), j, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(4))), Dp.m4370constructorimpl(1)), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2))), Dp.m4370constructorimpl(f2), 0.0f, 2, null), j, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer6, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composer3 = composer6;
                }
                composer3.endReplaceGroup();
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
                Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
                composer3.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion8.getTop(), composer3, 0);
                composer3.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = companion9.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.useNode();
                } else {
                    composer3.createNode(constructor5);
                }
                composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer3);
                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy3, companion9.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap5, companion9.getSetResolvedCompositionLocals());
                setCompositeKeyHash5 = companion9.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                String sportValue = sportUiInfo.getSportValue();
                String runItemName = sportUiInfo.getRunItemName();
                String strSubstring = runItemName.substring(0, StringsKt.indexOf$default((CharSequence) runItemName, sportValue, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = runItemName.substring(StringsKt.indexOf$default((CharSequence) runItemName, sportValue, 0, false, 6, (Object) null) + sportValue.length(), runItemName.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String[] strArr = {strSubstring, sportValue, strSubstring2};
                AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                i7 = 0;
                while (i7 < i6) {
                    String str2 = strArr[i7];
                    if (str2.length() != 0) {
                        if (Intrinsics.areEqual(str2, sportValue)) {
                            iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(22), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65501, (DefaultConstructorMarker) null));
                            try {
                                builder.append(str2);
                                Unit unit = Unit.INSTANCE;
                            } finally {
                            }
                        } else {
                            iPushStyle = builder.pushStyle(new SpanStyle(0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65533, (DefaultConstructorMarker) null));
                            try {
                                builder.append(str2);
                                Unit unit2 = Unit.INSTANCE;
                            } finally {
                            }
                        }
                    }
                    i7++;
                    i6 = 3;
                }
                AnnotatedString annotatedString = builder.toAnnotatedString();
                long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer3, 0);
                FontFamily FontFamily = FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null));
                companion3 = Modifier.INSTANCE;
                composer4 = composer3;
                TextKt.m1515TextIbK3jfQ(annotatedString, rowScopeInstance.alignByBaseline(companion3), jColorResource2, 0L, null, null, FontFamily, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer4, 0, 0, 262072);
                composer4.endReplaceableGroup();
                composer4.endNode();
                composer4.endReplaceableGroup();
                composer4.endReplaceableGroup();
                Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
                companion4 = Alignment.INSTANCE;
                Alignment.Vertical centerVertically = companion4.getCenterVertically();
                composer4.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer4, 48);
                composer4.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer4.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor6 = companion11.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
                if (composer4.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.useNode();
                } else {
                    composer4.createNode(constructor6);
                }
                composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer4);
                Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy4, companion11.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap6, companion11.getSetResolvedCompositionLocals());
                setCompositeKeyHash6 = companion11.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl6.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                composer4.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_his_item_time, composer4, 0);
                float f3 = 14;
                Modifier modifierAlign = rowScopeInstance2.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl((float) 1.3d)), companion4.getCenterVertically());
                ContentScale.Companion companion12 = ContentScale.INSTANCE;
                ImageKt.Image(painterPainterResource, "", modifierAlign, (Alignment) null, companion12.getFit(), 0.0f, (ColorFilter) null, composer4, 24624, 104);
                String sportDuration = sportUiInfo.getSportDuration();
                Modifier modifierAlignByBaseline = rowScopeInstance2.alignByBaseline(companion3);
                float f4 = 2;
                Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(modifierAlignByBaseline, Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 0.0f, 14, null);
                long sp3 = TextUnitKt.getSp(i4);
                Typeface typefaceCreate3 = Typeface.create(C.SANS_SERIF_NAME, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                TextKt.m1514Text4IGK_g(sportDuration, modifierM558paddingqDBjuR0$default3, j, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composerStartRestartGroup = composer4;
                if (sportUiInfo.getHighLevelValue() != null || sportUiInfo.getHighLevelImage() == null) {
                    companion5 = companion3;
                    companion6 = companion4;
                    composerStartRestartGroup.startReplaceGroup(-260845796);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-233869007);
                    companion5 = companion3;
                    companion6 = companion4;
                    ImageKt.Image(PainterResources_androidKt.painterResource(sportUiInfo.getHighLevelImage().intValue(), composerStartRestartGroup, 0), "", rowScopeInstance2.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion3, Dp.m4370constructorimpl(i4), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl((float) 1.6d)), companion6.getCenterVertically()), (Alignment) null, companion12.getFit(), 0.0f, (ColorFilter) null, composerStartRestartGroup, 24624, 104);
                    String highLevelValue = sportUiInfo.getHighLevelValue();
                    Modifier modifierM558paddingqDBjuR0$default4 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance2.alignByBaseline(companion5), Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 0.0f, 14, null);
                    long sp4 = TextUnitKt.getSp(12);
                    Typeface typefaceCreate4 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
                    TextKt.m1514Text4IGK_g(highLevelValue, modifierM558paddingqDBjuR0$default4, j, sp4, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composerStartRestartGroup = composerStartRestartGroup;
                }
                composerStartRestartGroup.endReplaceGroup();
                if (sportUiInfo.getCalories() == null) {
                    composerStartRestartGroup.startReplaceGroup(-232864018);
                    Composer composer7 = composerStartRestartGroup;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_his_item_calories, composerStartRestartGroup, 0), "", rowScopeInstance2.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 0.0f, 14, null), Dp.m4370constructorimpl(f3)), Dp.m4370constructorimpl((float) 1.6d)), companion6.getCenterVertically()), (Alignment) null, companion12.getFit(), 0.0f, (ColorFilter) null, composer7, 24624, 104);
                    String calories = sportUiInfo.getCalories();
                    Modifier modifierM558paddingqDBjuR0$default5 = PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance2.alignByBaseline(companion5), Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 0.0f, 14, null);
                    long sp5 = TextUnitKt.getSp(12);
                    Typeface typefaceCreate5 = Typeface.create(C.SANS_SERIF_NAME, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
                    TextKt.m1514Text4IGK_g(calories, modifierM558paddingqDBjuR0$default5, j, sp5, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer7, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                    composerStartRestartGroup = composer7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-260845796);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                f2b.c("SportRecordListCompose", "RunSportDetailItem() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function03 = function04;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function03 = function02;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.ylk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SportRecordListComposeKt.t(sportUiInfo, bitmap, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i3 |= RendererCapabilities.DECODER_SUPPORT_MASK;
        function02 = function0;
        if ((i3 & 147) == 146) {
            if (i8 != 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            f2b.c("SportRecordListCompose", "RunSportDetailItem() : onRecompose()");
            int i92 = i3;
            long jColorResource3 = ColorResources_androidKt.colorResource(R$color.sports_record_card_background, composerStartRestartGroup, 0);
            long jColor2 = ColorKt.Color(!DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 2583691263L : 2566914048L);
            Modifier.Companion companion72 = Modifier.INSTANCE;
            float f5 = 16;
            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(dv0.c(companion72), Dp.m4370constructorimpl(f5), 0.0f, Dp.m4370constructorimpl(f5), 0.0f, 10, null), 0.0f, 1, null), Dp.m4370constructorimpl(104));
            Boolean boolValueOf2 = Boolean.valueOf(function02 == null);
            if ((i92 & 896) != 256) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.xlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListComposeKt.s(function02);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.e(modifierM589height3ABfNKs2, boolValueOf2, (Function0) objRememberedValue), jColorResource3, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f5)));
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.Horizontal start2 = arrangement2.getStart();
                Alignment.Companion companion82 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(start2, companion82.getTop(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion92 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor7 = companion92.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU2);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy5, companion92.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap7, companion92.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion92.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf7.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(SizeKt.m608width3ABfNKs(companion72, Dp.m4370constructorimpl(100)), 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(companion82.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion92.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default3);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Function0<Unit> function042 = function02;
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, companion92.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion92.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion92.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        if (!bfk.b.contains(Integer.valueOf(sportUiInfo.getSportMode()))) {
                        }
                        f2b.c("SportRecordListCompose", "RunSportDetailItem() : bitmap = " + bitmap);
                        if (bitmap != null) {
                        }
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        Modifier modifierFillMaxHeight$default22 = SizeKt.fillMaxHeight$default(companion72, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical center2 = arrangement2.getCenter();
                        composer2.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center2, companion82.getStart(), composer2, 6);
                        composer2.startReplaceableGroup(i5);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap32 = composer2.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor32 = companion92.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierFillMaxHeight$default22);
                        if (composer2.getApplier() == null) {
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion92.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion92.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion92.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting()) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            composer2.startReplaceableGroup(693286680);
                            MeasurePolicy measurePolicyRowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion82.getTop(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap42 = composer2.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor42 = companion92.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf42 = LayoutKt.modifierMaterializerOf(companion72);
                            if (composer2.getApplier() == null) {
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                            }
                            composerM1583constructorimpl4 = Updater.m1583constructorimpl(composer2);
                            Updater.m1590setimpl(composerM1583constructorimpl4, measurePolicyRowMeasurePolicy22, companion92.getSetMeasurePolicy());
                            Updater.m1590setimpl(composerM1583constructorimpl4, currentCompositionLocalMap42, companion92.getSetResolvedCompositionLocals());
                            setCompositeKeyHash4 = companion92.getSetCompositeKeyHash();
                            if (!composerM1583constructorimpl4.getInserting()) {
                                composerM1583constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM1583constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                function3ModifierMaterializerOf42.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                String string2 = DateFormat.format("MM/dd", sportUiInfo.getStartTime()).toString();
                                String str3 = sportUiInfo.getSportName() + " | " + string2;
                                long sp6 = TextUnitKt.getSp(i4);
                                Typeface typefaceCreate6 = Typeface.create(C.SANS_SERIF_NAME, 0);
                                Intrinsics.checkNotNullExpressionValue(typefaceCreate6, "create(...)");
                                Composer composer52 = composer2;
                                TextKt.m1514Text4IGK_g(str3, (Modifier) null, jColor2, sp6, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate6), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer52, ConfigPackage.FRAME_SIZE_4, 0, 130994);
                                composer3 = composer52;
                                if (sportUiInfo.getDeviceImageId() == null) {
                                }
                                composer3.endReplaceGroup();
                                if (sportUiInfo.getIsRepeatRecord()) {
                                }
                                composer3.endReplaceGroup();
                                composer3.endReplaceableGroup();
                                composer3.endNode();
                                composer3.endReplaceableGroup();
                                composer3.endReplaceableGroup();
                                Modifier modifierM558paddingqDBjuR0$default6 = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null);
                                composer3.startReplaceableGroup(693286680);
                                MeasurePolicy measurePolicyRowMeasurePolicy32 = RowKt.rowMeasurePolicy(arrangement2.getStart(), companion82.getTop(), composer3, 0);
                                composer3.startReplaceableGroup(-1323940314);
                                currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap52 = composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor52 = companion92.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf52 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default6);
                                if (composer3.getApplier() == null) {
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                }
                                composerM1583constructorimpl5 = Updater.m1583constructorimpl(composer3);
                                Updater.m1590setimpl(composerM1583constructorimpl5, measurePolicyRowMeasurePolicy32, companion92.getSetMeasurePolicy());
                                Updater.m1590setimpl(composerM1583constructorimpl5, currentCompositionLocalMap52, companion92.getSetResolvedCompositionLocals());
                                setCompositeKeyHash5 = companion92.getSetCompositeKeyHash();
                                if (!composerM1583constructorimpl5.getInserting()) {
                                    composerM1583constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                    composerM1583constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                                    function3ModifierMaterializerOf52.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                                    composer3.startReplaceableGroup(2058660585);
                                    String sportValue2 = sportUiInfo.getSportValue();
                                    String runItemName2 = sportUiInfo.getRunItemName();
                                    String strSubstring3 = runItemName2.substring(0, StringsKt.indexOf$default((CharSequence) runItemName2, sportValue2, 0, false, 6, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                    String strSubstring22 = runItemName2.substring(StringsKt.indexOf$default((CharSequence) runItemName2, sportValue2, 0, false, 6, (Object) null) + sportValue2.length(), runItemName2.length());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring22, "substring(...)");
                                    String[] strArr2 = {strSubstring3, sportValue2, strSubstring22};
                                    AnnotatedString.Builder builder2 = new AnnotatedString.Builder(0, 1, null);
                                    i7 = 0;
                                    while (i7 < i6) {
                                    }
                                    AnnotatedString annotatedString2 = builder2.toAnnotatedString();
                                    long jColorResource22 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer3, 0);
                                    FontFamily FontFamily2 = FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null));
                                    companion3 = Modifier.INSTANCE;
                                    composer4 = composer3;
                                    TextKt.m1515TextIbK3jfQ(annotatedString2, rowScopeInstance3.alignByBaseline(companion3), jColorResource22, 0L, null, null, FontFamily2, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer4, 0, 0, 262072);
                                    composer4.endReplaceableGroup();
                                    composer4.endNode();
                                    composer4.endReplaceableGroup();
                                    composer4.endReplaceableGroup();
                                    Modifier modifierM558paddingqDBjuR0$default22 = PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
                                    companion4 = Alignment.INSTANCE;
                                    Alignment.Vertical centerVertically2 = companion4.getCenterVertically();
                                    composer4.startReplaceableGroup(693286680);
                                    MeasurePolicy measurePolicyRowMeasurePolicy42 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer4, 48);
                                    composer4.startReplaceableGroup(-1323940314);
                                    currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                    CompositionLocalMap currentCompositionLocalMap62 = composer4.getCurrentCompositionLocalMap();
                                    ComposeUiNode.Companion companion112 = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor62 = companion112.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf62 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default22);
                                    if (composer4.getApplier() == null) {
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                    }
                                    composerM1583constructorimpl6 = Updater.m1583constructorimpl(composer4);
                                    Updater.m1590setimpl(composerM1583constructorimpl6, measurePolicyRowMeasurePolicy42, companion112.getSetMeasurePolicy());
                                    Updater.m1590setimpl(composerM1583constructorimpl6, currentCompositionLocalMap62, companion112.getSetResolvedCompositionLocals());
                                    setCompositeKeyHash6 = companion112.getSetCompositeKeyHash();
                                    if (!composerM1583constructorimpl6.getInserting()) {
                                        composerM1583constructorimpl6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                                        composerM1583constructorimpl6.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                                        function3ModifierMaterializerOf62.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer4)), composer4, 0);
                                        composer4.startReplaceableGroup(2058660585);
                                        RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                                        Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R$drawable.sports_his_item_time, composer4, 0);
                                        float f32 = 14;
                                        Modifier modifierAlign2 = rowScopeInstance22.align(PaddingKt.m554padding3ABfNKs(SizeKt.m603size3ABfNKs(companion3, Dp.m4370constructorimpl(f32)), Dp.m4370constructorimpl((float) 1.3d)), companion4.getCenterVertically());
                                        ContentScale.Companion companion122 = ContentScale.INSTANCE;
                                        ImageKt.Image(painterPainterResource2, "", modifierAlign2, (Alignment) null, companion122.getFit(), 0.0f, (ColorFilter) null, composer4, 24624, 104);
                                        String sportDuration2 = sportUiInfo.getSportDuration();
                                        Modifier modifierAlignByBaseline2 = rowScopeInstance22.alignByBaseline(companion3);
                                        float f42 = 2;
                                        Modifier modifierM558paddingqDBjuR0$default32 = PaddingKt.m558paddingqDBjuR0$default(modifierAlignByBaseline2, Dp.m4370constructorimpl(f42), 0.0f, 0.0f, 0.0f, 14, null);
                                        long sp32 = TextUnitKt.getSp(i4);
                                        Typeface typefaceCreate32 = Typeface.create(C.SANS_SERIF_NAME, 0);
                                        Intrinsics.checkNotNullExpressionValue(typefaceCreate32, "create(...)");
                                        TextKt.m1514Text4IGK_g(sportDuration2, modifierM558paddingqDBjuR0$default32, j, sp32, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate32), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                                        composerStartRestartGroup = composer4;
                                        if (sportUiInfo.getHighLevelValue() != null) {
                                            companion5 = companion3;
                                            companion6 = companion4;
                                            composerStartRestartGroup.startReplaceGroup(-260845796);
                                            composerStartRestartGroup.endReplaceGroup();
                                            if (sportUiInfo.getCalories() == null) {
                                            }
                                            composerStartRestartGroup.endReplaceGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endNode();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endNode();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endNode();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            composerStartRestartGroup.endReplaceableGroup();
                                            f2b.c("SportRecordListCompose", "RunSportDetailItem() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                                            if (ComposerKt.isTraceInProgress()) {
                                            }
                                            function03 = function042;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
        }
    }

    public static final Unit s(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(SportItemUiInfo sportItemUiInfo, Bitmap bitmap, Function0 function0, int i, int i2, Composer composer, int i3) {
        r(sportItemUiInfo, bitmap, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void u(@NotNull final String month, @NotNull String value, @NotNull final Function0<Unit> onMonthClick, @Nullable Composer composer, final int i) {
        int i2;
        Composer composer2;
        final String str;
        Intrinsics.checkNotNullParameter(month, "month");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onMonthClick, "onMonthClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(1744075142);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(month) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(value) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onMonthClick) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            str = value;
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1744075142, i2, -1, "com.heytap.sports.record.list.ui.StickMonthItem (SportRecordListCompose.kt:215)");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_records_page_bg, composerStartRestartGroup, 0);
            f2b.c("SportRecordListCompose", "StickMonthItem() : onRecompose()");
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM556paddingVpY3zN4$default = PaddingKt.m556paddingVpY3zN4$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(dv0.c(companion), Dp.m4370constructorimpl(34)), 0.0f, 1, null), jColorResource, null, 2, null), Dp.m4370constructorimpl(24), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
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
            long sp = TextUnitKt.getSp(14);
            long jColorResource2 = ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.zlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListComposeKt.w(onMonthClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            int i4 = i2;
            TextKt.m1514Text4IGK_g(month, ClickableKt.m234clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), jColorResource2, sp, (FontStyle) null, (FontWeight) null, FontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i2 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130992);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_ic_down, composerStartRestartGroup, 0);
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.INSTANCE.m2096getWhite0d7_KjU() : Color.INSTANCE.m2095getUnspecified0d7_KjU();
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(20));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue3;
            boolean z2 = i3 == 256;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue4 == companion3.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.amk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportRecordListComposeKt.v(onMonthClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            IconKt.m1364Iconww6aTOc(painterPainterResource, "", PaddingKt.m558paddingqDBjuR0$default(ClickableKt.m234clickableO2vRcR0$default(modifierM589height3ABfNKs, mutableInteractionSource2, null, false, null, null, (Function0) objRememberedValue4, 28, null), Dp.m4370constructorimpl((float) 6.6d), 0.0f, 0.0f, 0.0f, 14, null), jM2096getWhite0d7_KjU, composerStartRestartGroup, 48, 0);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            long sp2 = TextUnitKt.getSp(14);
            long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 2583691263L : 2566914048L);
            Typeface typefaceCreate2 = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            composer2 = composerStartRestartGroup;
            str = value;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, jColor, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i4 >> 3) & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130994);
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            f2b.c("SportRecordListCompose", "StickMonthItem() : duration=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.bmk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportRecordListComposeKt.x(month, str, onMonthClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit v(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit w(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit x(String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        u(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
