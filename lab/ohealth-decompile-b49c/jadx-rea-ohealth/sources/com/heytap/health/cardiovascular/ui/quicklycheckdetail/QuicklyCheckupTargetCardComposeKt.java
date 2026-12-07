package com.heytap.health.cardiovascular.ui.quicklycheckdetail;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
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
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutBaseScope;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.WavUtil;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.R$color;
import com.heytap.health.cardiovascular.R$drawable;
import com.heytap.health.cardiovascular.R$plurals;
import com.heytap.health.cardiovascular.R$string;
import com.heytap.health.cardiovascular.model.MultipleSignsAnalysis;
import com.heytap.health.cardiovascular.model.ScoreAnalysis;
import com.heytap.health.cardiovascular.model.SingleSleepInfo;
import com.heytap.health.cardiovascular.model.WristTemperatureInfo;
import com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt;
import com.heytap.health.cardiovascular.util.CardiovascularUtil;
import com.heytap.health.cardiovascular.util.b;
import com.heytap.health.operation.operation.OperationWebViewActivity;
import com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.er6;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oy2;
import com.oplus.aiunit.vision.yff;
import com.oplus.aiunit.vision.z45;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001aF\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00002\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001f\u0010\u0012\u001a!\u0010#\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u0016H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010*\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\u0005H\u0007¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"", "titleId", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "clickBlock", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "M", "(ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "", "pwvValue", "degreeVascularElasticity", "Y", "(FILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "heartRateValue", "G", "(ILandroidx/compose/runtime/Composer;I)V", "", "clientDataId", "ecgDiagnosisResults", "", "canClick", "C", "(Ljava/lang/String;IZLandroidx/compose/runtime/Composer;I)V", "hrvValue", "updateTime", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(IILandroidx/compose/runtime/Composer;I)V", "bloodOxygenValue", "x", "Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;", "info", "isItemsValid", "b0", "(Lcom/heytap/health/cardiovascular/model/WristTemperatureInfo;ZLandroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "data", "P", "(Lcom/heytap/databaseengine/model/AssessmentRecord;ZLandroidx/compose/runtime/Composer;I)V", "invalidStr", "J", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroidx/compose/runtime/Composer;I)V", "cardiovascular_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuicklyCheckupTargetCardCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuicklyCheckupTargetCardCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupTargetCardComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,851:1\n1225#2,6:852\n1225#2,6:988\n955#2,6:1088\n955#2,6:1164\n955#2,6:1299\n154#3:858\n154#3:859\n154#3:895\n154#3:896\n154#3:932\n154#3:933\n154#3:934\n164#3:940\n154#3:941\n154#3:942\n154#3:994\n164#3:1030\n154#3:1031\n164#3:1032\n154#3:1033\n154#3:1034\n154#3:1040\n154#3:1082\n154#3:1114\n154#3:1151\n154#3:1157\n154#3:1158\n154#3:1226\n154#3:1232\n154#3:1288\n154#3:1325\n154#3:1362\n154#3:1368\n154#3:1369\n154#3:1407\n154#3:1413\n74#4,6:860\n80#4:894\n74#4,6:943\n80#4:977\n84#4:982\n84#4:987\n74#4,6:995\n80#4:1029\n84#4:1039\n78#5,11:866\n78#5,11:903\n91#5:938\n78#5,11:949\n91#5:981\n91#5:986\n78#5,11:1001\n91#5:1038\n78#5,11:1048\n91#5:1080\n78#5,11:1122\n91#5:1155\n78#5,11:1197\n91#5:1230\n78#5,11:1240\n91#5:1292\n78#5,11:1333\n91#5:1366\n78#5,11:1378\n91#5:1411\n456#6,8:877\n464#6,3:891\n456#6,8:914\n464#6,3:928\n467#6,3:935\n456#6,8:960\n464#6,3:974\n467#6,3:978\n467#6,3:983\n456#6,8:1012\n464#6,3:1026\n467#6,3:1035\n456#6,8:1059\n464#6,3:1073\n467#6,3:1077\n25#6:1087\n456#6,8:1133\n464#6,3:1147\n467#6,3:1152\n25#6:1163\n456#6,8:1208\n464#6,3:1222\n467#6,3:1227\n456#6,8:1251\n464#6,3:1265\n467#6,3:1289\n25#6:1298\n456#6,8:1344\n464#6,3:1358\n467#6,3:1363\n456#6,8:1389\n464#6,3:1403\n467#6,3:1408\n3737#7,6:885\n3737#7,6:922\n3737#7,6:968\n3737#7,6:1020\n3737#7,6:1067\n3737#7,6:1141\n3737#7,6:1216\n3737#7,6:1259\n3737#7,6:1352\n3737#7,6:1397\n87#8,6:897\n93#8:931\n97#8:939\n86#8,7:1041\n93#8:1076\n97#8:1081\n86#8,7:1115\n93#8:1150\n97#8:1156\n86#8,7:1190\n93#8:1225\n97#8:1231\n86#8,7:1233\n93#8:1268\n97#8:1293\n86#8,7:1326\n93#8:1361\n97#8:1367\n86#8,7:1371\n93#8:1406\n97#8:1412\n73#9,4:1083\n77#9,20:1094\n73#9,4:1159\n77#9,20:1170\n73#9,4:1294\n77#9,20:1305\n1099#10:1269\n928#10,6:1270\n928#10,6:1276\n928#10,6:1282\n1#11:1370\n*S KotlinDebug\n*F\n+ 1 QuicklyCheckupTargetCardCompose.kt\ncom/heytap/health/cardiovascular/ui/quicklycheckdetail/QuicklyCheckupTargetCardComposeKt\n*L\n75#1:852,6\n294#1:988,6\n155#1:1088,6\n361#1:1164,6\n589#1:1299,6\n78#1:858\n80#1:859\n85#1:895\n86#1:896\n89#1:932\n99#1:933\n100#1:934\n109#1:940\n111#1:941\n114#1:942\n817#1:994\n819#1:1030\n819#1:1031\n828#1:1032\n830#1:1033\n834#1:1034\n846#1:1040\n158#1:1082\n238#1:1114\n268#1:1151\n274#1:1157\n314#1:1158\n477#1:1226\n483#1:1232\n580#1:1288\n664#1:1325\n714#1:1362\n720#1:1368\n769#1:1369\n788#1:1407\n801#1:1413\n82#1:860,6\n82#1:894\n114#1:943,6\n114#1:977\n114#1:982\n82#1:987\n817#1:995,6\n817#1:1029\n817#1:1039\n82#1:866,11\n83#1:903,11\n83#1:938\n114#1:949,11\n114#1:981\n82#1:986\n817#1:1001,11\n817#1:1038\n141#1:1048,11\n141#1:1080\n257#1:1122,11\n257#1:1155\n466#1:1197,11\n466#1:1230\n550#1:1240,11\n550#1:1292\n703#1:1333,11\n703#1:1366\n777#1:1378,11\n777#1:1411\n82#1:877,8\n82#1:891,3\n83#1:914,8\n83#1:928,3\n83#1:935,3\n114#1:960,8\n114#1:974,3\n114#1:978,3\n82#1:983,3\n817#1:1012,8\n817#1:1026,3\n817#1:1035,3\n141#1:1059,8\n141#1:1073,3\n141#1:1077,3\n155#1:1087\n257#1:1133,8\n257#1:1147,3\n257#1:1152,3\n361#1:1163\n466#1:1208,8\n466#1:1222,3\n466#1:1227,3\n550#1:1251,8\n550#1:1265,3\n550#1:1289,3\n589#1:1298\n703#1:1344,8\n703#1:1358,3\n703#1:1363,3\n777#1:1389,8\n777#1:1403,3\n777#1:1408,3\n82#1:885,6\n83#1:922,6\n114#1:968,6\n817#1:1020,6\n141#1:1067,6\n257#1:1141,6\n466#1:1216,6\n550#1:1259,6\n703#1:1352,6\n777#1:1397,6\n83#1:897,6\n83#1:931\n83#1:939\n141#1:1041,7\n141#1:1076\n141#1:1081\n257#1:1115,7\n257#1:1150\n257#1:1156\n466#1:1190,7\n466#1:1225\n466#1:1231\n550#1:1233,7\n550#1:1268\n550#1:1293\n703#1:1326,7\n703#1:1361\n703#1:1367\n777#1:1371,7\n777#1:1406\n777#1:1412\n155#1:1083,4\n155#1:1094,20\n361#1:1159,4\n361#1:1170,20\n589#1:1294,4\n589#1:1305,20\n560#1:1269\n561#1:1270,6\n562#1:1276,6\n563#1:1282,6\n*E\n"})
/* loaded from: classes8.dex */
public final class QuicklyCheckupTargetCardComposeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public a(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), this.i.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public b(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public c(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public d(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ Float i;

        public e(Float f) {
            this.i = f;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, this.i.floatValue(), 60, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public f(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(to.getStart(), this.i.getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public g(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            ConstrainScope.m4631linkTo8ZKsbrE$default(to, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.j.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public h(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            ConstrainScope.m4631linkTo8ZKsbrE$default(to, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.j.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public i(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            ConstrainScope.m4631linkTo8ZKsbrE$default(to, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.j.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public j(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(to.getEnd(), this.i.getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public k(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), this.i.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public l(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public m(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public n(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getStart(), this.i.getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public o(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getStart(), this.i.getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class p implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public p(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), this.i.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class q implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;
        public final /* synthetic */ ConstrainedLayoutReference j;

        public q(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
            this.i = constrainedLayoutReference;
            this.j = constrainedLayoutReference2;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), this.j.getStart(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class r implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public r(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, this.i.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class s implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ float i;

        public s(float f) {
            this.i = f;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            ConstrainScope.m4631linkTo8ZKsbrE$default(constrainAs, constrainAs.getParent().getStart(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, this.i, 60, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class t implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public t(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            ConstrainScope.m4631linkTo8ZKsbrE$default(to, this.i.getStart(), this.i.getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 124, (Object) null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class u implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public u(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(to.getEnd(), this.i.getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class v implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public v(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope to) {
            Intrinsics.checkNotNullParameter(to, "$this$to");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(to.getStart(), this.i.getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(to.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void A(@Nullable Composer composer, final int i2) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-55641403);
        if (i2 == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-55641403, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.BottomHintItem (QuicklyCheckupTargetCardCompose.kt:841)");
            }
            float f2 = 16;
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_footer_hint_v1, composerStartRestartGroup, 0), PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(40), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(24)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m4255boximpl(TextAlign.INSTANCE.m4262getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composerStartRestartGroup, 0), composer2, 0, 0, 65020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.iff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.B(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit B(int i2, Composer composer, int i3) {
        A(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void C(@NotNull final String clientDataId, final int i2, final boolean z, @Nullable Composer composer, final int i3) {
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(clientDataId, "clientDataId");
        Composer composerStartRestartGroup = composer.startRestartGroup(737251997);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(clientDataId) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i6 = i4;
        if ((i6 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(737251997, i6, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.EcgCard (QuicklyCheckupTargetCardCompose.kt:280)");
            }
            final int iA = oy2.a.a(Integer.valueOf(i2));
            switch (i2) {
                case 0:
                    i5 = R$string.health_cardiovascular_60s_ecg_hint1;
                    break;
                case 1:
                    i5 = R$string.health_cardiovascular_60s_ecg_hint2;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    i5 = R$string.health_cardiovascular_60s_ecg_hint3;
                    break;
                case 8:
                    i5 = R$string.health_cardiovascular_60s_ecg_hint4;
                    break;
                default:
                    i5 = R$string.health_cardiovascular_60s_ecg_hint3;
                    break;
            }
            final int i7 = i5;
            if (i2 != 0) {
                z3 = true;
                z2 = true;
            } else {
                z2 = true;
                z3 = false;
            }
            final boolean z4 = z3;
            boolean zB = er6.b(er6.a, z, CardiovascularUtil.a.d(), clientDataId, false, 8, null);
            boolean z5 = ((i6 & 896) == 256) | ((i6 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.jff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuicklyCheckupTargetCardComposeKt.D(z, clientDataId);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            int i8 = R$string.health_cardiovascular_ecg_title;
            if (!zB) {
                function0 = null;
            }
            M(i8, null, function0, ComposableLambdaKt.rememberComposableLambda(1073929187, true, new Function2() { // from class: com.oplus.aiunit.vision.kff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.E(iA, z4, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.F(clientDataId, i2, z, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit D(boolean z, String str) {
        if (!er6.b(er6.a, z, CardiovascularUtil.a.d(), str, false, 8, null)) {
            return Unit.INSTANCE;
        }
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OperationWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("jumpUrl", "ecg/index.html?page=EcgRecord&id=" + str);
        contextA.startActivity(intent);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit E(int i2, boolean z, int i3, Composer composer, int i4) {
        if ((i4 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1073929187, i4, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.EcgCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:304)");
            }
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(z, composer, 0), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(String str, int i2, boolean z, int i3, Composer composer, int i4) {
        C(str, i2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void G(final int i2, @Nullable Composer composer, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1625526497);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1625526497, i4, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.HeartRateCard (QuicklyCheckupTargetCardCompose.kt:245)");
            }
            int i5 = i2 <= 50 ? R$string.health_cardiovascular_heart_rate_hint_low : i2 >= 100 ? R$string.health_cardiovascular_heart_rate_hint_ligh : R$string.health_cardiovascular_heart_rate_hint;
            final boolean z = i2 <= 50 || i2 >= 100;
            final int i6 = i5;
            M(R$string.health_cardiovascular_heart_rate_title, null, null, ComposableLambdaKt.rememberComposableLambda(2036629273, true, new Function2() { // from class: com.oplus.aiunit.vision.gff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.H(i6, i2, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.I(i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit H(int i2, int i3, boolean z, Composer composer, int i4) {
        if ((i4 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2036629273, i4, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.HeartRateCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:256)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(c3d.h(i3), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(z, composer, 0), composer, 0, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_heart_rate_state_util, composer, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(z, composer, 0), composer, 0, 0, 65532);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit I(int i2, int i3, Composer composer, int i4) {
        G(i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void J(@Nullable final String str, @Nullable Composer composer, final int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1442619679);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1442619679, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.InValidMeasureItem (QuicklyCheckupTargetCardCompose.kt:812)");
            }
            if (str == null || str.length() == 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.aff
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupTargetCardComposeKt.K(str, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 12;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(companion, jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f2)));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            float f3 = 16;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl((float) 23.5d), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl((float) 15.5d));
            long sp = TextUnitKt.getSp(16);
            Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            TextKt.m1514Text4IGK_g(str, modifierM557paddingqDBjuR0, ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, (i3 & 14) | ConfigPackage.FRAME_SIZE_4, 0, 130992);
            BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f3), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_invalid_hint, composerStartRestartGroup, 0), PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(20)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composerStartRestartGroup, 0), composerStartRestartGroup, 0, 0, 65532);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.lff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.L(str, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public static final Unit K(String str, int i2, Composer composer, int i3) {
        J(str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit L(String str, int i2, Composer composer, int i3) {
        J(str, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03ac  */
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(final int i2, @Nullable Modifier modifier, @Nullable Function0<Unit> function0, @NotNull final Function2<? super Composer, ? super Integer, Unit> content, @Nullable Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function0<Unit> function02;
        final Function0<Unit> function03;
        Modifier modifierM201backgroundbw27NRU;
        int currentCompositeKeyHash;
        Composer composerM1583constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        Composer composerM1583constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        Modifier.Companion companion;
        int currentCompositeKeyHash3;
        Composer composerM1583constructorimpl3;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3;
        final Function0<Unit> function04;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1941187583);
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    function02 = function0;
                    i5 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
                }
                if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                    i5 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
                }
                if ((i5 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function04 = function02;
                } else {
                    Modifier modifier4 = i7 == 0 ? Modifier.INSTANCE : modifier2;
                    function03 = i6 == 0 ? null : function02;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1941187583, i5, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCard (QuicklyCheckupTargetCardCompose.kt:69)");
                    }
                    long jColorResource = ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
                    if (function03 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1815058412);
                        boolean z = (i5 & 896) == 256;
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.nff
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return QuicklyCheckupTargetCardComposeKt.N(function03);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(AnimateButtonClickModifierKt.f(modifier4, null, (Function0) objRememberedValue, 1, null), jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12)));
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1814881867);
                        composerStartRestartGroup.endReplaceGroup();
                        modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(modifier4, jColorResource, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(12)));
                    }
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Vertical top = arrangement.getTop();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor = companion3.getConstructor();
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
                    Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(52)), 0.0f, 1, null);
                    Alignment.Vertical centerVertically = companion2.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    float f2 = 16;
                    float f3 = 12;
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 10, null);
                    String strStringResource = StringResources_androidKt.stringResource(i2, composerStartRestartGroup, i5 & 14);
                    long sp = TextUnitKt.getSp(16);
                    Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                    Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
                    int i8 = i5;
                    Modifier modifier5 = modifier4;
                    TextKt.m1514Text4IGK_g(strStringResource, modifierM558paddingqDBjuR0$default, ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
                    composerStartRestartGroup = composerStartRestartGroup;
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, companion4, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    if (function03 == null) {
                        composerStartRestartGroup.startReplaceGroup(-689527911);
                        companion = companion4;
                        ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.health_cardiovascular_arrow_right, composerStartRestartGroup, 0), (String) null, hw0.b(SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, 0.0f, Dp.m4370constructorimpl(f3), 0.0f, 11, null), Dp.m4370constructorimpl(24))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                    } else {
                        companion = companion4;
                        composerStartRestartGroup.startReplaceGroup(-693692823);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f2), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
                    Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f2));
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
                    setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    content.invoke(composerStartRestartGroup, Integer.valueOf((i8 >> 9) & 14));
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
                    function04 = function03;
                    modifier3 = modifier5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.off
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return QuicklyCheckupTargetCardComposeKt.O(i2, modifier3, function04, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i5 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            function02 = function0;
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            }
            if ((i5 & 1171) == 1170) {
                if (i7 == 0) {
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                long jColorResource2 = ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0);
                if (function03 == null) {
                }
                composerStartRestartGroup.startReplaceableGroup(-483455358);
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.Vertical top2 = arrangement2.getTop();
                Alignment.Companion companion22 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(top2, companion22.getStart(), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion32 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor4 = companion32.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierM201backgroundbw27NRU);
                if (composerStartRestartGroup.getApplier() == null) {
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                }
                composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy3, companion32.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap4, companion32.getSetResolvedCompositionLocals());
                setCompositeKeyHash = companion32.getSetCompositeKeyHash();
                if (!composerM1583constructorimpl.getInserting()) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    Modifier.Companion companion42 = Modifier.INSTANCE;
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion42, 0.0f, Dp.m4370constructorimpl(8), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(52)), 0.0f, 1, null);
                    Alignment.Vertical centerVertically2 = companion22.getCenterVertically();
                    composerStartRestartGroup.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement2.getStart(), centerVertically2, composerStartRestartGroup, 48);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap22 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor22 = companion32.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf22 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
                    if (composerStartRestartGroup.getApplier() == null) {
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                    }
                    composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRowMeasurePolicy2, companion32.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap22, companion32.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = companion32.getSetCompositeKeyHash();
                    if (!composerM1583constructorimpl2.getInserting()) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        function3ModifierMaterializerOf22.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        float f22 = 16;
                        float f32 = 12;
                        Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion42, Dp.m4370constructorimpl(f22), 0.0f, Dp.m4370constructorimpl(f32), 0.0f, 10, null);
                        String strStringResource2 = StringResources_androidKt.stringResource(i2, composerStartRestartGroup, i5 & 14);
                        long sp2 = TextUnitKt.getSp(16);
                        Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                        Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
                        int i82 = i5;
                        Modifier modifier52 = modifier4;
                        TextKt.m1514Text4IGK_g(strStringResource2, modifierM558paddingqDBjuR0$default2, ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composerStartRestartGroup, 0), sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
                        composerStartRestartGroup = composerStartRestartGroup;
                        SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, companion42, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                        if (function03 == null) {
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        BoxKt.Box(BackgroundKt.m202backgroundbw27NRU$default(PaddingKt.m556paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl((float) 0.33d)), 0.0f, 1, null), Dp.m4370constructorimpl(f22), 0.0f, 2, null), ColorKt.Color(520093696), null, 2, null), composerStartRestartGroup, 6);
                        Modifier modifierM557paddingqDBjuR02 = PaddingKt.m557paddingqDBjuR0(companion, Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f32), Dp.m4370constructorimpl(f22), Dp.m4370constructorimpl(f22));
                        composerStartRestartGroup.startReplaceableGroup(-483455358);
                        MeasurePolicy measurePolicyColumnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement2.getTop(), companion22.getStart(), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap32 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor32 = companion32.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf32 = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR02);
                        if (composerStartRestartGroup.getApplier() == null) {
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                        }
                        composerM1583constructorimpl3 = Updater.m1583constructorimpl(composerStartRestartGroup);
                        Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy22, companion32.getSetMeasurePolicy());
                        Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap32, companion32.getSetResolvedCompositionLocals());
                        setCompositeKeyHash3 = companion32.getSetCompositeKeyHash();
                        if (!composerM1583constructorimpl3.getInserting()) {
                            composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            function3ModifierMaterializerOf32.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                            composerStartRestartGroup.startReplaceableGroup(2058660585);
                            content.invoke(composerStartRestartGroup, Integer.valueOf((i82 >> 9) & 14));
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                            function04 = function03;
                            modifier3 = modifier52;
                        }
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
        }
        function02 = function0;
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
        }
        if ((i5 & 1171) == 1170) {
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final Unit N(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit O(int i2, Modifier modifier, Function0 function0, Function2 function2, int i3, int i4, Composer composer, int i5) {
        M(i2, modifier, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0176  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void P(@NotNull final AssessmentRecord data, final boolean z, @Nullable Composer composer, final int i2) {
        int i3;
        boolean z2;
        final ScoreAnalysis scoreAnalysis;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1726897458);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(data) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1726897458, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepCard (QuicklyCheckupTargetCardCompose.kt:675)");
            }
            boolean zI = CardiovascularUtil.a.i();
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            final MultipleSignsAnalysis multipleSignsAnalysis = (MultipleSignsAnalysis) companion.u(data.getSleepCrossAnalysis(), MultipleSignsAnalysis.class);
            boolean z3 = false;
            if (!zI || multipleSignsAnalysis == null) {
                z2 = false;
                scoreAnalysis = (ScoreAnalysis) companion.u(data.getScoreAnalysis(), ScoreAnalysis.class);
                if (scoreAnalysis != null) {
                    Integer curAvgScore = scoreAnalysis.getCurAvgScore();
                    if ((curAvgScore != null ? curAvgScore.intValue() : 0) > 0) {
                        z3 = true;
                    }
                }
                final SingleSleepInfo singleSleepInfo = (SingleSleepInfo) companion.u(data.getSingleSleepInfo(), SingleSleepInfo.class);
                f2b.b("SleepCard() crossAnalysis=" + multipleSignsAnalysis + "; scoreAnalysis=" + scoreAnalysis + "; single=" + singleSleepInfo);
                if (!z || singleSleepInfo == null) {
                    composerStartRestartGroup.startReplaceGroup(-881593977);
                    if (!z2) {
                        composerStartRestartGroup.startReplaceGroup(-881651730);
                        M(R$string.health_cardiovascular_sleep_title, null, null, ComposableLambdaKt.rememberComposableLambda(1387144053, true, new Function2() { // from class: com.oplus.aiunit.vision.cff
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return QuicklyCheckupTargetCardComposeKt.R(multipleSignsAnalysis, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (z3) {
                        composerStartRestartGroup.startReplaceGroup(-880727744);
                        M(R$string.health_cardiovascular_sleep_title, null, null, ComposableLambdaKt.rememberComposableLambda(-54265364, true, new Function2() { // from class: com.oplus.aiunit.vision.dff
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return QuicklyCheckupTargetCardComposeKt.S(scoreAnalysis, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        if (singleSleepInfo != null) {
                            composerStartRestartGroup.startReplaceGroup(-879500144);
                            M(R$string.health_cardiovascular_sleep_title, null, null, ComposableLambdaKt.rememberComposableLambda(-939001171, true, new Function2() { // from class: com.oplus.aiunit.vision.eff
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return QuicklyCheckupTargetCardComposeKt.T(singleSleepInfo, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-910483404);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    Integer state = singleSleepInfo.getState();
                    if ((state != null ? state.intValue() : -1) > 0) {
                        composerStartRestartGroup.startReplaceGroup(-882962689);
                        M(R$string.health_cardiovascular_sleep_title, null, null, ComposableLambdaKt.rememberComposableLambda(-233745767, true, new Function2() { // from class: com.oplus.aiunit.vision.bff
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return QuicklyCheckupTargetCardComposeKt.Q(singleSleepInfo, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            } else {
                Long timestamp = multipleSignsAnalysis.getTimestamp();
                if ((timestamp != null ? timestamp.longValue() : 0L) > 0) {
                    z2 = true;
                }
                scoreAnalysis = (ScoreAnalysis) companion.u(data.getScoreAnalysis(), ScoreAnalysis.class);
                if (scoreAnalysis != null) {
                }
                final SingleSleepInfo singleSleepInfo2 = (SingleSleepInfo) companion.u(data.getSingleSleepInfo(), SingleSleepInfo.class);
                f2b.b("SleepCard() crossAnalysis=" + multipleSignsAnalysis + "; scoreAnalysis=" + scoreAnalysis + "; single=" + singleSleepInfo2);
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-881593977);
                    if (!z2) {
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.U(data, z, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Q(SingleSleepInfo singleSleepInfo, Composer composer, int i2) {
        int i3;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-233745767, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:695)");
            }
            Integer state = singleSleepInfo.getState();
            if (state != null && state.intValue() == 1) {
                i3 = R$string.health_cardiovascular_60s_sleep_nodata_hint1;
            } else if (state != null && state.intValue() == 2) {
                i3 = R$string.health_cardiovascular_60s_sleep_nodata_hint2;
            } else if (state != null && state.intValue() == 3) {
                i3 = R$string.health_cardiovascular_60s_sleep_nodata_hint3;
            } else {
                if (state == null || state.intValue() != 4) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    return Unit.INSTANCE;
                }
                i3 = R$string.health_cardiovascular_60s_sleep_nodata_hint4;
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g("--", rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composer, 6), composer, 6, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_score_unit, composer, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(false, composer, 6), composer, 0, 0, 65532);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i3, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit R(MultipleSignsAnalysis multipleSignsAnalysis, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1387144053, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:734)");
            }
            Intrinsics.checkNotNull(multipleSignsAnalysis);
            Integer type = multipleSignsAnalysis.getType();
            if (type != null && type.intValue() == 12) {
                composer.startReplaceGroup(1605581560);
                QuickCheckupChartKt.u(multipleSignsAnalysis, composer, 0);
                composer.endReplaceGroup();
            } else if (type != null && type.intValue() == 11) {
                composer.startReplaceGroup(1605583546);
                QuickCheckupChartKt.E(multipleSignsAnalysis, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (type != null && type.intValue() == 10) {
                    composer.startReplaceGroup(-1766443906);
                    String code = multipleSignsAnalysis.getCode();
                    if (code == null) {
                        composer.startReplaceGroup(-1795747059);
                        composer.endReplaceGroup();
                    } else {
                        int iHashCode = code.hashCode();
                        if (iHashCode != -404791464) {
                            if (iHashCode == 336241182) {
                                if (code.equals("sleepInHigh")) {
                                    composer.startReplaceGroup(1605594401);
                                    QuickCheckupChartKt.C(multipleSignsAnalysis, true, composer, 48);
                                }
                                composer.endReplaceGroup();
                            } else if (iHashCode == 1843530134 && code.equals("sleepInScore")) {
                                composer.startReplaceGroup(1605588796);
                                QuickCheckupChartKt.A(multipleSignsAnalysis, composer, 0);
                                composer.endReplaceGroup();
                            }
                            composer.startReplaceGroup(-1795747059);
                            composer.endReplaceGroup();
                        } else {
                            if (code.equals("sleepInLow")) {
                                composer.startReplaceGroup(1605591490);
                                QuickCheckupChartKt.C(multipleSignsAnalysis, false, composer, 48);
                                composer.endReplaceGroup();
                            }
                            composer.startReplaceGroup(-1795747059);
                            composer.endReplaceGroup();
                        }
                    }
                } else {
                    composer.startReplaceGroup(-1795747059);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S(ScoreAnalysis scoreAnalysis, Composer composer, int i2) {
        String strStringResource;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-54265364, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:749)");
            }
            Intrinsics.checkNotNull(scoreAnalysis);
            Integer curAvgScore = scoreAnalysis.getCurAvgScore();
            int iIntValue = curAvgScore != null ? curAvgScore.intValue() : 0;
            Integer lastAvgScore = scoreAnalysis.getLastAvgScore();
            int iIntValue2 = iIntValue - (lastAvgScore != null ? lastAvgScore.intValue() : 0);
            if (iIntValue2 >= 0) {
                composer.startReplaceGroup(-1711597681);
                strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_score_compare, new Object[]{String.valueOf(Math.abs(iIntValue2))}, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1711454771);
                strStringResource = String.format(CardiovascularUtil.a.k(StringResources_androidKt.stringResource(R$string.health_cardiovascular_sleep_score_compare_down, composer, 0)), Arrays.copyOf(new Object[]{String.valueOf(Math.abs(iIntValue2))}, 1));
                Intrinsics.checkNotNullExpressionValue(strStringResource, "format(...)");
                composer.endReplaceGroup();
            }
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(com.heytap.health.ui.R$color.lib_ui_black, composer, 0), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 0, 0, 65530);
            QuickCheckupChartKt.G(scoreAnalysis, composer, 0);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_target_score_hint, composer, 0), PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0207  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit T(SingleSleepInfo singleSleepInfo, Composer composer, int i2) {
        int i3;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-939001171, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.SleepCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:775)");
            }
            Integer sleepScore = singleSleepInfo.getSleepScore();
            boolean z = sleepScore != null && sleepScore.intValue() < 60;
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(String.valueOf(singleSleepInfo.getSleepScore()), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(z, composer, 0), composer, 0, 0, 65532);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_sleep_score_unit, composer, 0), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(z, composer, 0), composer, 0, 0, 65532);
            Composer composer2 = composer;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            Integer sleepScore2 = singleSleepInfo.getSleepScore();
            Integer numValueOf = null;
            if (sleepScore2 == null) {
                i3 = 0;
                if (numValueOf != null) {
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else if (new IntRange(60, 80).contains(sleepScore2.intValue())) {
                numValueOf = Integer.valueOf(R$string.health_cardiovascular_60s_sleep_target_single_hint2);
                i3 = 0;
                if (numValueOf != null) {
                    composer2.startReplaceGroup(-660811455);
                    TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(numValueOf.intValue(), composer2, i3), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer2, i3), composer, 48, 0, 65532);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(-692924107);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                i3 = 0;
                if (new IntRange(0, 60).contains(sleepScore2.intValue())) {
                    numValueOf = Integer.valueOf(R$string.health_cardiovascular_60s_sleep_target_single_hint3);
                }
                if (numValueOf != null) {
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit U(AssessmentRecord assessmentRecord, boolean z, int i2, Composer composer, int i3) {
        P(assessmentRecord, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void V(final int i2, final int i3, @Nullable Composer composer, final int i4) {
        int i5;
        Composer composerStartRestartGroup = composer.startRestartGroup(1422142028);
        if ((i4 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422142028, i5, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.StressCard (QuicklyCheckupTargetCardCompose.kt:324)");
            }
            long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.INSTANCE.m2096getWhite0d7_KjU() : Color.INSTANCE.m2085getBlack0d7_KjU();
            final Float fValueOf = (1 > i2 || i2 >= 101) ? null : Float.valueOf(i2 / 100.0f);
            final String strStringResource = "--";
            String strC = i3 == 0 ? "--" : z45.C(i3 * 1000);
            if (1 <= i2 && i2 < 26) {
                composerStartRestartGroup.startReplaceGroup(1476162287);
                int i6 = R$string.health_cardiovascular_60s_hrv_state1_v2;
                Intrinsics.checkNotNull(strC);
                strStringResource = StringResources_androidKt.stringResource(i6, new Object[]{strC}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (26 <= i2 && i2 < 51) {
                composerStartRestartGroup.startReplaceGroup(1476288178);
                int i7 = R$string.health_cardiovascular_60s_hrv_state3;
                Intrinsics.checkNotNull(strC);
                strStringResource = StringResources_androidKt.stringResource(i7, new Object[]{strC}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (51 <= i2 && i2 < 76) {
                composerStartRestartGroup.startReplaceGroup(1476411186);
                int i8 = R$string.health_cardiovascular_60s_hrv_state2;
                Intrinsics.checkNotNull(strC);
                strStringResource = StringResources_androidKt.stringResource(i8, new Object[]{strC}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (76 > i2 || i2 >= 101) {
                composerStartRestartGroup.startReplaceGroup(1476649018);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1476535186);
                int i9 = R$string.health_cardiovascular_60s_hrv_state4;
                Intrinsics.checkNotNull(strC);
                strStringResource = StringResources_androidKt.stringResource(i9, new Object[]{strC}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            final long j2 = jM2096getWhite0d7_KjU;
            M(R$string.health_cardiovascular_60s_hrv_title, null, null, ComposableLambdaKt.rememberComposableLambda(-1015146094, true, new Function2() { // from class: com.oplus.aiunit.vision.tff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.W(strStringResource, fValueOf, j2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.uff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.X(i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit W(String str, final Float f2, final long j2, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1015146094, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.StressCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:353)");
            }
            TextKt.m1514Text4IGK_g(str, (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
            Composer composer2 = composer;
            if (f2 != null) {
                composer2.startReplaceGroup(-1352263475);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer2.startReplaceableGroup(-270267587);
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue = composer2.rememberedValue();
                Composer.Companion companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new Measurer();
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                final Measurer measurer = (Measurer) objRememberedValue;
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer2.endReplaceableGroup();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                composer2.endReplaceableGroup();
                Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composer2, 4544);
                composer2 = composer2;
                MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                final int i3 = 6;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$StressCard$lambda$35$$inlined$ConstraintLayout$1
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
                }, 1, null), ComposableLambdaKt.composableLambda(composer2, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$StressCard$lambda$35$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    @Composable
                    public final void invoke(@Nullable Composer composer3, int i4) {
                        Composer composer4 = composer3;
                        if (((i4 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer4.startReplaceGroup(-847845999);
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        ConstraintLayoutBaseScope.createHorizontalChain$default(constraintLayoutScope2, new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent4}, null, 2, null);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        float f3 = 3;
                        float f4 = 1;
                        float f5 = 12;
                        float f6 = (float) 1.5d;
                        Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f4), 0.0f, 9, null), Dp.m4370constructorimpl(f5)), ColorKt.Color(4294928184L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f6), 0.0f, 0.0f, Dp.m4370constructorimpl(f6), 6, null));
                        boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue4 = composer4.rememberedValue();
                        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new QuicklyCheckupTargetCardComposeKt.a(constrainedLayoutReferenceComponent2);
                            composer4.updateRememberedValue(objRememberedValue4);
                        }
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                        BoxKt.Box(constraintLayoutScope3.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue4), composer4, 0);
                        int i5 = 0;
                        Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f4), 0.0f, 8, null), Dp.m4370constructorimpl(f5)), ColorKt.Color(4294951694L), null, 2, null);
                        boolean zChanged2 = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue5 = composer4.rememberedValue();
                        if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new QuicklyCheckupTargetCardComposeKt.b(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                            composer4.updateRememberedValue(objRememberedValue5);
                        }
                        BoxKt.Box(constraintLayoutScope3.constrainAs(modifierM202backgroundbw27NRU$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue5), composer4, 0);
                        Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f4), 0.0f, 8, null), Dp.m4370constructorimpl(f5)), ColorKt.Color(4280929640L), null, 2, null);
                        boolean zChanged3 = composer4.changed(constrainedLayoutReferenceComponent2) | composer4.changed(constrainedLayoutReferenceComponent4);
                        Object objRememberedValue6 = composer4.rememberedValue();
                        if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new QuicklyCheckupTargetCardComposeKt.c(constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent4);
                            composer4.updateRememberedValue(objRememberedValue6);
                        }
                        BoxKt.Box(constraintLayoutScope3.constrainAs(modifierM202backgroundbw27NRU$default2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue6), composer4, 0);
                        Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f3), 0.0f, 0.0f, 12, null), Dp.m4370constructorimpl(f5)), ColorKt.Color(4280208845L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f6), 0.0f, 9, null));
                        boolean zChanged4 = composer4.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue7 = composer4.rememberedValue();
                        if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new QuicklyCheckupTargetCardComposeKt.d(constrainedLayoutReferenceComponent3);
                            composer4.updateRememberedValue(objRememberedValue7);
                        }
                        BoxKt.Box(constraintLayoutScope3.constrainAs(modifierM201backgroundbw27NRU2, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue7), composer4, 0);
                        Modifier modifierM202backgroundbw27NRU$default3 = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m605sizeVpY3zN4(companion2, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(18)), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composer4, 0), null, 2, null);
                        float f7 = 2;
                        Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m556paddingVpY3zN4$default(modifierM202backgroundbw27NRU$default3, Dp.m4370constructorimpl(f7), 0.0f, 2, null), j2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f7)));
                        boolean zChanged5 = composer4.changed(f2);
                        Object objRememberedValue8 = composer4.rememberedValue();
                        if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new QuicklyCheckupTargetCardComposeKt.e(f2);
                            composer4.updateRememberedValue(objRememberedValue8);
                        }
                        BoxKt.Box(constraintLayoutScope3.constrainAs(modifierM201backgroundbw27NRU3, constrainedLayoutReferenceComponent5, (Function1) objRememberedValue8), composer4, 0);
                        boolean zChanged6 = composer4.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue9 = composer4.rememberedValue();
                        if (zChanged6 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new QuicklyCheckupTargetCardComposeKt.f(constrainedLayoutReferenceComponent1);
                            composer4.updateRememberedValue(objRememberedValue9);
                        }
                        Pair pair = TuplesKt.to("0", objRememberedValue9);
                        boolean zChanged7 = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue10 = composer4.rememberedValue();
                        if (zChanged7 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new QuicklyCheckupTargetCardComposeKt.g(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2);
                            composer4.updateRememberedValue(objRememberedValue10);
                        }
                        Pair pair2 = TuplesKt.to("25", objRememberedValue10);
                        boolean zChanged8 = composer4.changed(constrainedLayoutReferenceComponent2) | composer4.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue11 = composer4.rememberedValue();
                        if (zChanged8 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new QuicklyCheckupTargetCardComposeKt.h(constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent3);
                            composer4.updateRememberedValue(objRememberedValue11);
                        }
                        Pair pair3 = TuplesKt.to("50", objRememberedValue11);
                        boolean zChanged9 = composer4.changed(constrainedLayoutReferenceComponent3) | composer4.changed(constrainedLayoutReferenceComponent4);
                        Object objRememberedValue12 = composer4.rememberedValue();
                        if (zChanged9 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new QuicklyCheckupTargetCardComposeKt.i(constrainedLayoutReferenceComponent3, constrainedLayoutReferenceComponent4);
                            composer4.updateRememberedValue(objRememberedValue12);
                        }
                        Pair pair4 = TuplesKt.to("75", objRememberedValue12);
                        boolean zChanged10 = composer4.changed(constrainedLayoutReferenceComponent4);
                        Object objRememberedValue13 = composer4.rememberedValue();
                        if (zChanged10 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = new QuicklyCheckupTargetCardComposeKt.j(constrainedLayoutReferenceComponent4);
                            composer4.updateRememberedValue(objRememberedValue13);
                        }
                        List<Pair> listListOf = CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("100", objRememberedValue13)});
                        composer4.startReplaceGroup(1081132729);
                        for (Pair pair5 : listListOf) {
                            String str2 = (String) pair5.component1();
                            Function1<? super ConstrainScope, Unit> function1 = (Function1) pair5.component2();
                            TextKt.m1514Text4IGK_g(str2, constraintLayoutScope3.constrainAs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), constraintLayoutScope3.createRef(), function1), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composer4, i5), composer3, 0, 0, 65532);
                            composer4 = composer3;
                            constraintLayoutScope3 = constraintLayoutScope3;
                            i5 = i5;
                            helpersHashCode = helpersHashCode;
                        }
                        int i6 = helpersHashCode;
                        composer3.endReplaceGroup();
                        composer3.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != i6) {
                            function0Component2.invoke();
                        }
                    }
                }), measurePolicyComponent1, composer2, 48, 0);
                composer2.endReplaceableGroup();
            } else {
                composer2.startReplaceGroup(-1366237872);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit X(int i2, int i3, int i4, Composer composer, int i5) {
        V(i2, i3, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void Y(final float f2, final int i2, @Nullable final Function0<Unit> function0, @Nullable Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1538741100);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(f2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i5 = i4;
        if ((i5 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538741100, i5, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.VascularCard (QuicklyCheckupTargetCardCompose.kt:131)");
            }
            final long jColor = ColorKt.Color(DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? 4294309365L : 4278190080L);
            final boolean z = i2 == 3;
            final boolean z2 = f2 < 8.5f;
            composer2 = composerStartRestartGroup;
            M(R$string.health_cardiovascular_60s_vascular_target_title, null, function0, ComposableLambdaKt.rememberComposableLambda(-982292134, true, new Function2() { // from class: com.oplus.aiunit.vision.pff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.Z(z, z2, i2, jColor, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, (i5 & 896) | ConfigPackage.FRAME_SIZE_4, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.a0(f2, i2, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Z(boolean z, boolean z2, final int i2, final long j2, Composer composer, int i3) {
        Composer composer2;
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982292134, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.VascularCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:140)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i2 != 1 ? i2 != 2 ? i2 != 3 ? R$string.health_cardiovascular_vascular_compare_age_unit1 : R$string.health_cardiovascular_vascular_compare_age_unit3 : R$string.health_cardiovascular_vascular_compare_age_unit2 : R$string.health_cardiovascular_vascular_compare_age_unit1, composer, 0), RowScopeInstance.INSTANCE.alignByBaseline(companion), 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65524);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
            composer.startReplaceableGroup(-270267587);
            composer.startReplaceableGroup(-3687241);
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = new Measurer();
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue;
            composer.startReplaceableGroup(-3687241);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            composer.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composer, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i4 = 6;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM558paddingqDBjuR0$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$VascularCard$lambda$14$$inlined$ConstraintLayout$1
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
            }, 1, null), ComposableLambdaKt.composableLambda(composer, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$VascularCard$lambda$14$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer3, int i5) {
                    Composer composer4 = composer3;
                    if (((i5 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer4.startReplaceGroup(238600655);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent6 = constrainedLayoutReferencesCreateRefs.component6();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent7 = constrainedLayoutReferencesCreateRefs.component7();
                    ConstraintLayoutBaseScope.createHorizontalChain$default(constraintLayoutScope2, new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent3}, null, 2, null);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    float f2 = 3;
                    float f3 = 1;
                    float f4 = 12;
                    float f5 = (float) 1.5d;
                    Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, 0.0f, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), 0.0f, 9, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4283163796L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f5), 0.0f, 0.0f, Dp.m4370constructorimpl(f5), 6, null));
                    boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent2);
                    Object objRememberedValue4 = composer4.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new QuicklyCheckupTargetCardComposeKt.k(constrainedLayoutReferenceComponent2);
                        composer4.updateRememberedValue(objRememberedValue4);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue4), composer4, 0);
                    Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), 0.0f, 8, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4280668031L), null, 2, null);
                    boolean zChanged2 = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changed(constrainedLayoutReferenceComponent3);
                    Object objRememberedValue5 = composer4.rememberedValue();
                    if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new QuicklyCheckupTargetCardComposeKt.l(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                        composer4.updateRememberedValue(objRememberedValue5);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM202backgroundbw27NRU$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue5), composer4, 0);
                    Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion4, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 12, null), Dp.m4370constructorimpl(f4)), ColorKt.Color(4294927174L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f5), 0.0f, 9, null));
                    boolean zChanged3 = composer4.changed(constrainedLayoutReferenceComponent2);
                    Object objRememberedValue6 = composer4.rememberedValue();
                    if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new QuicklyCheckupTargetCardComposeKt.m(constrainedLayoutReferenceComponent2);
                        composer4.updateRememberedValue(objRememberedValue6);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue6), composer4, 0);
                    int i6 = i2;
                    ConstrainedLayoutReference constrainedLayoutReference = i6 != 2 ? i6 != 3 ? constrainedLayoutReferenceComponent2 : constrainedLayoutReferenceComponent3 : constrainedLayoutReferenceComponent1;
                    Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m605sizeVpY3zN4(companion4, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(18)), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composer4, 0), null, 2, null);
                    float f6 = 2;
                    int i7 = helpersHashCode;
                    Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m556paddingVpY3zN4$default(modifierM202backgroundbw27NRU$default2, Dp.m4370constructorimpl(f6), 0.0f, 2, null), j2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f6)));
                    boolean zChanged4 = composer4.changed(constrainedLayoutReference);
                    Object objRememberedValue7 = composer4.rememberedValue();
                    if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new QuicklyCheckupTargetCardComposeKt.n(constrainedLayoutReference);
                        composer4.updateRememberedValue(objRememberedValue7);
                    }
                    BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU3, constrainedLayoutReferenceComponent7, (Function1) objRememberedValue7), composer4, 0);
                    List<Triple> listListOf = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Integer.valueOf(R$string.health_cardiovascular_vascular_compare_low), constrainedLayoutReferenceComponent4, constrainedLayoutReferenceComponent1), new Triple(Integer.valueOf(R$string.health_cardiovascular_vascular_compare_normal), constrainedLayoutReferenceComponent5, constrainedLayoutReferenceComponent2), new Triple(Integer.valueOf(R$string.health_cardiovascular_vascular_compare_high), constrainedLayoutReferenceComponent6, constrainedLayoutReferenceComponent3)});
                    composer4.startReplaceGroup(839055095);
                    for (Triple triple : listListOf) {
                        int iIntValue = ((Number) triple.component1()).intValue();
                        ConstrainedLayoutReference constrainedLayoutReference2 = (ConstrainedLayoutReference) triple.component2();
                        ConstrainedLayoutReference constrainedLayoutReference3 = (ConstrainedLayoutReference) triple.component3();
                        String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer4, 0);
                        TextStyle textStyleE = yff.e(composer4, 0);
                        Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
                        boolean zChanged5 = composer4.changed(constrainedLayoutReference3);
                        Object objRememberedValue8 = composer4.rememberedValue();
                        if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new QuicklyCheckupTargetCardComposeKt.o(constrainedLayoutReference3);
                            composer4.updateRememberedValue(objRememberedValue8);
                        }
                        TextKt.m1514Text4IGK_g(strStringResource, constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default2, constrainedLayoutReference2, (Function1) objRememberedValue8), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleE, composer3, 0, 0, 65532);
                        composer4 = composer3;
                        constraintLayoutScope2 = constraintLayoutScope2;
                        i7 = i7;
                    }
                    int i8 = i7;
                    composer3.endReplaceGroup();
                    composer3.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != i8) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composer, 48, 0);
            composer.endReplaceableGroup();
            if (z) {
                composer.startReplaceGroup(-1849042115);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(z2 ? R$string.health_cardiovascular_60s_vascular_descripe_high1 : R$string.health_cardiovascular_60s_vascular_descripe_high, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
                composer2 = composer;
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(-1858328568);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit a0(float f2, int i2, Function0 function0, int i3, Composer composer, int i4) {
        Y(f2, i2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void b0(@Nullable final WristTemperatureInfo wristTemperatureInfo, final boolean z, @Nullable Composer composer, final int i2) {
        int i3;
        String strStringResource;
        final float f2;
        float f3;
        Integer baseLineLeftTime;
        Float wristTempValue;
        Integer state;
        Composer composerStartRestartGroup = composer.startRestartGroup(1655950114);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(wristTemperatureInfo) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1655950114, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.WristTempCard (QuicklyCheckupTargetCardCompose.kt:493)");
            }
            int iIntValue = (wristTemperatureInfo == null || (state = wristTemperatureInfo.getState()) == null) ? -1 : state.intValue();
            float fFloatValue = (wristTemperatureInfo == null || (wristTempValue = wristTemperatureInfo.getWristTempValue()) == null) ? 0.0f : wristTempValue.floatValue();
            final long jM2096getWhite0d7_KjU = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? Color.INSTANCE.m2096getWhite0d7_KjU() : Color.INSTANCE.m2085getBlack0d7_KjU();
            final boolean z2 = iIntValue == 0 && z;
            b.Companion companion = com.heytap.health.cardiovascular.util.b.INSTANCE;
            Pair<Float, Boolean> pairM = companion.m(fFloatValue);
            final float fFloatValue2 = pairM.component1().floatValue();
            final boolean z3 = z2 && pairM.component2().booleanValue();
            if (iIntValue == 1) {
                composerStartRestartGroup.startReplaceGroup(416039840);
                strStringResource = StringResources_androidKt.pluralStringResource(R$plurals.health_cardiovascular_60s_wrist_hint2, (wristTemperatureInfo == null || (baseLineLeftTime = wristTemperatureInfo.getBaseLineLeftTime()) == null) ? 0 : baseLineLeftTime.intValue(), new Object[]{String.valueOf(wristTemperatureInfo != null ? wristTemperatureInfo.getBaseLineLeftTime() : null)}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(416221128);
                if (iIntValue == 2) {
                    composerStartRestartGroup.startReplaceGroup(-2064782528);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_hint3, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (iIntValue == 3) {
                    composerStartRestartGroup.startReplaceGroup(-2064779840);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_hint4, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (iIntValue != 4) {
                    composerStartRestartGroup.startReplaceGroup(416513613);
                    String strStringResource2 = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_hint1, composerStartRestartGroup, 0);
                    strStringResource = StringsKt.contains$default((CharSequence) strStringResource2, (CharSequence) "1℃", false, 2, (Object) null) ? companion.g(strStringResource2, "1℃", "1.8℉") : companion.g(strStringResource2, "1 ℃", "1.8 ℉");
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2064777152);
                    strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_hint5, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            final String str = strStringResource;
            float f4 = Math.abs(fFloatValue2) > 2.0f ? -4.0f : -2.0f;
            float f5 = Math.abs(fFloatValue2) > 2.0f ? 4.0f : 2.0f;
            if (fFloatValue2 < f4) {
                f2 = 0.0f;
            } else {
                if (f4 <= fFloatValue2 && fFloatValue2 <= -1.0f) {
                    f3 = ((fFloatValue2 - f4) / ((-1) - f4)) / 3;
                } else if (-1.0f <= fFloatValue2 && fFloatValue2 <= 1.0f) {
                    f3 = (3 + fFloatValue2) / 6;
                } else if (1.0f > fFloatValue2 || fFloatValue2 > f5) {
                    f2 = 1.0f;
                } else {
                    float f6 = 1;
                    f3 = (((fFloatValue2 - f6) / (f5 - f6)) / 3) + 0.6666667f;
                }
                f2 = f3;
            }
            M(R$string.health_cardiovascular_wrist_temp_title, null, null, ComposableLambdaKt.rememberComposableLambda(-1283078040, true, new Function2() { // from class: com.oplus.aiunit.vision.vff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.c0(z2, fFloatValue2, str, z3, jM2096getWhite0d7_KjU, f2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.d0(wristTemperatureInfo, z, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c0(boolean z, float f2, String str, boolean z2, final long j2, final float f3, Composer composer, int i2) {
        Composer composer2;
        String strF;
        int i3;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1283078040, i2, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.WristTempCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:541)");
            }
            if (z && f2 == 0.0f) {
                composer.startReplaceGroup(1031113799);
                TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_normal, composer, 0), (Modifier) null, 0L, TextUnitKt.getSp(20), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(false, composer, 6), composer, ConfigPackage.FRAME_SIZE_4, 0, 65526);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1031412112);
                composer.startReplaceableGroup(693286680);
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                composer.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor = companion2.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
                Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
                composer.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                if (z) {
                    composer.startReplaceGroup(-798039138);
                    b.Companion companion3 = com.heytap.health.cardiovascular.util.b.INSTANCE;
                    String strValueOf = String.valueOf(companion3.a(Math.abs(f2), false));
                    if (f2 > 0.0f) {
                        composer.startReplaceGroup(-797899328);
                        strF = companion3.f(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_over, new Object[]{strValueOf}, composer, 0));
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-797732672);
                        strF = companion3.f(StringResources_androidKt.stringResource(R$string.health_cardiovascular_60s_wrist_less, new Object[]{strValueOf}, composer, 0));
                        composer.endReplaceGroup();
                    }
                    String str2 = strF;
                    List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{strValueOf}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        composer.startReplaceGroup(-797466258);
                        composer.startReplaceGroup(-2103933617);
                        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
                        int iPushStyle = builder.pushStyle(yff.g(z2, composer, 0).toSpanStyle());
                        try {
                            builder.append((String) listSplit$default.get(0));
                            Unit unit = Unit.INSTANCE;
                            builder.pop(iPushStyle);
                            iPushStyle = builder.pushStyle(yff.h(z2, composer, 0).toSpanStyle());
                            try {
                                builder.append(strValueOf);
                                builder.pop(iPushStyle);
                                iPushStyle = builder.pushStyle(yff.g(z2, composer, 0).toSpanStyle());
                                try {
                                    builder.append((String) listSplit$default.get(1));
                                    builder.pop(iPushStyle);
                                    AnnotatedString annotatedString = builder.toAnnotatedString();
                                    composer.endReplaceGroup();
                                    TextKt.m1515TextIbK3jfQ(annotatedString, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer, 0, 0, 262142);
                                    composer2 = composer;
                                    composer2.endReplaceGroup();
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } else {
                        composer.startReplaceGroup(-797007582);
                        TextKt.m1514Text4IGK_g(str2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(z2, composer, 0), composer, 0, 0, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                    }
                    composer2.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-796871988);
                    TextKt.m1514Text4IGK_g("--", rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(z2, composer, 0), composer, 6, 0, 65532);
                    TextKt.m1514Text4IGK_g(com.heytap.health.cardiovascular.util.b.INSTANCE.f(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_degree_centigrade, composer, 0)), PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(z2, composer, 0), composer, 0, 0, 65532);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceableGroup();
                composer2.endNode();
                composer2.endReplaceableGroup();
                composer2.endReplaceableGroup();
                composer2.endReplaceGroup();
            }
            if (z) {
                composer2.startReplaceGroup(1033361144);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                composer2.startReplaceableGroup(-270267587);
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue = composer2.rememberedValue();
                Composer.Companion companion4 = Composer.INSTANCE;
                if (objRememberedValue == companion4.getEmpty()) {
                    objRememberedValue = new Measurer();
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                final Measurer measurer = (Measurer) objRememberedValue;
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == companion4.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                composer2.endReplaceableGroup();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                composer2.startReplaceableGroup(-3687241);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == companion4.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                composer2.endReplaceableGroup();
                Composer composer3 = composer2;
                Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue3, measurer, composer3, 4544);
                composer2 = composer3;
                MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
                final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
                i3 = 0;
                final int i4 = 6;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$WristTempCard$lambda$55$$inlined$ConstraintLayout$1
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
                }, 1, null), ComposableLambdaKt.composableLambda(composer2, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.health.cardiovascular.ui.quicklycheckdetail.QuicklyCheckupTargetCardComposeKt$WristTempCard$lambda$55$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    @Composable
                    public final void invoke(@Nullable Composer composer4, int i5) {
                        Composer composer5 = composer4;
                        if (((i5 & 11) ^ 2) == 0 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer5.startReplaceGroup(-208627981);
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstraintLayoutBaseScope.createHorizontalChain$default(constraintLayoutScope2, new ConstrainedLayoutReference[]{constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent2, constrainedLayoutReferenceComponent3}, null, 2, null);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        float f4 = 3;
                        float f5 = 1;
                        float f6 = 12;
                        float f7 = (float) 1.5d;
                        Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, 0.0f, Dp.m4370constructorimpl(f4), Dp.m4370constructorimpl(f5), 0.0f, 9, null), Dp.m4370constructorimpl(f6)), ColorKt.Color(4282616053L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f7), 0.0f, 0.0f, Dp.m4370constructorimpl(f7), 6, null));
                        boolean zChanged = composer5.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue4 = composer5.rememberedValue();
                        if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new QuicklyCheckupTargetCardComposeKt.p(constrainedLayoutReferenceComponent2);
                            composer5.updateRememberedValue(objRememberedValue4);
                        }
                        BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue4), composer5, 0);
                        float fM4370constructorimpl = Dp.m4370constructorimpl(f4);
                        int i6 = 0;
                        Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f5), fM4370constructorimpl, Dp.m4370constructorimpl(f5), 0.0f, 8, null), Dp.m4370constructorimpl(f6)), ColorKt.Color(4291141882L), null, 2, null);
                        boolean zChanged2 = composer5.changed(constrainedLayoutReferenceComponent1) | composer5.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue5 = composer5.rememberedValue();
                        if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new QuicklyCheckupTargetCardComposeKt.q(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                            composer5.updateRememberedValue(objRememberedValue5);
                        }
                        BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM202backgroundbw27NRU$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue5), composer5, 0);
                        Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f4), 0.0f, 0.0f, 12, null), Dp.m4370constructorimpl(f6)), ColorKt.Color(4294601010L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(0.0f, Dp.m4370constructorimpl(f7), Dp.m4370constructorimpl(f7), 0.0f, 9, null));
                        boolean zChanged3 = composer5.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue6 = composer5.rememberedValue();
                        if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new QuicklyCheckupTargetCardComposeKt.r(constrainedLayoutReferenceComponent2);
                            composer5.updateRememberedValue(objRememberedValue6);
                        }
                        BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue6), composer5, 0);
                        Modifier modifierM202backgroundbw27NRU$default2 = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m605sizeVpY3zN4(companion5, Dp.m4370constructorimpl(8), Dp.m4370constructorimpl(18)), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composer5, 0), null, 2, null);
                        float f8 = 2;
                        Modifier modifierM201backgroundbw27NRU3 = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m556paddingVpY3zN4$default(modifierM202backgroundbw27NRU$default2, Dp.m4370constructorimpl(f8), 0.0f, 2, null), j2, RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f8)));
                        boolean zChanged4 = composer5.changed(f3);
                        Object objRememberedValue7 = composer5.rememberedValue();
                        if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new QuicklyCheckupTargetCardComposeKt.s(f3);
                            composer5.updateRememberedValue(objRememberedValue7);
                        }
                        BoxKt.Box(constraintLayoutScope2.constrainAs(modifierM201backgroundbw27NRU3, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue7), composer5, 0);
                        composer5.startReplaceGroup(-1115021544);
                        String strStringResource = StringResources_androidKt.stringResource(R$string.health_cardiovascular_stress_normal, composer5, 0);
                        boolean zChanged5 = composer5.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue8 = composer5.rememberedValue();
                        if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new QuicklyCheckupTargetCardComposeKt.t(constrainedLayoutReferenceComponent2);
                            composer5.updateRememberedValue(objRememberedValue8);
                        }
                        Pair pair = TuplesKt.to(strStringResource, objRememberedValue8);
                        b.Companion companion6 = b.INSTANCE;
                        String str3 = companion6.t() ? "-1.8℉" : "-1℃";
                        boolean zChanged6 = composer5.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue9 = composer5.rememberedValue();
                        if (zChanged6 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new QuicklyCheckupTargetCardComposeKt.u(constrainedLayoutReferenceComponent1);
                            composer5.updateRememberedValue(objRememberedValue9);
                        }
                        Pair pair2 = TuplesKt.to(str3, objRememberedValue9);
                        String str4 = companion6.t() ? "+1.8℉" : "+1℃";
                        boolean zChanged7 = composer5.changed(constrainedLayoutReferenceComponent3);
                        Object objRememberedValue10 = composer5.rememberedValue();
                        if (zChanged7 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new QuicklyCheckupTargetCardComposeKt.v(constrainedLayoutReferenceComponent3);
                            composer5.updateRememberedValue(objRememberedValue10);
                        }
                        for (Pair pair3 : CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, TuplesKt.to(str4, objRememberedValue10)})) {
                            TextKt.m1514Text4IGK_g((String) pair3.component1(), constraintLayoutScope2.constrainAs(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), constraintLayoutScope2.createRef(), (Function1) pair3.component2()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.e(composer5, i6), composer4, 0, 0, 65532);
                            composer5 = composer4;
                            constraintLayoutScope2 = constraintLayoutScope2;
                            i6 = i6;
                            helpersHashCode = helpersHashCode;
                        }
                        int i7 = helpersHashCode;
                        composer4.endReplaceGroup();
                        composer4.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != i7) {
                            function0Component2.invoke();
                        }
                    }
                }), measurePolicyComponent1, composer2, 48, 0);
                composer2.endReplaceableGroup();
            } else {
                i3 = 0;
                composer2.startReplaceGroup(1010186970);
            }
            composer2.endReplaceGroup();
            TextKt.m1514Text4IGK_g(str, PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer2, i3), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit d0(WristTemperatureInfo wristTemperatureInfo, boolean z, int i2, Composer composer, int i3) {
        b0(wristTemperatureInfo, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void x(final int i2, @Nullable Composer composer, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-371340141);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-371340141, i4, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.BloodOxygenCard (QuicklyCheckupTargetCardCompose.kt:461)");
            }
            final boolean z = i2 < 95;
            M(R$string.health_cardiovascular_blood_oxygen_title, null, null, ComposableLambdaKt.rememberComposableLambda(1382139405, true, new Function2() { // from class: com.oplus.aiunit.vision.rff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.y(i2, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.sff
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuicklyCheckupTargetCardComposeKt.z(i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y(int i2, boolean z, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1382139405, i3, -1, "com.heytap.health.cardiovascular.ui.quicklycheckdetail.BloodOxygenCard.<anonymous> (QuicklyCheckupTargetCardCompose.kt:465)");
            }
            composer.startReplaceableGroup(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(c3d.h(i2), rowScopeInstance.alignByBaseline(companion), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.h(z, composer, 0), composer, 0, 0, 65532);
            TextKt.m1514Text4IGK_g("%", PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.alignByBaseline(companion), Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.g(z, composer, 0), composer, 6, 0, 65532);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.health_cardiovascular_blood_oxgen_hint, composer, 0), PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(12), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, yff.d(composer, 0), composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit z(int i2, int i3, Composer composer, int i4) {
        x(i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
