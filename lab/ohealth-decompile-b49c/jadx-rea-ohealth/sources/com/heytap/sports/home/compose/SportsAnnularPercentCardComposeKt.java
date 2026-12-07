package com.heytap.sports.home.compose;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.Measurer;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.compose.VerticalAnchorable;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$font;
import com.heytap.health.base.R$plurals;
import com.heytap.sporthealth.blib.compose.composable.PieChartKt;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt;
import com.heytap.sports.record.list.helper.DataHelper;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.ff4;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000t\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aQ\u0010\u000e\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t0\bH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001aQ\u0010\u0018\u001a\u00020\u00172$\u0010\u0011\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t0\b0\b0\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aG\u0010&\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b&\u0010'\u001a?\u0010(\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00132\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b(\u0010)\u001a)\u0010.\u001a\u00020\u0017*\u00020*2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\b.\u0010/\u001aS\u00103\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$2\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t0\b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00000\b2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001701H\u0003¢\u0006\u0004\b3\u00104\u001a-\u00107\u001a\u00020\u00172\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015H\u0003¢\u0006\u0004\b7\u00108\"\u0014\u0010;\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\"&\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\b0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>\"\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006$\u0010C\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t0\b0\b8\nX\u008a\u0084\u0002"}, d2 = {"", "Landroidx/compose/ui/graphics/Color;", UserInfo.SEX_OTHER, "(J)J", "", "selectedStatisticsType", "", "sum", "", "Lkotlin/Pair;", "dataList", "", "Lkotlin/Triple;", "", "P", "(IFLjava/util/List;Landroidx/compose/runtime/Composer;I)Ljava/util/List;", "Landroidx/lifecycle/LiveData;", "liveDate", "Landroidx/lifecycle/MutableLiveData;", "", "unitChanged", "Lkotlin/Function0;", "isFoldStateProvider", "", "k", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/MutableLiveData;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "selected", "selectedColor", "Q", "(ZJ)J", "titleText", "contentText", "unitText", "titleColor", "contentColor", "isSelected", "Landroidx/compose/ui/Modifier;", "modifier", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "y", "(Ljava/lang/String;IJJZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "Landroidx/constraintlayout/compose/ConstrainedLayoutReference;", Name.REFER, "clickBlock", "q", "(Landroidx/constraintlayout/compose/ConstraintLayoutScope;Landroidx/constraintlayout/compose/ConstrainedLayoutReference;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "colorList", "Lkotlin/Function1;", "itemClick", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "lab", "color", "u", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "NORMAL_TEXT_COLOR", "", "b", "Ljava/util/Map;", "colorMap", "c", "Ljava/util/List;", "emptyColorList", "data", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsAnnularPercentCardCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsAnnularPercentCardCompose.kt\ncom/heytap/sports/home/compose/SportsAnnularPercentCardComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,648:1\n1225#2,6:649\n1225#2,6:655\n955#2,6:709\n955#2,6:740\n1225#2,6:972\n1225#2,6:978\n1225#2,6:1107\n1225#2,6:1121\n1#3:661\n154#4:662\n154#4:663\n154#4:664\n154#4:665\n154#4:666\n154#4:667\n154#4:703\n154#4:854\n154#4:960\n154#4:971\n154#4:1019\n154#4:1064\n154#4:1100\n154#4:1101\n87#5,6:668\n93#5:702\n97#5:770\n87#5,6:984\n93#5:1018\n97#5:1024\n87#5,6:1065\n93#5:1099\n97#5:1106\n78#6,11:674\n91#6:769\n78#6,11:777\n78#6,11:812\n91#6:858\n91#6:863\n78#6,11:871\n78#6,11:906\n91#6:964\n91#6:969\n78#6,11:990\n91#6:1023\n78#6,11:1030\n91#6:1062\n78#6,11:1071\n91#6:1105\n456#7,8:685\n464#7,3:699\n25#7:708\n25#7:739\n467#7,3:766\n456#7,8:788\n464#7,3:802\n456#7,8:823\n464#7,3:837\n467#7,3:855\n467#7,3:860\n456#7,8:882\n464#7,3:896\n456#7,8:917\n464#7,3:931\n467#7,3:961\n467#7,3:966\n456#7,8:1001\n464#7,3:1015\n467#7,3:1020\n456#7,8:1041\n464#7,3:1055\n467#7,3:1059\n456#7,8:1082\n464#7,3:1096\n467#7,3:1102\n3737#8,6:693\n3737#8,6:796\n3737#8,6:831\n3737#8,6:890\n3737#8,6:925\n3737#8,6:1009\n3737#8,6:1049\n3737#8,6:1090\n73#9,4:704\n77#9,20:715\n73#9,4:735\n77#9,20:746\n68#10,6:771\n74#10:805\n78#10:864\n68#10,6:865\n74#10:899\n78#10:970\n69#10,5:1025\n74#10:1058\n78#10:1063\n74#11,6:806\n80#11:840\n84#11:859\n74#11,6:900\n80#11:934\n84#11:965\n1099#12:841\n928#12,6:842\n928#12,6:848\n1099#12:935\n928#12,6:936\n928#12,6:942\n928#12,6:948\n928#12,6:954\n81#13:1113\n81#13:1114\n107#13,2:1115\n81#13:1117\n1878#14,2:1118\n1880#14:1127\n77#15:1120\n*S KotlinDebug\n*F\n+ 1 SportsAnnularPercentCardCompose.kt\ncom/heytap/sports/home/compose/SportsAnnularPercentCardComposeKt\n*L\n130#1:649,6\n133#1:655,6\n180#1:709,6\n300#1:740,6\n553#1:972,6\n557#1:978,6\n647#1:1107,6\n613#1:1121,6\n165#1:662\n166#1:663\n170#1:664\n171#1:665\n172#1:666\n173#1:667\n186#1:703\n477#1:854\n540#1:960\n552#1:971\n578#1:1019\n628#1:1064\n632#1:1100\n639#1:1101\n162#1:668,6\n162#1:702\n162#1:770\n551#1:984,6\n551#1:1018\n551#1:1024\n624#1:1065,6\n624#1:1099\n624#1:1106\n162#1:674,11\n162#1:769\n449#1:777,11\n456#1:812,11\n456#1:858\n449#1:863\n495#1:871,11\n502#1:906,11\n502#1:964\n495#1:969\n551#1:990,11\n551#1:1023\n593#1:1030,11\n593#1:1062\n624#1:1071,11\n624#1:1105\n162#1:685,8\n162#1:699,3\n180#1:708\n300#1:739\n162#1:766,3\n449#1:788,8\n449#1:802,3\n456#1:823,8\n456#1:837,3\n456#1:855,3\n449#1:860,3\n495#1:882,8\n495#1:896,3\n502#1:917,8\n502#1:931,3\n502#1:961,3\n495#1:966,3\n551#1:1001,8\n551#1:1015,3\n551#1:1020,3\n593#1:1041,8\n593#1:1055,3\n593#1:1059,3\n624#1:1082,8\n624#1:1096,3\n624#1:1102,3\n162#1:693,6\n449#1:796,6\n456#1:831,6\n495#1:890,6\n502#1:925,6\n551#1:1009,6\n593#1:1049,6\n624#1:1090,6\n180#1:704,4\n180#1:715,20\n300#1:735,4\n300#1:746,20\n449#1:771,6\n449#1:805\n449#1:864\n495#1:865,6\n495#1:899\n495#1:970\n593#1:1025,5\n593#1:1058\n593#1:1063\n456#1:806,6\n456#1:840\n456#1:859\n502#1:900,6\n502#1:934\n502#1:965\n463#1:841\n464#1:842,6\n471#1:848,6\n509#1:935\n511#1:936,6\n518#1:942,6\n526#1:948,6\n533#1:954,6\n128#1:1113\n130#1:1114\n130#1:1115,2\n136#1:1117\n600#1:1118,2\n600#1:1127\n607#1:1120\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsAnnularPercentCardComposeKt {
    public static final long a = O(4289638577L);

    @NotNull
    public static final Map<Integer, List<Long>> b = MapsKt.mapOf(TuplesKt.to(0, CollectionsKt.listOf((Object[]) new Long[]{4287027230L, 4289389666L, 4291817445L, 4293392338L})), TuplesKt.to(1, CollectionsKt.listOf((Object[]) new Long[]{4294928184L, 4294940020L, 4294951599L, 4294959575L})), TuplesKt.to(2, CollectionsKt.listOf((Object[]) new Long[]{4278221823L, 4283147007L, 4287349759L, 4292537599L})));

    @NotNull
    public static final List<Color> c = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorKt.Color(864475166)), Color.m2049boximpl(ColorKt.Color(872376120)), Color.m2049boximpl(ColorKt.Color(855669759))});

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ConstrainScope, Unit> {
        public static final a i = new a();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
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

        public b(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function0<Unit> {
        public final /* synthetic */ int i;
        public final /* synthetic */ MutableState<Integer> j;

        public c(int i, MutableState<Integer> mutableState) {
            this.i = i;
            this.j = mutableState;
        }

        public final void a() {
            SportsAnnularPercentCardComposeKt.o(this.j, 0);
            pqc.a().a("moduleid", 2).a("position1", 1).a("position2", 1).a("element", Integer.valueOf(this.i / 60000)).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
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
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Function0<Unit> {
        public final /* synthetic */ int i;
        public final /* synthetic */ MutableState<Integer> j;

        public e(int i, MutableState<Integer> mutableState) {
            this.i = i;
            this.j = mutableState;
        }

        public final void a() {
            SportsAnnularPercentCardComposeKt.o(this.j, 1);
            pqc.a().a("moduleid", 2).a("position1", 1).a("position2", 2).a("element", Integer.valueOf(this.i / 1000)).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function1<ConstrainScope, Unit> {
        public final /* synthetic */ ConstrainedLayoutReference i;

        public f(ConstrainedLayoutReference constrainedLayoutReference) {
            this.i = constrainedLayoutReference;
        }

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function0<Unit> {
        public final /* synthetic */ int i;
        public final /* synthetic */ MutableState<Integer> j;

        public g(int i, MutableState<Integer> mutableState) {
            this.i = i;
            this.j = mutableState;
        }

        public final void a() {
            SportsAnnularPercentCardComposeKt.o(this.j, 2);
            pqc.a().a("moduleid", 2).a("position1", 1).a("position2", 3).a("element", Integer.valueOf(this.i)).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Function0<Unit> {
        public final /* synthetic */ MutableState<Integer> i;

        public h(MutableState<Integer> mutableState) {
            this.i = mutableState;
        }

        public final void a() {
            if (iln.b()) {
                u1.c().a("/sports/RecordStatisticsListPage").withInt("KEY_INTENT_DEFAULT_TAB", 1).withInt("KEY_INTENT_GROUP_INDEX", SportsAnnularPercentCardComposeKt.n(this.i)).navigation();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i implements Function1<ConstrainScope, Unit> {
        public static final i i = new i();

        public final void a(ConstrainScope constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j implements Function1<Integer, Unit> {
        public final /* synthetic */ MutableState<Integer> i;

        public j(MutableState<Integer> mutableState) {
            this.i = mutableState;
        }

        public final void a(int i) {
            MutableState<Integer> mutableState = this.i;
            if (i < 0 || i >= 4) {
                i = 0;
            }
            mutableState.setValue(Integer.valueOf(i));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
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
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), this.i.getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
            a(constrainScope);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l implements Function1<Integer, Unit> {
        public final /* synthetic */ MutableState<Integer> i;

        public l(MutableState<Integer> mutableState) {
            this.i = mutableState;
        }

        public final void a(int i) {
            MutableState<Integer> mutableState = this.i;
            if (i < 0 || i >= 4) {
                i = 0;
            }
            mutableState.setValue(Integer.valueOf(i));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            a(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void A(final Modifier modifier, final List<Pair<Integer, Integer>> list, final List<Long> list2, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1079220494);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1079220494, i3, -1, "com.heytap.sports.home.compose.TypeIndicator (SportsAnnularPercentCardCompose.kt:591)");
            }
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment topCenter = companion.getTopCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(topCenter, false, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ff4.b(BoxScopeInstance.INSTANCE.align(SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null), companion.getTopCenter()), Arrangement.INSTANCE.getCenter(), null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1767650496, true, new Function2() { // from class: com.oplus.aiunit.vision.xxk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.B(list, list2, function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24624, 12);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.yxk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.D(modifier, list, list2, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit B(List list, List list2, final Function1 function1, Composer composer, int i2) {
        Composer composer2;
        String strH;
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767650496, i2, -1, "com.heytap.sports.home.compose.TypeIndicator.<anonymous>.<anonymous> (SportsAnnularPercentCardCompose.kt:599)");
            }
            final int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                if (i3 >= list2.size() || ((Number) pair.getSecond()).intValue() <= 0) {
                    composer2 = composer;
                    composer2.startReplaceGroup(2062406277);
                } else {
                    composer.startReplaceGroup(2086029517);
                    if (i3 == list2.size() - 1) {
                        composer.startReplaceGroup(2086112690);
                        strH = StringResources_androidKt.stringResource(R$string.sports_index_statistics_other, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(2086237806);
                        strH = DataHelper.a.h((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), ((Number) pair.getFirst()).intValue(), DataHelper.SportNameType.CommonName);
                        composer.endReplaceGroup();
                    }
                    if (strH == null) {
                        strH = "";
                    }
                    String str = strH;
                    long jO = O(((Number) list2.get(i3)).longValue());
                    boolean zChanged = composer.changed(function1) | composer.changed(i3);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.dyk
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SportsAnnularPercentCardComposeKt.C(function1, i3);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer2 = composer;
                    u(str, jO, (Function0) objRememberedValue, composer2, 0);
                }
                composer2.endReplaceGroup();
                i3 = i4;
                composer = composer2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit C(Function1 function1, int i2) {
        function1.invoke(Integer.valueOf(i2));
        return Unit.INSTANCE;
    }

    public static final Unit D(Modifier modifier, List list, List list2, Function1 function1, int i2, Composer composer, int i3) {
        A(modifier, list, list2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final long O(long j2) {
        return ColorKt.Color(j2);
    }

    @Composable
    public static final List<Triple<Float, Color, String>> P(int i2, float f2, List<Pair<Integer, Integer>> list, Composer composer, int i3) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(220861730, i3, -1, "com.heytap.sports.home.compose.buildPieData (SportsAnnularPercentCardCompose.kt:104)");
        }
        ArrayList arrayList = new ArrayList();
        List<Long> list2 = b.get(Integer.valueOf(i2));
        if (list2 != null && f2 != 0.0f && !list.isEmpty()) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (i4 < list2.size()) {
                    arrayList.add(new Triple(Float.valueOf(list.get(i4).getSecond().floatValue() / f2), Color.m2049boximpl(O(list2.get(i4).longValue())), ""));
                }
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return arrayList;
    }

    public static final long Q(boolean z, long j2) {
        return z ? j2 : a;
    }

    public static /* synthetic */ long R(boolean z, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = Color.INSTANCE.m2096getWhite0d7_KjU();
        }
        return Q(z, j2);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void k(@NotNull final LiveData<List<List<Pair<Integer, Integer>>>> liveDate, @NotNull final MutableLiveData<Boolean> unitChanged, @NotNull final Function0<Boolean> isFoldStateProvider, @Nullable Composer composer, final int i2) {
        int i3;
        final int i4;
        final int i5;
        final MutableState mutableState;
        final int i6;
        List<Pair<Integer, Integer>> listEmptyList;
        List<Triple<Float, Color, String>> listEmptyList2;
        MutableState mutableState2;
        final float f2;
        Float fValueOf;
        float f3;
        Intrinsics.checkNotNullParameter(liveDate, "liveDate");
        Intrinsics.checkNotNullParameter(unitChanged, "unitChanged");
        Intrinsics.checkNotNullParameter(isFoldStateProvider, "isFoldStateProvider");
        Composer composerStartRestartGroup = composer.startRestartGroup(-269413329);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(liveDate) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(unitChanged) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(isFoldStateProvider) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-269413329, i3, -1, "com.heytap.sports.home.compose.CardAnnularPercentCompose (SportsAnnularPercentCardCompose.kt:126)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(unitChanged, composerStartRestartGroup, (i3 >> 3) & 14);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue2;
            final State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(liveDate, CollectionsKt.emptyList(), composerStartRestartGroup, (i3 & 14) | 48);
            if (p(stateObserveAsState2).size() > 0) {
                Iterator<T> it = p(stateObserveAsState2).get(0).iterator();
                int iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue += ((Number) ((Pair) it.next()).getSecond()).intValue();
                }
                i4 = iIntValue;
            } else {
                i4 = 0;
            }
            composerStartRestartGroup.startMovableGroup(-1208147925, l(stateObserveAsState));
            if (1 < p(stateObserveAsState2).size()) {
                Iterator<T> it2 = p(stateObserveAsState2).get(1).iterator();
                int iIntValue2 = 0;
                while (it2.hasNext()) {
                    iIntValue2 += ((Number) ((Pair) it2.next()).getSecond()).intValue();
                }
                i5 = iIntValue2;
            } else {
                i5 = 0;
            }
            composerStartRestartGroup.endMovableGroup();
            if (2 < p(stateObserveAsState2).size()) {
                Iterator<T> it3 = p(stateObserveAsState2).get(2).iterator();
                int iIntValue3 = 0;
                while (it3.hasNext()) {
                    iIntValue3 += ((Number) ((Pair) it3.next()).getSecond()).intValue();
                }
                mutableState = mutableState3;
                i6 = iIntValue3;
            } else {
                mutableState = mutableState3;
                i6 = 0;
            }
            List<Long> list = b.get(Integer.valueOf(n(mutableState)));
            Intrinsics.checkNotNull(list);
            final List<Long> list2 = list;
            if (n(mutableState) < p(stateObserveAsState2).size()) {
                composerStartRestartGroup.startReplaceGroup(1202616363);
                listEmptyList = p(stateObserveAsState2).get(n(mutableState));
                Iterator<T> it4 = p(stateObserveAsState2).get(n(mutableState)).iterator();
                int iIntValue4 = 0;
                while (it4.hasNext()) {
                    iIntValue4 += ((Number) ((Pair) it4.next()).getSecond()).intValue();
                }
                float f4 = iIntValue4;
                listEmptyList2 = P(n(mutableState), f4, listEmptyList, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = mutableState4;
                f2 = f4;
            } else {
                composerStartRestartGroup.startReplaceGroup(1202817150);
                composerStartRestartGroup.endReplaceGroup();
                listEmptyList = CollectionsKt.emptyList();
                listEmptyList2 = CollectionsKt.emptyList();
                mutableState2 = mutableState4;
                f2 = 0.0f;
            }
            final List<Pair<Integer, Integer>> list3 = listEmptyList;
            final List<Triple<Float, Color, String>> list4 = listEmptyList2;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            float f5 = 16;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(PaddingKt.m558paddingqDBjuR0$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(240)), Dp.m4370constructorimpl(f5), 0.0f, Dp.m4370constructorimpl(f5), 0.0f, 10, null), O(4279901215L), RoundedCornerShapeKt.m824RoundedCornerShapea9UjIt4(Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f5), Dp.m4370constructorimpl(f5)));
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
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
            if (isFoldStateProvider.invoke().booleanValue()) {
                fValueOf = Float.valueOf(15.0f);
                f3 = 26.0f;
            } else {
                fValueOf = Float.valueOf(146.0f);
                f3 = 504.0f;
            }
            Pair pair = TuplesKt.to(fValueOf, Float.valueOf(f3));
            Modifier modifierM201backgroundbw27NRU2 = BackgroundKt.m201backgroundbw27NRU(SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion2, ((Number) pair.getFirst()).floatValue(), false, 2, null), 0.0f, 1, null), ColorKt.Color(4281678141L), RoundedCornerShapeKt.m825RoundedCornerShapea9UjIt4$default(Dp.m4370constructorimpl(f5), 0.0f, 0.0f, Dp.m4370constructorimpl(f5), 6, null));
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion4 = Composer.INSTANCE;
            if (objRememberedValue3 == companion4.getEmpty()) {
                objRememberedValue3 = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer = (Measurer) objRememberedValue3;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion4.getEmpty()) {
                objRememberedValue4 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue4;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion4.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope, (MutableState<Boolean>) objRememberedValue5, measurer, composerStartRestartGroup, 4544);
            MeasurePolicy measurePolicyComponent1 = pairRememberConstraintLayoutMeasurePolicy.component1();
            final Function0<Unit> function0Component2 = pairRememberConstraintLayoutMeasurePolicy.component2();
            final int i7 = 0;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM201backgroundbw27NRU2, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$1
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
            }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) throws Resources.NotFoundException {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                @Composable
                public final void invoke(@Nullable Composer composer2, int i8) throws Resources.NotFoundException {
                    if (((i8 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer2.startReplaceGroup(1240873218);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    float f6 = 16;
                    float f7 = 20;
                    float f8 = 2;
                    float f9 = 8;
                    Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(BackgroundKt.m201backgroundbw27NRU(SizeKt.wrapContentSize$default(PaddingKt.m558paddingqDBjuR0$default(companion5, Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f6), 0.0f, 0.0f, 12, null), null, false, 3, null), ColorKt.Color(4279901215L), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(f7))), Dp.m4370constructorimpl(f9), Dp.m4370constructorimpl(f8), Dp.m4370constructorimpl(f9), Dp.m4370constructorimpl(f8));
                    Object objRememberedValue6 = composer2.rememberedValue();
                    Composer.Companion companion6 = Composer.INSTANCE;
                    if (objRememberedValue6 == companion6.getEmpty()) {
                        objRememberedValue6 = SportsAnnularPercentCardComposeKt.a.i;
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM557paddingqDBjuR0, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue6);
                    composer2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion7.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion7.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion7.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion7.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    String str = new SimpleDateFormat("MMM", Locale.getDefault()).format(new Date());
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.6f, null, 16, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131058);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    boolean z = SportsAnnularPercentCardComposeKt.n(mutableState) == 0;
                    String strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_current_month_total_duration, composer2, 0);
                    int i9 = i4 / 60000;
                    long jR = SportsAnnularPercentCardComposeKt.R(z, 0L, 2, null);
                    long jQ = SportsAnnularPercentCardComposeKt.Q(z, SportsAnnularPercentCardComposeKt.O(4287027230L));
                    Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(18), 0.0f, 0.0f, 12, null);
                    boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue7 == companion6.getEmpty()) {
                        objRememberedValue7 = new SportsAnnularPercentCardComposeKt.b(constrainedLayoutReferenceComponent1);
                        composer2.updateRememberedValue(objRememberedValue7);
                    }
                    Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue7);
                    boolean zChanged2 = composer2.changed(i4);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue8 == companion6.getEmpty()) {
                        objRememberedValue8 = new SportsAnnularPercentCardComposeKt.c(i4, mutableState);
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    SportsAnnularPercentCardComposeKt.y(strStringResource, i9, jR, jQ, z, ClickableKt.m236clickableXHw0xAI$default(modifierConstrainAs2, false, null, null, (Function0) objRememberedValue8, 7, null), composer2, 0);
                    boolean z2 = SportsAnnularPercentCardComposeKt.n(mutableState) == 1;
                    composer2.startMovableGroup(871386769, SportsAnnularPercentCardComposeKt.p(stateObserveAsState2));
                    String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_home_current_month_total_calories, composer2, 0);
                    String strH = c3d.h(fwk.e(i5 / 1000));
                    String strB = cwk.INSTANCE.b(i5 / 1000);
                    long jR2 = SportsAnnularPercentCardComposeKt.R(z2, 0L, 2, null);
                    long jQ2 = SportsAnnularPercentCardComposeKt.Q(z2, SportsAnnularPercentCardComposeKt.O(4294928184L));
                    Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f7), 0.0f, 0.0f, 12, null);
                    boolean zChanged3 = composer2.changed(constrainedLayoutReferenceComponent2);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChanged3 || objRememberedValue9 == companion6.getEmpty()) {
                        objRememberedValue9 = new SportsAnnularPercentCardComposeKt.d(constrainedLayoutReferenceComponent2);
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default2, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue9);
                    boolean zChanged4 = composer2.changed(i5);
                    Object objRememberedValue10 = composer2.rememberedValue();
                    if (zChanged4 || objRememberedValue10 == companion6.getEmpty()) {
                        objRememberedValue10 = new SportsAnnularPercentCardComposeKt.e(i5, mutableState);
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    SportsAnnularPercentCardComposeKt.w(strStringResource2, strH, strB, jR2, jQ2, z2, ClickableKt.m236clickableXHw0xAI$default(modifierConstrainAs3, false, null, null, (Function0) objRememberedValue10, 7, null), composer2, 0);
                    composer2.endMovableGroup();
                    boolean z3 = SportsAnnularPercentCardComposeKt.n(mutableState) == 2;
                    String strStringResource3 = StringResources_androidKt.stringResource(R$string.sports_home_current_month_total_count, composer2, 0);
                    String strH2 = c3d.h(i6);
                    String strB2 = eq3.b(R$plurals.lib_base_unit_times, i6, composer2, 0);
                    long jR3 = SportsAnnularPercentCardComposeKt.R(z3, 0L, 2, null);
                    long jQ3 = SportsAnnularPercentCardComposeKt.Q(z3, SportsAnnularPercentCardComposeKt.O(4278221823L));
                    Modifier modifierM558paddingqDBjuR0$default3 = PaddingKt.m558paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion5, 0.0f, 1, null), Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(f7), 0.0f, 0.0f, 12, null);
                    boolean zChanged5 = composer2.changed(constrainedLayoutReferenceComponent3);
                    Object objRememberedValue11 = composer2.rememberedValue();
                    if (zChanged5 || objRememberedValue11 == companion6.getEmpty()) {
                        objRememberedValue11 = new SportsAnnularPercentCardComposeKt.f(constrainedLayoutReferenceComponent3);
                        composer2.updateRememberedValue(objRememberedValue11);
                    }
                    Modifier modifierConstrainAs4 = constraintLayoutScope2.constrainAs(modifierM558paddingqDBjuR0$default3, constrainedLayoutReferenceComponent4, (Function1) objRememberedValue11);
                    boolean zChanged6 = composer2.changed(i6);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (zChanged6 || objRememberedValue12 == companion6.getEmpty()) {
                        objRememberedValue12 = new SportsAnnularPercentCardComposeKt.g(i6, mutableState);
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    SportsAnnularPercentCardComposeKt.w(strStringResource3, strH2, strB2, jR3, jQ3, z3, ClickableKt.m236clickableXHw0xAI$default(modifierConstrainAs4, false, null, null, (Function0) objRememberedValue12, 7, null), composer2, 0);
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0Component2.invoke();
                    }
                }
            }), measurePolicyComponent1, composerStartRestartGroup, 48, 0);
            composerStartRestartGroup.endReplaceableGroup();
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion2, ((Number) pair.getSecond()).floatValue(), false, 2, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-270267587);
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == companion4.getEmpty()) {
                objRememberedValue6 = new Measurer();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final Measurer measurer2 = (Measurer) objRememberedValue6;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == companion4.getEmpty()) {
                objRememberedValue7 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objRememberedValue7;
            composerStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == companion4.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceableGroup();
            Pair<MeasurePolicy, Function0<Unit>> pairRememberConstraintLayoutMeasurePolicy2 = ConstraintLayoutKt.rememberConstraintLayoutMeasurePolicy(257, constraintLayoutScope2, (MutableState<Boolean>) objRememberedValue8, measurer2, composerStartRestartGroup, 4544);
            composerStartRestartGroup = composerStartRestartGroup;
            MeasurePolicy measurePolicyComponent12 = pairRememberConstraintLayoutMeasurePolicy2.component1();
            final Function0<Unit> function0Component22 = pairRememberConstraintLayoutMeasurePolicy2.component2();
            final int i8 = 0;
            final MutableState mutableState5 = mutableState;
            final MutableState mutableState6 = mutableState2;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxHeight$default, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$3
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
            }, 1, null), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819894182, true, new Function2<Composer, Integer, Unit>() { // from class: com.heytap.sports.home.compose.SportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$4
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
                public final void invoke(@Nullable Composer composer2, int i9) {
                    int i10;
                    SportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$4 sportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$4;
                    String str;
                    String strStringResource;
                    Composer composer3;
                    if (((i9 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope2.getHelpersHashCode();
                    constraintLayoutScope2.reset();
                    ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope2;
                    composer2.startReplaceGroup(-1749434828);
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    Object objRememberedValue9 = composer2.rememberedValue();
                    Composer.Companion companion5 = Composer.INSTANCE;
                    if (objRememberedValue9 == companion5.getEmpty()) {
                        objRememberedValue9 = new SportsAnnularPercentCardComposeKt.h(mutableState5);
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    SportsAnnularPercentCardComposeKt.q(constraintLayoutScope3, constrainedLayoutReferenceComponent3, (Function0) objRememberedValue9, composer2, ConstraintLayoutScope.$stable | 392);
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    Modifier modifierM603size3ABfNKs = SizeKt.m603size3ABfNKs(PaddingKt.m558paddingqDBjuR0$default(companion6, 0.0f, Dp.m4370constructorimpl(42), 0.0f, 0.0f, 13, null), Dp.m4370constructorimpl(150));
                    Object objRememberedValue10 = composer2.rememberedValue();
                    if (objRememberedValue10 == companion5.getEmpty()) {
                        objRememberedValue10 = SportsAnnularPercentCardComposeKt.i.i;
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM603size3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue10);
                    Alignment.Companion companion7 = Alignment.INSTANCE;
                    Alignment center = companion7.getCenter();
                    composer2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer2, 6);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    Function0<ComposeUiNode> constructor2 = companion8.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierConstrainAs);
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
                    Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion8.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion8.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion8.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    composer2.startMovableGroup(883984970, list4);
                    List list5 = list4;
                    float fM4370constructorimpl = Dp.m4370constructorimpl(68);
                    float fM4370constructorimpl2 = Dp.m4370constructorimpl(26);
                    float fM4370constructorimpl3 = Dp.m4370constructorimpl(2);
                    float f6 = 4;
                    float fM4370constructorimpl4 = Dp.m4370constructorimpl(f6);
                    float fM4370constructorimpl5 = Dp.m4370constructorimpl(3);
                    float f7 = 0;
                    float fM4370constructorimpl6 = Dp.m4370constructorimpl(f7);
                    MutableState mutableState7 = mutableState6;
                    long jColor = ColorKt.Color(4279901215L);
                    long jM2069unboximpl = ((Color) SportsAnnularPercentCardComposeKt.c.get(SportsAnnularPercentCardComposeKt.n(mutableState5))).m2069unboximpl();
                    float fM4370constructorimpl7 = Dp.m4370constructorimpl(f7);
                    Object objRememberedValue11 = composer2.rememberedValue();
                    if (objRememberedValue11 == companion5.getEmpty()) {
                        objRememberedValue11 = new SportsAnnularPercentCardComposeKt.j(mutableState6);
                        composer2.updateRememberedValue(objRememberedValue11);
                    }
                    PieChartKt.o(list5, fM4370constructorimpl, fM4370constructorimpl2, fM4370constructorimpl3, fM4370constructorimpl4, fM4370constructorimpl5, false, fM4370constructorimpl6, 0, mutableState7, jColor, jM2069unboximpl, fM4370constructorimpl7, (Function1) objRememberedValue11, composer2, 920350128, 3462, 0);
                    composer2.endMovableGroup();
                    Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(companion6, null, false, 3, null);
                    Alignment.Horizontal centerHorizontally = companion7.getCenterHorizontally();
                    composer2.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = companion8.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierWrapContentSize$default);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer2);
                    Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy, companion8.getSetMeasurePolicy());
                    Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion8.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion8.getSetCompositeKeyHash();
                    if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                        composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                        composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ArrayList arrayList = new ArrayList();
                    if (list3.isEmpty() || f2 == 0.0f) {
                        i10 = 1;
                        arrayList.add(Float.valueOf(0.0f));
                    } else {
                        float f8 = 0.0f;
                        int i11 = 0;
                        for (Object obj : list3) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair2 = (Pair) obj;
                            if (i11 == list3.size() - 1) {
                                arrayList.add(Float.valueOf(100 - f8));
                            } else {
                                float fFloatValue = (((Number) pair2.getSecond()).floatValue() / f2) * 100;
                                arrayList.add(Float.valueOf(fFloatValue));
                                f8 += fFloatValue;
                                Unit unit = Unit.INSTANCE;
                            }
                            i11 = i12;
                        }
                        i10 = 1;
                    }
                    if (list4.isEmpty()) {
                        composer2.startReplaceGroup(-695049192);
                        sportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$4 = this;
                        TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(com.heytap.health.health_base.R$string.health_base_no_data, composer2, 0), (Modifier) null, ColorKt.Color(4294967295L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131058);
                        composer3 = composer2;
                        composer3.endReplaceGroup();
                    } else {
                        sportsAnnularPercentCardComposeKt$CardAnnularPercentCompose$lambda$33$$inlined$ConstraintLayout$4 = this;
                        composer2.startReplaceGroup(-694680850);
                        if (((Number) mutableState6.getValue()).intValue() < arrayList.size()) {
                            float fFloatValue2 = ((Number) arrayList.get(((Number) mutableState6.getValue()).intValue())).floatValue();
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            str = String.format("%.01f%%", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue2)}, i10));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = "0%";
                        }
                        long sp = TextUnitKt.getSp(22);
                        Font[] fontArr = new Font[i10];
                        fontArr[0] = FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null);
                        TextKt.m1514Text4IGK_g(str, (Modifier) null, ColorKt.Color(4294967295L), sp, (FontStyle) null, (FontWeight) null, FontFamilyKt.FontFamily(fontArr), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 130994);
                        if (list2.isEmpty() || list3.isEmpty()) {
                            composer2.startReplaceGroup(-694020333);
                            strStringResource = StringResources_androidKt.stringResource(R$string.sports_stat_sport_mode, composer2, 0);
                            composer2.endReplaceGroup();
                        } else if (((Number) mutableState6.getValue()).intValue() == list2.size() - 1) {
                            composer2.startReplaceGroup(-693846516);
                            strStringResource = StringResources_androidKt.stringResource(R$string.sports_index_statistics_other, composer2, 0);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-693720098);
                            strStringResource = DataHelper.a.h((Context) composer2.consume(AndroidCompositionLocals_androidKt.getLocalContext()), ((Number) ((Pair) list3.get(((Number) mutableState6.getValue()).intValue())).getFirst()).intValue(), DataHelper.SportNameType.CommonName);
                            composer2.endReplaceGroup();
                        }
                        if (strStringResource == null) {
                            strStringResource = "";
                        }
                        TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, ColorKt.Color(4294967295L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131058);
                        composer3 = composer2;
                        composer3.endReplaceGroup();
                    }
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    composer3.endNode();
                    composer3.endReplaceableGroup();
                    composer3.endReplaceableGroup();
                    Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f6), Dp.m4370constructorimpl(10), Dp.m4370constructorimpl(f6), 0.0f, 8, null), null, false, 3, null);
                    boolean zChanged = composer3.changed(constrainedLayoutReferenceComponent1);
                    Object objRememberedValue12 = composer3.rememberedValue();
                    if (zChanged || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new SportsAnnularPercentCardComposeKt.k(constrainedLayoutReferenceComponent1);
                        composer3.updateRememberedValue(objRememberedValue12);
                    }
                    Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(modifierWrapContentWidth$default, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue12);
                    List list6 = list3;
                    List list7 = list2;
                    Object objRememberedValue13 = composer3.rememberedValue();
                    if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new SportsAnnularPercentCardComposeKt.l(mutableState6);
                        composer3.updateRememberedValue(objRememberedValue13);
                    }
                    SportsAnnularPercentCardComposeKt.A(modifierConstrainAs2, list6, list7, (Function1) objRememberedValue13, composer3, ConfigPackage.FRAME_SIZE_4);
                    composer2.endReplaceGroup();
                    if (constraintLayoutScope2.getHelpersHashCode() != helpersHashCode) {
                        function0Component22.invoke();
                    }
                }
            }), measurePolicyComponent12, composerStartRestartGroup, 48, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.eyk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.m(liveDate, unitChanged, isFoldStateProvider, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Boolean l(State<Boolean> state) {
        return state.getValue();
    }

    public static final Unit m(LiveData liveData, MutableLiveData mutableLiveData, Function0 function0, int i2, Composer composer, int i3) {
        k(liveData, mutableLiveData, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final int n(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    public static final void o(MutableState<Integer> mutableState, int i2) {
        mutableState.setValue(Integer.valueOf(i2));
    }

    public static final List<List<Pair<Integer, Integer>>> p(State<? extends List<? extends List<Pair<Integer, Integer>>>> state) {
        return (List) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void q(final ConstraintLayoutScope constraintLayoutScope, final ConstrainedLayoutReference constrainedLayoutReference, final Function0<Unit> function0, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(574955006);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? composerStartRestartGroup.changed(constraintLayoutScope) : composerStartRestartGroup.changedInstance(constraintLayoutScope) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(constrainedLayoutReference) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(574955006, i3, -1, "com.heytap.sports.home.compose.MoreLayout (SportsAnnularPercentCardCompose.kt:549)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(20), 0.0f, 9, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.ayk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportsAnnularPercentCardComposeKt.r((ConstrainScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierM558paddingqDBjuR0$default, constrainedLayoutReference, (Function1) objRememberedValue);
            boolean z = (i3 & 896) == 256;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.byk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportsAnnularPercentCardComposeKt.s(function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM236clickableXHw0xAI$default = ClickableKt.m236clickableXHw0xAI$default(modifierConstrainAs, false, null, null, (Function0) objRememberedValue2, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM236clickableXHw0xAI$default);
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
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(R$string.sports_home_current_month_more, composerStartRestartGroup, 0), (Modifier) null, a, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 0, 131058);
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_index_statistics_white_arr, composer2, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 0.0f, 14, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, 48, 120);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cyk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.t(constraintLayoutScope, constrainedLayoutReference, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(ConstrainScope constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        HorizontalAnchorable.DefaultImpls.m4681linkToVpY3zN4$default(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        VerticalAnchorable.DefaultImpls.m4720linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit s(Function0 function0) {
        function0.invoke();
        pqc.a().a("moduleid", 2).a("position1", 1).a("position2", 4).a("sport_card_name", w0h.d().getString(R$string.sports_tab_all)).b();
        return Unit.INSTANCE;
    }

    public static final Unit t(ConstraintLayoutScope constraintLayoutScope, ConstrainedLayoutReference constrainedLayoutReference, Function0 function0, int i2, Composer composer, int i3) {
        q(constraintLayoutScope, constrainedLayoutReference, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void u(final String str, final long j2, final Function0<Unit> function0, Composer composer, final int i2) {
        String str2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(351848186);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(351848186, i3, -1, "com.heytap.sports.home.compose.SportTypeIndicator (SportsAnnularPercentCardCompose.kt:622)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier.Companion companion = Modifier.INSTANCE;
            float f2 = 6;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(ClickableKt.m236clickableXHw0xAI$default(companion, false, null, null, function0, 7, null), Dp.m4370constructorimpl(f2), 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 10, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion, Dp.m4370constructorimpl(f2)), j2, RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(str2, PaddingKt.m558paddingqDBjuR0$default(companion, Dp.m4370constructorimpl(4), 0.0f, 0.0f, 0.0f, 14, null), a, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 3504, 0, 131056);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fyk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.v(str, j2, function0, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit v(String str, long j2, Function0 function0, int i2, Composer composer, int i3) {
        u(str, j2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void w(final String str, final String str2, final String str3, final long j2, final long j3, final boolean z, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1757709195);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i2 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(j3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            modifier2 = modifier;
            i3 |= composerStartRestartGroup.changed(modifier2) ? 1048576 : 524288;
        } else {
            modifier2 = modifier;
        }
        if ((i3 & 599187) == 599186 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1757709195, i3, -1, "com.heytap.sports.home.compose.StatisticsText (SportsAnnularPercentCardCompose.kt:447)");
            }
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1442114498);
                ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_icon_statistics_triangle_indicator, composerStartRestartGroup, 0), "", boxScopeInstance.align(Modifier.INSTANCE, companion.getCenterEnd()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.startReplaceGroup(-1774084419);
            }
            composer2.endReplaceGroup();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierAlign = boxScopeInstance.align(SizeKt.wrapContentSize$default(companion3, null, false, 3, null), companion.getCenterStart());
            composer2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(str, (Modifier) null, j2, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | ConfigPackage.FRAME_SIZE_4 | ((i3 >> 3) & 896), 0, 131058);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(22), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
            try {
                builder.append(str2);
                Unit unit = Unit.INSTANCE;
                builder.pop(iPushStyle);
                iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                try {
                    builder.append(str3);
                    builder.pop(iPushStyle);
                    TextKt.m1515TextIbK3jfQ(builder.toAnnotatedString(), PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 48, 0, 262140);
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
                } finally {
                }
            } finally {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zxk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.x(str, str2, str3, j2, j3, z, modifier, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit x(String str, String str2, String str3, long j2, long j3, boolean z, Modifier modifier, int i2, Composer composer, int i3) {
        w(str, str2, str3, j2, j3, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void y(final String str, final int i2, final long j2, final long j3, final boolean z, final Modifier modifier, Composer composer, final int i3) {
        String str2;
        int i4;
        Modifier modifier2;
        Composer composer2;
        int i5;
        int iPushStyle;
        Composer composerStartRestartGroup = composer.startRestartGroup(665356501);
        if ((i3 & 6) == 0) {
            str2 = str;
            i4 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i3;
        } else {
            str2 = str;
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changed(j3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            modifier2 = modifier;
            i4 |= composerStartRestartGroup.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if ((i4 & 74899) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(665356501, i4, -1, "com.heytap.sports.home.compose.StatisticsTimeText (SportsAnnularPercentCardCompose.kt:493)");
            }
            composerStartRestartGroup.startReplaceableGroup(733328855);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier2);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-917994872);
                Painter painterPainterResource = PainterResources_androidKt.painterResource(R$drawable.sports_icon_statistics_triangle_indicator, composerStartRestartGroup, 0);
                Modifier modifierAlign = boxScopeInstance.align(Modifier.INSTANCE, companion.getCenterEnd());
                i5 = i4;
                ImageKt.Image(painterPainterResource, "", modifierAlign, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 48, 120);
                composer2 = composerStartRestartGroup;
            } else {
                composer2 = composerStartRestartGroup;
                i5 = i4;
                composer2.startReplaceGroup(1587238067);
            }
            composer2.endReplaceGroup();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierAlign2 = boxScopeInstance.align(SizeKt.wrapContentSize$default(companion3, null, false, 3, null), companion.getCenterStart());
            composer2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign2);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(str2, (Modifier) null, j2, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i5 & 14) | ConfigPackage.FRAME_SIZE_4 | (i5 & 896), 0, 131058);
            composer2.startReplaceGroup(-411465486);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            if (i2 >= 60) {
                composer2.startReplaceGroup(-1500299835);
                iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(22), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                try {
                    builder.append(c3d.h(i2 / 60));
                    Unit unit = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        builder.append(StringResources_androidKt.stringResource(R$string.sports_stat_time_unit_hour, composer2, 0));
                    } finally {
                    }
                } finally {
                }
            } else {
                composer2.startReplaceGroup(-1520555700);
            }
            composer2.endReplaceGroup();
            if (i2 % 60 != 0 || i2 == 0) {
                composer2.startReplaceGroup(-1499495726);
                iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(22), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamilyKt.FontFamily(FontKt.m3963FontYpTlLL0$default(R$font.oplussans_data_medium, null, 0, 0, 14, null)), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                try {
                    builder.append(c3d.h(i2 % 60));
                    Unit unit2 = Unit.INSTANCE;
                    builder.pop(iPushStyle);
                    iPushStyle = builder.pushStyle(new SpanStyle(j3, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        builder.append(StringResources_androidKt.stringResource(R$string.sports_minute, composer2, 0));
                    } finally {
                    }
                } finally {
                }
            } else {
                composer2.startReplaceGroup(-1520555700);
            }
            composer2.endReplaceGroup();
            AnnotatedString annotatedString = builder.toAnnotatedString();
            composer2.endReplaceGroup();
            TextKt.m1515TextIbK3jfQ(annotatedString, PaddingKt.m558paddingqDBjuR0$default(companion3, 0.0f, Dp.m4370constructorimpl(2), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, composer2, 48, 0, 262140);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wxk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsAnnularPercentCardComposeKt.z(str, i2, j2, j3, z, modifier, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit z(String str, int i2, long j2, long j3, boolean z, Modifier modifier, int i3, Composer composer, int i4) {
        y(str, i2, j2, j3, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
