package com.heytap.sports.record.load.cards;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.format.DateUtils;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.camera.video.AudioStats;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.profileinstaller.ProfileVerifier;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.load.ExerciseLoadPage;
import com.heytap.sports.record.load.cards.ExerciseLoadChartCard;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wyk;
import com.oplus.aiunit.vision.y67;
import com.oplus.aiunit.vision.z45;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002JKB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJU\u0010\u0015\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u001f\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\n2\b\b\u0001\u0010!\u001a\u00020\u00042\b\b\u0001\u0010\"\u001a\u00020\u0004H\u0003¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b%\u0010&J+\u0010)\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0'H\u0003¢\u0006\u0004\b)\u0010*J\u001d\u0010.\u001a\u00020\n2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0003¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\u00020\n*\u000202H\u0016¢\u0006\u0004\b3\u00104R\u001c\u00109\u001a\n 6*\u0004\u0018\u000105058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020,0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00130:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010<R\u0016\u0010B\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010DR\u0016\u0010H\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006M²\u0006\u000e\u0010L\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/sports/record/load/cards/ExerciseLoadChartCard;", "Lcom/heytap/sports/record/load/cards/b;", "<init>", "()V", "", "atlMinDate", "ctlMinDate", "", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "value", "", "l0", "(IILjava/util/List;Landroidx/compose/runtime/Composer;I)V", "list", "", "minY", "maxY", "", "rangeTime", "", "isShowCtl", "d0", "(Ljava/util/List;IIFFJZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroid/content/Context;", "context", "", "atlMarkerFormat", "ctlMarkerFormat", "lineWidth", "pointRadios", "t0", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;FFZI)V", "text", "color", "Y", "(IILandroidx/compose/runtime/Composer;I)V", ExifInterface.LONGITUDE_WEST, "(ZLandroidx/compose/runtime/Composer;I)V", "Lkotlin/Function1;", "onClick", ExifInterface.GPS_DIRECTION_TRUE, "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "Lcom/heytap/sports/record/load/cards/ExerciseLoadChartCard$b;", "getMarkerData", "a0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "z", "()Z", "Landroidx/compose/ui/platform/ComposeView;", "x", "(Landroidx/compose/ui/platform/ComposeView;)V", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "u", "Ljava/time/format/DateTimeFormatter;", "dateFormat", "Landroidx/compose/runtime/MutableState;", "v", "Landroidx/compose/runtime/MutableState;", "w", "clickMarker", "isUserInteraction", "y", "Ljava/lang/String;", "dateChangedKey", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "recordJob", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "isPreview", "B", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "minDate", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadChartCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadChartCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadChartCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 12 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 15 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,911:1\n1225#2,6:912\n1225#2,6:955\n1225#2,6:968\n1225#2,6:975\n1225#2,6:981\n1225#2,6:987\n1225#2,6:993\n1225#2,6:999\n1225#2,6:1005\n1225#2,6:1015\n1225#2,6:1021\n1225#2,6:1137\n1225#2,6:1143\n1225#2,6:1190\n1225#2,6:1196\n1225#2,6:1250\n154#3:918\n154#3:919\n154#3:1011\n164#3:1012\n154#3:1013\n154#3:1027\n154#3:1028\n154#3:1029\n154#3:1030\n154#3:1031\n154#3:1032\n154#3:1042\n164#3:1046\n154#3:1047\n154#3:1123\n154#3:1124\n154#3:1135\n154#3:1136\n154#3:1149\n164#3:1256\n154#3:1257\n154#3:1258\n154#3:1259\n154#3:1260\n154#3:1261\n154#3:1262\n164#3:1284\n74#4,6:920\n80#4:954\n84#4:965\n73#4,7:1202\n80#4:1237\n84#4:1248\n78#5,11:926\n91#5:964\n78#5,11:1058\n78#5,11:1094\n91#5:1128\n91#5:1133\n78#5,11:1156\n91#5:1188\n78#5,11:1209\n91#5:1247\n456#6,8:937\n464#6,3:951\n467#6,3:961\n456#6,8:1069\n464#6,3:1083\n456#6,8:1105\n464#6,3:1119\n467#6,3:1125\n467#6,3:1130\n456#6,8:1167\n464#6,3:1181\n467#6,3:1185\n456#6,8:1220\n464#6,3:1234\n467#6,3:1244\n3737#7,6:945\n3737#7,6:1077\n3737#7,6:1113\n3737#7,6:1175\n3737#7,6:1228\n77#8:966\n77#8:974\n1#9:967\n51#10:1014\n238#11:1033\n262#11,8:1034\n270#11,3:1043\n215#11,8:1263\n262#11,8:1271\n270#11,3:1281\n63#12,10:1048\n73#12:1086\n77#12:1134\n86#13,7:1087\n93#13:1122\n97#13:1129\n68#14,6:1150\n74#14:1184\n78#14:1189\n774#15:1238\n865#15,2:1239\n774#15:1241\n865#15,2:1242\n1869#15,2:1279\n1869#15:1285\n1869#15,2:1286\n1870#15:1288\n1869#15:1289\n1869#15,2:1290\n1870#15:1292\n81#16:1249\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadChartCard.kt\ncom/heytap/sports/record/load/cards/ExerciseLoadChartCard\n*L\n143#1:912,6\n178#1:955,6\n253#1:968,6\n278#1:975,6\n279#1:981,6\n280#1:987,6\n281#1:993,6\n292#1:999,6\n293#1:1005,6\n312#1:1015,6\n332#1:1021,6\n765#1:1137,6\n766#1:1143,6\n783#1:1190,6\n838#1:1196,6\n107#1:1250,6\n146#1:918\n147#1:919\n306#1:1011\n309#1:1012\n311#1:1013\n624#1:1027\n633#1:1028\n634#1:1029\n639#1:1030\n642#1:1031\n649#1:1032\n690#1:1042\n721#1:1046\n722#1:1047\n729#1:1123\n732#1:1124\n745#1:1135\n748#1:1136\n768#1:1149\n334#1:1256\n335#1:1257\n336#1:1258\n337#1:1259\n338#1:1260\n339#1:1261\n340#1:1262\n407#1:1284\n144#1:920,6\n144#1:954\n144#1:965\n855#1:1202,7\n855#1:1237\n855#1:1248\n144#1:926,11\n144#1:964\n720#1:1058,11\n726#1:1094,11\n726#1:1128\n720#1:1133\n746#1:1156,11\n746#1:1188\n855#1:1209,11\n855#1:1247\n144#1:937,8\n144#1:951,3\n144#1:961,3\n720#1:1069,8\n720#1:1083,3\n726#1:1105,8\n726#1:1119,3\n726#1:1125,3\n720#1:1130,3\n746#1:1167,8\n746#1:1181,3\n746#1:1185,3\n855#1:1220,8\n855#1:1234,3\n855#1:1244,3\n144#1:945,6\n720#1:1077,6\n726#1:1113,6\n746#1:1175,6\n855#1:1228,6\n210#1:966\n277#1:974\n311#1:1014\n685#1:1033\n685#1:1034,8\n685#1:1043,3\n349#1:1263,8\n349#1:1271,8\n349#1:1281,3\n720#1:1048,10\n720#1:1086\n720#1:1134\n726#1:1087,7\n726#1:1122\n726#1:1129\n746#1:1150,6\n746#1:1184\n746#1:1189\n900#1:1238\n900#1:1239,2\n904#1:1241\n904#1:1242,2\n360#1:1279,2\n563#1:1285\n564#1:1286,2\n563#1:1288\n575#1:1289\n576#1:1290,2\n575#1:1292\n108#1:1249\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseLoadChartCard extends b {
    public static final int C = 8;

    @NotNull
    public static final MarkerData D = new MarkerData(0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0.0f, null, null, 48, null);
    public static final long E = ColorKt.Color(4287027230L);
    public static final long F = ColorKt.Color(4294932224L);

    /* renamed from: A, reason: from kotlin metadata */
    public boolean isPreview;

    /* renamed from: u, reason: from kotlin metadata */
    public final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd", Locale.CHINA);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isShowCtl;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final MutableState<MarkerData> clickMarker;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> isUserInteraction;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public String dateChangedKey;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Job recordJob;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function2<List<? extends List<? extends Offset>>, Color, Unit> {
        public final /* synthetic */ Path i;
        public final /* synthetic */ DrawScope j;
        public final /* synthetic */ float k;

        public c(Path path, DrawScope drawScope, float f) {
            this.i = path;
            this.j = drawScope;
            this.k = f;
        }

        public final void a(List<? extends List<Offset>> pathList, long j) {
            Intrinsics.checkNotNullParameter(pathList, "pathList");
            int size = pathList.size();
            for (int i = 0; i < size; i++) {
                this.i.reset();
                int size2 = pathList.get(i).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (this.i.isEmpty()) {
                        this.i.moveTo(Offset.m1818getXimpl(pathList.get(i).get(i2).getPackedValue()), Offset.m1819getYimpl(pathList.get(i).get(i2).getPackedValue()));
                    } else {
                        this.i.lineTo(Offset.m1818getXimpl(pathList.get(i).get(i2).getPackedValue()), Offset.m1819getYimpl(pathList.get(i).get(i2).getPackedValue()));
                    }
                }
                DrawScope.m2593drawPathLG529CI$default(this.j, this.i, j, 0.0f, new Stroke(this.k, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends List<? extends Offset>> list, Color color) {
            a(list, color.m2069unboximpl());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function2<List<? extends List<? extends Offset>>, Color, Unit> {
        public final /* synthetic */ DrawScope i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;

        public d(DrawScope drawScope, float f, float f2) {
            this.i = drawScope;
            this.j = f;
            this.k = f2;
        }

        public final void a(List<? extends List<Offset>> pathList, long j) {
            Intrinsics.checkNotNullParameter(pathList, "pathList");
            int size = pathList.size();
            for (int i = 0; i < size; i++) {
                int size2 = pathList.get(i).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    DrawScope.m2584drawCircleVaOC9Bg$default(this.i, Color.INSTANCE.m2096getWhite0d7_KjU(), this.j, OffsetKt.Offset(Offset.m1818getXimpl(pathList.get(i).get(i2).getPackedValue()), Offset.m1819getYimpl(pathList.get(i).get(i2).getPackedValue())), 0.0f, null, null, 0, 120, null);
                    DrawScope.m2584drawCircleVaOC9Bg$default(this.i, j, this.k, OffsetKt.Offset(Offset.m1818getXimpl(pathList.get(i).get(i2).getPackedValue()), Offset.m1819getYimpl(pathList.get(i).get(i2).getPackedValue())), 0.0f, null, null, 0, 120, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends List<? extends Offset>> list, Color color) {
            a(list, color.m2069unboximpl());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExerciseLoadPage.values().length];
            try {
                iArr[ExerciseLoadPage.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExerciseLoadPage.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExerciseLoadPage.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ExerciseLoadChartCard() {
        Boolean bool = Boolean.FALSE;
        this.isShowCtl = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.clickMarker = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(D, null, 2, null);
        this.isUserInteraction = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.dateChangedKey = "";
    }

    public static final Unit U(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    public static final Unit V(ExerciseLoadChartCard exerciseLoadChartCard, boolean z, Function1 function1, int i, Composer composer, int i2) {
        exerciseLoadChartCard.T(z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit X(ExerciseLoadChartCard exerciseLoadChartCard, boolean z, int i, Composer composer, int i2) {
        exerciseLoadChartCard.W(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit Z(ExerciseLoadChartCard exerciseLoadChartCard, int i, int i2, int i3, Composer composer, int i4) {
        exerciseLoadChartCard.Y(i, i2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit b0(ExerciseLoadChartCard exerciseLoadChartCard, Function0 function0, int i, Composer composer, int i2) {
        exerciseLoadChartCard.a0(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit c0(ExerciseLoadChartCard exerciseLoadChartCard, Function0 function0, int i, Composer composer, int i2) {
        exerciseLoadChartCard.a0(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit e0(List list, ExerciseLoadChartCard exerciseLoadChartCard, float f) {
        if (list.isEmpty() || f + 20.0f < ((MarkerData) CollectionsKt.first(list)).getX() || f - 20.0f > ((MarkerData) CollectionsKt.last(list)).getX()) {
            exerciseLoadChartCard.isUserInteraction.setValue(Boolean.TRUE);
            exerciseLoadChartCard.clickMarker.setValue(D);
        } else {
            int size = list.size();
            int i = -1;
            float f2 = Float.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                float fAbs = Math.abs(f - ((MarkerData) list.get(i2)).getX());
                if (fAbs < f2) {
                    i = i2;
                    f2 = fAbs;
                }
            }
            exerciseLoadChartCard.isUserInteraction.setValue(Boolean.TRUE);
            MutableState<MarkerData> mutableState = exerciseLoadChartCard.clickMarker;
            MarkerData markerData = (MarkerData) CollectionsKt.getOrNull(list, i);
            if (markerData == null) {
                markerData = D;
            }
            mutableState.setValue(markerData);
        }
        return Unit.INSTANCE;
    }

    public static final MarkerData f0(ExerciseLoadChartCard exerciseLoadChartCard) {
        return exerciseLoadChartCard.clickMarker.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x04c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit g0(float f, List list, final long j, int i, ExerciseLoadChartCard exerciseLoadChartCard, Map map, DateTimeFormatter dateTimeFormatter, final float f2, final float f3, List list2, List list3, int i2, int i3, MutableState mutableState, long j2, boolean z, Context context, String str, String str2, final DrawScope Canvas) {
        float width;
        float left;
        float f4;
        int i4;
        List list4 = list;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        final float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(f);
        final float fMo305toPx0680j_42 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 0.33d));
        float f5 = 3;
        final float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5));
        float fMo305toPx0680j_44 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(4));
        float fMo305toPx0680j_45 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f5));
        float f6 = 2;
        float fMo305toPx0680j_46 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f6));
        float fMo305toPx0680j_47 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(21));
        final float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(30));
        final float fM1884getHeightimpl = (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - fMo305toPx0680j_4) - fMo305toPx0680j_47;
        float size = fM1887getWidthimpl / list4.size();
        int size2 = list4.size();
        ArrayList<Rect> arrayList = new ArrayList(size2);
        int i5 = 0;
        while (i5 < size2) {
            float f7 = f6;
            float f8 = i5 * size;
            int i6 = i5 + 1;
            arrayList.add(new Rect(f8, fMo305toPx0680j_4, i6 * size, fMo305toPx0680j_4 + fM1884getHeightimpl));
            size2 = size2;
            f6 = f7;
            f5 = f5;
            i5 = i6;
        }
        float f9 = f6;
        float f10 = f5;
        float f11 = fMo305toPx0680j_4 + fM1884getHeightimpl;
        float fM1887getWidthimpl2 = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc());
        int iM2048getIntersectrtfAjoo = ClipOp.INSTANCE.m2048getIntersectrtfAjoo();
        DrawContext drawContext = Canvas.getDrawContext();
        long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo2530clipRectN_I0leg(-fMo305toPx0680j_42, fMo305toPx0680j_4, fM1887getWidthimpl2, f11, iM2048getIntersectrtfAjoo);
        Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.a57
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExerciseLoadChartCard.h0(Canvas, j, fMo305toPx0680j_43, fMo305toPx0680j_42, (Offset) obj, (Offset) obj2);
            }
        };
        for (Rect rect : arrayList) {
            function2.invoke(Offset.m1807boximpl(rect.m1853getTopLeftF1C5BW0()), Offset.m1807boximpl(rect.m1846getBottomLeftF1C5BW0()));
        }
        function2.invoke(Offset.m1807boximpl(((Rect) CollectionsKt.last((List) arrayList)).m1854getTopRightF1C5BW0()), Offset.m1807boximpl(((Rect) CollectionsKt.last((List) arrayList)).m1847getBottomRightF1C5BW0()));
        Unit unit = Unit.INSTANCE;
        drawContext.getCanvas().restore();
        drawContext.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.b57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExerciseLoadChartCard.i0(Canvas, j, fM1887getWidthimpl, fMo305toPx0680j_42, ((Float) obj).floatValue());
            }
        };
        function1.invoke(Float.valueOf(fMo305toPx0680j_4));
        function1.invoke(Float.valueOf(fMo305toPx0680j_4 + (fM1884getHeightimpl / f9)));
        function1.invoke(Float.valueOf(f11));
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(ColorKt.m2113toArgb8_81llA(j));
        android.graphics.Rect rect2 = new android.graphics.Rect();
        textPaint.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(10)));
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        int i7 = 0;
        for (int size3 = list4.size(); i7 < size3; size3 = i4) {
            if (i7 == 0 || (i7 + 1) % i == 0) {
                String str3 = exerciseLoadChartCard.getPage() == ExerciseLoadPage.WEEK ? (String) map.get(z45.t(((Number) list4.get(i7)).longValue()).getDayOfWeek()) : z45.u(((Number) list4.get(i7)).longValue()).format(dateTimeFormatter);
                if (str3 == null) {
                    str3 = "--";
                }
                textPaint.getTextBounds(str3, 0, str3.length(), rect2);
                i4 = size3;
                AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(str3, (((Rect) arrayList.get(i7)).getLeft() + (Size.m1887getWidthimpl(((Rect) arrayList.get(i7)).m1851getSizeNHjbRc()) / 2.0f)) - (rect2.width() / 2.0f), (Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - (fMo305toPx0680j_47 / 2.0f)) + (rect2.height() / 2.0f), textPaint);
            } else {
                i4 = size3;
            }
            i7++;
        }
        textPaint.setTextSize(Canvas.mo304toPxR2X_6o(TextUnitKt.getSp(8)));
        textPaint.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
        float fMo305toPx0680j_48 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl((float) 2.35d));
        String strValueOf = String.valueOf((int) (f2 / 100));
        textPaint.getTextBounds(strValueOf, 0, strValueOf.length(), rect2);
        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(strValueOf, (Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - rect2.width()) - fMo305toPx0680j_48, rect2.height() + fMo305toPx0680j_4 + fMo305toPx0680j_48, textPaint);
        String strValueOf2 = String.valueOf((int) f3);
        textPaint.getTextBounds(strValueOf2, 0, strValueOf2.length(), rect2);
        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawText(strValueOf2, (Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) - rect2.width()) - fMo305toPx0680j_48, f11 - fMo305toPx0680j_48, textPaint);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        list2.clear();
        Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.c57
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(ExerciseLoadChartCard.j0(fMo305toPx0680j_4, fM1884getHeightimpl, f2, f3, ((Double) obj).doubleValue()));
            }
        };
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        int size4 = list3.size();
        float f12 = size * f10;
        int i8 = 0;
        while (i8 < size4) {
            float f13 = f12;
            LocalDate localDate = LocalDate.parse(String.valueOf(((ExerciseLoad) list3.get(i8)).getDate()), exerciseLoadChartCard.dateFormat);
            if (localDate != null) {
                long jX = z45.x(localDate);
                Rect rect3 = null;
                if (exerciseLoadChartCard.getPage() == ExerciseLoadPage.YEAR) {
                    long jN = z45.n(z45.o(z45.t(jX)));
                    int size5 = list4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size5) {
                            break;
                        }
                        if (jN == ((Number) list4.get(i9)).longValue()) {
                            rect3 = (Rect) arrayList.get(i9);
                            break;
                        }
                        i9++;
                    }
                    if (rect3 != null) {
                        int dayOfMonth = z45.t(jX).getDayOfMonth();
                        float width2 = rect3.getWidth() / z45.g(z45.t(jX)).getDayOfMonth();
                        float f14 = (dayOfMonth - 0.5f) * width2;
                        float left2 = rect3.getLeft() + f14;
                        Intrinsics.checkNotNullExpressionValue(z45.t(jX).plusMonths(-1L), "plusMonths(...)");
                        width = (dayOfMonth <= 3 ? ((rect3.getWidth() / z45.g(r9).getDayOfMonth()) * ((3 - dayOfMonth) + 0.5f)) + f14 : width2 * 3.0f) * 0.99f;
                        left = left2;
                        MarkerData markerData = new MarkerData(((ExerciseLoad) list3.get(i8)).getDate(), ((ExerciseLoad) list3.get(i8)).getAcuteFatigueLoad(), ((ExerciseLoad) list3.get(i8)).getChronicTrainingLoad(), left, null, null, 48, null);
                        f4 = left;
                        f13 = width;
                        if (((ExerciseLoad) list3.get(i8)).getDate() >= i2 && ((ExerciseLoad) list3.get(i8)).getReasonableRangeLow() != AudioStats.AUDIO_AMPLITUDE_NONE && ((ExerciseLoad) list3.get(i8)).getReasonableRangeHigh() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                            arrayList2.add(Offset.m1807boximpl(OffsetKt.Offset(f4, ((Number) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getReasonableRangeLow()))).floatValue())));
                            arrayList3.add(Offset.m1807boximpl(OffsetKt.Offset(f4, ((Number) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getReasonableRangeHigh()))).floatValue())));
                        }
                        if (((ExerciseLoad) list3.get(i8)).getDate() < i3 && ((ExerciseLoad) list3.get(i8)).getAcuteFatigueLoad() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                            if (!arrayList6.isEmpty() && f4 - Offset.m1818getXimpl(((Offset) CollectionsKt.last((List) arrayList6)).getPackedValue()) >= f13) {
                                arrayList4.add(arrayList6);
                                arrayList6 = new ArrayList();
                            }
                            list2.add(markerData);
                            markerData.g((Float) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getAcuteFatigueLoad())));
                            Float y1 = markerData.getY1();
                            Intrinsics.checkNotNull(y1);
                            arrayList6.add(Offset.m1807boximpl(OffsetKt.Offset(f4, y1.floatValue())));
                        }
                        if (((ExerciseLoad) list3.get(i8)).getDate() < i2 && ((ExerciseLoad) list3.get(i8)).getChronicTrainingLoad() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                            if (!arrayList7.isEmpty() && f4 - Offset.m1818getXimpl(((Offset) CollectionsKt.last((List) arrayList7)).getPackedValue()) >= f13) {
                                arrayList5.add(arrayList7);
                                arrayList7 = new ArrayList();
                            }
                            markerData.h((Float) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getChronicTrainingLoad())));
                            Float y2 = markerData.getY2();
                            Intrinsics.checkNotNull(y2);
                            arrayList7.add(Offset.m1807boximpl(OffsetKt.Offset(f4, y2.floatValue())));
                        }
                    }
                } else {
                    int size6 = list4.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size6) {
                            break;
                        }
                        if (jX == ((Number) list4.get(i10)).longValue()) {
                            rect3 = (Rect) arrayList.get(i10);
                            break;
                        }
                        i10++;
                    }
                    if (rect3 != null) {
                        width = f13;
                        left = rect3.getLeft() + (size / 2.0f);
                        MarkerData markerData2 = new MarkerData(((ExerciseLoad) list3.get(i8)).getDate(), ((ExerciseLoad) list3.get(i8)).getAcuteFatigueLoad(), ((ExerciseLoad) list3.get(i8)).getChronicTrainingLoad(), left, null, null, 48, null);
                        f4 = left;
                        f13 = width;
                        if (((ExerciseLoad) list3.get(i8)).getDate() >= i2) {
                            arrayList2.add(Offset.m1807boximpl(OffsetKt.Offset(f4, ((Number) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getReasonableRangeLow()))).floatValue())));
                            arrayList3.add(Offset.m1807boximpl(OffsetKt.Offset(f4, ((Number) function12.invoke(Double.valueOf(((ExerciseLoad) list3.get(i8)).getReasonableRangeHigh()))).floatValue())));
                        }
                        if (((ExerciseLoad) list3.get(i8)).getDate() < i3) {
                            if (((ExerciseLoad) list3.get(i8)).getDate() < i2) {
                            }
                        }
                    }
                }
            }
            i8++;
            f12 = f13;
            list4 = list;
        }
        if (!arrayList6.isEmpty()) {
            arrayList4.add(arrayList6);
        }
        if (!arrayList7.isEmpty()) {
            arrayList5.add(arrayList7);
        }
        if (((Boolean) mutableState.getValue()).booleanValue() && !list2.isEmpty()) {
            if (Intrinsics.areEqual(exerciseLoadChartCard.clickMarker.getValue(), D)) {
                MutableState<Boolean> mutableState2 = exerciseLoadChartCard.isUserInteraction;
                Boolean bool = Boolean.FALSE;
                mutableState2.setValue(bool);
                exerciseLoadChartCard.clickMarker.setValue(CollectionsKt.last(list2));
                mutableState.setValue(bool);
            }
        }
        Path Path = AndroidPath_androidKt.Path();
        int size7 = arrayList2.size();
        for (int i11 = 0; i11 < size7; i11++) {
            if (Path.isEmpty()) {
                Path.moveTo(Offset.m1818getXimpl(((Offset) arrayList2.get(i11)).getPackedValue()), Offset.m1819getYimpl(((Offset) arrayList2.get(i11)).getPackedValue()));
            } else {
                Path.lineTo(Offset.m1818getXimpl(((Offset) arrayList2.get(i11)).getPackedValue()), Offset.m1819getYimpl(((Offset) arrayList2.get(i11)).getPackedValue()));
            }
        }
        for (int size8 = arrayList3.size() - 1; -1 < size8; size8--) {
            Path.lineTo(Offset.m1818getXimpl(((Offset) arrayList3.get(size8)).getPackedValue()), Offset.m1819getYimpl(((Offset) arrayList3.get(size8)).getPackedValue()));
        }
        Path.close();
        DrawScope drawScope = Canvas;
        DrawScope.m2593drawPathLG529CI$default(drawScope, Path, j2, 0.0f, null, null, 0, 60, null);
        c cVar = new c(Path, drawScope, fMo305toPx0680j_46);
        d dVar = new d(drawScope, fMo305toPx0680j_44, fMo305toPx0680j_45);
        long j3 = E;
        cVar.invoke(arrayList4, Color.m2049boximpl(j3));
        if (exerciseLoadChartCard.getPage() == ExerciseLoadPage.YEAR) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) it.next()).iterator();
                while (it2.hasNext()) {
                    DrawScope.m2584drawCircleVaOC9Bg$default(drawScope, E, fMo305toPx0680j_46 / f9, ((Offset) it2.next()).getPackedValue(), 0.0f, null, null, 0, 120, null);
                    drawScope = Canvas;
                }
                drawScope = Canvas;
            }
        } else {
            dVar.invoke(arrayList4, Color.m2049boximpl(j3));
        }
        if (z) {
            long j4 = F;
            cVar.invoke(arrayList5, Color.m2049boximpl(j4));
            if (exerciseLoadChartCard.getPage() == ExerciseLoadPage.YEAR) {
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = ((List) it3.next()).iterator();
                    while (it4.hasNext()) {
                        DrawScope.m2584drawCircleVaOC9Bg$default(Canvas, F, fMo305toPx0680j_46 / f9, ((Offset) it4.next()).getPackedValue(), 0.0f, null, null, 0, 120, null);
                    }
                }
            } else {
                dVar.invoke(arrayList5, Color.m2049boximpl(j4));
            }
        }
        exerciseLoadChartCard.t0(Canvas, context, str, str2, fMo305toPx0680j_46, fMo305toPx0680j_44, z, i2);
        return Unit.INSTANCE;
    }

    public static final Unit h0(DrawScope drawScope, long j, float f, float f2, Offset offset, Offset offset2) {
        DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j, Offset.m1823plusMKHz9U(offset.getPackedValue(), OffsetKt.Offset(0.0f, -f)), Offset.m1823plusMKHz9U(offset2.getPackedValue(), OffsetKt.Offset(0.0f, f)), f2, 0, PathEffect.INSTANCE.dashPathEffect(new float[]{f, f}, f), 0.0f, null, 0, 464, null);
        return Unit.INSTANCE;
    }

    public static final Unit i0(DrawScope drawScope, long j, float f, float f2, float f3) {
        DrawScope.m2589drawLineNGM6Ib0$default(drawScope, j, OffsetKt.Offset(0.0f, f3), OffsetKt.Offset(f, f3), f2, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    public static final float j0(float f, float f2, float f3, float f4, double d2) {
        return (float) (f + (f2 * (1.0d - (d2 / (f3 - f4)))));
    }

    public static final Unit k0(ExerciseLoadChartCard exerciseLoadChartCard, List list, int i, int i2, float f, float f2, long j, boolean z, int i3, int i4, Composer composer, int i5) {
        exerciseLoadChartCard.d0(list, i, i2, f, f2, j, z, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    public static final Unit m0(ExerciseLoadChartCard exerciseLoadChartCard, int i, int i2, List list, int i3, Composer composer, int i4) {
        exerciseLoadChartCard.l0(i, i2, list, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit n0(ExerciseLoadChartCard exerciseLoadChartCard, boolean z) {
        exerciseLoadChartCard.isShowCtl.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static final Rect u0(MarkerData markerData, float f, long j, float f2) {
        return RectKt.m1858Recttz77jQw(OffsetKt.Offset(markerData.getX() - f, f2 - f), j);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w0(ExerciseLoadChartCard exerciseLoadChartCard, Composer composer, int i) throws NumberFormatException {
        LocalDate localDateNow;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(811582574, i, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.initCompose.<anonymous> (ExerciseLoadChartCard.kt:106)");
            }
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = exerciseLoadChartCard.w().G();
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Long lX0 = x0(LiveDataAdapterKt.observeAsState(exerciseLoadChartCard.w().H(), 0L, composer, 48));
            if (lX0 == null || (localDateNow = z45.t(lX0.longValue())) == null) {
                localDateNow = LocalDate.now();
            }
            LocalDate localDatePlusDays = localDateNow.plusDays(7L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            String str = z45.u(z45.n(localDatePlusDays)).format(exerciseLoadChartCard.dateFormat);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i2 = Integer.parseInt(str);
            LocalDate localDatePlusDays2 = localDateNow.plusDays(28L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
            String str2 = z45.u(z45.n(localDatePlusDays2)).format(exerciseLoadChartCard.dateFormat);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            int i3 = Integer.parseInt(str2);
            List list = (List) mutableState.getValue();
            ExerciseLoad exerciseLoad = (ExerciseLoad) CollectionsKt.firstOrNull(list);
            Integer numValueOf = exerciseLoad != null ? Integer.valueOf(exerciseLoad.getDate()) : null;
            ExerciseLoad exerciseLoad2 = (ExerciseLoad) CollectionsKt.lastOrNull(list);
            Integer numValueOf2 = exerciseLoad2 != null ? Integer.valueOf(exerciseLoad2.getDate()) : null;
            StringBuilder sb = new StringBuilder();
            sb.append(numValueOf);
            sb.append(numValueOf2);
            String string = sb.toString();
            if (!Intrinsics.areEqual(exerciseLoadChartCard.dateChangedKey, string)) {
                exerciseLoadChartCard.isUserInteraction.setValue(Boolean.FALSE);
                exerciseLoadChartCard.clickMarker.setValue(D);
                exerciseLoadChartCard.dateChangedKey = string;
            }
            exerciseLoadChartCard.l0(i2, i3, (List) mutableState.getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Long x0(State<Long> state) {
        return state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void T(final boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-129670871);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-129670871, i2, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.CtlButton (ExerciseLoadChartCard.kt:742)");
            }
            long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_indicator_bt, composerStartRestartGroup, 0);
            float fM4370constructorimpl = Dp.m4370constructorimpl(1);
            float f = 12;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl(f), 0.0f, 0.0f, 13, null);
            Modifier modifierM201backgroundbw27NRU = z ? BackgroundKt.m201backgroundbw27NRU(modifierM558paddingqDBjuR0$default, jColorResource, RoundedCornerShapeKt.RoundedCornerShape(50)) : BorderKt.m213borderxT4_qwU(modifierM558paddingqDBjuR0$default, fM4370constructorimpl, jColorResource, RoundedCornerShapeKt.RoundedCornerShape(50));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.h57
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExerciseLoadChartCard.U(function1, z);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), Dp.m4370constructorimpl(13), Dp.m4370constructorimpl(4), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(5));
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            Y(R$string.sports_exercise_load_chart_ctl_bt, z ? R$color.sports_exercise_load_chart_indicator_ctl_bt_selected : R$color.sports_exercise_load_chart_indicator_ctl_bt_unselected, composerStartRestartGroup, i2 & 896);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.i57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseLoadChartCard.V(this.i, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void W(final boolean z, Composer composer, final int i) {
        int i2;
        int i3 = 48;
        Composer composerStartRestartGroup = composer.startRestartGroup(2029617780);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029617780, i2, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.Indicator (ExerciseLoadChartCard.kt:708)");
            }
            List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$string.sports_exercise_load_chart_atl_recommend_indicator), Integer.valueOf(R$string.sports_exercise_load_chart_atl_indicator), Integer.valueOf(R$string.sports_exercise_load_chart_ctl_indicator)});
            int i4 = 0;
            List listListOf2 = CollectionsKt.listOf((Object[]) new Color[]{Color.m2049boximpl(ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_atl_recommend_color, composerStartRestartGroup, 0)), Color.m2049boximpl(E), Color.m2049boximpl(F)});
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m4370constructorimpl((float) 13.15d), 0.0f, 0.0f, 13, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM463spacedBy0680j_4 = arrangement.m463spacedBy0680j_4(Dp.m4370constructorimpl(16));
            composerStartRestartGroup.startReplaceableGroup(1098475987);
            MeasurePolicy measurePolicyRowMeasurementHelper = FlowLayoutKt.rowMeasurementHelper(horizontalOrVerticalM463spacedBy0680j_4, arrangement.getTop(), Integer.MAX_VALUE, composerStartRestartGroup, 6);
            int i5 = -1323940314;
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
            int size = listListOf.size();
            if (!z) {
                size--;
            }
            composerStartRestartGroup.startReplaceGroup(-1750970167);
            int i6 = 0;
            while (i6 < size) {
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                composerStartRestartGroup.startReplaceableGroup(693286680);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, i3);
                composerStartRestartGroup.startReplaceableGroup(i5);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i4);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
                int i7 = i4;
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(companion2);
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
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i7));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                i4 = i7;
                BoxKt.Box(BackgroundKt.m201backgroundbw27NRU(SizeKt.m603size3ABfNKs(companion2, Dp.m4370constructorimpl(8)), ((Color) listListOf2.get(i6)).m2069unboximpl(), RoundedCornerShapeKt.getCircleShape()), composerStartRestartGroup, i4);
                BoxKt.Box(SizeKt.m608width3ABfNKs(companion2, Dp.m4370constructorimpl(4)), composerStartRestartGroup, 6);
                Y(((Number) listListOf.get(i6)).intValue(), R$color.sports_exercise_load_chart_indicator_ctl_bt_unselected, composerStartRestartGroup, (i2 << 3) & 896);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                i6++;
                i3 = 48;
                i5 = -1323940314;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.g57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseLoadChartCard.X(this.i, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Y(@StringRes final int i, @ColorRes final int i2, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(430479965);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(430479965, i4, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.IndicatorText (ExerciseLoadChartCard.kt:696)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1514Text4IGK_g(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i4 & 14), (Modifier) null, ColorResources_androidKt.colorResource(i2, composerStartRestartGroup, (i4 >> 3) & 14), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.INSTANCE.getW400(), wyk.e(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 199680, 0, 130962);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.z47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseLoadChartCard.Z(this.i, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Composable
    public final void a0(final Function0<MarkerData> function0, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-845561612);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-845561612, i2, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.LoadSportRecord (ExerciseLoadChartCard.kt:778)");
            }
            if (this.isPreview) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.x47
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExerciseLoadChartCard.b0(this.i, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            MarkerData markerDataInvoke = function0.invoke();
            f2b.o("ExerciseLoadChartCard", getPage() + " loadSportRecords markerData:" + markerDataInvoke);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(markerDataInvoke);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new ExerciseLoadChartCard$LoadSportRecord$2$1(this, markerDataInvoke, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(markerDataInvoke, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.y47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseLoadChartCard.c0(this.i, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    @SuppressLint({"ReturnFromAwaitPointerEventScope", "NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(final List<ExerciseLoad> list, final int i, final int i2, float f, float f2, long j, boolean z, Composer composer, final int i3, final int i4) {
        float f3;
        int i5;
        float f4;
        long jCurrentTimeMillis;
        int i6;
        boolean z2;
        float f5;
        long j2;
        float f6;
        final boolean z3;
        int i7;
        float f7;
        final ArrayList arrayList;
        int i8;
        final DateTimeFormatter dateTimeFormatter;
        final ArrayList arrayList2;
        boolean zChangedInstance;
        Object objRememberedValue;
        Object objRememberedValue2;
        Composer.Companion companion;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        boolean zChangedInstance3;
        Context context;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object objRememberedValue4;
        final MutableState mutableState;
        boolean zChangedInstance4;
        Object objRememberedValue5;
        final Map mapMapOf;
        final float fM4370constructorimpl;
        boolean zChangedInstance5;
        Object objRememberedValue6;
        Modifier modifierPointerInput;
        final Context context2;
        boolean zChangedInstance6;
        Object objRememberedValue7;
        Modifier modifier;
        final float f8;
        final float f9;
        Composer composer2;
        final float f10;
        final float f11;
        final boolean z4;
        final long j3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1343119129);
        int i9 = (i3 & 6) == 0 ? (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i9 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i9 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        int i10 = i4 & 8;
        if (i10 != 0) {
            i9 |= ConfigPackage.FRAME_SIZE_4;
        } else {
            if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
                f3 = f;
                i9 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
            }
            i5 = i4 & 16;
            if (i5 != 0) {
                if ((i3 & 24576) == 0) {
                    f4 = f2;
                    i9 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
                }
                if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    jCurrentTimeMillis = j;
                    i9 |= ((i4 & 32) == 0 && composerStartRestartGroup.changed(jCurrentTimeMillis)) ? 131072 : 65536;
                } else {
                    jCurrentTimeMillis = j;
                }
                i6 = i4 & 64;
                if (i6 != 0) {
                    i9 |= 1572864;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i3 & 1572864) == 0) {
                        i9 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
                    }
                }
                if ((i3 & 12582912) == 0) {
                    i9 |= composerStartRestartGroup.changedInstance(this) ? 8388608 : 4194304;
                }
                if ((i9 & 4793491) == 4793490 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    composer2 = composerStartRestartGroup;
                    f10 = f4;
                    j3 = jCurrentTimeMillis;
                    f11 = f3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i10 != 0) {
                            f3 = 0.0f;
                        }
                        if (i5 != 0) {
                            f4 = 10000.0f;
                        }
                        if ((i4 & 32) != 0) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            i9 &= -458753;
                        }
                        if (i6 == 0) {
                            f5 = f4;
                            j2 = jCurrentTimeMillis;
                            f6 = f3;
                            z3 = false;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1343119129, i9, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.MyChart (ExerciseLoadChartCard.kt:208)");
                        }
                        Context context3 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                        i7 = e.$EnumSwitchMapping$0[getPage().ordinal()];
                        if (i7 == 1) {
                            f7 = f5;
                            Pair<Long, Long> pairB = y67.b(j2);
                            ArrayList arrayList3 = new ArrayList(7);
                            for (int i11 = 0; i11 < 7; i11++) {
                                arrayList3.add(Long.valueOf(pairB.getFirst().longValue() + (i11 * 86400000)));
                            }
                            Unit unit = Unit.INSTANCE;
                            arrayList = arrayList3;
                            i8 = 1;
                            dateTimeFormatter = null;
                        } else if (i7 == 2) {
                            Pair<Long, Long> pairA = y67.a(j2);
                            DateTimeFormatter dateTimeFormatterWithLocale = DateTimeFormatter.ofPattern("d").withLocale(Locale.getDefault());
                            int dayOfMonth = z45.t(pairA.getSecond().longValue()).getDayOfMonth();
                            ArrayList arrayList4 = new ArrayList(dayOfMonth);
                            int i12 = 0;
                            while (i12 < dayOfMonth) {
                                arrayList4.add(Long.valueOf(pairA.getFirst().longValue() + (i12 * 86400000)));
                                i12++;
                                f5 = f5;
                            }
                            f7 = f5;
                            Unit unit2 = Unit.INSTANCE;
                            dateTimeFormatter = dateTimeFormatterWithLocale;
                            i8 = 5;
                            arrayList = arrayList4;
                        } else {
                            if (i7 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Pair<Long, Long> pairC = y67.c(j2);
                            DateTimeFormatter dateTimeFormatterWithLocale2 = DateTimeFormatter.ofPattern("M").withLocale(Locale.getDefault());
                            ArrayList arrayList5 = new ArrayList(12);
                            int i13 = 0;
                            for (int i14 = 12; i13 < i14; i14 = 12) {
                                LocalDate localDatePlusMonths = z45.t(pairC.getFirst().longValue()).plusMonths(i13);
                                Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
                                arrayList5.add(Long.valueOf(z45.n(localDatePlusMonths)));
                                i13++;
                                dateTimeFormatterWithLocale2 = dateTimeFormatterWithLocale2;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            dateTimeFormatter = dateTimeFormatterWithLocale2;
                            f7 = f5;
                            arrayList = arrayList5;
                            i8 = 1;
                        }
                        float f12 = f6;
                        final long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_base, composerStartRestartGroup, 0);
                        final long jColorResource2 = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_atl_recommend_color, composerStartRestartGroup, 0);
                        arrayList2 = new ArrayList();
                        final String strStringResource = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_atl, composerStartRestartGroup, 0);
                        final String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_ctl, composerStartRestartGroup, 0);
                        zChangedInstance = composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(this);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.j57
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExerciseLoadChartCard.e0(arrayList2, this, ((Float) obj).floatValue());
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function1 = (Function1) objRememberedValue;
                        HapticFeedback hapticFeedback = (HapticFeedback) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalHapticFeedback());
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue2 == companion.getEmpty()) {
                            composerStartRestartGroup.updateRememberedValue(this.clickMarker);
                        }
                        if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                            composerStartRestartGroup.updateRememberedValue(this.isUserInteraction);
                        }
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.k57
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExerciseLoadChartCard.f0(this.i);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        a0((Function0) objRememberedValue3, composerStartRestartGroup, (i9 >> 18) & 112);
                        MarkerData value = this.clickMarker.getValue();
                        zChangedInstance3 = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(hapticFeedback);
                        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3) {
                            context = context3;
                            if (objRememberedValue8 != companion.getEmpty()) {
                                snapshotMutationPolicy = null;
                            }
                            EffectsKt.LaunchedEffect(value, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == companion.getEmpty()) {
                                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            mutableState = (MutableState) objRememberedValue4;
                            zChangedInstance4 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(this);
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue5 == companion.getEmpty()) {
                                objRememberedValue5 = new ExerciseLoadChartCard$MyChart$8$1(mutableState, list, this, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, i9 & 14);
                            mapMapOf = MapsKt.mapOf(TuplesKt.to(DayOfWeek.MONDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_monday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.TUESDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_tuesday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.WEDNESDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_wednesday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.THURSDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_thursday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.FRIDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_friday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.SATURDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_saturday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.SUNDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_sunday, composerStartRestartGroup, 0)));
                            fM4370constructorimpl = Dp.m4370constructorimpl(52);
                            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl((float) 0.33d), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), Dp.m4370constructorimpl(Dp.m4370constructorimpl(132) + fM4370constructorimpl));
                            zChangedInstance5 = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(function1);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance5 || objRememberedValue6 == companion.getEmpty()) {
                                objRememberedValue6 = new ExerciseLoadChartCard$MyChart$9$1(this, function1, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM589height3ABfNKs, (Object) (-1463065936), (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6);
                            context2 = context;
                            zChangedInstance6 = composerStartRestartGroup.changedInstance(arrayList) | composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changed(i8) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(mapMapOf) | composerStartRestartGroup.changedInstance(dateTimeFormatter) | ((57344 & i9) != 16384) | ((i9 & 7168) != 2048) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(list) | ((i9 & 896) != 256) | ((i9 & 112) != 32) | composerStartRestartGroup.changed(jColorResource2) | ((i9 & 3670016) != 1048576) | composerStartRestartGroup.changedInstance(context2) | composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(strStringResource2);
                            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance6 || objRememberedValue7 == companion.getEmpty()) {
                                modifier = modifierPointerInput;
                                final int i15 = i8;
                                f8 = f7;
                                f9 = f12;
                                objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.l57
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ExerciseLoadChartCard.g0(fM4370constructorimpl, arrayList, jColorResource, i15, this, mapMapOf, dateTimeFormatter, f8, f9, arrayList2, list, i2, i, mutableState, jColorResource2, z3, context2, strStringResource, strStringResource2, (DrawScope) obj);
                                    }
                                };
                                composer2 = composerStartRestartGroup;
                                composer2.updateRememberedValue(objRememberedValue7);
                            } else {
                                f8 = f7;
                                modifier = modifierPointerInput;
                                f9 = f12;
                                composer2 = composerStartRestartGroup;
                            }
                            CanvasKt.Canvas(modifier, (Function1) objRememberedValue7, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f10 = f8;
                            f11 = f9;
                            z4 = z3;
                            j3 = j2;
                        } else {
                            context = context3;
                        }
                        snapshotMutationPolicy = null;
                        objRememberedValue8 = new ExerciseLoadChartCard$MyChart$7$1(this, hapticFeedback, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        EffectsKt.LaunchedEffect(value, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == companion.getEmpty()) {
                        }
                        mutableState = (MutableState) objRememberedValue4;
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(this);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance4) {
                            objRememberedValue5 = new ExerciseLoadChartCard$MyChart$8$1(mutableState, list, this, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            EffectsKt.LaunchedEffect(list, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composerStartRestartGroup, i9 & 14);
                            mapMapOf = MapsKt.mapOf(TuplesKt.to(DayOfWeek.MONDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_monday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.TUESDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_tuesday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.WEDNESDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_wednesday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.THURSDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_thursday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.FRIDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_friday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.SATURDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_saturday, composerStartRestartGroup, 0)), TuplesKt.to(DayOfWeek.SUNDAY, StringResources_androidKt.stringResource(com.heytap.health.base.R$string.lib_base_date_sunday, composerStartRestartGroup, 0)));
                            fM4370constructorimpl = Dp.m4370constructorimpl(52);
                            Modifier modifierM589height3ABfNKs2 = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m4370constructorimpl((float) 0.33d), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), Dp.m4370constructorimpl(Dp.m4370constructorimpl(132) + fM4370constructorimpl));
                            zChangedInstance5 = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(function1);
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance5) {
                                objRememberedValue6 = new ExerciseLoadChartCard$MyChart$9$1(this, function1, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM589height3ABfNKs2, (Object) (-1463065936), (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6);
                                context2 = context;
                                zChangedInstance6 = composerStartRestartGroup.changedInstance(arrayList) | composerStartRestartGroup.changed(jColorResource) | composerStartRestartGroup.changed(i8) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(mapMapOf) | composerStartRestartGroup.changedInstance(dateTimeFormatter) | ((57344 & i9) != 16384) | ((i9 & 7168) != 2048) | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(list) | ((i9 & 896) != 256) | ((i9 & 112) != 32) | composerStartRestartGroup.changed(jColorResource2) | ((i9 & 3670016) != 1048576) | composerStartRestartGroup.changedInstance(context2) | composerStartRestartGroup.changed(strStringResource) | composerStartRestartGroup.changed(strStringResource2);
                                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                                if (zChangedInstance6) {
                                    modifier = modifierPointerInput;
                                    final int i152 = i8;
                                    f8 = f7;
                                    f9 = f12;
                                    objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.l57
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ExerciseLoadChartCard.g0(fM4370constructorimpl, arrayList, jColorResource, i152, this, mapMapOf, dateTimeFormatter, f8, f9, arrayList2, list, i2, i, mutableState, jColorResource2, z3, context2, strStringResource, strStringResource2, (DrawScope) obj);
                                        }
                                    };
                                    composer2 = composerStartRestartGroup;
                                    composer2.updateRememberedValue(objRememberedValue7);
                                    CanvasKt.Canvas(modifier, (Function1) objRememberedValue7, composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                    }
                                    f10 = f8;
                                    f11 = f9;
                                    z4 = z3;
                                    j3 = j2;
                                }
                            }
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i4 & 32) != 0) {
                            i9 &= -458753;
                        }
                    }
                    z3 = z2;
                    f5 = f4;
                    j2 = jCurrentTimeMillis;
                    f6 = f3;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Context context32 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    i7 = e.$EnumSwitchMapping$0[getPage().ordinal()];
                    if (i7 == 1) {
                    }
                    float f122 = f6;
                    final long jColorResource3 = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_base, composerStartRestartGroup, 0);
                    final long jColorResource22 = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_atl_recommend_color, composerStartRestartGroup, 0);
                    arrayList2 = new ArrayList();
                    final String strStringResource3 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_atl, composerStartRestartGroup, 0);
                    final String strStringResource22 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_ctl, composerStartRestartGroup, 0);
                    zChangedInstance = composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(this);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.j57
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ExerciseLoadChartCard.e0(arrayList2, this, ((Float) obj).floatValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        Function1 function12 = (Function1) objRememberedValue;
                        HapticFeedback hapticFeedback2 = (HapticFeedback) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalHapticFeedback());
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.INSTANCE;
                        if (objRememberedValue2 == companion.getEmpty()) {
                        }
                        if (composerStartRestartGroup.rememberedValue() == companion.getEmpty()) {
                        }
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.k57
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExerciseLoadChartCard.f0(this.i);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            a0((Function0) objRememberedValue3, composerStartRestartGroup, (i9 >> 18) & 112);
                            MarkerData value2 = this.clickMarker.getValue();
                            zChangedInstance3 = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changedInstance(hapticFeedback2);
                            Object objRememberedValue82 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance3) {
                            }
                            snapshotMutationPolicy = null;
                            objRememberedValue82 = new ExerciseLoadChartCard$MyChart$7$1(this, hapticFeedback2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue82);
                            EffectsKt.LaunchedEffect(value2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue82, composerStartRestartGroup, 0);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == companion.getEmpty()) {
                            }
                            mutableState = (MutableState) objRememberedValue4;
                            zChangedInstance4 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(this);
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance4) {
                            }
                        }
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.m57
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExerciseLoadChartCard.k0(this.i, list, i, i2, f11, f10, j3, z4, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i9 |= 24576;
            f4 = f2;
            if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            i6 = i4 & 64;
            if (i6 != 0) {
            }
            if ((i3 & 12582912) == 0) {
            }
            if ((i9 & 4793491) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if ((i4 & 32) != 0) {
                    }
                    if (i6 == 0) {
                        z3 = z2;
                        f5 = f4;
                        j2 = jCurrentTimeMillis;
                        f6 = f3;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Context context322 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    i7 = e.$EnumSwitchMapping$0[getPage().ordinal()];
                    if (i7 == 1) {
                    }
                    float f1222 = f6;
                    final long jColorResource32 = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_base, composerStartRestartGroup, 0);
                    final long jColorResource222 = ColorResources_androidKt.colorResource(R$color.sports_exercise_load_chart_atl_recommend_color, composerStartRestartGroup, 0);
                    arrayList2 = new ArrayList();
                    final String strStringResource32 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_atl, composerStartRestartGroup, 0);
                    final String strStringResource222 = StringResources_androidKt.stringResource(R$string.sports_exercise_load_chart_marker_ctl, composerStartRestartGroup, 0);
                    zChangedInstance = composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(this);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                    }
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        f3 = f;
        i5 = i4 & 16;
        if (i5 != 0) {
        }
        f4 = f2;
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        i6 = i4 & 64;
        if (i6 != 0) {
        }
        if ((i3 & 12582912) == 0) {
        }
        if ((i9 & 4793491) == 4793490) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void l0(final int i, final int i2, final List<ExerciseLoad> list, Composer composer, final int i3) {
        int i4;
        float f;
        long jX;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1005097612);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i3 & ConfigPackage.FRAME_SIZE_4) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i5 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1005097612, i5, -1, "com.heytap.sports.record.load.cards.ExerciseLoadChartCard.MyContent (ExerciseLoadChartCard.kt:141)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.isShowCtl);
            }
            float f2 = 24;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(PaddingKt.m556paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m4370constructorimpl(f2), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(f2), 7, null), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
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
            if (list.isEmpty()) {
                jX = System.currentTimeMillis();
                f = 10000.0f;
            } else {
                Iterator<T> it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                ExerciseLoad exerciseLoad = (ExerciseLoad) it.next();
                double dCoerceAtLeast = exerciseLoad.getDate() >= i2 ? RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(exerciseLoad.getAcuteFatigueLoad(), exerciseLoad.getChronicTrainingLoad()), exerciseLoad.getReasonableRangeHigh()) : exerciseLoad.getDate() >= i ? exerciseLoad.getAcuteFatigueLoad() : AudioStats.AUDIO_AMPLITUDE_NONE;
                while (it.hasNext()) {
                    ExerciseLoad exerciseLoad2 = (ExerciseLoad) it.next();
                    dCoerceAtLeast = Math.max(dCoerceAtLeast, exerciseLoad2.getDate() >= i2 ? RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(exerciseLoad2.getAcuteFatigueLoad(), exerciseLoad2.getChronicTrainingLoad()), exerciseLoad2.getReasonableRangeHigh()) : exerciseLoad2.getDate() >= i ? exerciseLoad2.getAcuteFatigueLoad() : AudioStats.AUDIO_AMPLITUDE_NONE);
                }
                f = (((int) (dCoerceAtLeast / 1000)) * 1000) + 1000.0f;
                LocalDate localDate = LocalDate.parse(String.valueOf(((ExerciseLoad) CollectionsKt.first((List) list)).getDate()), this.dateFormat);
                jX = localDate != null ? z45.x(localDate) : 0L;
            }
            int i6 = i5 >> 6;
            int i7 = i5 << 3;
            d0(list, i, i2, 0.0f, f, jX, this.isShowCtl.getValue().booleanValue(), composerStartRestartGroup, ((i5 << 12) & 29360128) | (i6 & 14) | (i7 & 112) | (i7 & 896), 8);
            W(this.isShowCtl.getValue().booleanValue(), composerStartRestartGroup, i6 & 112);
            if (list.isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(1178435416);
            } else {
                composerStartRestartGroup.startReplaceGroup(453890937);
                boolean zBooleanValue = this.isShowCtl.getValue().booleanValue();
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.e57
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExerciseLoadChartCard.n0(this.i, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                T(zBooleanValue, (Function1) objRememberedValue, composerStartRestartGroup, (i5 >> 3) & 896);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.f57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExerciseLoadChartCard.m0(this.i, i, i2, list, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void t0(DrawScope drawScope, Context context, String str, String str2, float f, float f2, boolean z, int i) {
        String str3;
        String str4;
        TextPaint textPaint;
        float fMax;
        Float y2;
        final MarkerData value = this.clickMarker.getValue();
        if (Intrinsics.areEqual(value, D)) {
            return;
        }
        if (value.getY1() != null || (value.getY2() != null && z)) {
            LocalDate localDate = LocalDate.parse(String.valueOf(value.getDate()), this.dateFormat);
            String str5 = null;
            String dateTime = localDate != null ? DateUtils.formatDateTime(context, z45.x(localDate), 4) : null;
            if (value.getAtl() == AudioStats.AUDIO_AMPLITUDE_NONE) {
                str3 = null;
            } else {
                str3 = String.format(str, Arrays.copyOf(new Object[]{String.valueOf((int) (value.getAtl() / 100))}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            }
            if (z && value.getDate() >= i && value.getCtl() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                str5 = String.format(str2, Arrays.copyOf(new Object[]{String.valueOf((int) (value.getCtl() / 100))}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            }
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorKt.Color(3657433087L));
            int iM2113toArgb8_81llA2 = ColorKt.m2113toArgb8_81llA(ColorKt.Color(4294967295L));
            TextPaint textPaint2 = new TextPaint();
            textPaint2.setAntiAlias(true);
            textPaint2.setTextSize(drawScope.mo304toPxR2X_6o(TextUnitKt.getSp(12)));
            textPaint2.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
            float f3 = 2;
            float fMo305toPx0680j_4 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f3));
            android.graphics.Rect rect = new android.graphics.Rect();
            android.graphics.Rect rect2 = new android.graphics.Rect();
            android.graphics.Rect rect3 = new android.graphics.Rect();
            if (dateTime != null) {
                textPaint2.getTextBounds(dateTime, 0, dateTime.length(), rect);
            }
            if (str3 != null) {
                textPaint2.getTextBounds(str3, 0, str3.length(), rect2);
            }
            if (str5 != null) {
                textPaint2.getTextBounds(str5, 0, str5.length(), rect3);
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(rect.width(), rect2.width()), rect3.width());
            float fMo305toPx0680j_42 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(14));
            float fMo305toPx0680j_43 = drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(6));
            long jSize = androidx.compose.ui.geometry.SizeKt.Size((fMo305toPx0680j_42 * f3) + iCoerceAtLeast, (fMo305toPx0680j_43 * f3) + rect.height() + rect2.height() + rect3.height() + fMo305toPx0680j_4 + drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f3)));
            long jOffset = OffsetKt.Offset(RangesKt.coerceAtLeast(value.getX() - (Size.m1887getWidthimpl(jSize) - drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(15))), 0.0f), 0.0f);
            float f4 = 10;
            String str6 = dateTime;
            String str7 = str5;
            String str8 = str3;
            DrawScope.m2599drawRoundRectuAw5IA$default(drawScope, ColorKt.Color(4280756007L), jOffset, jSize, CornerRadiusKt.CornerRadius(drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f4)), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(f4))), null, 0.0f, null, 0, 240, null);
            float fM1818getXimpl = Offset.m1818getXimpl(jOffset) + fMo305toPx0680j_42;
            float fM1819getYimpl = Offset.m1819getYimpl(jOffset) + fMo305toPx0680j_43;
            if (str6 != null) {
                textPaint = textPaint2;
                textPaint.setColor(iM2113toArgb8_81llA);
                fM1819getYimpl += rect.height();
                str4 = str6;
                AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText(str4, fM1818getXimpl, fM1819getYimpl, textPaint);
            } else {
                str4 = str6;
                textPaint = textPaint2;
            }
            textPaint.setColor(iM2113toArgb8_81llA2);
            if (str8 != null) {
                fM1819getYimpl += (str4 != null ? fMo305toPx0680j_4 : 0.0f) + rect2.height();
                AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText(str8, fM1818getXimpl, fM1819getYimpl, textPaint);
            }
            if (str7 != null) {
                if (str8 != null) {
                    fMo305toPx0680j_4 = 0.0f;
                }
                AndroidCanvas_androidKt.getNativeCanvas(drawScope.getDrawContext().getCanvas()).drawText(str7, fM1818getXimpl, fM1819getYimpl + fMo305toPx0680j_4 + rect3.height(), textPaint);
            }
            Path Path = AndroidPath_androidKt.Path();
            final float f5 = getPage() == ExerciseLoadPage.YEAR ? f : f2;
            float f6 = f5 * f3;
            final long jSize2 = androidx.compose.ui.geometry.SizeKt.Size(f6, f6);
            Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.d57
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ExerciseLoadChartCard.u0(value, f5, jSize2, ((Float) obj).floatValue());
                }
            };
            Float y1 = value.getY1();
            if (y1 != null) {
                float fFloatValue = y1.floatValue();
                Path.addOval((Rect) function1.invoke(Float.valueOf(fFloatValue)));
                fMax = Math.max(0.0f, fFloatValue);
            } else {
                fMax = 0.0f;
            }
            if (z && (y2 = value.getY2()) != null) {
                float fFloatValue2 = y2.floatValue();
                Path.addOval((Rect) function1.invoke(Float.valueOf(fFloatValue2)));
                fMax = Math.max(fMax, fFloatValue2);
            }
            Path.addRect(RectKt.m1858Recttz77jQw(jOffset, jSize));
            int iM2047getDifferencertfAjoo = ClipOp.INSTANCE.m2047getDifferencertfAjoo();
            DrawContext drawContext = drawScope.getDrawContext();
            long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.getTransform().mo2529clipPathmtrdDE(Path, iM2047getDifferencertfAjoo);
            DrawScope.m2589drawLineNGM6Ib0$default(drawScope, Color.INSTANCE.m2085getBlack0d7_KjU(), OffsetKt.Offset(value.getX(), 0.0f), OffsetKt.Offset(value.getX(), fMax), drawScope.mo305toPx0680j_4(Dp.m4370constructorimpl(1)), 0, null, 0.0f, null, 0, 496, null);
            drawContext.getCanvas().restore();
            drawContext.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
        }
    }

    @Override // com.heytap.sports.record.load.cards.b
    public void x(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        f2b.o("ExerciseLoadChartCard", getPage() + " initCompose");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(811582574, true, new Function2() { // from class: com.oplus.aiunit.vision.w47
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ExerciseLoadChartCard.w0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // com.heytap.sports.record.load.cards.b
    public boolean z() {
        return true;
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b$\u0010!\"\u0004\b%\u0010#¨\u0006&"}, d2 = {"Lcom/heytap/sports/record/load/cards/ExerciseLoadChartCard$b;", "", "", "date", "", "atl", "ctl", "", "x", "y1", "y2", "<init>", "(IDDFLjava/lang/Float;Ljava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "D", "()D", "d", UserInfo.SEX_FEMALE, "()F", "e", "Ljava/lang/Float;", "()Ljava/lang/Float;", "g", "(Ljava/lang/Float;)V", "f", CmcdData.STREAMING_FORMAT_HLS, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.load.cards.ExerciseLoadChartCard$b, reason: from toString */
    public static final /* data */ class MarkerData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int date;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final double atl;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final double ctl;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float x;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public Float y1;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public Float y2;

        public MarkerData(int i, double d, double d2, float f, @Nullable Float f2, @Nullable Float f3) {
            this.date = i;
            this.atl = d;
            this.ctl = d2;
            this.x = f;
            this.y1 = f2;
            this.y2 = f3;
        }

        /* renamed from: a, reason: from getter */
        public final double getAtl() {
            return this.atl;
        }

        /* renamed from: b, reason: from getter */
        public final double getCtl() {
            return this.ctl;
        }

        /* renamed from: c, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        /* renamed from: d, reason: from getter */
        public final float getX() {
            return this.x;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Float getY1() {
            return this.y1;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MarkerData)) {
                return false;
            }
            MarkerData markerData = (MarkerData) other;
            return this.date == markerData.date && Double.compare(this.atl, markerData.atl) == 0 && Double.compare(this.ctl, markerData.ctl) == 0 && Float.compare(this.x, markerData.x) == 0 && Intrinsics.areEqual((Object) this.y1, (Object) markerData.y1) && Intrinsics.areEqual((Object) this.y2, (Object) markerData.y2);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final Float getY2() {
            return this.y2;
        }

        public final void g(@Nullable Float f) {
            this.y1 = f;
        }

        public final void h(@Nullable Float f) {
            this.y2 = f;
        }

        public int hashCode() {
            int iHashCode = ((((((Integer.hashCode(this.date) * 31) + Double.hashCode(this.atl)) * 31) + Double.hashCode(this.ctl)) * 31) + Float.hashCode(this.x)) * 31;
            Float f = this.y1;
            int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
            Float f2 = this.y2;
            return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MarkerData(date=" + this.date + ", atl=" + this.atl + ", ctl=" + this.ctl + ", x=" + this.x + ", y1=" + this.y1 + ", y2=" + this.y2 + ")";
        }

        public /* synthetic */ MarkerData(int i, double d, double d2, float f, Float f2, Float f3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, d, d2, f, (i2 & 16) != 0 ? null : f2, (i2 & 32) != 0 ? null : f3);
        }
    }
}
