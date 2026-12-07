package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Dp;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u0017H\u0082Hø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0014\u001aa\u0010\u001d\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f26\u0010 \u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0!H\u0080@ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aY\u0010)\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001226\u0010*\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0!H\u0086@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a!\u0010-\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b.\u0010\u0014\u001aK\u0010/\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u00012\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020&0!H\u0080Hø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aY\u00104\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001226\u0010*\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0!H\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u0010,\u001a!\u00106\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b7\u0010\u0014\u001aa\u00108\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f26\u0010*\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0!H\u0080@ø\u0001\u0000¢\u0006\u0004\b9\u0010(\u001aY\u0010:\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u001226\u0010*\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020&0!H\u0086@ø\u0001\u0000¢\u0006\u0004\b;\u0010,\u001a\u0080\u0001\u0010<\u001a\u00020&*\u00020=2\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020&0\u00172\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020&0@2\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@26\u0010B\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020&0!H\u0086@¢\u0006\u0002\u0010D\u001a\u0080\u0001\u0010E\u001a\u00020&*\u00020=2\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020&0\u00172\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020&0@2\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@26\u0010B\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020&0!H\u0086@¢\u0006\u0002\u0010D\u001a\u0080\u0001\u0010F\u001a\u00020&*\u00020=2\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020&0\u00172\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020&0@2\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@26\u0010G\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020&0!H\u0086@¢\u0006\u0002\u0010D\u001a\u0080\u0001\u0010H\u001a\u00020&*\u00020=2\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020&0\u00172\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020&0@2\u000e\b\u0002\u0010A\u001a\b\u0012\u0004\u0012\u00020&0@26\u0010I\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\r¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020&0!H\u0086@¢\u0006\u0002\u0010D\u001a3\u0010J\u001a\u00020\u0018*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020&0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\bK\u0010\u001a\u001a]\u0010J\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020&0\u00172\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u0017H\u0080Hø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a3\u0010O\u001a\u00020\u0018*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020&0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\bP\u0010\u001a\u001a\u001e\u0010Q\u001a\u00020\u0018*\u00020R2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\bS\u0010T\u001a\u001e\u0010U\u001a\u00020\r*\u00020V2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000ø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a\f\u0010Y\u001a\u00020\u0001*\u00020ZH\u0000\u001a3\u0010[\u001a\u00020\u0018*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020&0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b\\\u0010\u001a\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n\"\u0010\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006]"}, d2 = {"BidirectionalPointerDirectionConfig", "Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "getBidirectionalPointerDirectionConfig", "()Landroidx/compose/foundation/gestures/PointerDirectionConfig;", "HorizontalPointerDirectionConfig", "getHorizontalPointerDirectionConfig", "VerticalPointerDirectionConfig", "getVerticalPointerDirectionConfig", "defaultTouchSlop", "Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "mouseSlop", "mouseToTouchSlopRatio", "", "awaitDragOrCancellation", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "awaitDragOrCancellation-rnUCldI", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDragOrUp", "hasDragged", "Lkotlin/Function1;", "", "awaitDragOrUp-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitHorizontalDragOrCancellation", "awaitHorizontalDragOrCancellation-rnUCldI", "awaitHorizontalPointerSlopOrCancellation", "pointerType", "Landroidx/compose/ui/input/pointer/PointerType;", "onPointerSlopReached", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "change", "overSlop", "", "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitHorizontalTouchSlopOrCancellation", "onTouchSlopReached", "awaitHorizontalTouchSlopOrCancellation-jO51t88", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLongPressOrCancellation", "awaitLongPressOrCancellation-rnUCldI", "awaitPointerSlopOrCancellation", "pointerDirectionConfig", "Landroidx/compose/ui/geometry/Offset;", "awaitPointerSlopOrCancellation-pn7EDYM", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILandroidx/compose/foundation/gestures/PointerDirectionConfig;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitTouchSlopOrCancellation", "awaitTouchSlopOrCancellation-jO51t88", "awaitVerticalDragOrCancellation", "awaitVerticalDragOrCancellation-rnUCldI", "awaitVerticalPointerSlopOrCancellation", "awaitVerticalPointerSlopOrCancellation-gDDlDlE", "awaitVerticalTouchSlopOrCancellation", "awaitVerticalTouchSlopOrCancellation-jO51t88", "detectDragGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDragStart", "onDragEnd", "Lkotlin/Function0;", "onDragCancel", "onDrag", "dragAmount", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDragGesturesAfterLongPress", "detectHorizontalDragGestures", "onHorizontalDrag", "detectVerticalDragGestures", "onVerticalDrag", "drag", "drag-jO51t88", "motionConsumed", "drag-VnAYq1g", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "horizontalDrag", "horizontalDrag-jO51t88", "isPointerUp", "Landroidx/compose/ui/input/pointer/PointerEvent;", "isPointerUp-DmW0f2w", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "pointerSlop", "Landroidx/compose/ui/platform/ViewConfiguration;", "pointerSlop-E8SPZFQ", "(Landroidx/compose/ui/platform/ViewConfiguration;I)F", "toPointerDirectionConfig", "Landroidx/compose/foundation/gestures/Orientation;", "verticalDrag", "verticalDrag-jO51t88", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,875:1\n659#1,10:876\n669#1,4:895\n673#1,38:906\n613#1,4:944\n617#1,2:957\n619#1,8:966\n659#1,10:974\n669#1,4:993\n673#1,38:1004\n659#1,10:1042\n669#1,4:1061\n673#1,38:1072\n579#1,6:1110\n613#1,4:1116\n617#1,2:1129\n619#1,8:1138\n586#1,10:1146\n613#1,4:1156\n617#1,2:1169\n619#1,8:1178\n659#1,10:1186\n669#1,4:1205\n673#1,38:1216\n659#1,10:1254\n669#1,4:1273\n673#1,38:1284\n579#1,6:1322\n613#1,4:1328\n617#1,2:1341\n619#1,8:1350\n586#1,10:1358\n613#1,4:1368\n617#1,2:1381\n619#1,8:1390\n613#1,4:1398\n617#1,2:1411\n619#1,8:1420\n613#1,4:1428\n617#1,2:1441\n619#1,8:1450\n116#2,2:886\n33#2,6:888\n118#2:894\n33#2,6:899\n118#2:905\n116#2,2:948\n33#2,6:950\n118#2:956\n33#2,6:959\n118#2:965\n116#2,2:984\n33#2,6:986\n118#2:992\n33#2,6:997\n118#2:1003\n116#2,2:1052\n33#2,6:1054\n118#2:1060\n33#2,6:1065\n118#2:1071\n116#2,2:1120\n33#2,6:1122\n118#2:1128\n33#2,6:1131\n118#2:1137\n116#2,2:1160\n33#2,6:1162\n118#2:1168\n33#2,6:1171\n118#2:1177\n116#2,2:1196\n33#2,6:1198\n118#2:1204\n33#2,6:1209\n118#2:1215\n116#2,2:1264\n33#2,6:1266\n118#2:1272\n33#2,6:1277\n118#2:1283\n116#2,2:1332\n33#2,6:1334\n118#2:1340\n33#2,6:1343\n118#2:1349\n116#2,2:1372\n33#2,6:1374\n118#2:1380\n33#2,6:1383\n118#2:1389\n116#2,2:1402\n33#2,6:1404\n118#2:1410\n33#2,6:1413\n118#2:1419\n116#2,2:1432\n33#2,6:1434\n118#2:1440\n33#2,6:1443\n118#2:1449\n116#2,2:1458\n33#2,6:1460\n118#2:1466\n116#2,2:1467\n33#2,6:1469\n118#2:1475\n116#2,2:1476\n33#2,6:1478\n118#2:1484\n116#2,2:1485\n33#2,6:1487\n118#2:1493\n116#2,2:1494\n33#2,6:1496\n118#2:1502\n116#2,2:1503\n33#2,6:1505\n118#2:1511\n116#2,2:1512\n33#2,6:1514\n118#2:1520\n116#2,2:1521\n33#2,6:1523\n118#2:1529\n164#3:1530\n154#3:1531\n81#4:1532\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n*L\n78#1:876,10\n78#1:895,4\n78#1:906,38\n142#1:944,4\n142#1:957,2\n142#1:966,8\n287#1:974,10\n287#1:993,4\n287#1:1004,38\n298#1:1042,10\n298#1:1061,4\n298#1:1072,38\n324#1:1110,6\n324#1:1116,4\n324#1:1129,2\n324#1:1138,8\n324#1:1146,10\n354#1:1156,4\n354#1:1169,2\n354#1:1178,8\n438#1:1186,10\n438#1:1205,4\n438#1:1216,38\n449#1:1254,10\n449#1:1273,4\n449#1:1284,38\n472#1:1322,6\n472#1:1328,4\n472#1:1341,2\n472#1:1350,8\n472#1:1358,10\n502#1:1368,4\n502#1:1381,2\n502#1:1390,8\n584#1:1398,4\n584#1:1411,2\n584#1:1420,8\n584#1:1428,4\n584#1:1441,2\n584#1:1450,8\n78#1:886,2\n78#1:888,6\n78#1:894\n78#1:899,6\n78#1:905\n142#1:948,2\n142#1:950,6\n142#1:956\n142#1:959,6\n142#1:965\n287#1:984,2\n287#1:986,6\n287#1:992\n287#1:997,6\n287#1:1003\n298#1:1052,2\n298#1:1054,6\n298#1:1060\n298#1:1065,6\n298#1:1071\n324#1:1120,2\n324#1:1122,6\n324#1:1128\n324#1:1131,6\n324#1:1137\n354#1:1160,2\n354#1:1162,6\n354#1:1168\n354#1:1171,6\n354#1:1177\n438#1:1196,2\n438#1:1198,6\n438#1:1204\n438#1:1209,6\n438#1:1215\n449#1:1264,2\n449#1:1266,6\n449#1:1272\n449#1:1277,6\n449#1:1283\n472#1:1332,2\n472#1:1334,6\n472#1:1340\n472#1:1343,6\n472#1:1349\n502#1:1372,2\n502#1:1374,6\n502#1:1380\n502#1:1383,6\n502#1:1389\n584#1:1402,2\n584#1:1404,6\n584#1:1410\n584#1:1413,6\n584#1:1419\n584#1:1432,2\n584#1:1434,6\n584#1:1440\n584#1:1443,6\n584#1:1449\n616#1:1458,2\n616#1:1460,6\n616#1:1466\n618#1:1467,2\n618#1:1469,6\n618#1:1475\n668#1:1476,2\n668#1:1478,6\n668#1:1484\n672#1:1485,2\n672#1:1487,6\n672#1:1493\n668#1:1494,2\n668#1:1496,6\n668#1:1502\n672#1:1503,2\n672#1:1505,6\n672#1:1511\n802#1:1512,2\n802#1:1514,6\n802#1:1520\n855#1:1521,2\n855#1:1523,6\n855#1:1529\n861#1:1530\n862#1:1531\n863#1:1532\n*E\n"})
/* loaded from: classes.dex */
public final class DragGestureDetectorKt {
    private static final float defaultTouchSlop;
    private static final float mouseSlop;
    private static final float mouseToTouchSlopRatio;

    @NotNull
    private static final PointerDirectionConfig HorizontalPointerDirectionConfig = new PointerDirectionConfig() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$HorizontalPointerDirectionConfig$1
        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculateDeltaChange-k-4lQ0M */
        public float mo345calculateDeltaChangek4lQ0M(long offset) {
            return Math.abs(Offset.m1818getXimpl(offset));
        }

        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculatePostSlopOffset-8S9VItk */
        public long mo346calculatePostSlopOffset8S9VItk(long totalPositionChange, float touchSlop) {
            return OffsetKt.Offset(Offset.m1818getXimpl(totalPositionChange) - (Math.signum(Offset.m1818getXimpl(totalPositionChange)) * touchSlop), Offset.m1819getYimpl(totalPositionChange));
        }
    };

    @NotNull
    private static final PointerDirectionConfig VerticalPointerDirectionConfig = new PointerDirectionConfig() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$VerticalPointerDirectionConfig$1
        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculateDeltaChange-k-4lQ0M */
        public float mo345calculateDeltaChangek4lQ0M(long offset) {
            return Math.abs(Offset.m1819getYimpl(offset));
        }

        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculatePostSlopOffset-8S9VItk */
        public long mo346calculatePostSlopOffset8S9VItk(long totalPositionChange, float touchSlop) {
            return OffsetKt.Offset(Offset.m1818getXimpl(totalPositionChange), Offset.m1819getYimpl(totalPositionChange) - (Math.signum(Offset.m1819getYimpl(totalPositionChange)) * touchSlop));
        }
    };

    @NotNull
    private static final PointerDirectionConfig BidirectionalPointerDirectionConfig = new PointerDirectionConfig() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$BidirectionalPointerDirectionConfig$1
        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculateDeltaChange-k-4lQ0M, reason: not valid java name */
        public float mo345calculateDeltaChangek4lQ0M(long offset) {
            return Offset.m1816getDistanceimpl(offset);
        }

        @Override // androidx.compose.foundation.gestures.PointerDirectionConfig
        /* renamed from: calculatePostSlopOffset-8S9VItk, reason: not valid java name */
        public long mo346calculatePostSlopOffset8S9VItk(long totalPositionChange, float touchSlop) {
            return Offset.m1822minusMKHz9U(totalPositionChange, Offset.m1825timestuRUvjQ(Offset.m1813divtuRUvjQ(totalPositionChange, mo345calculateDeltaChangek4lQ0M(totalPositionChange)), touchSlop));
        }
    };

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {175, 884, 926, 192}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointerDirectionConfig$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "$this$awaitEachGesture", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointerDirectionConfig$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "F$0", "J$0"})
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$5\n+ 2 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,875:1\n659#2,10:876\n669#2,4:895\n673#2,38:906\n116#3,2:886\n33#3,6:888\n118#3:894\n33#3,6:899\n118#3:905\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGestures$5\n*L\n179#1:876,10\n179#1:895,4\n179#1:906,38\n179#1:886,2\n179#1:888,6\n179#1:894\n179#1:899,6\n179#1:905\n*E\n"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5, reason: invalid class name */
    public static final class AnonymousClass5 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<PointerInputChange, Offset, Unit> $onDrag;
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        float F$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(Function1<? super Offset, Unit> function1, Function2<? super PointerInputChange, ? super Offset, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$onDragStart = function1;
            this.$onDrag = function2;
            this.$onDragCancel = function0;
            this.$onDragEnd = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AwaitPointerEventScope awaitPointerEventScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x00a6, code lost:
        
            if (r1 == r6) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x023d, code lost:
        
            if (r0 == r6) goto L74;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:35:0x0145, B:36:0x014c], limit reached: 79 */
        /* JADX WARN: Path cross not found for [B:39:0x0153, B:35:0x0145], limit reached: 79 */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x010a A[PHI: r0 r1 r2 r4 r7 r12 r13 r14 r15
  0x010a: PHI (r0v4 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r0v7 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r0v22 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r1v4 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r1v7 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r1v17 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r2v2 androidx.compose.ui.input.pointer.PointerInputChange) = 
  (r2v5 androidx.compose.ui.input.pointer.PointerInputChange)
  (r2v13 androidx.compose.ui.input.pointer.PointerInputChange)
 binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r4v3 long) = (r4v10 long), (r4v24 long) binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r7v1 kotlin.jvm.internal.Ref$LongRef) = (r7v2 kotlin.jvm.internal.Ref$LongRef), (r7v10 kotlin.jvm.internal.Ref$LongRef) binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r12v0 float) = (r12v3 float), (r12v9 float) binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r13v0 androidx.compose.foundation.gestures.PointerDirectionConfig) = 
  (r13v1 androidx.compose.foundation.gestures.PointerDirectionConfig)
  (r13v10 androidx.compose.foundation.gestures.PointerDirectionConfig)
 binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r14v0 kotlin.jvm.internal.Ref$LongRef) = (r14v2 kotlin.jvm.internal.Ref$LongRef), (r14v8 kotlin.jvm.internal.Ref$LongRef) binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r15v0 java.lang.Object) = (r15v6 java.lang.Object), (r15v7 java.lang.Object) binds: [B:24:0x0106, B:13:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0188  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01f5  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x013d A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v11, types: [androidx.compose.ui.input.pointer.PointerEventPass, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00cf -> B:66:0x01f3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0145 -> B:66:0x01f3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01c3 -> B:12:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01f0 -> B:66:0x01f3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0256 -> B:23:0x00ee). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            Object objAwaitFirstDown$default;
            PointerInputChange pointerInputChange;
            Ref.LongRef longRef;
            Object objAwaitPointerEvent$default;
            Ref.LongRef longRef2;
            PointerDirectionConfig pointerDirectionConfig;
            float f;
            Ref.LongRef longRef3;
            long jM1834getZeroF1C5BW0;
            PointerInputChange pointerInputChange2;
            AwaitPointerEventScope awaitPointerEventScope2;
            List<PointerInputChange> changes;
            int size;
            int i;
            PointerInputChange pointerInputChange3;
            PointerInputChange pointerInputChange4;
            char c;
            PointerInputChange pointerInputChange5;
            List<PointerInputChange> list;
            int i2;
            int i3;
            long id;
            Object objM340dragjO51t88;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.label;
            char c2 = 3;
            int i5 = 2;
            int i6 = 1;
            ?? r11 = 0;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
            } else if (i4 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                objAwaitFirstDown$default = obj;
            } else {
                if (i4 == 2) {
                    long j = this.J$0;
                    float f2 = this.F$0;
                    Ref.LongRef longRef4 = (Ref.LongRef) this.L$5;
                    PointerDirectionConfig pointerDirectionConfig2 = (PointerDirectionConfig) this.L$4;
                    AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.L$3;
                    Ref.LongRef longRef5 = (Ref.LongRef) this.L$2;
                    PointerInputChange pointerInputChange6 = (PointerInputChange) this.L$1;
                    AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitPointerEvent$default = obj;
                    f = f2;
                    pointerInputChange2 = pointerInputChange6;
                    pointerDirectionConfig = pointerDirectionConfig2;
                    longRef2 = longRef4;
                    jM1834getZeroF1C5BW0 = j;
                    awaitPointerEventScope = awaitPointerEventScope3;
                    longRef3 = longRef5;
                    awaitPointerEventScope2 = awaitPointerEventScope4;
                    PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent$default;
                    changes = pointerEvent.getChanges();
                    size = changes.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                        }
                        i = i3 + 1;
                        changes = list;
                        size = i2;
                    }
                    pointerInputChange4 = pointerInputChange3;
                    if (pointerInputChange4 != null) {
                        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange4)) {
                        }
                        this.L$0 = awaitPointerEventScope2;
                        this.L$1 = pointerInputChange2;
                        this.L$2 = longRef3;
                        this.L$3 = awaitPointerEventScope;
                        this.L$4 = pointerDirectionConfig;
                        this.L$5 = longRef2;
                        this.L$6 = r11;
                        this.F$0 = f;
                        this.J$0 = jM1834getZeroF1C5BW0;
                        this.label = i5;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, r11, this, i6, r11);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    awaitPointerEventScope = awaitPointerEventScope2;
                    pointerInputChange = pointerInputChange2;
                    longRef = longRef3;
                    pointerInputChange4 = null;
                    c = 3;
                    if (pointerInputChange4 != null) {
                    }
                    if (pointerInputChange4 != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objM340dragjO51t88 = obj;
                    if (((Boolean) objM340dragjO51t88).booleanValue()) {
                        this.$onDragEnd.invoke();
                    } else {
                        this.$onDragCancel.invoke();
                    }
                    return Unit.INSTANCE;
                }
                long j2 = this.J$0;
                float f3 = this.F$0;
                PointerInputChange pointerInputChange7 = (PointerInputChange) this.L$6;
                Ref.LongRef longRef6 = (Ref.LongRef) this.L$5;
                PointerDirectionConfig pointerDirectionConfig3 = (PointerDirectionConfig) this.L$4;
                AwaitPointerEventScope awaitPointerEventScope5 = (AwaitPointerEventScope) this.L$3;
                Ref.LongRef longRef7 = (Ref.LongRef) this.L$2;
                PointerInputChange pointerInputChange8 = (PointerInputChange) this.L$1;
                AwaitPointerEventScope awaitPointerEventScope6 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                c = 3;
                f = f3;
                pointerInputChange2 = pointerInputChange8;
                long j3 = j2;
                awaitPointerEventScope2 = awaitPointerEventScope6;
                awaitPointerEventScope = awaitPointerEventScope5;
                pointerDirectionConfig = pointerDirectionConfig3;
                long j4 = j3;
                if (!pointerInputChange7.isConsumed()) {
                    awaitPointerEventScope = awaitPointerEventScope2;
                    pointerInputChange = pointerInputChange2;
                    longRef = longRef7;
                    pointerInputChange4 = null;
                    if (pointerInputChange4 != null || pointerInputChange4.isConsumed()) {
                        if (pointerInputChange4 != null) {
                            this.$onDragStart.invoke(Offset.m1807boximpl(pointerInputChange4.getPosition()));
                            this.$onDrag.invoke(pointerInputChange4, Offset.m1807boximpl(longRef.element));
                            long id2 = pointerInputChange4.getId();
                            final Function2<PointerInputChange, Offset, Unit> function2 = this.$onDrag;
                            Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.5.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange9) {
                                    invoke2(pointerInputChange9);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull PointerInputChange pointerInputChange9) {
                                    function2.invoke(pointerInputChange9, Offset.m1807boximpl(PointerEventKt.positionChange(pointerInputChange9)));
                                    pointerInputChange9.consume();
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 4;
                            objM340dragjO51t88 = DragGestureDetectorKt.m340dragjO51t88(awaitPointerEventScope, id2, function1, this);
                        }
                        return Unit.INSTANCE;
                    }
                    c2 = c;
                    i5 = 2;
                    i6 = 1;
                    r11 = 0;
                    id = pointerInputChange.getId();
                    int type = pointerInputChange.getType();
                    PointerDirectionConfig bidirectionalPointerDirectionConfig = DragGestureDetectorKt.getBidirectionalPointerDirectionConfig();
                    if (!DragGestureDetectorKt.m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
                        c = c2;
                        pointerInputChange4 = r11;
                        if (pointerInputChange4 != null) {
                        }
                        if (pointerInputChange4 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    float fM343pointerSlopE8SPZFQ = DragGestureDetectorKt.m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), type);
                    Ref.LongRef longRef8 = new Ref.LongRef();
                    longRef8.element = id;
                    jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                    longRef2 = longRef8;
                    pointerDirectionConfig = bidirectionalPointerDirectionConfig;
                    f = fM343pointerSlopE8SPZFQ;
                    longRef3 = longRef;
                    pointerInputChange2 = pointerInputChange;
                    awaitPointerEventScope2 = awaitPointerEventScope;
                    this.L$0 = awaitPointerEventScope2;
                    this.L$1 = pointerInputChange2;
                    this.L$2 = longRef3;
                    this.L$3 = awaitPointerEventScope;
                    this.L$4 = pointerDirectionConfig;
                    this.L$5 = longRef2;
                    this.L$6 = r11;
                    this.F$0 = f;
                    this.J$0 = jM1834getZeroF1C5BW0;
                    this.label = i5;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, r11, this, i6, r11);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                        PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent$default;
                        changes = pointerEvent2.getChanges();
                        size = changes.size();
                        i = 0;
                        while (true) {
                            if (i < size) {
                                pointerInputChange3 = null;
                                break;
                            }
                            pointerInputChange3 = changes.get(i);
                            list = changes;
                            i2 = size;
                            i3 = i;
                            if (PointerId.m3179equalsimpl0(pointerInputChange3.getId(), longRef2.element)) {
                                break;
                            }
                            i = i3 + 1;
                            changes = list;
                            size = i2;
                        }
                        pointerInputChange4 = pointerInputChange3;
                        if (pointerInputChange4 != null && !pointerInputChange4.isConsumed()) {
                            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange4)) {
                                float f4 = f;
                                long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(jM1834getZeroF1C5BW0, Offset.m1822minusMKHz9U(pointerInputChange4.getPosition(), pointerInputChange4.getPreviousPosition()));
                                if (pointerDirectionConfig.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f4) {
                                    PointerEventPass pointerEventPass = PointerEventPass.Final;
                                    this.L$0 = awaitPointerEventScope2;
                                    this.L$1 = pointerInputChange2;
                                    this.L$2 = longRef3;
                                    this.L$3 = awaitPointerEventScope;
                                    this.L$4 = pointerDirectionConfig;
                                    this.L$5 = longRef2;
                                    this.L$6 = pointerInputChange4;
                                    f = f4;
                                    this.F$0 = f;
                                    this.J$0 = jM1823plusMKHz9U;
                                    c = 3;
                                    this.label = 3;
                                    if (awaitPointerEventScope.awaitPointerEvent(pointerEventPass, this) != coroutine_suspended) {
                                        Ref.LongRef longRef9 = longRef2;
                                        longRef7 = longRef3;
                                        j3 = jM1823plusMKHz9U;
                                        pointerInputChange7 = pointerInputChange4;
                                        longRef6 = longRef9;
                                        long j42 = j3;
                                        if (!pointerInputChange7.isConsumed()) {
                                            Ref.LongRef longRef10 = longRef7;
                                            longRef2 = longRef6;
                                            jM1834getZeroF1C5BW0 = j42;
                                            longRef3 = longRef10;
                                            i5 = 2;
                                            i6 = 1;
                                            r11 = 0;
                                        }
                                    }
                                } else {
                                    f = f4;
                                    c = 3;
                                    long jMo346calculatePostSlopOffset8S9VItk = pointerDirectionConfig.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f);
                                    pointerInputChange4.consume();
                                    longRef3.element = jMo346calculatePostSlopOffset8S9VItk;
                                    if (pointerInputChange4.isConsumed()) {
                                        awaitPointerEventScope = awaitPointerEventScope2;
                                        pointerInputChange = pointerInputChange2;
                                        longRef = longRef3;
                                        if (pointerInputChange4 != null) {
                                        }
                                        if (pointerInputChange4 != null) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    r11 = 0;
                                    jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                                    i5 = 2;
                                    i6 = 1;
                                }
                            } else {
                                List<PointerInputChange> changes2 = pointerEvent2.getChanges();
                                int size2 = changes2.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= size2) {
                                        pointerInputChange5 = null;
                                        break;
                                    }
                                    pointerInputChange5 = changes2.get(i7);
                                    if (pointerInputChange5.getPressed()) {
                                        break;
                                    }
                                    i7++;
                                }
                                PointerInputChange pointerInputChange9 = pointerInputChange5;
                                if (pointerInputChange9 != null) {
                                    longRef2.element = pointerInputChange9.getId();
                                    i5 = 2;
                                    i6 = 1;
                                    r11 = 0;
                                }
                            }
                            this.L$0 = awaitPointerEventScope2;
                            this.L$1 = pointerInputChange2;
                            this.L$2 = longRef3;
                            this.L$3 = awaitPointerEventScope;
                            this.L$4 = pointerDirectionConfig;
                            this.L$5 = longRef2;
                            this.L$6 = r11;
                            this.F$0 = f;
                            this.J$0 = jM1834getZeroF1C5BW0;
                            this.label = i5;
                            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, r11, this, i6, r11);
                            if (objAwaitPointerEvent$default != coroutine_suspended) {
                            }
                        }
                        awaitPointerEventScope = awaitPointerEventScope2;
                        pointerInputChange = pointerInputChange2;
                        longRef = longRef3;
                        pointerInputChange4 = null;
                        c = 3;
                        if (pointerInputChange4 != null) {
                        }
                        if (pointerInputChange4 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
            }
            pointerInputChange = (PointerInputChange) objAwaitFirstDown$default;
            longRef = new Ref.LongRef();
            longRef.element = Offset.INSTANCE.m1834getZeroF1C5BW0();
            id = pointerInputChange.getId();
            int type2 = pointerInputChange.getType();
            PointerDirectionConfig bidirectionalPointerDirectionConfig2 = DragGestureDetectorKt.getBidirectionalPointerDirectionConfig();
            if (!DragGestureDetectorKt.m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", i = {0, 1, 2}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE, 240}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,875:1\n33#2,6:876\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n*L\n246#1:876,6\n*E\n"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5, reason: invalid class name and case insensitive filesystem */
    public static final class C07205 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<PointerInputChange, Offset, Unit> $onDrag;
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C07205(Function1<? super Offset, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super PointerInputChange, ? super Offset, Unit> function2, Continuation<? super C07205> continuation) {
            super(2, continuation);
            this.$onDragStart = function1;
            this.$onDragEnd = function0;
            this.$onDragCancel = function02;
            this.$onDrag = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07205 c07205 = new C07205(this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$onDrag, continuation);
            c07205.L$0 = obj;
            return c07205;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AwaitPointerEventScope awaitPointerEventScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07205) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0064 A[Catch: CancellationException -> 0x00b3, PHI: r1 r8 r12
  0x0064: PHI (r1v7 androidx.compose.ui.input.pointer.AwaitPointerEventScope) = 
  (r1v4 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
  (r1v8 androidx.compose.ui.input.pointer.AwaitPointerEventScope)
 binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r8v6 androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) = 
  (r8v2 androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5)
  (r8v7 androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5)
 binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0064: PHI (r12v7 java.lang.Object) = (r12v0 java.lang.Object), (r12v12 java.lang.Object) binds: [B:16:0x002f, B:28:0x0061] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[Catch: CancellationException -> 0x00b3, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[Catch: CancellationException -> 0x00b3, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00bf A[Catch: CancellationException -> 0x00b3, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00b3, blocks: (B:36:0x008c, B:38:0x0094, B:40:0x00a3, B:42:0x00af, B:45:0x00b6, B:46:0x00b9, B:47:0x00bf, B:30:0x0064, B:32:0x0068, B:27:0x0053, B:23:0x004b), top: B:57:0x004b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            CancellationException cancellationException;
            C07205 c07205;
            AwaitPointerEventScope awaitPointerEventScope;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.L$0;
                try {
                    this.L$0 = awaitPointerEventScope3;
                    this.label = 1;
                    c07205 = this;
                } catch (CancellationException e) {
                    e = e;
                    c07205 = this;
                }
                try {
                    obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope3, false, null, c07205, 2, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    awaitPointerEventScope = awaitPointerEventScope3;
                    long id = ((PointerInputChange) obj).getId();
                    c07205.L$0 = awaitPointerEventScope;
                    c07205.label = 2;
                    obj = DragGestureDetectorKt.m331awaitLongPressOrCancellationrnUCldI(awaitPointerEventScope, id, c07205);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                } catch (CancellationException e2) {
                    e = e2;
                    cancellationException = e;
                    c07205.$onDragCancel.invoke();
                    throw cancellationException;
                }
            }
            try {
                if (i == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c07205 = this;
                    long id2 = ((PointerInputChange) obj).getId();
                    c07205.L$0 = awaitPointerEventScope;
                    c07205.label = 2;
                    obj = DragGestureDetectorKt.m331awaitLongPressOrCancellationrnUCldI(awaitPointerEventScope, id2, c07205);
                    if (obj == coroutine_suspended) {
                        pointerInputChange = (PointerInputChange) obj;
                        if (pointerInputChange != null) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 2) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c07205 = this;
                    pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange != null) {
                        c07205.$onDragStart.invoke(Offset.m1807boximpl(pointerInputChange.getPosition()));
                        long id3 = pointerInputChange.getId();
                        final Function2<PointerInputChange, Offset, Unit> function2 = c07205.$onDrag;
                        Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.5.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange2) {
                                invoke2(pointerInputChange2);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull PointerInputChange pointerInputChange2) {
                                function2.invoke(pointerInputChange2, Offset.m1807boximpl(PointerEventKt.positionChange(pointerInputChange2)));
                                pointerInputChange2.consume();
                            }
                        };
                        c07205.L$0 = awaitPointerEventScope;
                        c07205.label = 3;
                        obj = DragGestureDetectorKt.m340dragjO51t88(awaitPointerEventScope, id3, function1, c07205);
                        if (obj != coroutine_suspended) {
                            awaitPointerEventScope2 = awaitPointerEventScope;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c07205 = this;
                    if (((Boolean) obj).booleanValue()) {
                        c07205.$onDragCancel.invoke();
                    } else {
                        List<PointerInputChange> changes = awaitPointerEventScope2.getCurrentEvent().getChanges();
                        int size = changes.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            PointerInputChange pointerInputChange2 = changes.get(i2);
                            if (PointerEventKt.changedToUp(pointerInputChange2)) {
                                pointerInputChange2.consume();
                            }
                        }
                        c07205.$onDragEnd.invoke();
                    }
                }
            } catch (CancellationException e3) {
                cancellationException = e3;
                c07205 = this;
                c07205.$onDragCancel.invoke();
                throw cancellationException;
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {538, 540, 551}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5, reason: invalid class name and case insensitive filesystem */
    public static final class C07245 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        final /* synthetic */ Function2<PointerInputChange, Float, Unit> $onHorizontalDrag;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C07245(Function1<? super Offset, Unit> function1, Function2<? super PointerInputChange, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super C07245> continuation) {
            super(2, continuation);
            this.$onDragStart = function1;
            this.$onHorizontalDrag = function2;
            this.$onDragEnd = function0;
            this.$onDragCancel = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07245 c07245 = new C07245(this.$onDragStart, this.$onHorizontalDrag, this.$onDragEnd, this.$onDragCancel, continuation);
            c07245.L$0 = obj;
            return c07245;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AwaitPointerEventScope awaitPointerEventScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07245) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            C07245 c07245;
            AwaitPointerEventScope awaitPointerEventScope;
            final Ref.FloatRef floatRef;
            C07245 c072452;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope3;
                this.label = 1;
                c07245 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope3, false, null, c07245, 2, null);
                if (obj != coroutine_suspended) {
                    awaitPointerEventScope = awaitPointerEventScope3;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    c072452 = this;
                    if (((Boolean) obj).booleanValue()) {
                        c072452.$onDragEnd.invoke();
                    } else {
                        c072452.$onDragCancel.invoke();
                    }
                    return Unit.INSTANCE;
                }
                floatRef = (Ref.FloatRef) this.L$1;
                awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                c072452 = this;
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    c072452.$onDragStart.invoke(Offset.m1807boximpl(pointerInputChange.getPosition()));
                    c072452.$onHorizontalDrag.invoke(pointerInputChange, Boxing.boxFloat(floatRef.element));
                    long id = pointerInputChange.getId();
                    final Function2<PointerInputChange, Float, Unit> function2 = c072452.$onHorizontalDrag;
                    Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange2) {
                            invoke2(pointerInputChange2);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull PointerInputChange pointerInputChange2) {
                            function2.invoke(pointerInputChange2, Float.valueOf(Offset.m1818getXimpl(PointerEventKt.positionChange(pointerInputChange2))));
                            pointerInputChange2.consume();
                        }
                    };
                    c072452.L$0 = null;
                    c072452.L$1 = null;
                    c072452.label = 3;
                    obj = DragGestureDetectorKt.m341horizontalDragjO51t88(awaitPointerEventScope2, id, function1, c072452);
                }
                return Unit.INSTANCE;
            }
            AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            c07245 = this;
            awaitPointerEventScope = awaitPointerEventScope4;
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            floatRef = new Ref.FloatRef();
            C07245 c072453 = c07245;
            long id2 = pointerInputChange2.getId();
            int type = pointerInputChange2.getType();
            Function2<PointerInputChange, Float, Unit> function22 = new Function2<PointerInputChange, Float, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5$drag$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange3, Float f) {
                    invoke(pointerInputChange3, f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull PointerInputChange pointerInputChange3, float f) {
                    pointerInputChange3.consume();
                    floatRef.element = f;
                }
            };
            c072453.L$0 = awaitPointerEventScope;
            c072453.L$1 = floatRef;
            c072453.label = 2;
            obj = DragGestureDetectorKt.m329awaitHorizontalPointerSlopOrCancellationgDDlDlE(awaitPointerEventScope, id2, type, function22, c072453);
            c072452 = c072453;
            if (obj != coroutine_suspended) {
                awaitPointerEventScope2 = awaitPointerEventScope;
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {TemplateImageItem.DEFAULT_WIDTH, 392, 400}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5, reason: invalid class name and case insensitive filesystem */
    public static final class C07285 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDragCancel;
        final /* synthetic */ Function0<Unit> $onDragEnd;
        final /* synthetic */ Function1<Offset, Unit> $onDragStart;
        final /* synthetic */ Function2<PointerInputChange, Float, Unit> $onVerticalDrag;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C07285(Function1<? super Offset, Unit> function1, Function2<? super PointerInputChange, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super C07285> continuation) {
            super(2, continuation);
            this.$onDragStart = function1;
            this.$onVerticalDrag = function2;
            this.$onDragEnd = function0;
            this.$onDragCancel = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07285 c07285 = new C07285(this.$onDragStart, this.$onVerticalDrag, this.$onDragEnd, this.$onDragCancel, continuation);
            c07285.L$0 = obj;
            return c07285;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AwaitPointerEventScope awaitPointerEventScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07285) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            C07285 c07285;
            AwaitPointerEventScope awaitPointerEventScope;
            final Ref.FloatRef floatRef;
            C07285 c072852;
            AwaitPointerEventScope awaitPointerEventScope2;
            PointerInputChange pointerInputChange;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope3;
                this.label = 1;
                c07285 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope3, false, null, c07285, 2, null);
                if (obj != coroutine_suspended) {
                    awaitPointerEventScope = awaitPointerEventScope3;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    c072852 = this;
                    if (((Boolean) obj).booleanValue()) {
                        c072852.$onDragEnd.invoke();
                    } else {
                        c072852.$onDragCancel.invoke();
                    }
                    return Unit.INSTANCE;
                }
                floatRef = (Ref.FloatRef) this.L$1;
                awaitPointerEventScope2 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                c072852 = this;
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                    c072852.$onDragStart.invoke(Offset.m1807boximpl(pointerInputChange.getPosition()));
                    c072852.$onVerticalDrag.invoke(pointerInputChange, Boxing.boxFloat(floatRef.element));
                    long id = pointerInputChange.getId();
                    final Function2<PointerInputChange, Float, Unit> function2 = c072852.$onVerticalDrag;
                    Function1<PointerInputChange, Unit> function1 = new Function1<PointerInputChange, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange2) {
                            invoke2(pointerInputChange2);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull PointerInputChange pointerInputChange2) {
                            function2.invoke(pointerInputChange2, Float.valueOf(Offset.m1819getYimpl(PointerEventKt.positionChange(pointerInputChange2))));
                            pointerInputChange2.consume();
                        }
                    };
                    c072852.L$0 = null;
                    c072852.L$1 = null;
                    c072852.label = 3;
                    obj = DragGestureDetectorKt.m344verticalDragjO51t88(awaitPointerEventScope2, id, function1, c072852);
                }
                return Unit.INSTANCE;
            }
            AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            c07285 = this;
            awaitPointerEventScope = awaitPointerEventScope4;
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            floatRef = new Ref.FloatRef();
            C07285 c072853 = c07285;
            long id2 = pointerInputChange2.getId();
            int type = pointerInputChange2.getType();
            Function2<PointerInputChange, Float, Unit> function22 = new Function2<PointerInputChange, Float, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5$drag$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange3, Float f) {
                    invoke(pointerInputChange3, f.floatValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull PointerInputChange pointerInputChange3, float f) {
                    pointerInputChange3.consume();
                    floatRef.element = f;
                }
            };
            c072853.L$0 = awaitPointerEventScope;
            c072853.L$1 = floatRef;
            c072853.label = 2;
            obj = DragGestureDetectorKt.m336awaitVerticalPointerSlopOrCancellationgDDlDlE(awaitPointerEventScope, id2, type, function22, c072853);
            c072852 = c072853;
            if (obj != coroutine_suspended) {
                awaitPointerEventScope2 = awaitPointerEventScope;
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    static {
        float fM4370constructorimpl = Dp.m4370constructorimpl((float) 0.125d);
        mouseSlop = fM4370constructorimpl;
        float fM4370constructorimpl2 = Dp.m4370constructorimpl(18);
        defaultTouchSlop = fM4370constructorimpl2;
        mouseToTouchSlopRatio = fM4370constructorimpl / fM4370constructorimpl2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ca, code lost:
    
        if (androidx.compose.ui.input.pointer.PointerEventKt.positionChangedIgnoreConsumed(r11) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitDragOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m326awaitDragOrCancellationrnUCldI(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitDragOrCancellation$1 dragGestureDetectorKt$awaitDragOrCancellation$1;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope2;
        Object objAwaitPointerEvent$default;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof DragGestureDetectorKt$awaitDragOrCancellation$1) {
            dragGestureDetectorKt$awaitDragOrCancellation$1 = (DragGestureDetectorKt$awaitDragOrCancellation$1) continuation;
            int i = dragGestureDetectorKt$awaitDragOrCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitDragOrCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitDragOrCancellation$1 = new DragGestureDetectorKt$awaitDragOrCancellation$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$awaitDragOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$awaitDragOrCancellation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$awaitDragOrCancellation$1.L$1;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitDragOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef3 = longRef2;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            PointerEvent pointerEvent = (PointerEvent) obj;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 < size) {
                    pointerInputChange = null;
                    break;
                }
                pointerInputChange = changes.get(i4);
                if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef3.element)) {
                    break;
                }
                i4++;
            }
            PointerInputChange pointerInputChange3 = pointerInputChange;
            if (pointerInputChange3 == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange3)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i3 >= size2) {
                            pointerInputChange2 = null;
                            break;
                        }
                        pointerInputChange2 = changes2.get(i3);
                        if (pointerInputChange2.getPressed()) {
                            break;
                        }
                        i3++;
                    }
                    PointerInputChange pointerInputChange4 = pointerInputChange2;
                    if (pointerInputChange4 != null) {
                        longRef3.element = pointerInputChange4.getId();
                        longRef = longRef3;
                    }
                }
                dragGestureDetectorKt$awaitDragOrCancellation$1.L$0 = awaitPointerEventScope2;
                dragGestureDetectorKt$awaitDragOrCancellation$1.L$1 = longRef;
                dragGestureDetectorKt$awaitDragOrCancellation$1.label = 1;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitDragOrCancellation$1, 1, null);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objAwaitPointerEvent$default;
                longRef3 = longRef4;
                PointerEvent pointerEvent2 = (PointerEvent) obj;
                List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                int size3 = changes3.size();
                int i32 = 0;
                int i42 = 0;
                while (true) {
                    if (i42 < size3) {
                    }
                    i42++;
                }
                PointerInputChange pointerInputChange32 = pointerInputChange;
                if (pointerInputChange32 == null) {
                    pointerInputChange32 = null;
                }
            }
            if (pointerInputChange32 == null || pointerInputChange32.isConsumed()) {
                return null;
            }
            return pointerInputChange32;
        }
        ResultKt.throwOnFailure(obj);
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.element = j;
        awaitPointerEventScope2 = awaitPointerEventScope;
        dragGestureDetectorKt$awaitDragOrCancellation$1.L$0 = awaitPointerEventScope2;
        dragGestureDetectorKt$awaitDragOrCancellation$1.L$1 = longRef;
        dragGestureDetectorKt$awaitDragOrCancellation$1.label = 1;
        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitDragOrCancellation$1, 1, null);
        if (objAwaitPointerEvent$default != coroutine_suspended) {
        }
    }

    /* renamed from: awaitDragOrUp-jO51t88, reason: not valid java name */
    private static final Object m327awaitDragOrUpjO51t88(AwaitPointerEventScope awaitPointerEventScope, long j, Function1<? super PointerInputChange, Boolean> function1, Continuation<? super PointerInputChange> continuation) {
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        while (true) {
            int i = 0;
            InlineMarker.mark(0);
            PointerInputChange pointerInputChange3 = null;
            Object objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, continuation, 1, null);
            InlineMarker.mark(1);
            PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent$default;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    pointerInputChange = null;
                    break;
                }
                pointerInputChange = changes.get(i2);
                if (Boolean.valueOf(PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef.element)).booleanValue()) {
                    break;
                }
                i2++;
            }
            pointerInputChange2 = pointerInputChange;
            if (pointerInputChange2 == null) {
                return null;
            }
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                List<PointerInputChange> changes2 = pointerEvent.getChanges();
                int size2 = changes2.size();
                while (true) {
                    if (i >= size2) {
                        break;
                    }
                    PointerInputChange pointerInputChange4 = changes2.get(i);
                    if (Boolean.valueOf(pointerInputChange4.getPressed()).booleanValue()) {
                        pointerInputChange3 = pointerInputChange4;
                        break;
                    }
                    i++;
                }
                PointerInputChange pointerInputChange5 = pointerInputChange3;
                if (pointerInputChange5 == null) {
                    break;
                }
                longRef.element = pointerInputChange5.getId();
            } else if (function1.invoke(pointerInputChange2).booleanValue()) {
                break;
            }
        }
        return pointerInputChange2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d4, code lost:
    
        if ((androidx.compose.ui.geometry.Offset.m1818getXimpl(androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r11)) == 0.0f ? 1 : 0) == 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitHorizontalDragOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m328awaitHorizontalDragOrCancellationrnUCldI(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope2;
        Object objAwaitPointerEvent$default;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1) {
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 = (DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1) continuation;
            int i = dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1 = new DragGestureDetectorKt$awaitHorizontalDragOrCancellation$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$1;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef3 = longRef2;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            PointerEvent pointerEvent = (PointerEvent) obj;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    pointerInputChange = null;
                    break;
                }
                pointerInputChange = changes.get(i3);
                if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef3.element)) {
                    break;
                }
                i3++;
            }
            PointerInputChange pointerInputChange3 = pointerInputChange;
            if (pointerInputChange3 == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange3)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i >= size2) {
                            pointerInputChange2 = null;
                            break;
                        }
                        pointerInputChange2 = changes2.get(i);
                        if (pointerInputChange2.getPressed()) {
                            break;
                        }
                        i++;
                    }
                    PointerInputChange pointerInputChange4 = pointerInputChange2;
                    if (pointerInputChange4 != null) {
                        longRef3.element = pointerInputChange4.getId();
                        longRef = longRef3;
                    }
                }
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$0 = awaitPointerEventScope2;
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$1 = longRef;
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.label = 1;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1, 1, null);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objAwaitPointerEvent$default;
                longRef3 = longRef4;
                PointerEvent pointerEvent2 = (PointerEvent) obj;
                List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                int size3 = changes3.size();
                int i32 = 0;
                while (true) {
                    if (i32 < size3) {
                    }
                    i32++;
                }
                PointerInputChange pointerInputChange32 = pointerInputChange;
                if (pointerInputChange32 == null) {
                    pointerInputChange32 = null;
                }
            }
            if (pointerInputChange32 == null || pointerInputChange32.isConsumed()) {
                return null;
            }
            return pointerInputChange32;
        }
        ResultKt.throwOnFailure(obj);
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.element = j;
        awaitPointerEventScope2 = awaitPointerEventScope;
        dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$0 = awaitPointerEventScope2;
        dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.L$1 = longRef;
        dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1.label = 1;
        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitHorizontalDragOrCancellation$1, 1, null);
        if (objAwaitPointerEvent$default != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0140 -> B:20:0x00b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0185 -> B:56:0x018c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01b1 -> B:60:0x0195). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m329awaitHorizontalPointerSlopOrCancellationgDDlDlE(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, int i, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
        float f;
        Ref.LongRef longRef;
        PointerDirectionConfig pointerDirectionConfig;
        DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12;
        long jM1834getZeroF1C5BW0;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function2<? super PointerInputChange, ? super Float, Unit> function22;
        Ref.LongRef longRef2;
        float f2;
        long j2;
        int size;
        int i2;
        PointerEventPass pointerEventPass;
        long j3;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i3;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 = (DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) continuation;
            int i4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = i4 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 = new DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label;
        int i6 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj3);
            PointerDirectionConfig pointerDirectionConfig2 = HorizontalPointerDirectionConfig;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), i);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            f = fM343pointerSlopE8SPZFQ;
            longRef = longRef3;
            pointerDirectionConfig = pointerDirectionConfig2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            awaitPointerEventScope2 = awaitPointerEventScope;
            function22 = function2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.label = i6;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12, i6, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.J$0;
            float f3 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig3 = (PointerDirectionConfig) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1;
            Function2<? super PointerInputChange, ? super Float, Unit> function23 = (Function2) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            pointerEventPass = null;
            char c = 2;
            DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$13 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = j4;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            function22 = function23;
            longRef = longRef4;
            f = f3;
            pointerDirectionConfig = pointerDirectionConfig3;
            if (!pointerInputChange.isConsumed()) {
                return pointerEventPass;
            }
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$13;
            pointerEventPass2 = pointerEventPass;
            i6 = 1;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.label = i6;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12, i6, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                long j5 = jM1834getZeroF1C5BW0;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12;
                obj3 = objAwaitPointerEvent$default;
                longRef2 = longRef;
                f2 = f;
                j2 = j5;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                int i7 = 0;
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        pointerEventPass = pointerEventPass2;
                        j3 = j2;
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i2);
                    i3 = i2;
                    pointerEventPass = pointerEventPass2;
                    j3 = j2;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i2 = i3 + 1;
                    j2 = j3;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j3, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f2) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0 = function22;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3 = longRef2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0 = f2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) != coroutine_suspended) {
                            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$13 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
                            jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                            f = f2;
                            longRef = longRef2;
                            if (!pointerInputChange.isConsumed()) {
                            }
                        }
                    } else {
                        function22.invoke(pointerInputChange, Boxing.boxFloat(Offset.m1818getXimpl(pointerDirectionConfig.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f2))));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        f = f2;
                        longRef = longRef2;
                        pointerEventPass2 = pointerEventPass;
                        i6 = 1;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$0 = function22;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.label = i6;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12, i6, pointerEventPass2);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i7 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i7);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i7++;
                    }
                    PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange2.getId();
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1;
                    f = f2;
                    longRef = longRef2;
                    pointerEventPass2 = pointerEventPass;
                    i6 = 1;
                    jM1834getZeroF1C5BW0 = j3;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$0 = function22;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12.label = i6;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$12, i6, pointerEventPass2);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.J$0;
        float f4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.F$0;
        Ref.LongRef longRef5 = (Ref.LongRef) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$3;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$2;
        PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> function24 = (Function2) dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        f2 = f4;
        pointerDirectionConfig = pointerDirectionConfig4;
        longRef2 = longRef5;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        j2 = j6;
        function22 = function24;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
        size = changes3.size();
        int i72 = 0;
        i2 = 0;
        while (true) {
            if (i2 < size) {
            }
            i2 = i3 + 1;
            j2 = j3;
            pointerEventPass2 = pointerEventPass;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x013e -> B:20:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0183 -> B:56:0x018a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01af -> B:60:0x0193). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitHorizontalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m330awaitHorizontalTouchSlopOrCancellationjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
        PointerDirectionConfig pointerDirectionConfig;
        Ref.LongRef longRef;
        float f;
        DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12;
        long jM1834getZeroF1C5BW0;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function2<? super PointerInputChange, ? super Float, Unit> function22;
        Ref.LongRef longRef2;
        PointerDirectionConfig pointerDirectionConfig2;
        long j2;
        int size;
        int i;
        PointerEventPass pointerEventPass;
        long j3;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i2;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 = (DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) continuation;
            int i3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 = new DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label;
        int i5 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            int iM3276getTouchT8wyACA = PointerType.INSTANCE.m3276getTouchT8wyACA();
            PointerDirectionConfig pointerDirectionConfig3 = HorizontalPointerDirectionConfig;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), iM3276getTouchT8wyACA);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            pointerDirectionConfig = pointerDirectionConfig3;
            longRef = longRef3;
            f = fM343pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            awaitPointerEventScope2 = awaitPointerEventScope;
            function22 = function2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.J$0;
            f = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1;
            Function2<? super PointerInputChange, ? super Float, Unit> function23 = (Function2) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            pointerEventPass = null;
            char c = 2;
            DragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = j4;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            function22 = function23;
            longRef = longRef4;
            pointerDirectionConfig = pointerDirectionConfig4;
            if (!pointerInputChange.isConsumed()) {
                return pointerEventPass;
            }
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$13;
            pointerEventPass2 = pointerEventPass;
            i5 = 1;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                long j5 = jM1834getZeroF1C5BW0;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12;
                obj3 = objAwaitPointerEvent$default;
                longRef2 = longRef;
                pointerDirectionConfig2 = pointerDirectionConfig;
                j2 = j5;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                int i6 = 0;
                i = 0;
                while (true) {
                    if (i < size) {
                        pointerEventPass = pointerEventPass2;
                        j3 = j2;
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i);
                    i2 = i;
                    pointerEventPass = pointerEventPass2;
                    j3 = j2;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i = i2 + 1;
                    j2 = j3;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j3, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig2.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0 = function22;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1 = pointerDirectionConfig2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3 = longRef2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0 = f;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1) != coroutine_suspended) {
                            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
                            jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                            pointerDirectionConfig = pointerDirectionConfig2;
                            longRef = longRef2;
                            if (!pointerInputChange.isConsumed()) {
                            }
                        }
                    } else {
                        function22.invoke(pointerInputChange, Boxing.boxFloat(Offset.m1818getXimpl(pointerDirectionConfig2.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f))));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        pointerDirectionConfig = pointerDirectionConfig2;
                        longRef = longRef2;
                        pointerEventPass2 = pointerEventPass;
                        i5 = 1;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$0 = function22;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.label = i5;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12, i5, pointerEventPass2);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i6 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i6);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i6++;
                    }
                    PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange2.getId();
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1;
                    pointerDirectionConfig = pointerDirectionConfig2;
                    longRef = longRef2;
                    pointerEventPass2 = pointerEventPass;
                    i5 = 1;
                    jM1834getZeroF1C5BW0 = j3;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$0 = function22;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12.label = i5;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$12, i5, pointerEventPass2);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.J$0;
        f = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.F$0;
        Ref.LongRef longRef5 = (Ref.LongRef) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$3;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$2;
        pointerDirectionConfig2 = (PointerDirectionConfig) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> function24 = (Function2) dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        longRef2 = longRef5;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        j2 = j6;
        function22 = function24;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
        size = changes3.size();
        int i62 = 0;
        i = 0;
        while (true) {
            if (i < size) {
            }
            i = i2 + 1;
            j2 = j3;
            pointerEventPass2 = pointerEventPass;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.ui.input.pointer.PointerInputChange] */
    @Nullable
    /* renamed from: awaitLongPressOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m331awaitLongPressOrCancellationrnUCldI(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitLongPressOrCancellation$1 dragGestureDetectorKt$awaitLongPressOrCancellation$1;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof DragGestureDetectorKt$awaitLongPressOrCancellation$1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$1 = (DragGestureDetectorKt$awaitLongPressOrCancellation$1) continuation;
            int i = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitLongPressOrCancellation$1 = new DragGestureDetectorKt$awaitLongPressOrCancellation$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$awaitLongPressOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$awaitLongPressOrCancellation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1;
            pointerInputChange2 = (PointerInputChange) dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return null;
            } catch (PointerEventTimeoutCancellationException unused) {
                PointerInputChange pointerInputChange3 = (PointerInputChange) objectRef.element;
                return pointerInputChange3 != null ? pointerInputChange2 : pointerInputChange3;
            }
        }
        ResultKt.throwOnFailure(obj);
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        List<PointerInputChange> changes = awaitPointerEventScope.getCurrentEvent().getChanges();
        int size = changes.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = changes.get(i3);
            if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), j)) {
                break;
            }
            i3++;
        }
        pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 == 0) {
            return null;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = pointerInputChange2;
        long longPressTimeoutMillis = awaitPointerEventScope.getViewConfiguration().getLongPressTimeoutMillis();
        try {
            DragGestureDetectorKt$awaitLongPressOrCancellation$2 dragGestureDetectorKt$awaitLongPressOrCancellation$2 = new DragGestureDetectorKt$awaitLongPressOrCancellation$2(objectRef3, objectRef2, null);
            dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$0 = pointerInputChange2;
            dragGestureDetectorKt$awaitLongPressOrCancellation$1.L$1 = objectRef2;
            dragGestureDetectorKt$awaitLongPressOrCancellation$1.label = 1;
            if (awaitPointerEventScope.withTimeout(longPressTimeoutMillis, dragGestureDetectorKt$awaitLongPressOrCancellation$2, dragGestureDetectorKt$awaitLongPressOrCancellation$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        } catch (PointerEventTimeoutCancellationException unused2) {
            objectRef = objectRef2;
            PointerInputChange pointerInputChange32 = (PointerInputChange) objectRef.element;
            if (pointerInputChange32 != null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0136 -> B:21:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x017a -> B:57:0x0180). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01a1 -> B:61:0x018a). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitPointerSlopOrCancellation-pn7EDYM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m332awaitPointerSlopOrCancellationpn7EDYM(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, int i, @NotNull PointerDirectionConfig pointerDirectionConfig, @NotNull Function2<? super PointerInputChange, ? super Offset, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitPointerSlopOrCancellation$1;
        long jM1834getZeroF1C5BW0;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope2;
        PointerDirectionConfig pointerDirectionConfig2;
        DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitPointerSlopOrCancellation$12;
        float f;
        Function2<? super PointerInputChange, ? super Offset, Unit> function22;
        long j2;
        Function2<? super PointerInputChange, ? super Offset, Unit> function23;
        Ref.LongRef longRef2;
        List<PointerInputChange> changes;
        int size;
        int i2;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i3;
        List<PointerInputChange> list;
        int i4;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitPointerSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$1 = (DragGestureDetectorKt$awaitPointerSlopOrCancellation$1) continuation;
            int i5 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.label = i5 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitPointerSlopOrCancellation$1 = new DragGestureDetectorKt$awaitPointerSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.label;
        int i7 = 1;
        PointerEventPass pointerEventPass = null;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj3);
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), i);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            longRef = longRef3;
            awaitPointerEventScope2 = awaitPointerEventScope;
            pointerDirectionConfig2 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1;
            f = fM343pointerSlopE8SPZFQ;
            function22 = function2;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$0 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig2;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$2 = function22;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$4 = pointerEventPass;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.label = i7;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass, dragGestureDetectorKt$awaitPointerSlopOrCancellation$12, i7, pointerEventPass);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.J$0;
            float f2 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.F$0;
            PointerInputChange pointerInputChange2 = (PointerInputChange) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$3;
            Function2<? super PointerInputChange, ? super Offset, Unit> function24 = (Function2) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig3 = (PointerDirectionConfig) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$1;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            char c = 2;
            long j4 = j3;
            pointerDirectionConfig2 = pointerDirectionConfig3;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1;
            f = f2;
            longRef = longRef4;
            function23 = function24;
            PointerEventPass pointerEventPass2 = null;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            if (!pointerInputChange2.isConsumed()) {
                return pointerEventPass2;
            }
            pointerEventPass = pointerEventPass2;
            function22 = function23;
            jM1834getZeroF1C5BW0 = j4;
            i7 = 1;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$0 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig2;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$2 = function22;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$4 = pointerEventPass;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.label = i7;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass, dragGestureDetectorKt$awaitPointerSlopOrCancellation$12, i7, pointerEventPass);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                j2 = jM1834getZeroF1C5BW0;
                function23 = function22;
                longRef2 = longRef;
                obj3 = objAwaitPointerEvent$default;
                long j5 = j2;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                changes = pointerEvent.getChanges();
                size = changes.size();
                int i8 = 0;
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i2);
                    i3 = i2;
                    list = changes;
                    i4 = size;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i2 = i3 + 1;
                    changes = list;
                    size = i4;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    pointerEventPass2 = pointerEventPass;
                    Ref.LongRef longRef5 = longRef2;
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j5, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig2.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$0 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig2;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$2 = function23;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$3 = longRef5;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitPointerSlopOrCancellation$12) != coroutine_suspended) {
                            longRef = longRef5;
                            pointerInputChange2 = pointerInputChange;
                            j4 = jM1823plusMKHz9U;
                            if (!pointerInputChange2.isConsumed()) {
                            }
                        }
                    } else {
                        c = 2;
                        function23.invoke(pointerInputChange, Offset.m1807boximpl(pointerDirectionConfig2.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f)));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        pointerEventPass = pointerEventPass2;
                        function22 = function23;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        longRef = longRef5;
                        i7 = 1;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$0 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig2;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$2 = function22;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$4 = pointerEventPass;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.label = i7;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass, dragGestureDetectorKt$awaitPointerSlopOrCancellation$12, i7, pointerEventPass);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i8 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i8);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i8++;
                    }
                    PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                    if (pointerInputChange3 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange3.getId();
                    function22 = function23;
                    i7 = 1;
                    longRef = longRef2;
                    jM1834getZeroF1C5BW0 = j5;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$0 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig2;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$2 = function22;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.L$4 = pointerEventPass;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitPointerSlopOrCancellation$12.label = i7;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass, dragGestureDetectorKt$awaitPointerSlopOrCancellation$12, i7, pointerEventPass);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.J$0;
        float f3 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.F$0;
        longRef2 = (Ref.LongRef) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$3;
        function23 = (Function2) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$2;
        PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$1;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitPointerSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        dragGestureDetectorKt$awaitPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitPointerSlopOrCancellation$1;
        f = f3;
        j2 = j6;
        pointerDirectionConfig2 = pointerDirectionConfig4;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        long j52 = j2;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        changes = pointerEvent2.getChanges();
        size = changes.size();
        int i82 = 0;
        i2 = 0;
        while (true) {
            if (i2 < size) {
            }
            i2 = i3 + 1;
            changes = list;
            size = i4;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    /* renamed from: awaitPointerSlopOrCancellation-pn7EDYM$$forInline, reason: not valid java name */
    private static final Object m333awaitPointerSlopOrCancellationpn7EDYM$$forInline(AwaitPointerEventScope awaitPointerEventScope, long j, int i, PointerDirectionConfig pointerDirectionConfig, Function2<? super PointerInputChange, ? super Offset, Unit> function2, Continuation<? super PointerInputChange> continuation) {
        int i2;
        int i3;
        PointerEvent pointerEvent;
        PointerInputChange pointerInputChange;
        long jM1834getZeroF1C5BW0;
        PointerInputChange pointerInputChange2;
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), i);
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        long jM1834getZeroF1C5BW02 = Offset.INSTANCE.m1834getZeroF1C5BW0();
        while (true) {
            int i4 = 0;
            InlineMarker.mark(0);
            int i5 = 1;
            Object objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, continuation, 1, null);
            InlineMarker.mark(1);
            PointerEvent pointerEvent2 = (PointerEvent) objAwaitPointerEvent$default;
            List<PointerInputChange> changes = pointerEvent2.getChanges();
            int size = changes.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i2 = i4;
                    i3 = i5;
                    pointerEvent = pointerEvent2;
                    pointerInputChange = null;
                    break;
                }
                pointerInputChange = changes.get(i6);
                i2 = i4;
                i3 = i5;
                pointerEvent = pointerEvent2;
                List<PointerInputChange> list = changes;
                if (Boolean.valueOf(PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef.element)).booleanValue()) {
                    break;
                }
                i6++;
                i4 = i2;
                i5 = i3;
                pointerEvent2 = pointerEvent;
                changes = list;
            }
            PointerInputChange pointerInputChange3 = pointerInputChange;
            if (pointerInputChange3 == null || pointerInputChange3.isConsumed()) {
                return null;
            }
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange3)) {
                List<PointerInputChange> changes2 = pointerEvent.getChanges();
                int size2 = changes2.size();
                int i7 = i2;
                while (true) {
                    if (i7 >= size2) {
                        pointerInputChange2 = null;
                        break;
                    }
                    pointerInputChange2 = changes2.get(i7);
                    if (Boolean.valueOf(pointerInputChange2.getPressed()).booleanValue()) {
                        break;
                    }
                    i7++;
                }
                PointerInputChange pointerInputChange4 = pointerInputChange2;
                if (pointerInputChange4 == null) {
                    return null;
                }
                longRef.element = pointerInputChange4.getId();
            } else {
                jM1834getZeroF1C5BW02 = Offset.m1823plusMKHz9U(jM1834getZeroF1C5BW02, Offset.m1822minusMKHz9U(pointerInputChange3.getPosition(), pointerInputChange3.getPreviousPosition()));
                if (pointerDirectionConfig.mo345calculateDeltaChangek4lQ0M(jM1834getZeroF1C5BW02) < fM343pointerSlopE8SPZFQ) {
                    PointerEventPass pointerEventPass = PointerEventPass.Final;
                    InlineMarker.mark(i2);
                    awaitPointerEventScope.awaitPointerEvent(pointerEventPass, continuation);
                    InlineMarker.mark(i3);
                    if (pointerInputChange3.isConsumed()) {
                        return null;
                    }
                } else {
                    function2.invoke(pointerInputChange3, Offset.m1807boximpl(pointerDirectionConfig.mo346calculatePostSlopOffset8S9VItk(jM1834getZeroF1C5BW02, fM343pointerSlopE8SPZFQ)));
                    if (pointerInputChange3.isConsumed()) {
                        return pointerInputChange3;
                    }
                    jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                    jM1834getZeroF1C5BW02 = jM1834getZeroF1C5BW0;
                }
            }
            jM1834getZeroF1C5BW0 = jM1834getZeroF1C5BW02;
            jM1834getZeroF1C5BW02 = jM1834getZeroF1C5BW0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x013e -> B:20:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0183 -> B:56:0x018a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01ab -> B:60:0x0193). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m334awaitTouchSlopOrCancellationjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function2<? super PointerInputChange, ? super Offset, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
        PointerDirectionConfig pointerDirectionConfig;
        Ref.LongRef longRef;
        float f;
        DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$12;
        long jM1834getZeroF1C5BW0;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function2<? super PointerInputChange, ? super Offset, Unit> function22;
        Ref.LongRef longRef2;
        PointerDirectionConfig pointerDirectionConfig2;
        long j2;
        int size;
        int i;
        PointerEventPass pointerEventPass;
        long j3;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i2;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$1 = (DragGestureDetectorKt$awaitTouchSlopOrCancellation$1) continuation;
            int i3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$1 = new DragGestureDetectorKt$awaitTouchSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label;
        int i5 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            int iM3276getTouchT8wyACA = PointerType.INSTANCE.m3276getTouchT8wyACA();
            PointerDirectionConfig pointerDirectionConfig3 = BidirectionalPointerDirectionConfig;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), iM3276getTouchT8wyACA);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            pointerDirectionConfig = pointerDirectionConfig3;
            longRef = longRef3;
            f = fM343pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            awaitPointerEventScope2 = awaitPointerEventScope;
            function22 = function2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.J$0;
            f = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1;
            Function2<? super PointerInputChange, ? super Offset, Unit> function23 = (Function2) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            pointerEventPass = null;
            char c = 2;
            DragGestureDetectorKt$awaitTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = j4;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            function22 = function23;
            longRef = longRef4;
            pointerDirectionConfig = pointerDirectionConfig4;
            if (!pointerInputChange.isConsumed()) {
                return pointerEventPass;
            }
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$13;
            pointerEventPass2 = pointerEventPass;
            i5 = 1;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                long j5 = jM1834getZeroF1C5BW0;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$1 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$12;
                obj3 = objAwaitPointerEvent$default;
                longRef2 = longRef;
                pointerDirectionConfig2 = pointerDirectionConfig;
                j2 = j5;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                int i6 = 0;
                i = 0;
                while (true) {
                    if (i < size) {
                        pointerEventPass = pointerEventPass2;
                        j3 = j2;
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i);
                    i2 = i;
                    pointerEventPass = pointerEventPass2;
                    j3 = j2;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i = i2 + 1;
                    j2 = j3;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j3, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig2.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0 = function22;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1 = pointerDirectionConfig2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3 = longRef2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0 = f;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitTouchSlopOrCancellation$1) != coroutine_suspended) {
                            dragGestureDetectorKt$awaitTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
                            jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                            pointerDirectionConfig = pointerDirectionConfig2;
                            longRef = longRef2;
                            if (!pointerInputChange.isConsumed()) {
                            }
                        }
                    } else {
                        function22.invoke(pointerInputChange, Offset.m1807boximpl(pointerDirectionConfig2.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f)));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        pointerDirectionConfig = pointerDirectionConfig2;
                        longRef = longRef2;
                        pointerEventPass2 = pointerEventPass;
                        i5 = 1;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$0 = function22;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.label = i5;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitTouchSlopOrCancellation$12, i5, pointerEventPass2);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i6 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i6);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i6++;
                    }
                    PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange2.getId();
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1;
                    pointerDirectionConfig = pointerDirectionConfig2;
                    longRef = longRef2;
                    pointerEventPass2 = pointerEventPass;
                    i5 = 1;
                    jM1834getZeroF1C5BW0 = j3;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$0 = function22;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitTouchSlopOrCancellation$12.label = i5;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitTouchSlopOrCancellation$12, i5, pointerEventPass2);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.J$0;
        f = dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.F$0;
        Ref.LongRef longRef5 = (Ref.LongRef) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$3;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$2;
        pointerDirectionConfig2 = (PointerDirectionConfig) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$1;
        Function2<? super PointerInputChange, ? super Offset, Unit> function24 = (Function2) dragGestureDetectorKt$awaitTouchSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        longRef2 = longRef5;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        j2 = j6;
        function22 = function24;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
        size = changes3.size();
        int i62 = 0;
        i = 0;
        while (true) {
            if (i < size) {
            }
            i = i2 + 1;
            j2 = j3;
            pointerEventPass2 = pointerEventPass;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d4, code lost:
    
        if ((androidx.compose.ui.geometry.Offset.m1819getYimpl(androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r11)) == 0.0f ? 1 : 0) == 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0067 -> B:22:0x006c). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitVerticalDragOrCancellation-rnUCldI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m335awaitVerticalDragOrCancellationrnUCldI(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitVerticalDragOrCancellation$1 dragGestureDetectorKt$awaitVerticalDragOrCancellation$1;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope2;
        Object objAwaitPointerEvent$default;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof DragGestureDetectorKt$awaitVerticalDragOrCancellation$1) {
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$1 = (DragGestureDetectorKt$awaitVerticalDragOrCancellation$1) continuation;
            int i = dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$1 = new DragGestureDetectorKt$awaitVerticalDragOrCancellation$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$1;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef3 = longRef2;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            PointerEvent pointerEvent = (PointerEvent) obj;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    pointerInputChange = null;
                    break;
                }
                pointerInputChange = changes.get(i3);
                if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef3.element)) {
                    break;
                }
                i3++;
            }
            PointerInputChange pointerInputChange3 = pointerInputChange;
            if (pointerInputChange3 == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange3)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i >= size2) {
                            pointerInputChange2 = null;
                            break;
                        }
                        pointerInputChange2 = changes2.get(i);
                        if (pointerInputChange2.getPressed()) {
                            break;
                        }
                        i++;
                    }
                    PointerInputChange pointerInputChange4 = pointerInputChange2;
                    if (pointerInputChange4 != null) {
                        longRef3.element = pointerInputChange4.getId();
                        longRef = longRef3;
                    }
                }
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$0 = awaitPointerEventScope2;
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$1 = longRef;
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.label = 1;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitVerticalDragOrCancellation$1, 1, null);
                if (objAwaitPointerEvent$default != coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objAwaitPointerEvent$default;
                longRef3 = longRef4;
                PointerEvent pointerEvent2 = (PointerEvent) obj;
                List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                int size3 = changes3.size();
                int i32 = 0;
                while (true) {
                    if (i32 < size3) {
                    }
                    i32++;
                }
                PointerInputChange pointerInputChange32 = pointerInputChange;
                if (pointerInputChange32 == null) {
                    pointerInputChange32 = null;
                }
            }
            if (pointerInputChange32 == null || pointerInputChange32.isConsumed()) {
                return null;
            }
            return pointerInputChange32;
        }
        ResultKt.throwOnFailure(obj);
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.element = j;
        awaitPointerEventScope2 = awaitPointerEventScope;
        dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$0 = awaitPointerEventScope2;
        dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.L$1 = longRef;
        dragGestureDetectorKt$awaitVerticalDragOrCancellation$1.label = 1;
        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, null, dragGestureDetectorKt$awaitVerticalDragOrCancellation$1, 1, null);
        if (objAwaitPointerEvent$default != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0140 -> B:20:0x00b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0185 -> B:56:0x018c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01b1 -> B:60:0x0195). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitVerticalPointerSlopOrCancellation-gDDlDlE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m336awaitVerticalPointerSlopOrCancellationgDDlDlE(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, int i, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
        float f;
        Ref.LongRef longRef;
        PointerDirectionConfig pointerDirectionConfig;
        DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12;
        long jM1834getZeroF1C5BW0;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function2<? super PointerInputChange, ? super Float, Unit> function22;
        Ref.LongRef longRef2;
        float f2;
        long j2;
        int size;
        int i2;
        PointerEventPass pointerEventPass;
        long j3;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i3;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 = (DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) continuation;
            int i4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = i4 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 = new DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label;
        int i6 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj3);
            PointerDirectionConfig pointerDirectionConfig2 = VerticalPointerDirectionConfig;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), i);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            f = fM343pointerSlopE8SPZFQ;
            longRef = longRef3;
            pointerDirectionConfig = pointerDirectionConfig2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            awaitPointerEventScope2 = awaitPointerEventScope;
            function22 = function2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.label = i6;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12, i6, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.J$0;
            float f3 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig3 = (PointerDirectionConfig) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1;
            Function2<? super PointerInputChange, ? super Float, Unit> function23 = (Function2) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            pointerEventPass = null;
            char c = 2;
            DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$13 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = j4;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            function22 = function23;
            longRef = longRef4;
            f = f3;
            pointerDirectionConfig = pointerDirectionConfig3;
            if (!pointerInputChange.isConsumed()) {
                return pointerEventPass;
            }
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$13;
            pointerEventPass2 = pointerEventPass;
            i6 = 1;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.label = i6;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12, i6, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                long j5 = jM1834getZeroF1C5BW0;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12;
                obj3 = objAwaitPointerEvent$default;
                longRef2 = longRef;
                f2 = f;
                j2 = j5;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                int i7 = 0;
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        pointerEventPass = pointerEventPass2;
                        j3 = j2;
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i2);
                    i3 = i2;
                    pointerEventPass = pointerEventPass2;
                    j3 = j2;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i2 = i3 + 1;
                    j2 = j3;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j3, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f2) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0 = function22;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3 = longRef2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0 = f2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) != coroutine_suspended) {
                            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$13 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
                            jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                            f = f2;
                            longRef = longRef2;
                            if (!pointerInputChange.isConsumed()) {
                            }
                        }
                    } else {
                        function22.invoke(pointerInputChange, Boxing.boxFloat(Offset.m1819getYimpl(pointerDirectionConfig.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f2))));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        f = f2;
                        longRef = longRef2;
                        pointerEventPass2 = pointerEventPass;
                        i6 = 1;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$0 = function22;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.label = i6;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12, i6, pointerEventPass2);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i7 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i7);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i7++;
                    }
                    PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange2.getId();
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1;
                    f = f2;
                    longRef = longRef2;
                    pointerEventPass2 = pointerEventPass;
                    i6 = 1;
                    jM1834getZeroF1C5BW0 = j3;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$0 = function22;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.L$4 = pointerEventPass2;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12.label = i6;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$12, i6, pointerEventPass2);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.J$0;
        float f4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.F$0;
        Ref.LongRef longRef5 = (Ref.LongRef) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$3;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$2;
        PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> function24 = (Function2) dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        f2 = f4;
        pointerDirectionConfig = pointerDirectionConfig4;
        longRef2 = longRef5;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        j2 = j6;
        function22 = function24;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
        size = changes3.size();
        int i72 = 0;
        i2 = 0;
        while (true) {
            if (i2 < size) {
            }
            i2 = i3 + 1;
            j2 = j3;
            pointerEventPass2 = pointerEventPass;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x013e -> B:20:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0183 -> B:56:0x018a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01af -> B:60:0x0193). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: awaitVerticalTouchSlopOrCancellation-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m337awaitVerticalTouchSlopOrCancellationjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
        PointerDirectionConfig pointerDirectionConfig;
        Ref.LongRef longRef;
        float f;
        DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12;
        long jM1834getZeroF1C5BW0;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function2<? super PointerInputChange, ? super Float, Unit> function22;
        Ref.LongRef longRef2;
        PointerDirectionConfig pointerDirectionConfig2;
        long j2;
        int size;
        int i;
        PointerEventPass pointerEventPass;
        long j3;
        Object obj;
        PointerInputChange pointerInputChange;
        Object obj2;
        int i2;
        Object objAwaitPointerEvent$default;
        if (continuation instanceof DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) {
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 = (DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) continuation;
            int i3 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 = new DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.label;
        int i5 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            int iM3276getTouchT8wyACA = PointerType.INSTANCE.m3276getTouchT8wyACA();
            PointerDirectionConfig pointerDirectionConfig3 = VerticalPointerDirectionConfig;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
                return null;
            }
            float fM343pointerSlopE8SPZFQ = m343pointerSlopE8SPZFQ(awaitPointerEventScope.getViewConfiguration(), iM3276getTouchT8wyACA);
            Ref.LongRef longRef3 = new Ref.LongRef();
            longRef3.element = j;
            pointerDirectionConfig = pointerDirectionConfig3;
            longRef = longRef3;
            f = fM343pointerSlopE8SPZFQ;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
            awaitPointerEventScope2 = awaitPointerEventScope;
            function22 = function2;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.J$0;
            f = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.F$0;
            pointerInputChange = (PointerInputChange) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$4;
            Ref.LongRef longRef4 = (Ref.LongRef) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$3;
            AwaitPointerEventScope awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$2;
            PointerDirectionConfig pointerDirectionConfig4 = (PointerDirectionConfig) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$1;
            Function2<? super PointerInputChange, ? super Float, Unit> function23 = (Function2) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$0;
            ResultKt.throwOnFailure(obj3);
            pointerEventPass = null;
            char c = 2;
            DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
            jM1834getZeroF1C5BW0 = j4;
            awaitPointerEventScope2 = awaitPointerEventScope3;
            function22 = function23;
            longRef = longRef4;
            pointerDirectionConfig = pointerDirectionConfig4;
            if (!pointerInputChange.isConsumed()) {
                return pointerEventPass;
            }
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$13;
            pointerEventPass2 = pointerEventPass;
            i5 = 1;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$0 = function22;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$3 = longRef;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.F$0 = f;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.label = i5;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12, i5, pointerEventPass2);
            if (objAwaitPointerEvent$default != coroutine_suspended) {
                long j5 = jM1834getZeroF1C5BW0;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12;
                obj3 = objAwaitPointerEvent$default;
                longRef2 = longRef;
                pointerDirectionConfig2 = pointerDirectionConfig;
                j2 = j5;
                PointerEvent pointerEvent = (PointerEvent) obj3;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                size = changes.size();
                int i6 = 0;
                i = 0;
                while (true) {
                    if (i < size) {
                        pointerEventPass = pointerEventPass2;
                        j3 = j2;
                        obj = pointerEventPass;
                        break;
                    }
                    obj = changes.get(i);
                    i2 = i;
                    pointerEventPass = pointerEventPass2;
                    j3 = j2;
                    if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef2.element)) {
                        break;
                    }
                    i = i2 + 1;
                    j2 = j3;
                    pointerEventPass2 = pointerEventPass;
                }
                pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange != null || pointerInputChange.isConsumed()) {
                    return pointerEventPass;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    long jM1823plusMKHz9U = Offset.m1823plusMKHz9U(j3, Offset.m1822minusMKHz9U(pointerInputChange.getPosition(), pointerInputChange.getPreviousPosition()));
                    if (pointerDirectionConfig2.mo345calculateDeltaChangek4lQ0M(jM1823plusMKHz9U) < f) {
                        PointerEventPass pointerEventPass3 = PointerEventPass.Final;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$0 = function22;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$1 = pointerDirectionConfig2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$3 = longRef2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$4 = pointerInputChange;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.F$0 = f;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.J$0 = jM1823plusMKHz9U;
                        c = 2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.label = 2;
                        if (awaitPointerEventScope2.awaitPointerEvent(pointerEventPass3, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1) != coroutine_suspended) {
                            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$13 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
                            jM1834getZeroF1C5BW0 = jM1823plusMKHz9U;
                            pointerDirectionConfig = pointerDirectionConfig2;
                            longRef = longRef2;
                            if (!pointerInputChange.isConsumed()) {
                            }
                        }
                    } else {
                        function22.invoke(pointerInputChange, Boxing.boxFloat(Offset.m1819getYimpl(pointerDirectionConfig2.mo346calculatePostSlopOffset8S9VItk(jM1823plusMKHz9U, f))));
                        if (pointerInputChange.isConsumed()) {
                            return pointerInputChange;
                        }
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
                        jM1834getZeroF1C5BW0 = Offset.INSTANCE.m1834getZeroF1C5BW0();
                        pointerDirectionConfig = pointerDirectionConfig2;
                        longRef = longRef2;
                        pointerEventPass2 = pointerEventPass;
                        i5 = 1;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$0 = function22;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$3 = longRef;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.F$0 = f;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                        dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.label = i5;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12, i5, pointerEventPass2);
                        if (objAwaitPointerEvent$default != coroutine_suspended) {
                        }
                    }
                } else {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i6 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i6);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i6++;
                    }
                    PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                    if (pointerInputChange2 == null) {
                        return pointerEventPass;
                    }
                    longRef2.element = pointerInputChange2.getId();
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1;
                    pointerDirectionConfig = pointerDirectionConfig2;
                    longRef = longRef2;
                    pointerEventPass2 = pointerEventPass;
                    i5 = 1;
                    jM1834getZeroF1C5BW0 = j3;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$0 = function22;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$1 = pointerDirectionConfig;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$2 = awaitPointerEventScope2;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$3 = longRef;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.L$4 = pointerEventPass2;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.F$0 = f;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.J$0 = jM1834getZeroF1C5BW0;
                    dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12.label = i5;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope2, pointerEventPass2, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$12, i5, pointerEventPass2);
                    if (objAwaitPointerEvent$default != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        long j6 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.J$0;
        f = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.F$0;
        Ref.LongRef longRef5 = (Ref.LongRef) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$3;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$2;
        pointerDirectionConfig2 = (PointerDirectionConfig) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$1;
        Function2<? super PointerInputChange, ? super Float, Unit> function24 = (Function2) dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.L$0;
        ResultKt.throwOnFailure(obj3);
        longRef2 = longRef5;
        awaitPointerEventScope2 = awaitPointerEventScope4;
        j2 = j6;
        function22 = function24;
        PointerEvent pointerEvent2 = (PointerEvent) obj3;
        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
        size = changes3.size();
        int i62 = 0;
        i = 0;
        while (true) {
            if (i < size) {
            }
            i = i2 + 1;
            j2 = j3;
            pointerEventPass2 = pointerEventPass;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            return pointerEventPass;
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
        }
    }

    @Nullable
    public static final Object detectDragGestures(@NotNull PointerInputScope pointerInputScope, @NotNull Function1<? super Offset, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super Offset, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass5(function1, function2, function02, function0, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectDragGestures$default(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                    m347invokek4lQ0M(offset.getPackedValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m347invokek4lQ0M(long j) {
                }
            };
        }
        if ((i & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function02 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function03 = function02;
        return detectDragGestures(pointerInputScope, function1, function0, function03, function2, continuation);
    }

    @Nullable
    public static final Object detectDragGesturesAfterLongPress(@NotNull PointerInputScope pointerInputScope, @NotNull Function1<? super Offset, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super Offset, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C07205(function1, function0, function02, function2, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectDragGesturesAfterLongPress$default(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                    m348invokek4lQ0M(offset.getPackedValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m348invokek4lQ0M(long j) {
                }
            };
        }
        if ((i & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function02 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function03 = function02;
        return detectDragGesturesAfterLongPress(pointerInputScope, function1, function0, function03, function2, continuation);
    }

    @Nullable
    public static final Object detectHorizontalDragGestures(@NotNull PointerInputScope pointerInputScope, @NotNull Function1<? super Offset, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C07245(function1, function2, function0, function02, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectHorizontalDragGestures$default(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                    m349invokek4lQ0M(offset.getPackedValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m349invokek4lQ0M(long j) {
                }
            };
        }
        if ((i & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function02 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function03 = function02;
        return detectHorizontalDragGestures(pointerInputScope, function1, function0, function03, function2, continuation);
    }

    @Nullable
    public static final Object detectVerticalDragGestures(@NotNull PointerInputScope pointerInputScope, @NotNull Function1<? super Offset, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function02, @NotNull Function2<? super PointerInputChange, ? super Float, Unit> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new C07285(function1, function2, function0, function02, null), continuation);
        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
    }

    public static /* synthetic */ Object detectVerticalDragGestures$default(PointerInputScope pointerInputScope, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Offset offset) {
                    m350invokek4lQ0M(offset.getPackedValue());
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m350invokek4lQ0M(long j) {
                }
            };
        }
        if ((i & 2) != 0) {
            function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 4) != 0) {
            function02 = new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        Function0 function03 = function02;
        return detectVerticalDragGestures(pointerInputScope, function1, function0, function03, function2, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0104, code lost:
    
        if (r0 != false) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00d0, B:46:0x00fa], limit reached: 59 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008d -> B:23:0x0093). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: drag-VnAYq1g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m338dragVnAYq1g(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Function1<? super PointerInputChange, Boolean> function12, @NotNull Function1<? super PointerInputChange, Boolean> function13, @NotNull Continuation<? super PointerInputChange> continuation) {
        DragGestureDetectorKt$drag$2 dragGestureDetectorKt$drag$2;
        long id;
        AwaitPointerEventScope awaitPointerEventScope2;
        Function1<? super PointerInputChange, Boolean> function14;
        Function1<? super PointerInputChange, Boolean> function15;
        DragGestureDetectorKt$drag$2 dragGestureDetectorKt$drag$22;
        Function1<? super PointerInputChange, Unit> function16;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope3;
        Object objAwaitPointerEvent$default;
        PointerEventPass pointerEventPass;
        Object obj;
        Object obj2;
        PointerInputChange pointerInputChange;
        int i;
        if (continuation instanceof DragGestureDetectorKt$drag$2) {
            dragGestureDetectorKt$drag$2 = (DragGestureDetectorKt$drag$2) continuation;
            int i2 = dragGestureDetectorKt$drag$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$drag$2.label = i2 - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$drag$2 = new DragGestureDetectorKt$drag$2(continuation);
            }
        }
        Object obj3 = dragGestureDetectorKt$drag$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dragGestureDetectorKt$drag$2.label;
        int i4 = 1;
        PointerEventPass pointerEventPass2 = null;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj3);
            id = j;
            if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
                return null;
            }
            awaitPointerEventScope2 = awaitPointerEventScope;
            function14 = function12;
            function15 = function13;
            dragGestureDetectorKt$drag$22 = dragGestureDetectorKt$drag$2;
            function16 = function1;
            longRef = new Ref.LongRef();
            longRef.element = id;
            awaitPointerEventScope3 = awaitPointerEventScope2;
            dragGestureDetectorKt$drag$22.L$0 = awaitPointerEventScope2;
            dragGestureDetectorKt$drag$22.L$1 = function16;
            dragGestureDetectorKt$drag$22.L$2 = function14;
            dragGestureDetectorKt$drag$22.L$3 = function15;
            dragGestureDetectorKt$drag$22.L$4 = awaitPointerEventScope3;
            dragGestureDetectorKt$drag$22.L$5 = longRef;
            dragGestureDetectorKt$drag$22.label = i4;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass2, dragGestureDetectorKt$drag$22, i4, pointerEventPass2);
            if (objAwaitPointerEvent$default == coroutine_suspended) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$drag$2.L$5;
            awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$drag$2.L$4;
            Function1<? super PointerInputChange, Boolean> function17 = (Function1) dragGestureDetectorKt$drag$2.L$3;
            Function1<? super PointerInputChange, Boolean> function18 = (Function1) dragGestureDetectorKt$drag$2.L$2;
            Function1<? super PointerInputChange, Unit> function19 = (Function1) dragGestureDetectorKt$drag$2.L$1;
            AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$drag$2.L$0;
            ResultKt.throwOnFailure(obj3);
            dragGestureDetectorKt$drag$22 = dragGestureDetectorKt$drag$2;
            function16 = function19;
            Ref.LongRef longRef3 = longRef2;
            function14 = function18;
            function15 = function17;
            PointerEvent pointerEvent = (PointerEvent) obj3;
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            int i5 = 0;
            while (true) {
                if (i5 < size) {
                    pointerEventPass = pointerEventPass2;
                    obj = pointerEventPass;
                    break;
                }
                obj = changes.get(i5);
                pointerEventPass = pointerEventPass2;
                i = i5;
                if (PointerId.m3179equalsimpl0(((PointerInputChange) obj).getId(), longRef3.element)) {
                    break;
                }
                i5 = i + 1;
                pointerEventPass2 = pointerEventPass;
            }
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size2) {
                            obj2 = pointerEventPass;
                            break;
                        }
                        obj2 = changes2.get(i6);
                        if (((PointerInputChange) obj2).getPressed()) {
                            break;
                        }
                        i6++;
                    }
                    PointerInputChange pointerInputChange3 = (PointerInputChange) obj2;
                    pointerInputChange = pointerInputChange2;
                    if (pointerInputChange3 != null) {
                        longRef3.element = pointerInputChange3.getId();
                        awaitPointerEventScope2 = awaitPointerEventScope4;
                        pointerEventPass2 = pointerEventPass;
                        i4 = 1;
                        longRef = longRef3;
                        dragGestureDetectorKt$drag$22.L$0 = awaitPointerEventScope2;
                        dragGestureDetectorKt$drag$22.L$1 = function16;
                        dragGestureDetectorKt$drag$22.L$2 = function14;
                        dragGestureDetectorKt$drag$22.L$3 = function15;
                        dragGestureDetectorKt$drag$22.L$4 = awaitPointerEventScope3;
                        dragGestureDetectorKt$drag$22.L$5 = longRef;
                        dragGestureDetectorKt$drag$22.label = i4;
                        objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass2, dragGestureDetectorKt$drag$22, i4, pointerEventPass2);
                        if (objAwaitPointerEvent$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Ref.LongRef longRef4 = longRef;
                        awaitPointerEventScope4 = awaitPointerEventScope2;
                        obj3 = objAwaitPointerEvent$default;
                        longRef3 = longRef4;
                        PointerEvent pointerEvent2 = (PointerEvent) obj3;
                        List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                        int size3 = changes3.size();
                        int i52 = 0;
                        while (true) {
                            if (i52 < size3) {
                            }
                            i52 = i + 1;
                            pointerEventPass2 = pointerEventPass;
                        }
                        PointerInputChange pointerInputChange22 = (PointerInputChange) obj;
                        if (pointerInputChange22 == null) {
                            pointerInputChange = pointerEventPass;
                        }
                    }
                } else {
                    boolean zBooleanValue = function14.invoke(pointerInputChange22).booleanValue();
                    pointerInputChange = pointerInputChange22;
                }
            }
            if (pointerInputChange == 0 || function15.invoke(pointerInputChange).booleanValue()) {
                return pointerEventPass;
            }
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                return pointerInputChange;
            }
            function16.invoke(pointerInputChange);
            id = pointerInputChange.getId();
            awaitPointerEventScope2 = awaitPointerEventScope4;
            pointerEventPass2 = pointerEventPass;
            i4 = 1;
            longRef = new Ref.LongRef();
            longRef.element = id;
            awaitPointerEventScope3 = awaitPointerEventScope2;
            dragGestureDetectorKt$drag$22.L$0 = awaitPointerEventScope2;
            dragGestureDetectorKt$drag$22.L$1 = function16;
            dragGestureDetectorKt$drag$22.L$2 = function14;
            dragGestureDetectorKt$drag$22.L$3 = function15;
            dragGestureDetectorKt$drag$22.L$4 = awaitPointerEventScope3;
            dragGestureDetectorKt$drag$22.L$5 = longRef;
            dragGestureDetectorKt$drag$22.label = i4;
            objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, pointerEventPass2, dragGestureDetectorKt$drag$22, i4, pointerEventPass2);
            if (objAwaitPointerEvent$default == coroutine_suspended) {
            }
        }
    }

    /* renamed from: drag-VnAYq1g$$forInline, reason: not valid java name */
    private static final Object m339dragVnAYq1g$$forInline(AwaitPointerEventScope awaitPointerEventScope, long j, Function1<? super PointerInputChange, Unit> function1, Function1<? super PointerInputChange, Boolean> function12, Function1<? super PointerInputChange, Boolean> function13, Continuation<? super PointerInputChange> continuation) {
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        PointerInputChange pointerInputChange3;
        if (m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), j)) {
            return null;
        }
        while (true) {
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = j;
            while (true) {
                int i = 0;
                InlineMarker.mark(0);
                Object objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, continuation, 1, null);
                InlineMarker.mark(1);
                PointerEvent pointerEvent = (PointerEvent) objAwaitPointerEvent$default;
                List<PointerInputChange> changes = pointerEvent.getChanges();
                int size = changes.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        pointerInputChange = null;
                        break;
                    }
                    pointerInputChange = changes.get(i2);
                    if (Boolean.valueOf(PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef.element)).booleanValue()) {
                        break;
                    }
                    i2++;
                }
                pointerInputChange2 = pointerInputChange;
                if (pointerInputChange2 == null) {
                    pointerInputChange2 = null;
                    break;
                }
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                    List<PointerInputChange> changes2 = pointerEvent.getChanges();
                    int size2 = changes2.size();
                    while (true) {
                        if (i >= size2) {
                            pointerInputChange3 = null;
                            break;
                        }
                        pointerInputChange3 = changes2.get(i);
                        if (Boolean.valueOf(pointerInputChange3.getPressed()).booleanValue()) {
                            break;
                        }
                        i++;
                    }
                    PointerInputChange pointerInputChange4 = pointerInputChange3;
                    if (pointerInputChange4 == null) {
                        break;
                    }
                    longRef.element = pointerInputChange4.getId();
                } else if (function12.invoke(pointerInputChange2).booleanValue()) {
                    break;
                }
            }
            if (pointerInputChange2 == null || function13.invoke(pointerInputChange2).booleanValue()) {
                return null;
            }
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                return pointerInputChange2;
            }
            function1.invoke(pointerInputChange2);
            j = pointerInputChange2.getId();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: drag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m340dragjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Continuation<? super Boolean> continuation) {
        DragGestureDetectorKt$drag$1 dragGestureDetectorKt$drag$1;
        PointerInputChange pointerInputChange;
        if (continuation instanceof DragGestureDetectorKt$drag$1) {
            dragGestureDetectorKt$drag$1 = (DragGestureDetectorKt$drag$1) continuation;
            int i = dragGestureDetectorKt$drag$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$drag$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$drag$1 = new DragGestureDetectorKt$drag$1(continuation);
            }
        }
        Object objM326awaitDragOrCancellationrnUCldI = dragGestureDetectorKt$drag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$drag$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM326awaitDragOrCancellationrnUCldI);
            dragGestureDetectorKt$drag$1.L$0 = awaitPointerEventScope;
            dragGestureDetectorKt$drag$1.L$1 = function1;
            dragGestureDetectorKt$drag$1.label = 1;
            objM326awaitDragOrCancellationrnUCldI = m326awaitDragOrCancellationrnUCldI(awaitPointerEventScope, j, dragGestureDetectorKt$drag$1);
            if (objM326awaitDragOrCancellationrnUCldI == coroutine_suspended) {
            }
            pointerInputChange = (PointerInputChange) objM326awaitDragOrCancellationrnUCldI;
            if (pointerInputChange == null) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function1<? super PointerInputChange, Unit> function12 = (Function1) dragGestureDetectorKt$drag$1.L$1;
            AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) dragGestureDetectorKt$drag$1.L$0;
            ResultKt.throwOnFailure(objM326awaitDragOrCancellationrnUCldI);
            function1 = function12;
            awaitPointerEventScope = awaitPointerEventScope2;
            pointerInputChange = (PointerInputChange) objM326awaitDragOrCancellationrnUCldI;
            if (pointerInputChange == null) {
                if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    return Boxing.boxBoolean(true);
                }
                function1.invoke(pointerInputChange);
                j = pointerInputChange.getId();
                dragGestureDetectorKt$drag$1.L$0 = awaitPointerEventScope;
                dragGestureDetectorKt$drag$1.L$1 = function1;
                dragGestureDetectorKt$drag$1.label = 1;
                objM326awaitDragOrCancellationrnUCldI = m326awaitDragOrCancellationrnUCldI(awaitPointerEventScope, j, dragGestureDetectorKt$drag$1);
                if (objM326awaitDragOrCancellationrnUCldI == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pointerInputChange = (PointerInputChange) objM326awaitDragOrCancellationrnUCldI;
                if (pointerInputChange == null) {
                    return Boxing.boxBoolean(false);
                }
            }
        }
    }

    @NotNull
    public static final PointerDirectionConfig getBidirectionalPointerDirectionConfig() {
        return BidirectionalPointerDirectionConfig;
    }

    @NotNull
    public static final PointerDirectionConfig getHorizontalPointerDirectionConfig() {
        return HorizontalPointerDirectionConfig;
    }

    @NotNull
    public static final PointerDirectionConfig getVerticalPointerDirectionConfig() {
        return VerticalPointerDirectionConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e9, code lost:
    
        if ((androidx.compose.ui.geometry.Offset.m1818getXimpl(androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r13)) == 0.0f) == false) goto L51;
     */
    /* JADX WARN: Path cross not found for [B:46:0x00d9, B:35:0x00b0], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:23:0x007e). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: horizontalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m341horizontalDragjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Continuation<? super Boolean> continuation) {
        DragGestureDetectorKt$horizontalDrag$1 dragGestureDetectorKt$horizontalDrag$1;
        long id;
        AwaitPointerEventScope awaitPointerEventScope2;
        DragGestureDetectorKt$horizontalDrag$1 dragGestureDetectorKt$horizontalDrag$12;
        Function1<? super PointerInputChange, Unit> function12;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope3;
        Object objAwaitPointerEvent$default;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof DragGestureDetectorKt$horizontalDrag$1) {
            dragGestureDetectorKt$horizontalDrag$1 = (DragGestureDetectorKt$horizontalDrag$1) continuation;
            int i = dragGestureDetectorKt$horizontalDrag$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$horizontalDrag$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$horizontalDrag$1 = new DragGestureDetectorKt$horizontalDrag$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$horizontalDrag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$horizontalDrag$1.label;
        int i3 = 1;
        PointerInputChange pointerInputChange3 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            id = j;
            if (!m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
                awaitPointerEventScope2 = awaitPointerEventScope;
                dragGestureDetectorKt$horizontalDrag$12 = dragGestureDetectorKt$horizontalDrag$1;
                function12 = function1;
                longRef = new Ref.LongRef();
                longRef.element = id;
                awaitPointerEventScope3 = awaitPointerEventScope2;
                dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
                dragGestureDetectorKt$horizontalDrag$12.L$1 = awaitPointerEventScope2;
                dragGestureDetectorKt$horizontalDrag$12.L$2 = awaitPointerEventScope3;
                dragGestureDetectorKt$horizontalDrag$12.L$3 = longRef;
                dragGestureDetectorKt$horizontalDrag$12.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$horizontalDrag$12, i3, null);
                if (objAwaitPointerEvent$default == coroutine_suspended) {
                }
            }
            return Boxing.boxBoolean(pointerInputChange3 == null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$horizontalDrag$1.L$3;
        awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$horizontalDrag$1.L$2;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$horizontalDrag$1.L$1;
        Function1<? super PointerInputChange, Unit> function13 = (Function1) dragGestureDetectorKt$horizontalDrag$1.L$0;
        ResultKt.throwOnFailure(obj);
        dragGestureDetectorKt$horizontalDrag$12 = dragGestureDetectorKt$horizontalDrag$1;
        function12 = function13;
        longRef = longRef2;
        PointerEvent pointerEvent = (PointerEvent) obj;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = changes.get(i4);
            if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef.element)) {
                break;
            }
            i4++;
        }
        PointerInputChange pointerInputChange4 = pointerInputChange;
        if (pointerInputChange4 == null) {
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange4)) {
                List<PointerInputChange> changes2 = pointerEvent.getChanges();
                int size2 = changes2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        pointerInputChange2 = null;
                        break;
                    }
                    pointerInputChange2 = changes2.get(i5);
                    if (pointerInputChange2.getPressed()) {
                        break;
                    }
                    i5++;
                }
                PointerInputChange pointerInputChange5 = pointerInputChange2;
                if (pointerInputChange5 != null) {
                    longRef.element = pointerInputChange5.getId();
                    awaitPointerEventScope2 = awaitPointerEventScope4;
                    i3 = 1;
                    dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
                    dragGestureDetectorKt$horizontalDrag$12.L$1 = awaitPointerEventScope2;
                    dragGestureDetectorKt$horizontalDrag$12.L$2 = awaitPointerEventScope3;
                    dragGestureDetectorKt$horizontalDrag$12.L$3 = longRef;
                    dragGestureDetectorKt$horizontalDrag$12.label = i3;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$horizontalDrag$12, i3, null);
                    if (objAwaitPointerEvent$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    awaitPointerEventScope4 = awaitPointerEventScope2;
                    obj = objAwaitPointerEvent$default;
                    PointerEvent pointerEvent2 = (PointerEvent) obj;
                    List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                    int size3 = changes3.size();
                    int i42 = 0;
                    while (true) {
                        if (i42 < size3) {
                        }
                        i42++;
                    }
                    PointerInputChange pointerInputChange42 = pointerInputChange;
                    if (pointerInputChange42 == null) {
                        pointerInputChange42 = null;
                    }
                }
            }
        }
        if (pointerInputChange42 != null && !pointerInputChange42.isConsumed()) {
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange42)) {
                pointerInputChange3 = pointerInputChange42;
            } else {
                function12.invoke(pointerInputChange42);
                awaitPointerEventScope2 = awaitPointerEventScope4;
                id = pointerInputChange42.getId();
                i3 = 1;
                longRef = new Ref.LongRef();
                longRef.element = id;
                awaitPointerEventScope3 = awaitPointerEventScope2;
                dragGestureDetectorKt$horizontalDrag$12.L$0 = function12;
                dragGestureDetectorKt$horizontalDrag$12.L$1 = awaitPointerEventScope2;
                dragGestureDetectorKt$horizontalDrag$12.L$2 = awaitPointerEventScope3;
                dragGestureDetectorKt$horizontalDrag$12.L$3 = longRef;
                dragGestureDetectorKt$horizontalDrag$12.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$horizontalDrag$12, i3, null);
                if (objAwaitPointerEvent$default == coroutine_suspended) {
                }
            }
        }
        return Boxing.boxBoolean(pointerInputChange3 == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: isPointerUp-DmW0f2w, reason: not valid java name */
    public static final boolean m342isPointerUpDmW0f2w(PointerEvent pointerEvent, long j) {
        PointerInputChange pointerInputChange;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = changes.get(i);
            if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), j)) {
                break;
            }
            i++;
        }
        PointerInputChange pointerInputChange2 = pointerInputChange;
        if (pointerInputChange2 != null && pointerInputChange2.getPressed()) {
            z = true;
        }
        return true ^ z;
    }

    /* renamed from: pointerSlop-E8SPZFQ, reason: not valid java name */
    public static final float m343pointerSlopE8SPZFQ(@NotNull ViewConfiguration viewConfiguration, int i) {
        return PointerType.m3269equalsimpl0(i, PointerType.INSTANCE.m3274getMouseT8wyACA()) ? viewConfiguration.getTouchSlop() * mouseToTouchSlopRatio : viewConfiguration.getTouchSlop();
    }

    @NotNull
    public static final PointerDirectionConfig toPointerDirectionConfig(@NotNull Orientation orientation) {
        return orientation == Orientation.Vertical ? VerticalPointerDirectionConfig : HorizontalPointerDirectionConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e9, code lost:
    
        if ((androidx.compose.ui.geometry.Offset.m1819getYimpl(androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r13)) == 0.0f) == false) goto L51;
     */
    /* JADX WARN: Path cross not found for [B:46:0x00d9, B:35:0x00b0], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0079 -> B:23:0x007e). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: verticalDrag-jO51t88, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m344verticalDragjO51t88(@NotNull AwaitPointerEventScope awaitPointerEventScope, long j, @NotNull Function1<? super PointerInputChange, Unit> function1, @NotNull Continuation<? super Boolean> continuation) {
        DragGestureDetectorKt$verticalDrag$1 dragGestureDetectorKt$verticalDrag$1;
        long id;
        AwaitPointerEventScope awaitPointerEventScope2;
        DragGestureDetectorKt$verticalDrag$1 dragGestureDetectorKt$verticalDrag$12;
        Function1<? super PointerInputChange, Unit> function12;
        Ref.LongRef longRef;
        AwaitPointerEventScope awaitPointerEventScope3;
        Object objAwaitPointerEvent$default;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        if (continuation instanceof DragGestureDetectorKt$verticalDrag$1) {
            dragGestureDetectorKt$verticalDrag$1 = (DragGestureDetectorKt$verticalDrag$1) continuation;
            int i = dragGestureDetectorKt$verticalDrag$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dragGestureDetectorKt$verticalDrag$1.label = i - Integer.MIN_VALUE;
            } else {
                dragGestureDetectorKt$verticalDrag$1 = new DragGestureDetectorKt$verticalDrag$1(continuation);
            }
        }
        Object obj = dragGestureDetectorKt$verticalDrag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dragGestureDetectorKt$verticalDrag$1.label;
        int i3 = 1;
        PointerInputChange pointerInputChange3 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            id = j;
            if (!m342isPointerUpDmW0f2w(awaitPointerEventScope.getCurrentEvent(), id)) {
                awaitPointerEventScope2 = awaitPointerEventScope;
                dragGestureDetectorKt$verticalDrag$12 = dragGestureDetectorKt$verticalDrag$1;
                function12 = function1;
                longRef = new Ref.LongRef();
                longRef.element = id;
                awaitPointerEventScope3 = awaitPointerEventScope2;
                dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
                dragGestureDetectorKt$verticalDrag$12.L$1 = awaitPointerEventScope2;
                dragGestureDetectorKt$verticalDrag$12.L$2 = awaitPointerEventScope3;
                dragGestureDetectorKt$verticalDrag$12.L$3 = longRef;
                dragGestureDetectorKt$verticalDrag$12.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$verticalDrag$12, i3, null);
                if (objAwaitPointerEvent$default == coroutine_suspended) {
                }
            }
            return Boxing.boxBoolean(pointerInputChange3 == null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Ref.LongRef longRef2 = (Ref.LongRef) dragGestureDetectorKt$verticalDrag$1.L$3;
        awaitPointerEventScope3 = (AwaitPointerEventScope) dragGestureDetectorKt$verticalDrag$1.L$2;
        AwaitPointerEventScope awaitPointerEventScope4 = (AwaitPointerEventScope) dragGestureDetectorKt$verticalDrag$1.L$1;
        Function1<? super PointerInputChange, Unit> function13 = (Function1) dragGestureDetectorKt$verticalDrag$1.L$0;
        ResultKt.throwOnFailure(obj);
        dragGestureDetectorKt$verticalDrag$12 = dragGestureDetectorKt$verticalDrag$1;
        function12 = function13;
        longRef = longRef2;
        PointerEvent pointerEvent = (PointerEvent) obj;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                pointerInputChange = null;
                break;
            }
            pointerInputChange = changes.get(i4);
            if (PointerId.m3179equalsimpl0(pointerInputChange.getId(), longRef.element)) {
                break;
            }
            i4++;
        }
        PointerInputChange pointerInputChange4 = pointerInputChange;
        if (pointerInputChange4 == null) {
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange4)) {
                List<PointerInputChange> changes2 = pointerEvent.getChanges();
                int size2 = changes2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size2) {
                        pointerInputChange2 = null;
                        break;
                    }
                    pointerInputChange2 = changes2.get(i5);
                    if (pointerInputChange2.getPressed()) {
                        break;
                    }
                    i5++;
                }
                PointerInputChange pointerInputChange5 = pointerInputChange2;
                if (pointerInputChange5 != null) {
                    longRef.element = pointerInputChange5.getId();
                    awaitPointerEventScope2 = awaitPointerEventScope4;
                    i3 = 1;
                    dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
                    dragGestureDetectorKt$verticalDrag$12.L$1 = awaitPointerEventScope2;
                    dragGestureDetectorKt$verticalDrag$12.L$2 = awaitPointerEventScope3;
                    dragGestureDetectorKt$verticalDrag$12.L$3 = longRef;
                    dragGestureDetectorKt$verticalDrag$12.label = i3;
                    objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$verticalDrag$12, i3, null);
                    if (objAwaitPointerEvent$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    awaitPointerEventScope4 = awaitPointerEventScope2;
                    obj = objAwaitPointerEvent$default;
                    PointerEvent pointerEvent2 = (PointerEvent) obj;
                    List<PointerInputChange> changes3 = pointerEvent2.getChanges();
                    int size3 = changes3.size();
                    int i42 = 0;
                    while (true) {
                        if (i42 < size3) {
                        }
                        i42++;
                    }
                    PointerInputChange pointerInputChange42 = pointerInputChange;
                    if (pointerInputChange42 == null) {
                        pointerInputChange42 = null;
                    }
                }
            }
        }
        if (pointerInputChange42 != null && !pointerInputChange42.isConsumed()) {
            if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange42)) {
                pointerInputChange3 = pointerInputChange42;
            } else {
                function12.invoke(pointerInputChange42);
                awaitPointerEventScope2 = awaitPointerEventScope4;
                id = pointerInputChange42.getId();
                i3 = 1;
                longRef = new Ref.LongRef();
                longRef.element = id;
                awaitPointerEventScope3 = awaitPointerEventScope2;
                dragGestureDetectorKt$verticalDrag$12.L$0 = function12;
                dragGestureDetectorKt$verticalDrag$12.L$1 = awaitPointerEventScope2;
                dragGestureDetectorKt$verticalDrag$12.L$2 = awaitPointerEventScope3;
                dragGestureDetectorKt$verticalDrag$12.L$3 = longRef;
                dragGestureDetectorKt$verticalDrag$12.label = i3;
                objAwaitPointerEvent$default = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope3, null, dragGestureDetectorKt$verticalDrag$12, i3, null);
                if (objAwaitPointerEvent$default == coroutine_suspended) {
                }
            }
        }
        return Boxing.boxBoolean(pointerInputChange3 == null);
    }
}
