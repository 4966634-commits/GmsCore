package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.DividerKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.common.C;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.Vo2MaxExtra;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.bean.RunningAdvancedPage;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.eq3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hw0;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ni7;
import com.oplus.aiunit.vision.nv;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.v1;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.yyk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 x2\u00020\u0001:\u0002yzB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010$\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J9\u0010'\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010)\u001a\u00020\t2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J9\u00102\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0016H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010\u0015J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020*H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b:\u0010\u0015J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b<\u0010\u0015J#\u0010>\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010=\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b>\u0010?J,\u0010D\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010\t2\u0011\u0010C\u001a\r\u0012\u0004\u0012\u00020 0A¢\u0006\u0002\bBH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0006H\u0003¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00062\u0006\u0010I\u001a\u00020HH\u0003¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0006H\u0003¢\u0006\u0004\bL\u0010GJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\fH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020 H\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010W\u001a\u00020\u00062\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ\u0013\u0010Z\u001a\u00020\u0006*\u00020YH\u0016¢\u0006\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010f\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010=\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR \u0010m\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020j0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\t0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010oR\u001c\u0010r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\"\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010H0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010]¨\u0006{"}, d2 = {"Lcom/heytap/sports/record/details/cards/b0;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "", "u1", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "sportMode", "", "Lcom/heytap/sports/record/details/bean/RunningAdvancedPage;", "P0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metadata", "A2", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/SportMetaData;)V", "totalDistance", "Q0", "(I)V", "", "supportFatBurning", "totalCal", "i1", "(ZI)V", "burnFatTime", "", "totalTime", "b1", "(ZIJ)V", "", "deviceType", "fatTime", "showNewBurnFat", "z1", "(Ljava/lang/String;IJZ)V", "fatReduceHr", "S1", "(Ljava/lang/String;IIJZ)V", "trainingEffect", "", "aerobic", "U0", "(Ljava/lang/String;IF)V", "age", "isMale", "vo2max", "isGomore", "o1", "(Ljava/lang/String;IZFZ)V", "recoveryTime", "v2", "score", "i2", "(F)V", "stamina", "p2", "recordGrade", "L1", "paceStr", "Y1", "(Ljava/lang/String;Ljava/lang/String;)V", "lactateDataCheck", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "valueStr", "D1", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V", "H0", "(Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/sports/record/details/cards/b0$b;", "data", "K0", "(Lcom/heytap/sports/record/details/cards/b0$b;Landroidx/compose/runtime/Composer;I)V", "M0", "page", "H2", "(Lcom/heytap/sports/record/details/bean/RunningAdvancedPage;)V", "reportLabel", "G2", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "t", "Z", "isDebugUiMode", "u", "I", "debugUiTrainingEffect", "v", "debugUiFatTime", "w", UserInfo.SEX_FEMALE, "debugUiVo2Max", "x", "Ljava/lang/String;", "", "", "y", "Ljava/util/Map;", "detailPageParams", "", "Ljava/util/List;", "pages", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "indexList", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "B", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "C", "isFatMode", "D", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningAdvancedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAdvancedCard.kt\ncom/heytap/sports/record/details/cards/RunningAdvancedCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,1023:1\n1#2:1024\n1869#3,2:1025\n1869#3,2:1033\n1878#3,3:1250\n1225#4,6:1027\n1225#4,6:1035\n1225#4,6:1202\n87#5,6:1041\n93#5:1075\n97#5:1163\n78#6,11:1047\n78#6,11:1082\n91#6:1116\n78#6,11:1124\n91#6:1156\n91#6:1162\n78#6,11:1173\n91#6:1212\n78#6,11:1221\n91#6:1256\n456#7,8:1058\n464#7,3:1072\n456#7,8:1093\n464#7,3:1107\n467#7,3:1113\n456#7,8:1135\n464#7,3:1149\n467#7,3:1153\n467#7,3:1159\n456#7,8:1184\n464#7,3:1198\n467#7,3:1209\n456#7,8:1232\n464#7,3:1246\n467#7,3:1253\n3737#8,6:1066\n3737#8,6:1101\n3737#8,6:1143\n3737#8,6:1192\n3737#8,6:1240\n74#9,6:1076\n80#9:1110\n84#9:1117\n73#9,7:1166\n80#9:1201\n84#9:1213\n74#9,6:1215\n80#9:1249\n84#9:1257\n154#10:1111\n154#10:1112\n154#10:1158\n164#10:1164\n154#10:1165\n154#10:1208\n154#10:1214\n68#11,6:1118\n74#11:1152\n78#11:1157\n*S KotlinDebug\n*F\n+ 1 RunningAdvancedCard.kt\ncom/heytap/sports/record/details/cards/RunningAdvancedCard\n*L\n170#1:1025,2\n717#1:1033,2\n739#1:1250,3\n714#1:1027,6\n756#1:1035,6\n893#1:1202,6\n750#1:1041,6\n750#1:1075\n750#1:1163\n750#1:1047,11\n760#1:1082,11\n760#1:1116\n797#1:1124,11\n797#1:1156\n750#1:1162\n890#1:1173,11\n890#1:1212\n738#1:1221,11\n738#1:1256\n750#1:1058,8\n750#1:1072,3\n760#1:1093,8\n760#1:1107,3\n760#1:1113,3\n797#1:1135,8\n797#1:1149,3\n797#1:1153,3\n750#1:1159,3\n890#1:1184,8\n890#1:1198,3\n890#1:1209,3\n738#1:1232,8\n738#1:1246,3\n738#1:1253,3\n750#1:1066,6\n760#1:1101,6\n797#1:1143,6\n890#1:1192,6\n738#1:1240,6\n760#1:1076,6\n760#1:1110\n760#1:1117\n890#1:1166,7\n890#1:1201\n890#1:1213\n738#1:1215,6\n738#1:1249\n738#1:1257\n778#1:1111\n793#1:1112\n819#1:1158\n827#1:1164\n833#1:1165\n894#1:1208\n738#1:1214\n797#1:1118,6\n797#1:1152\n797#1:1157\n*E\n"})
/* loaded from: classes7.dex */
public final class b0 extends e0 {
    public static final int E = 8;

    @NotNull
    public static final List<RunningAdvancedPage> F;

    @NotNull
    public static final List<RunningAdvancedPage> G;

    @NotNull
    public static final Map<List<Integer>, List<RunningAdvancedPage>> H;

    @NotNull
    public static final List<RunningAdvancedPage> I;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isFatMode;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isDebugUiMode;

    /* renamed from: u, reason: from kotlin metadata */
    public int debugUiTrainingEffect;

    /* renamed from: v, reason: from kotlin metadata */
    public int debugUiFatTime;

    /* renamed from: w, reason: from kotlin metadata */
    public float debugUiVo2Max;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public String paceStr = "";

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> detailPageParams = new LinkedHashMap();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pages = new ArrayList();

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public List<? extends RunningAdvancedPage> indexList = CollectionsKt.emptyList();

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<RunningAdvancedPage, Data> data = SnapshotStateKt.mutableStateMapOf();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001BV\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006\u0012\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0002\b\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\"\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\"\u0010\n\u001a\r\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"Lcom/heytap/sports/record/details/cards/b0$b;", "", "", "label", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "value", "evaluate", "Landroidx/compose/ui/graphics/Color;", "evaluateColor", "", "click", "<init>", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "Lkotlin/jvm/functions/Function2;", "e", "()Lkotlin/jvm/functions/Function2;", "c", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.details.cards.b0$b, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function2<Composer, Integer, String> value;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function2<Composer, Integer, String> evaluate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function2<Composer, Integer, Color> evaluateColor;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Unit> click;

        /* JADX WARN: Multi-variable type inference failed */
        public Data(int i, @NotNull Function2<? super Composer, ? super Integer, String> value, @NotNull Function2<? super Composer, ? super Integer, String> evaluate, @NotNull Function2<? super Composer, ? super Integer, Color> evaluateColor, @NotNull Function0<Unit> click) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(evaluate, "evaluate");
            Intrinsics.checkNotNullParameter(evaluateColor, "evaluateColor");
            Intrinsics.checkNotNullParameter(click, "click");
            this.label = i;
            this.value = value;
            this.evaluate = evaluate;
            this.evaluateColor = evaluateColor;
            this.click = click;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.click;
        }

        @NotNull
        public final Function2<Composer, Integer, String> b() {
            return this.evaluate;
        }

        @NotNull
        public final Function2<Composer, Integer, Color> c() {
            return this.evaluateColor;
        }

        /* renamed from: d, reason: from getter */
        public final int getLabel() {
            return this.label;
        }

        @NotNull
        public final Function2<Composer, Integer, String> e() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return this.label == data.label && Intrinsics.areEqual(this.value, data.value) && Intrinsics.areEqual(this.evaluate, data.evaluate) && Intrinsics.areEqual(this.evaluateColor, data.evaluateColor) && Intrinsics.areEqual(this.click, data.click);
        }

        public int hashCode() {
            return (((((((Integer.hashCode(this.label) * 31) + this.value.hashCode()) * 31) + this.evaluate.hashCode()) * 31) + this.evaluateColor.hashCode()) * 31) + this.click.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(label=" + this.label + ", value=" + this.value + ", evaluate=" + this.evaluate + ", evaluateColor=" + this.evaluateColor + ", click=" + this.click + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function2<Composer, Integer, Color> {
        public static final c i = new c();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(-1997205921);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1997205921, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.init5KmEvaluation.<anonymous> (RunningAdvancedCard.kt:240)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColorResource;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRunningAdvancedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAdvancedCard.kt\ncom/heytap/sports/record/details/cards/RunningAdvancedCard$initAerobic$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1023:1\n1#2:1024\n*E\n"})
    public static final class d implements Function2<Composer, Integer, Color> {
        public final /* synthetic */ int i;

        public d(int i) {
            this.i = i;
        }

        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(304855156);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(304855156, i, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:424)");
            }
            nv nvVar = nv.a;
            long jA = nvVar.a(nvVar.d(this.i));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jA;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRunningAdvancedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningAdvancedCard.kt\ncom/heytap/sports/record/details/cards/RunningAdvancedCard$initAerobic$7\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1023:1\n1#2:1024\n*E\n"})
    public static final class e implements Function2<Composer, Integer, Color> {
        public final /* synthetic */ float i;

        public e(float f) {
            this.i = f;
        }

        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(-1633684141);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1633684141, i, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:442)");
            }
            nv nvVar = nv.a;
            long jA = nvVar.a(nvVar.e(this.i));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jA;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f implements Function2<Composer, Integer, Color> {
        public final /* synthetic */ int i;

        public f(int i) {
            this.i = i;
        }

        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(1701177205);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701177205, i, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatEfficiency.<anonymous> (RunningAdvancedCard.kt:294)");
            }
            int i2 = this.i;
            long jColor = i2 < 50 ? ColorKt.Color(4294804262L) : i2 < 70 ? ColorKt.Color(4294951694L) : i2 < 90 ? ColorKt.Color(4287027230L) : ColorKt.Color(4280929640L);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g implements Function2<Composer, Integer, Color> {
        public static final g i = new g();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(-1653754073);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1653754073, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatRatio.<anonymous> (RunningAdvancedCard.kt:262)");
            }
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor$default;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h implements Function2<Composer, Integer, Color> {
        public final /* synthetic */ Ref.LongRef i;

        public h(Ref.LongRef longRef) {
            this.i = longRef;
        }

        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(-1682277959);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1682277959, i, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initCardioCapacity.<anonymous> (RunningAdvancedCard.kt:487)");
            }
            long j = this.i.element;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return j;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i implements Function2<Composer, Integer, Color> {
        public static final i i = new i();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(911334942);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(911334942, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initFatReduce.<anonymous> (RunningAdvancedCard.kt:340)");
            }
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor$default;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j implements Function2<Composer, Integer, Color> {
        public static final j i = new j();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(-781595855);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-781595855, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initLactateThresholds.<anonymous> (RunningAdvancedCard.kt:704)");
            }
            long jM2085getBlack0d7_KjU = Color.INSTANCE.m2085getBlack0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jM2085getBlack0d7_KjU;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k implements Function2<Composer, Integer, Color> {
        public static final k i = new k();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(-744210862);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-744210862, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initMarathon.<anonymous> (RunningAdvancedCard.kt:630)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColorResource;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class l implements Function2<Composer, Integer, Color> {
        public static final l i = new l();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(1690149703);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1690149703, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initNewFatReduce.<anonymous> (RunningAdvancedCard.kt:389)");
            }
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor$default;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class m implements Function2<Composer, Integer, Color> {
        public static final m i = new m();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(1047639381);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1047639381, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPaceAnalysis.<anonymous> (RunningAdvancedCard.kt:649)");
            }
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composer, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColor$default;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class n implements Function2<Composer, Integer, Color> {
        public final /* synthetic */ long i;

        public n(long j) {
            this.i = j;
        }

        @Composable
        public final long a(Composer composer, int i) {
            composer.startReplaceGroup(2084264234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2084264234, i, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalFitness.<anonymous> (RunningAdvancedCard.kt:578)");
            }
            long j = this.i;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return j;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class o implements Function2<Composer, Integer, Color> {
        public static final o i = new o();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(200640474);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(200640474, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalPower.<anonymous> (RunningAdvancedCard.kt:595)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_health_charts_orange, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColorResource;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class p implements Function2<Composer, Integer, Color> {
        public static final p i = new p();

        @Composable
        public final long a(Composer composer, int i2) {
            composer.startReplaceGroup(-1190536559);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1190536559, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initRecovery.<anonymous> (RunningAdvancedCard.kt:543)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_tab_running_select_text_color, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return jColorResource;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m2049boximpl(a(composer, num.intValue()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class q implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public q(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    static {
        RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.BURN_FAT_RATIO;
        RunningAdvancedPage runningAdvancedPage2 = RunningAdvancedPage.BURN_FAT_EFFICIENCY;
        F = CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2});
        RunningAdvancedPage runningAdvancedPage3 = RunningAdvancedPage.NEW_FAT_REDUCE;
        RunningAdvancedPage runningAdvancedPage4 = RunningAdvancedPage.FAT_REDUCE;
        G = CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage4});
        Pair pair = TuplesKt.to(CollectionsKt.listOf((Object[]) new Integer[]{7, Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE)}), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage3, runningAdvancedPage, runningAdvancedPage2}));
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{15, 16});
        RunningAdvancedPage runningAdvancedPage5 = RunningAdvancedPage.FIVE_KM_EVALUATION;
        RunningAdvancedPage runningAdvancedPage6 = RunningAdvancedPage.AEROBIC;
        RunningAdvancedPage runningAdvancedPage7 = RunningAdvancedPage.CARDIO_CAPACITY;
        RunningAdvancedPage runningAdvancedPage8 = RunningAdvancedPage.RECOVERY_TIME;
        RunningAdvancedPage runningAdvancedPage9 = RunningAdvancedPage.PHYSICAL_FITNESS;
        RunningAdvancedPage runningAdvancedPage10 = RunningAdvancedPage.PHYSICAL_POWER;
        RunningAdvancedPage runningAdvancedPage11 = RunningAdvancedPage.PACE_ANALYSIS;
        Pair pair2 = TuplesKt.to(listListOf, CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage5, runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11}));
        Pair pair3 = TuplesKt.to(CollectionsKt.listOf(18), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage4, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11}));
        List listListOf2 = CollectionsKt.listOf(17);
        RunningAdvancedPage runningAdvancedPage12 = RunningAdvancedPage.LACTATE_THRESHOLDS;
        H = MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(listListOf2, CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage4, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage12, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11})), TuplesKt.to(CollectionsKt.listOf(22), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage12, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, RunningAdvancedPage.MARATHON, runningAdvancedPage11})), TuplesKt.to(CollectionsKt.listOf(13), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage12, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11})), TuplesKt.to(CollectionsKt.listOf(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE)), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage12, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11})), TuplesKt.to(CollectionsKt.listOf(40), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage12, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11})), TuplesKt.to(CollectionsKt.listOf((Object[]) new Integer[]{3, 34}), CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2})));
        I = CollectionsKt.listOf((Object[]) new RunningAdvancedPage[]{runningAdvancedPage, runningAdvancedPage2, runningAdvancedPage3, runningAdvancedPage6, runningAdvancedPage7, runningAdvancedPage8, runningAdvancedPage9, runningAdvancedPage10, runningAdvancedPage11});
    }

    @Composable
    public static final String A1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(1139392790);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1139392790, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initFatReduce.<anonymous> (RunningAdvancedCard.kt:337)");
        }
        String str = i2 + "%";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String B1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(1901274101);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1901274101, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initFatReduce.<anonymous> (RunningAdvancedCard.kt:338)");
        }
        String strStringResource = StringResources_androidKt.stringResource(ni7.a.a(i2), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit B2(final OneTimeSport oneTimeSport, SportMetaData sportMetaData, final b0 b0Var, SportRecordViewModel sportRecordViewModel, LifecycleOwner lifecycleOwner, UserInfo userInfo) {
        f2b.o("RunningAdvancedCard", "user info result!");
        String birthday = userInfo.getBirthday();
        if (birthday == null || birthday.length() == 0) {
            f2b.g("RunningAdvancedCard", "birthdayStr isNullOrEmpty, use default");
            birthday = UserInfo.BIRTHDAY_DEFAULT;
        }
        final int startTimestamp = (int) ((oneTimeSport.getStartTimestamp() - i55.h(birthday, "yyyy-MM-dd")) / 31536000000L);
        final boolean zAreEqual = Intrinsics.areEqual("M", userInfo.getSex());
        String sex = userInfo.getSex();
        f2b.o("RunningAdvancedCard", "gender: isNullOrEmpty(" + (sex == null || sex.length() == 0) + ")");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Watch", "WATCH2", "WATCH_GT"});
        final float fP = cy2.a.p(sportMetaData);
        if (!Intrinsics.areEqual(oneTimeSport.getDeviceType(), "WATCH2")) {
            f2b.o("RunningAdvancedCard", "use oVo2max!");
            b0Var.o1(oneTimeSport.getDeviceType(), startTimestamp, zAreEqual, fP, false);
            startTimestamp = startTimestamp;
        }
        if (listListOf.contains(oneTimeSport.getDeviceType())) {
            sportRecordViewModel.R(lifecycleOwner, oneTimeSport.getClientDataId()).observe(lifecycleOwner, new q(new Function1() { // from class: com.oplus.aiunit.vision.wah
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.b0.E2(this.i, oneTimeSport, fP, startTimestamp, zAreEqual, (PhysicalFitness) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit C1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_fat_reduce_efficiency2)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    public static final Unit E2(b0 b0Var, OneTimeSport oneTimeSport, float f2, int i2, boolean z, PhysicalFitness physicalFitness) {
        float f3;
        boolean z2;
        f2b.o("RunningAdvancedCard", "physicalDetail result!" + (physicalFitness != null ? Integer.valueOf(physicalFitness.getWorkoutStatus()) : null));
        boolean z3 = physicalFitness != null && physicalFitness.getWorkoutStatus() == 1;
        float vo2Max = physicalFitness != null ? physicalFitness.getVo2Max() : -1.0f;
        float heytapLevel = physicalFitness != null ? physicalFitness.getHeytapLevel() : 0.0f;
        if (z3) {
            b0Var.i2(heytapLevel);
        }
        if (Intrinsics.areEqual(oneTimeSport.getDeviceType(), "WATCH2")) {
            if (!z3 || vo2Max <= 0.0f) {
                f3 = f2;
                z2 = false;
            } else {
                z2 = true;
                f3 = vo2Max;
            }
            b0Var.o1(oneTimeSport.getDeviceType(), i2, z, f3, z2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F2(b0 b0Var, OneTimeSport oneTimeSport) {
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        if (oneTimeSport.getSource() != 3) {
            b0Var.u1(oneTimeSport);
        }
        return Unit.INSTANCE;
    }

    @Composable
    public static final String G1(Integer num, Function2 function2, Composer composer, int i2) {
        String strStringResource;
        composer.startReplaceGroup(1682650665);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1682650665, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initLactateThresholds.<anonymous> (RunningAdvancedCard.kt:697)");
        }
        if (num != null && num.intValue() == 1) {
            composer.startReplaceGroup(1282699807);
            strStringResource = (String) function2.invoke(composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1282765372);
            strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_advanced_run_lactate_thresholds_nodata, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    private final void G2(String reportLabel) {
        pqc.a().a("moduleid", 9).a("position1", 2).a("element", reportLabel).b();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    private final void H0(Composer composer, final int i2) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<int[]> mutableLiveDataL;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1949227520);
        int i3 = (i2 & 6) == 0 ? (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i2 : i2;
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949227520, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.ComposeContent (RunningAdvancedCard.kt:712)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.data);
            }
            final ArrayList arrayList = new ArrayList();
            this.pages.clear();
            for (RunningAdvancedPage runningAdvancedPage : this.indexList) {
                Data data = this.data.get(runningAdvancedPage);
                if (data != null) {
                    if (!this.isFatMode || !G.contains(runningAdvancedPage) || F.contains(runningAdvancedPage)) {
                        this.pages.add(Integer.valueOf(runningAdvancedPage.getIndex()));
                    }
                    if (!this.isFatMode || !G.contains(runningAdvancedPage)) {
                        arrayList.add(data);
                    }
                }
            }
            this.detailPageParams.put("intent_key_page_index_list", CollectionsKt.toIntArray(this.pages));
            if (this.isFatMode && (mSportRecordViewModel = getMSportRecordViewModel()) != null && (mutableLiveDataL = mSportRecordViewModel.L()) != null) {
                mutableLiveDataL.postValue(CollectionsKt.toIntArray(this.pages));
            }
            if (arrayList.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(-1508203550);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1478403653);
                SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(1045251979, true, new Function3() { // from class: com.oplus.aiunit.vision.kah
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return com.heytap.sports.record.details.cards.b0.I0(arrayList, this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.J0(this.i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Composable
    public static final String H1(Composer composer, int i2) {
        composer.startReplaceGroup(1926187528);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1926187528, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initLactateThresholds.<anonymous> (RunningAdvancedCard.kt:703)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit I0(List list, b0 b0Var, ColumnScope LayoutCardRoot, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1045251979, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.ComposeContent.<anonymous> (RunningAdvancedCard.kt:736)");
            }
            SportCardComposeKt.h0(R$string.sports_running_advanced_card_title, null, composer, 0, 2);
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(16), 0.0f, 0.0f, 13, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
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
            composer.startReplaceGroup(-804635841);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                b0Var.K0((Data) obj, composer, 0);
                if (i3 != list.size() - 1) {
                    composer.startReplaceGroup(1494265428);
                    b0Var.M0(composer, 0);
                } else {
                    composer.startReplaceGroup(-952549132);
                }
                composer.endReplaceGroup();
                i3 = i4;
            }
            composer.endReplaceGroup();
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

    public static final Unit J0(b0 b0Var, int i2, Composer composer, int i3) {
        b0Var.H0(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit K1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    public static final Unit L0(b0 b0Var, Data data, int i2, Composer composer, int i3) {
        b0Var.K0(data, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final String N1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(1531067482);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1531067482, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initMarathon.<anonymous> (RunningAdvancedCard.kt:628)");
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit O0(b0 b0Var, int i2, Composer composer, int i3) {
        b0Var.M0(composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    @Composable
    public static final String Q1(Composer composer, int i2) {
        composer.startReplaceGroup(-2040609381);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2040609381, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initMarathon.<anonymous> (RunningAdvancedCard.kt:629)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    @Composable
    public static final String R0(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-1207134889);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1207134889, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.init5KmEvaluation.<anonymous> (RunningAdvancedCard.kt:238)");
        }
        String str = i2 + "%";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    public static final Unit R1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_record_marathon_grade_assessment_card)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String S0(Composer composer, int i2) {
        composer.startReplaceGroup(1430826166);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1430826166, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.init5KmEvaluation.<anonymous> (RunningAdvancedCard.kt:239)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    public static final Unit T0(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String U1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-1694041777);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1694041777, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initNewFatReduce.<anonymous> (RunningAdvancedCard.kt:386)");
        }
        String str = i2 + "%";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String V0(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-525197700);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-525197700, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:418)");
        }
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String W0(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-515427139);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-515427139, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:420)");
        }
        nv nvVar = nv.a;
        String strStringResource = StringResources_androidKt.stringResource(nvVar.c().get(nvVar.d(i2)).intValue(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String W1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-439259760);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-439259760, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initNewFatReduce.<anonymous> (RunningAdvancedCard.kt:387)");
        }
        String strStringResource = StringResources_androidKt.stringResource(ni7.a.a(i2), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit X0(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_exercise_evaluation_1)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    public static final Unit X1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_fat_reduce_efficiency)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String Y0(float f2, Composer composer, int i2) {
        String str;
        composer.startReplaceGroup(1831230299);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1831230299, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:440)");
        }
        if (f2 < 1.0f) {
            str = "<1.0";
        } else {
            str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String Z0(float f2, Composer composer, int i2) {
        composer.startReplaceGroup(1841000860);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1841000860, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initAerobic.<anonymous> (RunningAdvancedCard.kt:441)");
        }
        nv nvVar = nv.a;
        String strStringResource = StringResources_androidKt.stringResource(nvVar.g().get(nvVar.e(f2)).intValue(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String Z1(String str, Composer composer, int i2) {
        composer.startReplaceGroup(-2064205475);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2064205475, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPaceAnalysis.<anonymous> (RunningAdvancedCard.kt:646)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    public static final Unit a1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_exercise_evaluation_1)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String c1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(181035901);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(181035901, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatEfficiency.<anonymous> (RunningAdvancedCard.kt:291)");
        }
        String str = i2 + "%";
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String d2(Composer composer, int i2) {
        composer.startReplaceGroup(-1264630946);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1264630946, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPaceAnalysis.<anonymous> (RunningAdvancedCard.kt:647)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    @Composable
    public static final String e1(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-1970447234);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1970447234, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatEfficiency.<anonymous> (RunningAdvancedCard.kt:292)");
        }
        String strStringResource = StringResources_androidKt.stringResource(ni7.a.a(i2), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit f1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_record_burn_fat_efficiency)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    public static final Unit h2(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String j1(int i2, Composer composer, int i3) throws Resources.NotFoundException {
        composer.startReplaceGroup(1811160367);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1811160367, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatRatio.<anonymous> (RunningAdvancedCard.kt:257)");
        }
        int iE = fwk.e(i2);
        String str = iE + " " + cwk.INSTANCE.b(iE);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    @Composable
    public static final String k1(Composer composer, int i2) {
        composer.startReplaceGroup(1820930928);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1820930928, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initBurnFatRatio.<anonymous> (RunningAdvancedCard.kt:260)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    @Composable
    public static final String m2(float f2, Composer composer, int i2) {
        composer.startReplaceGroup(-1245273054);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1245273054, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalFitness.<anonymous> (RunningAdvancedCard.kt:576)");
        }
        String strValueOf = String.valueOf(new BigDecimal(String.valueOf(f2)).setScale(1, RoundingMode.DOWN));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strValueOf;
    }

    public static final Unit n1(b0 b0Var, int i2, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(i2)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String n2(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(-1638271999);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1638271999, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalFitness.<anonymous> (RunningAdvancedCard.kt:577)");
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Unit o2(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_physical_fitness)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String q1(float f2, Composer composer, int i2) {
        String strStringResource;
        composer.startReplaceGroup(-1562018127);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1562018127, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initCardioCapacity.<anonymous> (RunningAdvancedCard.kt:480)");
        }
        if (f2 > 0.0f) {
            composer.startReplaceGroup(2139135012);
            composer.endReplaceGroup();
            strStringResource = String.valueOf(new BigDecimal(String.valueOf(f2)).setScale(1, RoundingMode.DOWN));
        } else {
            composer.startReplaceGroup(2139139815);
            strStringResource = StringResources_androidKt.stringResource(R$string.sports_running_vo2max_invalid, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String r1(float f2, Ref.IntRef intRef, Composer composer, int i2) {
        String strStringResource;
        composer.startReplaceGroup(461481424);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(461481424, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initCardioCapacity.<anonymous> (RunningAdvancedCard.kt:486)");
        }
        if (f2 > 0.0f) {
            composer.startReplaceGroup(1102017768);
            strStringResource = StringResources_androidKt.stringResource(intRef.element, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-197158482);
            composer.endReplaceGroup();
            strStringResource = "";
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String r2(int i2, Composer composer, int i3) {
        composer.startReplaceGroup(990711506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(990711506, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalPower.<anonymous> (RunningAdvancedCard.kt:593)");
        }
        String strValueOf = String.valueOf(i2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strValueOf;
    }

    public static final Unit s1(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_cardio_capacity)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String s2(Composer composer, int i2) {
        composer.startReplaceGroup(-666294735);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-666294735, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initPhysicalPower.<anonymous> (RunningAdvancedCard.kt:594)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit t1(b0 b0Var, Composer composer, int i2) {
        if ((i2 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(649975092, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initCompose.<anonymous> (RunningAdvancedCard.kt:709)");
            }
            b0Var.H0(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit t2(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_physical_strength)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    @Composable
    public static final String v1(int i2, String str, String str2, Composer composer, int i3) {
        composer.startReplaceGroup(32212377);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(32212377, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initData.<anonymous> (RunningAdvancedCard.kt:163)");
        }
        Intrinsics.checkNotNull(str2);
        String strStringResource = StringResources_androidKt.stringResource(i2, new Object[]{str, str2}, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String w2(int i2, String str, int i3, String str2, int i4, int i5, String str3, Composer composer, int i6) throws Resources.NotFoundException {
        String strStringResource;
        composer.startReplaceGroup(1084741785);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1084741785, i6, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initRecovery.<anonymous> (RunningAdvancedCard.kt:509)");
        }
        if (i2 < 60) {
            composer.startReplaceGroup(208626225);
            strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_recovery_time_unit_min, new Object[]{str}, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 < 1440) {
            composer.startReplaceGroup(208789223);
            if (i3 <= 0) {
                composer.startReplaceGroup(208820936);
                strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_recovery_time_unit_hour, new Object[]{str2}, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(208958762);
                strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_recovery_time_unit_hour_min, new Object[]{str2, str}, composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(209253820);
            if (i4 <= 0 && i3 <= 0) {
                composer.startReplaceGroup(-1240174662);
                strStringResource = eq3.d(composer, 0).getQuantityString(R$plurals.sports_record_recovery_time_unit_day, i5, str3);
                Intrinsics.checkNotNull(strStringResource);
                composer.endReplaceGroup();
            } else if (i3 <= 0) {
                composer.startReplaceGroup(209504455);
                strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_recovery_time_unit_day_hour, new Object[]{str3, str2}, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(209767397);
                strStringResource = StringResources_androidKt.stringResource(R$string.sports_record_recovery_time_unit_day_hour_min, new Object[]{str3, str2, str}, composer, 0);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    @Composable
    public static final String x2(Composer composer, int i2) {
        composer.startReplaceGroup(1808032218);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1808032218, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.initRecovery.<anonymous> (RunningAdvancedCard.kt:542)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return "";
    }

    public static final Unit z2(b0 b0Var, RunningAdvancedPage runningAdvancedPage) {
        String string;
        Context mContext = b0Var.getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sprots_record_recovery_time_title)) != null) {
            b0Var.G2(string);
        }
        b0Var.H2(runningAdvancedPage);
        return Unit.INSTANCE;
    }

    public final void A2(final OneTimeSport oneTimeSport, final SportMetaData metadata) {
        final SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
        if (mSportRecordViewModel != null) {
            Object mContext = getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) mContext;
            mSportRecordViewModel.Q().observe(lifecycleOwner, new q(new Function1() { // from class: com.oplus.aiunit.vision.oah
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.b0.B2(oneTimeSport, metadata, this, mSportRecordViewModel, lifecycleOwner, (UserInfo) obj);
                }
            }));
        }
    }

    public final void D1(final Integer lactateDataCheck, final Function2<? super Composer, ? super Integer, String> valueStr) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.LACTATE_THRESHOLDS;
        if (this.indexList.contains(runningAdvancedPage) && lactateDataCheck != null) {
            this.data.put(runningAdvancedPage, new Data(R$string.sports_record_advanced_card_run_lactate_thresholds, new Function2() { // from class: com.oplus.aiunit.vision.i9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.G1(lactateDataCheck, valueStr, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.j9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.H1((Composer) obj, ((Integer) obj2).intValue());
                }
            }, j.i, new Function0() { // from class: com.oplus.aiunit.vision.k9h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.K1(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    public final void H2(RunningAdvancedPage page) {
        v1 v1Var = v1.a;
        Map<String, ? extends Object> map = this.detailPageParams;
        map.put("intent_key_page_index", Integer.valueOf(this.pages.indexOf(Integer.valueOf(page.getIndex()))));
        Unit unit = Unit.INSTANCE;
        v1Var.a("/sports/RunningAdvancedActivity", map);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void K0(final Data data, Composer composer, final int i2) {
        int i3;
        Modifier.Companion companion;
        RowScopeInstance rowScopeInstance;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2106335102);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(data) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2106335102, i3, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.ItemAdvance (RunningAdvancedCard.kt:748)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            Function0<Unit> function0A = data.a();
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM234clickableO2vRcR0$default = ClickableKt.m234clickableO2vRcR0$default(modifierFillMaxWidth$default, (MutableInteractionSource) objRememberedValue, null, false, null, null, function0A, 28, null);
            composerStartRestartGroup.startReplaceableGroup(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion3.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM234clickableO2vRcR0$default);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRowMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(data.getLabel(), composerStartRestartGroup, 0);
            String strInvoke = data.e().invoke(composerStartRestartGroup, 0);
            Modifier modifierAlign = rowScopeInstance2.align(RowScope.weight$default(rowScopeInstance2, companion2, Math.max(strStringResource.length(), strInvoke.length()), false, 2, null), companion3.getCenterVertically());
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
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
            long jColor$default = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.55f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.55f, null, 16, null);
            long sp = TextUnitKt.getSp(14);
            Typeface typefaceCreate = Typeface.create(C.SANS_SERIF_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            float f2 = 16;
            TextKt.m1514Text4IGK_g(strStringResource, PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f2), 0.0f, 0.0f, 0.0f, 14, null), jColor$default, sp, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            long jColor$default2 = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.85f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.85f, null, 16, null);
            long sp2 = TextUnitKt.getSp(16);
            Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
            TextKt.m1514Text4IGK_g(strInvoke, PaddingKt.m558paddingqDBjuR0$default(companion2, Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(2), 0.0f, 0.0f, 12, null), jColor$default2, sp2, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate2), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3120, 0, 130992);
            Composer composer3 = composerStartRestartGroup;
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            String strInvoke2 = data.b().invoke(composer3, 0);
            if (strInvoke2.length() > 0) {
                composer3.startReplaceGroup(-1612841365);
                Modifier modifierAlign2 = rowScopeInstance2.align(RowScope.weight$default(rowScopeInstance2, companion2, strInvoke2.length(), false, 2, null), companion3.getCenterVertically());
                composer3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), false, composer3, 0);
                composer3.startReplaceableGroup(-1323940314);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = companion4.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierAlign2);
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
                Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
                Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion4.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion4.getSetCompositeKeyHash();
                if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer3)), composer3, 0);
                composer3.startReplaceableGroup(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                long jM2069unboximpl = data.c().invoke(composer3, 0).m2069unboximpl();
                long sp3 = TextUnitKt.getSp(14);
                Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
                Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
                companion = companion2;
                rowScopeInstance = rowScopeInstance2;
                TextKt.m1514Text4IGK_g(strInvoke2, boxScopeInstance.align(companion2, companion3.getCenterEnd()), jM2069unboximpl, sp3, (FontStyle) null, (FontWeight) null, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, ConfigPackage.FRAME_SIZE_4, 0, 130992);
                composer3 = composer3;
                composer3.endReplaceableGroup();
                composer3.endNode();
                composer3.endReplaceableGroup();
                composer3.endReplaceableGroup();
            } else {
                companion = companion2;
                rowScopeInstance = rowScopeInstance2;
                composer3.startReplaceGroup(1509380936);
            }
            composer3.endReplaceGroup();
            ImageKt.Image(PainterResources_androidKt.painterResource(R$drawable.sports_alpha_20_right_arrow, composer3, 0), "", hw0.b(PaddingKt.m558paddingqDBjuR0$default(rowScopeInstance.align(companion, companion3.getCenterVertically()), 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 0.0f, 11, null)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, 48, 120);
            composer2 = composer3;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.cah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.L0(this.i, data, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void L1(int recordGrade) {
        final int i2;
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.MARATHON;
        if (this.indexList.contains(runningAdvancedPage)) {
            switch (recordGrade) {
                case 1:
                    i2 = R$string.sports_record_marathon_grade_challenger;
                    break;
                case 2:
                    i2 = R$string.sports_record_marathon_grade_transcend;
                    break;
                case 3:
                    i2 = R$string.sports_record_marathon_grade_international;
                    break;
                case 4:
                    i2 = R$string.sports_record_marathon_grade_major;
                    break;
                case 5:
                    i2 = R$string.sports_record_marathon_grade_major_first;
                    break;
                case 6:
                    i2 = R$string.sports_record_marathon_grade_major_second;
                    break;
                case 7:
                    i2 = R$string.sports_record_marathon_grade_major_third;
                    break;
                case 8:
                    i2 = R$string.sports_record_marathon_grade_major_forth;
                    break;
                case 9:
                    i2 = R$string.sports_record_marathon_grade_major_fifth;
                    break;
                case 10:
                    i2 = R$string.sports_record_marathon_grade_mass_elite;
                    break;
                case 11:
                    i2 = R$string.sports_record_marathon_grade_mass_first;
                    break;
                case 12:
                    i2 = R$string.sports_record_marathon_grade_mass_second;
                    break;
                case 13:
                    i2 = R$string.sports_record_marathon_grade_mass_third;
                    break;
                default:
                    return;
            }
            this.data.put(runningAdvancedPage, new Data(R$string.sports_record_marathon_grade_assessment_card, new Function2() { // from class: com.oplus.aiunit.vision.s9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.N1(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.t9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.Q1((Composer) obj, ((Integer) obj2).intValue());
                }
            }, k.i, new Function0() { // from class: com.oplus.aiunit.vision.u9h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.R1(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void M0(Composer composer, final int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-263377293);
        if ((i2 & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-263377293, i2, -1, "com.heytap.sports.record.details.cards.RunningAdvancedCard.Line (RunningAdvancedCard.kt:825)");
            }
            float f2 = 12;
            float f3 = 16;
            DividerKt.m1316DivideroMI9zvI(PaddingKt.m557paddingqDBjuR0(Modifier.INSTANCE, Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2), Dp.m4370constructorimpl(f3), Dp.m4370constructorimpl(f2)), DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0) ? ColorKt.Color$default(1.0f, 1.0f, 1.0f, 0.08f, null, 16, null) : ColorKt.Color$default(0.0f, 0.0f, 0.0f, 0.08f, null, 16, null), Dp.m4370constructorimpl((float) 0.66d), 0.0f, composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.dah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.O0(this.i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final List<RunningAdvancedPage> P0(int sportMode) {
        Iterator<T> it = H.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (((List) entry.getKey()).contains(Integer.valueOf(sportMode))) {
                return (List) entry.getValue();
            }
        }
        return I;
    }

    public final void Q0(int totalDistance) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.FIVE_KM_EVALUATION;
        if (this.indexList.contains(runningAdvancedPage)) {
            double d2 = totalDistance / 50.0d;
            final int i2 = d2 > 100.0d ? 100 : (int) d2;
            this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_five_km_evaluation_title, new Function2() { // from class: com.oplus.aiunit.vision.l9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.R0(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.m9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.S0((Composer) obj, ((Integer) obj2).intValue());
                }
            }, c.i, new Function0() { // from class: com.oplus.aiunit.vision.n9h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.T0(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    public final void S1(String deviceType, int fatReduceHr, int fatTime, long totalTime, boolean showNewBurnFat) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.NEW_FAT_REDUCE;
        if (this.indexList.contains(runningAdvancedPage)) {
            final int i2 = 0;
            if (!showNewBurnFat) {
                if (this.isDebugUiMode) {
                    i2 = this.debugUiFatTime;
                } else if (totalTime != 0 && fatReduceHr != 0 && v56.a.d(deviceType)) {
                    i2 = (int) ((fatTime * 100000) / totalTime);
                }
            }
            if (i2 > 0) {
                this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_fat_reduce_efficiency, new Function2() { // from class: com.oplus.aiunit.vision.v9h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.U1(i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.w9h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.W1(i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, l.i, new Function0() { // from class: com.oplus.aiunit.vision.x9h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.b0.X1(this.i, runningAdvancedPage);
                    }
                }));
            }
        }
    }

    public final void U0(String deviceType, final int trainingEffect, float aerobic) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.AEROBIC;
        if (this.indexList.contains(runningAdvancedPage)) {
            if (v56.a.b(deviceType)) {
                if (this.isDebugUiMode) {
                    trainingEffect = this.debugUiTrainingEffect;
                }
                final int iH = nv.a.h(trainingEffect);
                this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_exercise_evaluation_1, new Function2() { // from class: com.oplus.aiunit.vision.eah
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.V0(iH, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.fah
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.W0(trainingEffect, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new d(trainingEffect), new Function0() { // from class: com.oplus.aiunit.vision.gah
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.b0.X0(this.i, runningAdvancedPage);
                    }
                }));
                return;
            }
            final float f2 = ((int) (aerobic * 10)) / 10.0f;
            if (f2 > 5.0f) {
                f2 = 5.0f;
            }
            if (f2 > 0.0f) {
                this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_exercise_evaluation_1, new Function2() { // from class: com.oplus.aiunit.vision.hah
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.Y0(f2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.iah
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.Z0(f2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new e(f2), new Function0() { // from class: com.oplus.aiunit.vision.jah
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.b0.a1(this.i, runningAdvancedPage);
                    }
                }));
            }
        }
    }

    public final void Y1(String deviceType, final String paceStr) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.PACE_ANALYSIS;
        if (this.indexList.contains(runningAdvancedPage) && v56.a.d(deviceType) && paceStr != null && paceStr.length() != 0) {
            this.data.put(runningAdvancedPage, new Data(R$string.sports_pace, new Function2() { // from class: com.oplus.aiunit.vision.p9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.Z1(paceStr, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.q9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.d2((Composer) obj, ((Integer) obj2).intValue());
                }
            }, m.i, new Function0() { // from class: com.oplus.aiunit.vision.r9h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.h2(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    public final void b1(boolean supportFatBurning, int burnFatTime, long totalTime) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.BURN_FAT_EFFICIENCY;
        if (this.indexList.contains(runningAdvancedPage) && supportFatBurning && burnFatTime >= 0 && totalTime > 0) {
            final int i2 = (int) ((burnFatTime * 100000) / totalTime);
            this.data.put(runningAdvancedPage, new Data(R$string.sports_record_burn_fat_efficiency, new Function2() { // from class: com.oplus.aiunit.vision.sah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.c1(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.tah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.e1(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new f(i2), new Function0() { // from class: com.oplus.aiunit.vision.uah
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.f1(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    public final void i1(boolean supportFatBurning, final int totalCal) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.BURN_FAT_RATIO;
        if (this.indexList.contains(runningAdvancedPage) && supportFatBurning && totalCal > 0) {
            final int i2 = R$string.sports_advanced_burn_fat_consumption_consume_analysis;
            this.data.put(runningAdvancedPage, new Data(i2, new Function2() { // from class: com.oplus.aiunit.vision.lah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.j1(totalCal, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.mah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.k1((Composer) obj, ((Integer) obj2).intValue());
                }
            }, g.i, new Function0() { // from class: com.oplus.aiunit.vision.nah
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.n1(this.i, i2, runningAdvancedPage);
                }
            }));
        }
    }

    public final void i2(final float score) {
        long jColor;
        final int i2;
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.PHYSICAL_FITNESS;
        if (this.indexList.contains(runningAdvancedPage) && score > 0.0f) {
            double d2 = score;
            if (d2 >= 7.0d) {
                jColor = ColorKt.Color(4283143167L);
                i2 = R$string.sports_record_max_vo2_level_excellence;
            } else if (d2 >= 5.0d) {
                jColor = ColorKt.Color(4281256014L);
                i2 = R$string.sports_record_max_vo2_level_verygood;
            } else if (d2 >= 3.0d) {
                jColor = ColorKt.Color(4294949648L);
                i2 = R$string.sports_record_max_vo2_level_good;
            } else if (d2 >= 1.0d) {
                jColor = ColorKt.Color(4294804007L);
                i2 = R$string.sports_record_max_vo2_level_normal;
            } else {
                jColor = ColorKt.Color(4294925653L);
                i2 = R$string.sports_record_max_vo2_level_low2;
            }
            this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_physical_fitness, new Function2() { // from class: com.oplus.aiunit.vision.f9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.m2(score, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.g9h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.n2(i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new n(jColor), new Function0() { // from class: com.oplus.aiunit.vision.h9h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.o2(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        hnh hnhVarM = hnh.m("sport_debug_mode_sp");
        this.isDebugUiMode = hnhVarM.h("sport_debug_isOpen", false);
        this.debugUiTrainingEffect = hnhVarM.p("sport_debug_fitness", 0);
        this.debugUiFatTime = hnhVarM.p("sport_debug_fat", 0);
        this.debugUiVo2Max = hnhVarM.k("sport_debug_vo2", 1.0f);
        SportRecordViewModel mSportRecordViewModel = getMSportRecordViewModel();
        if (mSportRecordViewModel != null) {
            LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
            if (lifecycleOwner != null) {
                mSportRecordViewModel.P().observe(lifecycleOwner, new q(new Function1() { // from class: com.oplus.aiunit.vision.d9h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return com.heytap.sports.record.details.cards.b0.F2(this.i, (OneTimeSport) obj);
                    }
                }));
            }
        }
    }

    public final void o1(String deviceType, int age, boolean isMale, float vo2max, boolean isGomore) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.CARDIO_CAPACITY;
        if (!this.indexList.contains(runningAdvancedPage) || deviceType == null || deviceType.length() == 0) {
            return;
        }
        String[] PHONE_DEVICE = o56.j;
        Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
        if (ArraysKt.contains(PHONE_DEVICE, deviceType)) {
            return;
        }
        final float f2 = this.isDebugUiMode ? this.debugUiVo2Max : vo2max;
        final Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        cy2 cy2Var = cy2.a;
        List<Float> listF = cy2Var.f(isMale, age);
        intRef.element = ArraysKt.first(cy2Var.e());
        longRef.element = ((Color) CollectionsKt.first((List) cy2Var.c())).m2069unboximpl();
        int size = listF.size() - 2;
        while (true) {
            if (size <= 0) {
                break;
            }
            if (f2 > listF.get(size).floatValue()) {
                intRef.element = cy2Var.e()[size];
                longRef.element = cy2Var.c().get(size).m2069unboximpl();
                break;
            }
            size--;
        }
        if (isGomore) {
            this.detailPageParams.put("intent_key_gomore_vo2max", Float.valueOf(vo2max));
        }
        this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_cardio_capacity, new Function2() { // from class: com.oplus.aiunit.vision.abh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.b0.q1(f2, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.bbh
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.b0.r1(f2, intRef, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, new h(longRef), new Function0() { // from class: com.oplus.aiunit.vision.e9h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.record.details.cards.b0.s1(this.i, runningAdvancedPage);
            }
        }));
    }

    public final void p2(final int stamina) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.PHYSICAL_POWER;
        if (this.indexList.contains(runningAdvancedPage) && stamina > 0) {
            this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_physical_strength, new Function2() { // from class: com.oplus.aiunit.vision.xah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.r2(stamina, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.yah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.s2((Composer) obj, ((Integer) obj2).intValue());
                }
            }, o.i, new Function0() { // from class: com.oplus.aiunit.vision.zah
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.t2(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    public final void u1(OneTimeSport oneTimeSport) {
        int recoveryTime;
        Vo2MaxExtra vo2MaxExtra;
        Vo2MaxExtra vo2MaxExtra2;
        Integer fatMode;
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class);
        this.isFatMode = (runExtra == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1) ? false : true;
        this.indexList = P0(oneTimeSport.getSportMode());
        String clientDataId = oneTimeSport.getClientDataId();
        if (clientDataId != null) {
            this.detailPageParams.put("EXTRA_KEY_RECORD_SPORT", clientDataId);
        }
        String strP = yyk.p(sportMetaData != null ? sportMetaData.getAvgPace() : 0L);
        Intrinsics.checkNotNullExpressionValue(strP, "transformPace(...)");
        this.paceStr = strP;
        int totalDistance = sportMetaData != null ? sportMetaData.getTotalDistance() : 0;
        String deviceType = oneTimeSport.getDeviceType();
        int fatTime = runExtra != null ? runExtra.getFatTime() : 0;
        boolean z = (runExtra != null ? runExtra.getSupportFatBurning() : 0) == 1;
        int totalCal = runExtra != null ? runExtra.getTotalCal() : 0;
        int bestFatBurningDuration = runExtra != null ? runExtra.getBestFatBurningDuration() : -1;
        boolean z2 = z && bestFatBurningDuration >= 0;
        long totalTime = sportMetaData != null ? sportMetaData.getTotalTime() : 0L;
        int warnUpHrmUpper = runExtra != null ? runExtra.getWarnUpHrmUpper() : 0;
        int trainingEffect = runExtra != null ? runExtra.getTrainingEffect() : 0;
        float aerobicTE = (sportMetaData == null || (vo2MaxExtra2 = sportMetaData.getVo2MaxExtra()) == null) ? 0.0f : vo2MaxExtra2.getAerobicTE();
        if (CollectionsKt.listOf((Object[]) new String[]{"Watch", "WATCH2"}).contains(oneTimeSport.getDeviceType())) {
            f2b.o("RunningAdvancedCard", "using gRecoveryTime");
            recoveryTime = (runExtra != null ? runExtra.getRecoveryTime() : 0) / 60;
        } else {
            f2b.o("RunningAdvancedCard", "using oRecoveryTime");
            recoveryTime = (sportMetaData == null || (vo2MaxExtra = sportMetaData.getVo2MaxExtra()) == null) ? 0 : vo2MaxExtra.getRecoveryTime();
        }
        this.data.clear();
        Q0(totalDistance);
        i1(z, totalCal);
        b1(z, bestFatBurningDuration, totalTime);
        boolean z3 = z2;
        int i2 = fatTime;
        long j2 = totalTime;
        z1(deviceType, i2, j2, z3);
        S1(deviceType, warnUpHrmUpper, i2, j2, z3);
        U0(deviceType, trainingEffect, aerobicTE);
        o1(deviceType, 0, false, 0.0f, false);
        v2(recoveryTime);
        i2(0.0f);
        p2(runExtra != null ? runExtra.getStamina() : 0);
        L1(sportMetaData != null ? sportMetaData.getRecordGrade() : 0);
        Y1(deviceType, this.paceStr);
        int lactateHrm = runExtra != null ? runExtra.getLactateHrm() : 0;
        final String strValueOf = lactateHrm > 0 ? String.valueOf(lactateHrm) : "--";
        final String strP2 = yyk.p(runExtra != null ? runExtra.getLactatePace() : 0L);
        final int i3 = fwk.L() ? R$string.sports_record_advanced_card_run_lactate_thresholds_unit_mile : R$string.sports_record_advanced_card_run_lactate_thresholds_unit;
        D1(runExtra != null ? runExtra.getLactateDataCheck() : null, new Function2() { // from class: com.oplus.aiunit.vision.z9h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.b0.v1(i3, strValueOf, strP2, (Composer) obj, ((Integer) obj2).intValue());
            }
        });
        A2(oneTimeSport, sportMetaData);
    }

    public final void v2(final int recoveryTime) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.RECOVERY_TIME;
        if (this.indexList.contains(runningAdvancedPage) && recoveryTime > 0) {
            final int i2 = recoveryTime / 1440;
            int i3 = recoveryTime % 1440;
            final int i4 = i3 / 60;
            final int i5 = i3 % 60;
            final String strH = c3d.h(i2);
            final String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            final String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i5)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            this.data.put(runningAdvancedPage, new Data(R$string.sprots_record_recovery_time_title, new Function2() { // from class: com.oplus.aiunit.vision.pah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.w2(recoveryTime, str2, i5, str, i4, i2, strH, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.qah
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return com.heytap.sports.record.details.cards.b0.x2((Composer) obj, ((Integer) obj2).intValue());
                }
            }, p.i, new Function0() { // from class: com.oplus.aiunit.vision.rah
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.heytap.sports.record.details.cards.b0.z2(this.i, runningAdvancedPage);
                }
            }));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(649975092, true, new Function2() { // from class: com.oplus.aiunit.vision.o9h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.b0.t1(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void z1(String deviceType, int fatTime, long totalTime, boolean showNewBurnFat) {
        final RunningAdvancedPage runningAdvancedPage = RunningAdvancedPage.FAT_REDUCE;
        if (this.indexList.contains(runningAdvancedPage)) {
            final int i2 = 0;
            if (!showNewBurnFat) {
                if (this.isDebugUiMode) {
                    i2 = this.debugUiFatTime;
                } else if (!v56.a.d(deviceType) && totalTime != 0) {
                    i2 = (int) ((fatTime * 100000) / totalTime);
                }
            }
            if (i2 > 0) {
                this.data.put(runningAdvancedPage, new Data(R$string.sports_health_record_fat_reduce_efficiency2, new Function2() { // from class: com.oplus.aiunit.vision.y9h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.A1(i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, new Function2() { // from class: com.oplus.aiunit.vision.aah
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return com.heytap.sports.record.details.cards.b0.B1(i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, i.i, new Function0() { // from class: com.oplus.aiunit.vision.bah
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return com.heytap.sports.record.details.cards.b0.C1(this.i, runningAdvancedPage);
                    }
                }));
            }
        }
    }
}
