package com.heytap.sports.cast.watch.protocol;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.call.CallException;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.heytap.sports.cast.watch.protocol.b;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.AssembledSportRecord;
import com.oplus.aiunit.vision.CastTrackBatch;
import com.oplus.aiunit.vision.GoalRemindSnapshot;
import com.oplus.aiunit.vision.RecordingStateSnapshot;
import com.oplus.aiunit.vision.ReverseStartRequest;
import com.oplus.aiunit.vision.ReverseStartSportResult;
import com.oplus.aiunit.vision.SessionBindingAttempt;
import com.oplus.aiunit.vision.SportSessionEnvelope;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.StatsRecordAssembleResult;
import com.oplus.aiunit.vision.WatchSportStatusNotify;
import com.oplus.aiunit.vision.a5c;
import com.oplus.aiunit.vision.d3k;
import com.oplus.aiunit.vision.eth;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gth;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.hxk;
import com.oplus.aiunit.vision.m25;
import com.oplus.aiunit.vision.qc0;
import com.oplus.aiunit.vision.r1k;
import com.oplus.aiunit.vision.s4c;
import com.oplus.aiunit.vision.txk;
import com.oplus.aiunit.vision.x3h;
import com.oplus.aiunit.vision.y2k;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000è\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0006*\fä\u0001è\u0001ì\u0001ð\u0001ô\u0001ø\u0001\b\u0007\u0018\u0000 ü\u00012\u00020\u0001:\u0002º\u0001B1\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u001fH\u0082@¢\u0006\u0004\b!\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010#H\u0082@¢\u0006\u0004\b$\u0010\"J5\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\b\b\u0002\u0010&\u001a\u00020%2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b'\u0010(J1\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c2\u0006\u0010*\u001a\u00020)2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b,\u0010-J6\u00100\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u001e\u0010/\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00040\u0002H\u0082@¢\u0006\u0004\b0\u00101J<\u00102\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2$\u0010/\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001c0\u0002H\u0082@¢\u0006\u0004\b2\u00101J)\u00108\u001a\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u00020%H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010>\u001a\u00020%2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020%2\u0006\u0010\r\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bE\u0010DJ\u001f\u0010I\u001a\u00020\u00042\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020%H\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0004H\u0002¢\u0006\u0004\bK\u0010DJ\u000f\u0010L\u001a\u00020\u0004H\u0002¢\u0006\u0004\bL\u0010DJ\u0017\u0010O\u001a\u00020%2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJI\u0010U\u001a\u00020\u00042\u0006\u0010N\u001a\u00020M2\u0006\u0010Q\u001a\u0002052\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010R\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\bU\u0010VJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u00042\u0006\u0010H\u001a\u00020%H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\\\u0010DJ\u0017\u0010^\u001a\u00020\u00042\u0006\u0010]\u001a\u00020WH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00042\u0006\u0010`\u001a\u00020WH\u0002¢\u0006\u0004\ba\u0010_J\u0017\u0010b\u001a\u00020\u00042\u0006\u0010`\u001a\u00020WH\u0002¢\u0006\u0004\bb\u0010_J\u0017\u0010c\u001a\u00020\u00042\u0006\u0010`\u001a\u00020WH\u0002¢\u0006\u0004\bc\u0010_J\u001f\u0010f\u001a\u00020\u00042\u0006\u0010`\u001a\u00020W2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ'\u0010m\u001a\u00020+2\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020j2\u0006\u0010l\u001a\u00020)H\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020oH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010s\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020rH\u0002¢\u0006\u0004\bs\u0010tJ/\u0010u\u001a\u0004\u0018\u00010#2\u0006\u0010i\u001a\u00020#2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010j2\b\b\u0002\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020%2\u0006\u0010w\u001a\u00020\u001fH\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020%2\u0006\u0010{\u001a\u00020zH\u0002¢\u0006\u0004\b|\u0010}J.\u0010\u0080\u0001\u001a\u00020%2\u0006\u0010~\u001a\u0002052\u0006\u0010\u007f\u001a\u00020W2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u00020%2\u0006\u0010~\u001a\u000205H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020jH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001b\u0010\u0087\u0001\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00020jH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u0089\u0001\u001a\u00020%2\u0007\u0010\u0086\u0001\u001a\u00020jH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J%\u0010\u008e\u0001\u001a\u00020%2\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001a\u0010\u0090\u0001\u001a\u00020%2\u0006\u0010~\u001a\u000205H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0083\u0001J\u001a\u0010\u0091\u0001\u001a\u00020%2\u0006\u0010~\u001a\u000205H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0083\u0001J\u001c\u0010\u0092\u0001\u001a\u0002052\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001e\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u008d\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0012\u0010\u0096\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0012\u0010\u0098\u0001\u001a\u00020<H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001b\u0010\u009a\u0001\u001a\u00030\u008b\u00012\u0006\u0010~\u001a\u000205H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0012\u0010\u009c\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J3\u0010£\u0001\u001a\u00030¢\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0007\u0010 \u0001\u001a\u00020\u00142\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0013\u0010¦\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0013\u0010¨\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¨\u0001\u0010§\u0001J\u001c\u0010«\u0001\u001a\u00020%2\b\u0010ª\u0001\u001a\u00030©\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u000f\u0010\u00ad\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u00ad\u0001\u0010DJ\u000f\u0010®\u0001\u001a\u00020\u0004¢\u0006\u0005\b®\u0001\u0010DJ\u000f\u0010¯\u0001\u001a\u00020\u0004¢\u0006\u0005\b¯\u0001\u0010DJ\u001b\u0010°\u0001\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0012\u0010²\u0001\u001a\u00020\u000eH\u0086@¢\u0006\u0005\b²\u0001\u0010\"J'\u0010³\u0001\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0086@¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0012\u0010µ\u0001\u001a\u00020\u000eH\u0086@¢\u0006\u0005\bµ\u0001\u0010\"J\u0012\u0010¶\u0001\u001a\u00020\u000eH\u0086@¢\u0006\u0005\b¶\u0001\u0010\"J\u0014\u0010·\u0001\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0005\b·\u0001\u0010\"J+\u0010¸\u0001\u001a\u00020%2\u0006\u0010~\u001a\u0002052\u0007\u0010 \u0001\u001a\u00020\u00142\b\u0010ª\u0001\u001a\u00030©\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u001b\u0010º\u0001\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001a\u0010¼\u0001\u001a\u00020%2\u0006\u0010~\u001a\u000205H\u0000¢\u0006\u0006\b¼\u0001\u0010\u0083\u0001J\u0011\u0010½\u0001\u001a\u00020\u0004H\u0000¢\u0006\u0005\b½\u0001\u0010DJ\u000f\u0010¾\u0001\u001a\u00020\u0004¢\u0006\u0005\b¾\u0001\u0010DJ\u001a\u0010À\u0001\u001a\u00020%2\b\u0010ª\u0001\u001a\u00030¿\u0001¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0017\u0010Â\u0001\u001a\u00020\u00042\u0006\u0010]\u001a\u00020W¢\u0006\u0005\bÂ\u0001\u0010_R\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010Ã\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010Í\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÌ\u0001\u0010XR\u0019\u0010Ð\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0019\u0010Ó\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010×\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0018\u0010Û\u0001\u001a\u00030Ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0018\u0010ß\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010ã\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0018\u0010ç\u0001\u001a\u00030ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0018\u0010ë\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0018\u0010ï\u0001\u001a\u00030ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u0018\u0010ó\u0001\u001a\u00030ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0018\u0010÷\u0001\u001a\u00030ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010û\u0001\u001a\u00030ø\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001¨\u0006ý\u0001"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge;", "Lcom/oplus/aiunit/vision/x3h;", "Lkotlin/Function1;", "Lcom/heytap/sports/cast/watch/protocol/b;", "", "onEvent", "Lcom/oplus/aiunit/vision/r1k;", "mainDispatcher", "Lkotlinx/coroutines/CoroutineScope;", "requestScope", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/r1k;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", Constants.EXTRA_INTENT_ACTION, "Lcom/heytap/sports/cast/watch/protocol/d;", "onResult", "Y0", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndAction;", "endAction", "", "distanceMeters", "floorLayers", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSaveType;", "saveType", "j1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndAction;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseSaveType;Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/xmg;", "Lkotlin/Function0;", "K0", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "Lcom/oplus/aiunit/vision/wok;", "H0", "J0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;", "F0", "", "relaxStartLikeSportRequirement", "A0", "(ZLkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "Lcom/oplus/aiunit/vision/y3h;", "request", "Lcom/oplus/aiunit/vision/z3h;", "w1", "(Lcom/oplus/aiunit/vision/y3h;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", ExifInterface.GPS_DIRECTION_TRUE, "register", "c0", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;", "sync", "", "correctSeq", "sessionAccepted", "h1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorDataSync;JZ)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;", "stats", "Lcom/oplus/aiunit/vision/y6l;", "assembleResult", "q1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStatsData;Lcom/oplus/aiunit/vision/y6l;)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorRegisterAction;", "n1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorRegisterAction;)Z", "a0", "()V", "O0", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "connected", "q0", "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)V", "b0", "P0", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "m1", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "timeoutMs", "Lcom/heytap/health/connect/rawapi/call/CallException;", "onFailure", "onSuccess", "o1", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "Z", "()Ljava/lang/String;", "o0", "(Z)V", "S0", "reason", "j0", "(Ljava/lang/String;)V", "message", "w0", "y0", "z0", "", "throwable", "x0", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;", "response", "Lcom/oplus/aiunit/vision/r4i;", "bindingAttempt", "expectedRequest", "u1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$StartExerciseResponse;Lcom/oplus/aiunit/vision/r4i;Lcom/oplus/aiunit/vision/y3h;)Lcom/oplus/aiunit/vision/z3h;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;", "k0", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseControlResponse;)Lcom/heytap/sports/cast/watch/protocol/d;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;", "m0", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseEndResponse;)Lcom/heytap/sports/cast/watch/protocol/d;", "y", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;Lcom/oplus/aiunit/vision/r4i;Z)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseStateResponse;", "snapshot", "t0", "(Lcom/oplus/aiunit/vision/wok;)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;", "notify", "z", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorStatusNotify;)Z", "sessionId", "source", "f0", "(JLjava/lang/String;Lcom/oplus/aiunit/vision/r4i;)Z", "h0", "(J)Z", "e0", "()Lcom/oplus/aiunit/vision/r4i;", "attempt", "n0", "(Lcom/oplus/aiunit/vision/r4i;)V", "s0", "(Lcom/oplus/aiunit/vision/r4i;)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;", "header", "commandId", "x", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;I)Z", "r0", "v0", "D1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;)J", "l0", "(I)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;", "s1", "()Lcom/heytap/sports/cast/watch/protocol/d;", "r1", "()Lcom/oplus/aiunit/vision/y6l;", "G1", "(J)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;", "K1", "()I", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "endpoint", "sportType", "sportDurationSeconds", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportInfo;", "I1", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;ILjava/lang/Integer;)Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorSportInfo;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataTypeList;", "H1", "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$DataTypeList;", "F1", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "state", "u0", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)Z", "t1", "A1", "B1", "V0", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f1", "b1", "(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T0", "d1", "M0", "Q0", "(JILcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/y3h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i0", "N0", "C1", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorTransportState;", "E1", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorTransportState;)Z", "R0", "Lkotlin/jvm/functions/Function1;", "b", "Lcom/oplus/aiunit/vision/r1k;", "c", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/Job;", "d", "Lkotlinx/coroutines/Job;", "reconnectQueryJob", "e", "reconnectStopped", "f", "J", "lastSessionRecheckAtMs", "g", "I", "activeV1SportType", "Lcom/oplus/aiunit/vision/d3k;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/d3k;", "statsRecordAssembler", "Lcom/oplus/aiunit/vision/hxk;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/hxk;", "commandClient", "Lcom/oplus/aiunit/vision/m25;", "j", "Lcom/oplus/aiunit/vision/m25;", "dataSyncAckSequenceTracker", "Lcom/heytap/sports/cast/watch/protocol/c;", "k", "Lcom/heytap/sports/cast/watch/protocol/c;", "sessionGate", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$j", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$j;", "v1SampleDataListener", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$h", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$h;", "v1DataSyncListener", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$l", "n", "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$l;", "v1StatusNotifyListener", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$k", "o", "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$k;", "v1StatsDataListener", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$i", TtmlNode.TAG_P, "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$i;", "v1GoalRemindListener", "com/heytap/sports/cast/watch/protocol/SportWatchBridge$f", "q", "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge$f;", "nodeListener", "r", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportWatchBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportWatchBridge.kt\ncom/heytap/sports/cast/watch/protocol/SportWatchBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1312:1\n1#2:1313\n351#3,11:1314\n351#3,11:1325\n*S KotlinDebug\n*F\n+ 1 SportWatchBridge.kt\ncom/heytap/sports/cast/watch/protocol/SportWatchBridge\n*L\n695#1:1314,11\n705#1:1325,11\n*E\n"})
/* loaded from: classes7.dex */
public final class SportWatchBridge implements x3h {
    public static final int s = 8;
    public static final int t = gth.a.b();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<com.heytap.sports.cast.watch.protocol.b, Unit> onEvent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final r1k mainDispatcher;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final CoroutineScope requestScope;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Job reconnectQueryJob;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean reconnectStopped;

    /* renamed from: f, reason: from kotlin metadata */
    public long lastSessionRecheckAtMs;

    /* renamed from: g, reason: from kotlin metadata */
    public int activeV1SportType;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final d3k statsRecordAssembler;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final hxk commandClient;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final m25 dataSyncAckSequenceTracker;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.sports.cast.watch.protocol.c sessionGate;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final j v1SampleDataListener;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final h v1DataSyncListener;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final l v1StatusNotifyListener;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final k v1StatsDataListener;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final i v1GoalRemindListener;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final f nodeListener;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[CastControlAction.values().length];
            try {
                iArr[CastControlAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CastControlAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CastControlAction.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CastEndpoint.values().length];
            try {
                iArr2[CastEndpoint.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CastEndpoint.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CastEndpoint.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ScreenMirrorSportProto.ExerciseMCUState.values().length];
            try {
                iArr3[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_PRE_START_STATUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_PREPARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements Function1<T, Unit> {
        public final /* synthetic */ CancellableContinuation<T> i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CancellableContinuation<? super T> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(T t) {
            if (this.i.isActive()) {
                this.i.resumeWith(Result.m4889constructorimpl(t));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Function1<Throwable, Unit> {
        public final /* synthetic */ Ref.ObjectRef<Function0<Unit>> i;

        public d(Ref.ObjectRef<Function0<Unit>> objectRef) {
            this.i = objectRef;
        }

        public final void a(Throwable th) {
            Function0<Unit> function0 = this.i.element;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements Function1<T, Unit> {
        public final /* synthetic */ CancellableContinuation<T> i;

        /* JADX WARN: Multi-variable type inference failed */
        public e(CancellableContinuation<? super T> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(T t) {
            if (this.i.isActive()) {
                this.i.resumeWith(Result.m4889constructorimpl(t));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$f", "Lcom/oplus/aiunit/vision/huc$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements huc.a {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            SportWatchBridge.this.q0(node, true);
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            SportWatchBridge.this.q0(node, false);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$g", "Lcom/oplus/aiunit/vision/a5c;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/connect/rawapi/call/CallException;", "throwable", "b", "(Lcom/heytap/health/connect/rawapi/call/CallException;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements a5c {
        public final /* synthetic */ Function1<MessageEvent, Unit> b;
        public final /* synthetic */ Function1<CallException, Unit> c;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super MessageEvent, Unit> function1, Function1<? super CallException, Unit> function12) {
            this.b = function1;
            this.c = function12;
        }

        public static final Unit e(Function1 function1, CallException callException) {
            function1.invoke(callException);
            return Unit.INSTANCE;
        }

        public static final Unit f(Function1 function1, MessageEvent messageEvent) {
            function1.invoke(messageEvent);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void a(String mac, final MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            r1k r1kVar = SportWatchBridge.this.mainDispatcher;
            final Function1<MessageEvent, Unit> function1 = this.b;
            r1kVar.a(new Function0() { // from class: com.oplus.aiunit.vision.fxk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportWatchBridge.g.f(function1, response);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.a5c
        public void b(final CallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            r1k r1kVar = SportWatchBridge.this.mainDispatcher;
            final Function1<CallException, Unit> function1 = this.c;
            r1kVar.a(new Function0() { // from class: com.oplus.aiunit.vision.gxk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportWatchBridge.g.e(function1, throwable);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$h", "Lcom/oplus/aiunit/vision/s4c$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements s4c.a {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            byte[] data = event.getData();
            if (data == null) {
                return;
            }
            try {
                ScreenMirrorSportProto.ScreenMirrorDataSync screenMirrorDataSyncB = txk.a.b(data);
                SportWatchBridge sportWatchBridge = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header = screenMirrorDataSyncB.getHeader();
                Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                long jD1 = sportWatchBridge.D1(header);
                SportWatchBridge sportWatchBridge2 = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header2 = screenMirrorDataSyncB.getHeader();
                Intrinsics.checkNotNullExpressionValue(header2, "getHeader(...)");
                if (!sportWatchBridge2.x(header2, 8)) {
                    SportWatchBridge.this.h1(screenMirrorDataSyncB, 0L, false);
                    return;
                }
                a aVar = a.a;
                CastTrackBatch castTrackBatchU = aVar.u(screenMirrorDataSyncB);
                Long lT = aVar.t(screenMirrorDataSyncB);
                long jA = SportWatchBridge.this.dataSyncAckSequenceTracker.a(jD1, lT);
                if (castTrackBatchU != null) {
                    SportWatchBridge.this.y0("[1.8] V1 dataSync track: points=" + castTrackBatchU.a().size() + ", correctSeq=" + jA);
                    SportWatchBridge.this.onEvent.invoke(new b.TrackBatch(new SportSessionEnvelope(jD1, castTrackBatchU)));
                }
                boolean zI1 = SportWatchBridge.i1(SportWatchBridge.this, screenMirrorDataSyncB, jA, false, 4, null);
                if (zI1 && lT != null) {
                    SportWatchBridge.this.dataSyncAckSequenceTracker.b(jD1, lT);
                }
                Function1 function1 = SportWatchBridge.this.onEvent;
                ScreenMirrorSportProto.ScreenMirrorSyncStatus syncStatus = screenMirrorDataSyncB.getSyncStatus();
                Intrinsics.checkNotNullExpressionValue(syncStatus, "getSyncStatus(...)");
                function1.invoke(new b.DataSyncStatus(jD1, syncStatus, jA, zI1));
            } catch (Exception e) {
                SportWatchBridge.this.x0("[1.8] parse V1 data_sync failed: " + e.getMessage(), e);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$i", "Lcom/oplus/aiunit/vision/s4c$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i implements s4c.a {
        public i() {
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            byte[] data = event.getData();
            if (data == null) {
                return;
            }
            try {
                ScreenMirrorSportProto.ScreenMirrorGoalRemindNotify screenMirrorGoalRemindNotifyD = txk.a.d(data);
                SportWatchBridge sportWatchBridge = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header = screenMirrorGoalRemindNotifyD.getHeader();
                Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                if (sportWatchBridge.x(header, 11)) {
                    GoalRemindSnapshot goalRemindSnapshotZ = a.a.z(screenMirrorGoalRemindNotifyD);
                    SportWatchBridge.this.y0("[1.11] V1 goalRemind: sportType=" + goalRemindSnapshotZ.getSportType() + ", type=" + goalRemindSnapshotZ.getRemindType() + ", data=" + goalRemindSnapshotZ.a());
                }
            } catch (Exception e) {
                SportWatchBridge.this.x0("[1.11] parse V1 goal_remind failed: " + e.getMessage(), e);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$j", "Lcom/oplus/aiunit/vision/s4c$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j implements s4c.a {
        public j() {
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            byte[] data = event.getData();
            if (data == null) {
                return;
            }
            try {
                ScreenMirrorSportProto.ExerciseSampleData exerciseSampleDataE = txk.a.e(data);
                SportWatchBridge sportWatchBridge = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header = exerciseSampleDataE.getHeader();
                Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                long jD1 = sportWatchBridge.D1(header);
                SportWatchBridge sportWatchBridge2 = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header2 = exerciseSampleDataE.getHeader();
                Intrinsics.checkNotNullExpressionValue(header2, "getHeader(...)");
                if (sportWatchBridge2.x(header2, 7)) {
                    a aVar = a.a;
                    Map<Integer, Integer> mapE = aVar.E(exerciseSampleDataE);
                    if (mapE.isEmpty()) {
                        return;
                    }
                    SportWatchBridge.this.onEvent.invoke(new b.SampleData(new SportSessionEnvelope(jD1, mapE)));
                    CastTrackBatch castTrackBatchB = aVar.B(exerciseSampleDataE);
                    if (castTrackBatchB != null) {
                        SportWatchBridge sportWatchBridge3 = SportWatchBridge.this;
                        sportWatchBridge3.w0("[1.7] V1 realtime track parsed: size=" + castTrackBatchB.a().size() + "; " + castTrackBatchB.a());
                        sportWatchBridge3.onEvent.invoke(new b.TrackBatch(new SportSessionEnvelope(jD1, castTrackBatchB)));
                    }
                }
            } catch (Exception e) {
                SportWatchBridge.this.x0("[1.7] parse V1 sample data failed: " + e.getMessage(), e);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$k", "Lcom/oplus/aiunit/vision/s4c$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k implements s4c.a {
        public k() {
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(String mac, MessageEvent event) {
            byte[] bArr;
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            byte[] data = event.getData();
            if (data == null) {
                return;
            }
            try {
                ScreenMirrorSportProto.ExerciseStatsData exerciseStatsDataH = txk.a.h(data);
                SportWatchBridge sportWatchBridge = SportWatchBridge.this;
                ScreenMirrorSportProto.ScreenMirrorHeader header = exerciseStatsDataH.getHeader();
                Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                if (!sportWatchBridge.r0(sportWatchBridge.D1(header))) {
                    StatsRecordAssembleResult statsRecordAssembleResultG = SportWatchBridge.this.statsRecordAssembler.g(exerciseStatsDataH);
                    if (statsRecordAssembleResultG != null) {
                        SportWatchBridge.this.q1(exerciseStatsDataH, statsRecordAssembleResultG);
                        return;
                    }
                    if (exerciseStatsDataH.getStageValue() == 2) {
                        Function1 function1 = SportWatchBridge.this.onEvent;
                        SportWatchBridge sportWatchBridge2 = SportWatchBridge.this;
                        ScreenMirrorSportProto.ScreenMirrorHeader header2 = exerciseStatsDataH.getHeader();
                        Intrinsics.checkNotNullExpressionValue(header2, "getHeader(...)");
                        function1.invoke(new b.ExternalTerminalSignal(sportWatchBridge2.D1(header2)));
                    }
                    SportWatchBridge sportWatchBridge3 = SportWatchBridge.this;
                    ScreenMirrorSportProto.ScreenMirrorHeader header3 = exerciseStatsDataH.getHeader();
                    Intrinsics.checkNotNullExpressionValue(header3, "getHeader(...)");
                    sportWatchBridge3.x(header3, 9);
                    SportWatchBridge sportWatchBridge4 = SportWatchBridge.this;
                    sportWatchBridge4.q1(exerciseStatsDataH, sportWatchBridge4.r1());
                    return;
                }
                SportSessionStartSnapshot sportSessionStartSnapshotG = a.a.G(exerciseStatsDataH);
                StatsRecordAssembleResult statsRecordAssembleResultF = SportWatchBridge.this.statsRecordAssembler.f(exerciseStatsDataH);
                if (exerciseStatsDataH.getStageValue() == 2 && exerciseStatsDataH.getIndex() == 0 && statsRecordAssembleResultF.a() && statsRecordAssembleResultF.getNewlyAccepted() && statsRecordAssembleResultF.getCompletion() != StatsRecordCompletion.NO_RECORD) {
                    SportWatchBridge.this.onEvent.invoke(new b.SportEndReport(sportSessionStartSnapshotG));
                }
                bArr = data;
                try {
                    SportWatchBridge.this.y0("[1.9] V1 statsData: stageValue=" + exerciseStatsDataH.getStageValue() + ", index=" + exerciseStatsDataH.getIndex() + ", length=" + exerciseStatsDataH.getLength() + ", statusValue=" + exerciseStatsDataH.getDataStatusValue() + ", saveTypeValue=" + exerciseStatsDataH.getSaveTypeValue() + ", ack=" + statsRecordAssembleResultF.getResultCode() + ", state=" + statsRecordAssembleResultF.getState() + ", correctIndex=" + statsRecordAssembleResultF.getCorrectIndex() + ", error=" + statsRecordAssembleResultF.getError());
                    AssembledSportRecord completedRecord = statsRecordAssembleResultF.getCompletedRecord();
                    if (completedRecord != null) {
                        SportWatchBridge.this.onEvent.invoke(new b.RecordFileReady(completedRecord, mac, sportSessionStartSnapshotG));
                    }
                    if (statsRecordAssembleResultF.getCompletion() == StatsRecordCompletion.NO_RECORD && statsRecordAssembleResultF.getNewlyAccepted()) {
                        SportWatchBridge.this.onEvent.invoke(new b.NoRecordCompleted(sportSessionStartSnapshotG));
                    }
                    if (exerciseStatsDataH.getStageValue() == 2 && statsRecordAssembleResultF.getTerminal()) {
                        SportWatchBridge.this.onEvent.invoke(new b.RecordFileFailed(statsRecordAssembleResultF.getError()));
                    }
                    SportWatchBridge.this.q1(exerciseStatsDataH, statsRecordAssembleResultF);
                } catch (Exception e) {
                    e = e;
                    SportWatchBridge.this.x0("[1.9] parse V1 stats_data failed: " + e.getMessage() + ", size=" + bArr.length, e);
                }
            } catch (Exception e2) {
                e = e2;
                bArr = data;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/watch/protocol/SportWatchBridge$l", "Lcom/oplus/aiunit/vision/s4c$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class l implements s4c.a {
        public l() {
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            byte[] data = event.getData();
            if (data == null) {
                return;
            }
            try {
                ScreenMirrorSportProto.ScreenMirrorStatusNotify screenMirrorStatusNotifyI = txk.a.i(data);
                if (SportWatchBridge.this.z(screenMirrorStatusNotifyI)) {
                    WatchSportStatusNotify watchSportStatusNotifyN = a.a.N(screenMirrorStatusNotifyI);
                    boolean z = watchSportStatusNotifyN.getCastState() == WatchCastState.OFF || watchSportStatusNotifyN.getLifecycleState() == WatchSportLifecycleState.PRE_STOP || watchSportStatusNotifyN.getLifecycleState() == WatchSportLifecycleState.UNKNOWN || watchSportStatusNotifyN.getEndRejection() != null || watchSportStatusNotifyN.getEndConfirmDecision() != null;
                    if (screenMirrorStatusNotifyI.hasSport() || z) {
                        SportSessionStartSnapshot session = watchSportStatusNotifyN.getSession();
                        SportWatchBridge.this.y0("[1.6] V1 statusNotify: status=" + screenMirrorStatusNotifyI.getStatus() + ", castState=" + watchSportStatusNotifyN.getCastState() + ", owner=" + session.getSessionSource() + ", endpoint=" + session.getSessionOwner() + ", sportType=" + session.getSportType());
                        SportWatchBridge.this.onEvent.invoke(new b.StatusNotify(watchSportStatusNotifyN));
                    }
                }
            } catch (Exception e) {
                SportWatchBridge.this.x0("[1.6] parse V1 status_notify failed: " + e.getMessage(), e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportWatchBridge(@NotNull Function1<? super com.heytap.sports.cast.watch.protocol.b, Unit> onEvent, @NotNull r1k mainDispatcher, @Nullable CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.onEvent = onEvent;
        this.mainDispatcher = mainDispatcher;
        this.requestScope = coroutineScope;
        this.statsRecordAssembler = new d3k(null, null, 0, 0L, 15, null);
        this.commandClient = new hxk();
        this.dataSyncAckSequenceTracker = new m25();
        this.sessionGate = new com.heytap.sports.cast.watch.protocol.c(new SportWatchBridge$sessionGate$1(this), new SportWatchBridge$sessionGate$2(this));
        this.v1SampleDataListener = new j();
        this.v1DataSyncListener = new h();
        this.v1StatusNotifyListener = new l();
        this.v1StatsDataListener = new k();
        this.v1GoalRemindListener = new i();
        this.nodeListener = new f();
    }

    public static /* synthetic */ Function0 B0(SportWatchBridge sportWatchBridge, boolean z, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return sportWatchBridge.A0(z, function1);
    }

    public static final Unit C0(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt, Function1 function1, CallException callException) {
        String message;
        sportWatchBridge.n0(sessionBindingAttempt);
        if (callException == null || (message = callException.getMessage()) == null) {
            message = "activeNodeEmpty";
        }
        sportWatchBridge.z0("[1.10] queryRecordingState failed: error=" + message);
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    public static final Unit D0(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt, boolean z, Function1 function1, MessageEvent responseEvent) {
        Intrinsics.checkNotNullParameter(responseEvent, "responseEvent");
        byte[] data = responseEvent.getData();
        if (data == null) {
            data = new byte[0];
        }
        ScreenMirrorSportProto.ExerciseStateResponse exerciseStateResponseY = null;
        try {
            ScreenMirrorSportProto.ExerciseStateResponse exerciseStateResponseG = txk.a.g(data);
            if (exerciseStateResponseG.getResultCode() == ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SUCCESS) {
                exerciseStateResponseY = sportWatchBridge.y(exerciseStateResponseG, sessionBindingAttempt, z);
            } else {
                sportWatchBridge.z0("[1.10] queryRecordingState response code=" + exerciseStateResponseG.getResultCode());
            }
        } catch (Exception e2) {
            sportWatchBridge.x0("[1.10] parse state_response failed: " + e2.getMessage(), e2);
        }
        sportWatchBridge.n0(sessionBindingAttempt);
        sportWatchBridge.y0("[1.10] queryRecordingState response: " + exerciseStateResponseY);
        function1.invoke(exerciseStateResponseY);
        return Unit.INSTANCE;
    }

    public static final Unit E0(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt) {
        sportWatchBridge.n0(sessionBindingAttempt);
        return Unit.INSTANCE;
    }

    public static final Function0 G0(SportWatchBridge sportWatchBridge, Function1 onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        return sportWatchBridge.A0(true, onResult);
    }

    public static final Unit I0(SportWatchBridge sportWatchBridge, Function1 function1, ScreenMirrorSportProto.ExerciseStateResponse exerciseStateResponse) {
        SportSessionStartSnapshot sportSessionStartSnapshotF = null;
        if (exerciseStateResponse != null) {
            a aVar = a.a;
            if (!aVar.D(exerciseStateResponse).getIsRecording()) {
                exerciseStateResponse = null;
            }
            if (exerciseStateResponse != null) {
                sportSessionStartSnapshotF = aVar.F(exerciseStateResponse);
            }
        }
        if (sportSessionStartSnapshotF != null) {
            sportWatchBridge.N0();
        }
        function1.invoke(sportSessionStartSnapshotF);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ ScreenMirrorSportProto.ScreenMirrorSportInfo J1(SportWatchBridge sportWatchBridge, CastEndpoint castEndpoint, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        return sportWatchBridge.I1(castEndpoint, i2, num);
    }

    public static final Unit L0(Function1 function1, ScreenMirrorSportProto.ExerciseStateResponse exerciseStateResponse) {
        function1.invoke(exerciseStateResponse != null ? a.a.D(exerciseStateResponse) : null);
        return Unit.INSTANCE;
    }

    public static final Unit U0(SportWatchBridge sportWatchBridge, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.j1(ScreenMirrorSportProto.ExerciseEndAction.EXERCISE_END_ACTION_CANCEL_END, null, null, null, callback);
        return Unit.INSTANCE;
    }

    public static final Unit W0(SportWatchBridge sportWatchBridge, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.j1(ScreenMirrorSportProto.ExerciseEndAction.EXERCISE_END_ACTION_END, null, null, ScreenMirrorSportProto.ExerciseSaveType.EXERCISE_SAVE_TYPE_DEVICE_DECIDE, callback);
        return Unit.INSTANCE;
    }

    public static final Unit X0(SportWatchBridge sportWatchBridge, CastControlAction castControlAction, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.Y0(castControlAction, callback);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(SportWatchBridge sportWatchBridge, CastControlAction castControlAction, Function1 function1, CallException callException) {
        String message;
        if (callException == null || (message = callException.getMessage()) == null) {
            message = "activeNodeEmpty";
        }
        sportWatchBridge.z0("[1.4] sendControl failed: action=" + castControlAction + ", error=" + message);
        function1.invoke(new V1CommandResult(-1, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    public static final Unit a1(SportWatchBridge sportWatchBridge, CastControlAction castControlAction, Function1 function1, MessageEvent response) {
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] data = response.getData();
        if (data == null) {
            data = new byte[0];
        }
        try {
            V1CommandResult v1CommandResultK0 = sportWatchBridge.k0(txk.a.a(data));
            sportWatchBridge.y0("[1.4] sendControl response: action=" + castControlAction + ", resCode=" + v1CommandResultK0.getResCode());
            function1.invoke(v1CommandResultK0);
            return Unit.INSTANCE;
        } catch (Exception e2) {
            sportWatchBridge.x0("[1.4] parse control response failed: action=" + castControlAction + Consistents.SPLIT_DOS + e2.getMessage(), e2);
            function1.invoke(new V1CommandResult(-1, null, null, null, 14, null));
            return Unit.INSTANCE;
        }
    }

    public static final Unit c1(SportWatchBridge sportWatchBridge, Integer num, Integer num2, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.j1(ScreenMirrorSportProto.ExerciseEndAction.EXERCISE_END_ACTION_END, num, num2, ScreenMirrorSportProto.ExerciseSaveType.EXERCISE_SAVE_TYPE_DEVICE_DECIDE, callback);
        return Unit.INSTANCE;
    }

    public static final Unit e1(SportWatchBridge sportWatchBridge, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.j1(ScreenMirrorSportProto.ExerciseEndAction.EXERCISE_END_ACTION_END, null, null, ScreenMirrorSportProto.ExerciseSaveType.EXERCISE_SAVE_TYPE_NOT_SAVE, callback);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean g0(SportWatchBridge sportWatchBridge, long j2, String str, SessionBindingAttempt sessionBindingAttempt, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            sessionBindingAttempt = null;
        }
        return sportWatchBridge.f0(j2, str, sessionBindingAttempt);
    }

    public static final Unit g1(SportWatchBridge sportWatchBridge, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        sportWatchBridge.j1(ScreenMirrorSportProto.ExerciseEndAction.EXERCISE_END_ACTION_PRE_END, null, null, null, callback);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean i1(SportWatchBridge sportWatchBridge, ScreenMirrorSportProto.ScreenMirrorDataSync screenMirrorDataSync, long j2, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        return sportWatchBridge.h1(screenMirrorDataSync, j2, z);
    }

    public static final Unit k1(SportWatchBridge sportWatchBridge, Function1 function1, CallException callException) {
        String message;
        if (callException == null || (message = callException.getMessage()) == null) {
            message = "activeNodeEmpty";
        }
        sportWatchBridge.z0("[1.5] sendEndRequest failed: error=" + message);
        function1.invoke(new V1CommandResult(-1, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    public static final Unit l1(SportWatchBridge sportWatchBridge, Function1 function1, ScreenMirrorSportProto.ExerciseEndAction exerciseEndAction, MessageEvent response) {
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] data = response.getData();
        if (data == null) {
            data = new byte[0];
        }
        try {
            V1CommandResult v1CommandResultM0 = sportWatchBridge.m0(txk.a.c(data));
            sportWatchBridge.y0("[1.5] sendEndRequest response: action=" + exerciseEndAction + ", resCode=" + v1CommandResultM0.getResCode());
            function1.invoke(v1CommandResultM0);
            return Unit.INSTANCE;
        } catch (Exception e2) {
            sportWatchBridge.x0("[1.5] parse end response failed: " + e2.getMessage(), e2);
            function1.invoke(new V1CommandResult(-1, null, null, null, 14, null));
            return Unit.INSTANCE;
        }
    }

    public static final Unit p0(SportWatchBridge sportWatchBridge, boolean z) {
        if (sportWatchBridge.reconnectStopped) {
            sportWatchBridge.y0("[1.10] ignore queued connection event after stopAll: connected=" + z);
        } else if (z) {
            sportWatchBridge.S0();
        } else {
            sportWatchBridge.j0("disconnected");
        }
        return Unit.INSTANCE;
    }

    public static final Unit p1(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    public static final Function0 v1(SportWatchBridge sportWatchBridge, ReverseStartRequest reverseStartRequest, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return sportWatchBridge.w1(reverseStartRequest, callback);
    }

    public static final Unit x1(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt, Function1 function1, CallException callException) {
        String message;
        sportWatchBridge.n0(sessionBindingAttempt);
        if (callException == null || (message = callException.getMessage()) == null) {
            message = "activeNodeEmpty";
        }
        sportWatchBridge.z0("[1.2] startSport failed: error=" + message);
        function1.invoke(new ReverseStartSportResult(-1, null, 2, null));
        return Unit.INSTANCE;
    }

    public static final Unit y1(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt, ReverseStartRequest reverseStartRequest, Function1 function1, MessageEvent response) {
        ReverseStartSportResult reverseStartSportResult;
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] data = response.getData();
        if (data == null) {
            data = new byte[0];
        }
        try {
            reverseStartSportResult = sportWatchBridge.u1(txk.a.f(data), sessionBindingAttempt, reverseStartRequest);
        } catch (Exception e2) {
            sportWatchBridge.x0("[1.2] parse start response failed: " + e2.getMessage(), e2);
            reverseStartSportResult = new ReverseStartSportResult(-1, null, 2, null);
        }
        sportWatchBridge.n0(sessionBindingAttempt);
        sportWatchBridge.y0("[1.2] startSport response: resCode=" + reverseStartSportResult.getResCode() + ", hasSnapshot=" + (reverseStartSportResult.getSessionSnapshot() != null));
        if (reverseStartSportResult.c()) {
            sportWatchBridge.activeV1SportType = reverseStartRequest.getSportType();
            sportWatchBridge.N0();
        }
        function1.invoke(reverseStartSportResult);
        return Unit.INSTANCE;
    }

    public static final Unit z1(SportWatchBridge sportWatchBridge, SessionBindingAttempt sessionBindingAttempt) {
        sportWatchBridge.n0(sessionBindingAttempt);
        return Unit.INSTANCE;
    }

    public final Function0<Unit> A0(final boolean relaxStartLikeSportRequirement, final Function1<? super ScreenMirrorSportProto.ExerciseStateResponse, Unit> onResult) {
        final SessionBindingAttempt sessionBindingAttemptE0 = e0();
        MessageEvent messageEvent = new MessageEvent(t, 10, ScreenMirrorSportProto.ExerciseStateQueryRequest.newBuilder().setHeader(G1(0L)).build().toByteArray());
        y0("[1.10] queryRecordingState");
        o1(messageEvent, 10000L, new Function1() { // from class: com.oplus.aiunit.vision.exk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.C0(this.i, sessionBindingAttemptE0, onResult, (CallException) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.kwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.D0(this.i, sessionBindingAttemptE0, relaxStartLikeSportRequirement, onResult, (MessageEvent) obj);
            }
        });
        return new Function0() { // from class: com.oplus.aiunit.vision.lwk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportWatchBridge.E0(this.i, sessionBindingAttemptE0);
            }
        };
    }

    public final void A1() {
        this.reconnectStopped = true;
        j0("stopAll");
        C1();
        B1();
    }

    public final void B1() {
        O0();
        P0();
    }

    public final void C1() {
        y0("unregisterDataTypes: v1Sent=" + n1(ScreenMirrorSportProto.ScreenMirrorRegisterAction.SCREEN_MIRROR_REGISTER_ACTION_UNREGISTER));
    }

    public final long D1(ScreenMirrorSportProto.ScreenMirrorHeader header) {
        return com.heytap.sports.cast.watch.protocol.c.INSTANCE.b(header);
    }

    public final boolean E1(@NotNull ScreenMirrorSportProto.ScreenMirrorTransportState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderL0 = l0(3);
        if (screenMirrorHeaderL0 == null) {
            return false;
        }
        boolean zM1 = m1(new MessageEvent(t, 3, ScreenMirrorSportProto.ScreenMirrorRegisterRequest.newBuilder().setHeader(screenMirrorHeaderL0).setAction(ScreenMirrorSportProto.ScreenMirrorRegisterAction.SCREEN_MIRROR_REGISTER_TRANPORT_STATE_UPDATE).setParams(ScreenMirrorSportProto.ScreenMirrorRegisterParams.newBuilder().setTransportState(state)).build().toByteArray()));
        y0("[1.3] transportState: session=" + D1(screenMirrorHeaderL0) + ", state=" + state + ", sent=" + zM1);
        return zM1;
    }

    public final Object F0(Continuation<? super ScreenMirrorSportProto.ExerciseStateResponse> continuation) {
        return d0(new Function1() { // from class: com.oplus.aiunit.vision.twk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.G0(this.i, (Function1) obj);
            }
        }, continuation);
    }

    public final ScreenMirrorSportProto.DataTypeList F1() {
        ScreenMirrorSportProto.DataTypeList dataTypeListBuild = ScreenMirrorSportProto.DataTypeList.newBuilder().addAllDataType(eth.a.a()).build();
        Intrinsics.checkNotNullExpressionValue(dataTypeListBuild, "build(...)");
        return dataTypeListBuild;
    }

    public final ScreenMirrorSportProto.ScreenMirrorHeader G1(long sessionId) {
        if (0 <= sessionId && sessionId < 4294967296L) {
            ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderBuild = ScreenMirrorSportProto.ScreenMirrorHeader.newBuilder().setProtocolVersion(1).setSessionId((int) sessionId).setTimestamp(K1()).build();
            Intrinsics.checkNotNullExpressionValue(screenMirrorHeaderBuild, "build(...)");
            return screenMirrorHeaderBuild;
        }
        throw new IllegalArgumentException(("sessionId must be uint32: " + sessionId).toString());
    }

    public final Function0<Unit> H0(final Function1<? super SportSessionStartSnapshot, Unit> onResult) {
        return A0(true, new Function1() { // from class: com.oplus.aiunit.vision.axk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.I0(this.i, onResult, (ScreenMirrorSportProto.ExerciseStateResponse) obj);
            }
        });
    }

    public final ScreenMirrorSportProto.DataTypeList H1() {
        ScreenMirrorSportProto.DataTypeList dataTypeListBuild = ScreenMirrorSportProto.DataTypeList.newBuilder().addAllDataType(eth.a.b()).build();
        Intrinsics.checkNotNullExpressionValue(dataTypeListBuild, "build(...)");
        return dataTypeListBuild;
    }

    public final ScreenMirrorSportProto.ScreenMirrorSportInfo I1(CastEndpoint endpoint, int sportType, Integer sportDurationSeconds) {
        ScreenMirrorSportProto.ScreenMirrorSportSource screenMirrorSportSource;
        ScreenMirrorSportProto.ScreenMirrorSportInfo.Builder builderNewBuilder = ScreenMirrorSportProto.ScreenMirrorSportInfo.newBuilder();
        Integer numValueOf = Integer.valueOf(a.a.J(sportType));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        ScreenMirrorSportProto.ScreenMirrorSportInfo.Builder sportTypeValue = builderNewBuilder.setSportTypeValue(numValueOf != null ? numValueOf.intValue() : ScreenMirrorSportProto.OPPO_SPORT_TYPE.TYPE_NULL.getNumber());
        int i2 = b.$EnumSwitchMapping$1[endpoint.ordinal()];
        if (i2 == 1) {
            screenMirrorSportSource = ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_PHONE;
        } else if (i2 == 2) {
            screenMirrorSportSource = ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_TABLET;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            screenMirrorSportSource = ScreenMirrorSportProto.ScreenMirrorSportSource.SCREEN_MIRROR_SPORT_SOURCE_UNKNOWN;
        }
        ScreenMirrorSportProto.ScreenMirrorSportInfo.Builder source = sportTypeValue.setSource(screenMirrorSportSource);
        if (sportDurationSeconds != null) {
            if (sportDurationSeconds.intValue() <= 0) {
                sportDurationSeconds = null;
            }
            if (sportDurationSeconds != null) {
                source.setSportDuration(sportDurationSeconds.intValue());
            }
        }
        ScreenMirrorSportProto.ScreenMirrorSportInfo screenMirrorSportInfoBuild = source.build();
        Intrinsics.checkNotNullExpressionValue(screenMirrorSportInfoBuild, "build(...)");
        return screenMirrorSportInfoBuild;
    }

    public final Object J0(Continuation<? super SportSessionStartSnapshot> continuation) {
        return d0(new SportWatchBridge$queryReconnectSessionAwait$2(this), continuation);
    }

    public final Function0<Unit> K0(final Function1<? super RecordingStateSnapshot, Unit> onResult) {
        return B0(this, false, new Function1() { // from class: com.oplus.aiunit.vision.uwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.L0(onResult, (ScreenMirrorSportProto.ExerciseStateResponse) obj);
            }
        }, 1, null);
    }

    public final int K1() {
        return (int) RangesKt.coerceIn(System.currentTimeMillis() / 1000, 0L, 4294967295L);
    }

    @Nullable
    public final Object M0(@NotNull Continuation<? super RecordingStateSnapshot> continuation) {
        return d0(new SportWatchBridge$queryRecordingStateAwait$2(this), continuation);
    }

    public final void N0() {
        ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderL0;
        boolean zN1 = n1(ScreenMirrorSportProto.ScreenMirrorRegisterAction.SCREEN_MIRROR_REGISTER_ACTION_REGISTER);
        y0("registerDataTypes: v1Sent=" + zN1);
        if (!zN1 || (screenMirrorHeaderL0 = l0(3)) == null) {
            return;
        }
        this.onEvent.invoke(new b.DataRegistrationSent(D1(screenMirrorHeaderL0)));
    }

    public final void O0() {
        this.commandClient.h(this.nodeListener);
        y0("removeDeviceConnectListener");
    }

    public final void P0() {
        hxk hxkVar = this.commandClient;
        int i2 = t;
        hxkVar.g(i2, 7, this.v1SampleDataListener);
        this.commandClient.g(i2, 8, this.v1DataSyncListener);
        this.commandClient.g(i2, 6, this.v1StatusNotifyListener);
        this.commandClient.g(i2, 9, this.v1StatsDataListener);
        this.commandClient.g(i2, 11, this.v1GoalRemindListener);
        y0("removeMessageListeners");
    }

    public final boolean Q0(long sessionId, int sportType, @NotNull ScreenMirrorSportProto.ExerciseMCUState state) {
        SportWatchBridge sportWatchBridge;
        long j2;
        boolean zR0;
        Intrinsics.checkNotNullParameter(state, "state");
        if (u0(state)) {
            j2 = sessionId;
            zR0 = g0(this, j2, "app-command-6", null, 4, null);
            sportWatchBridge = this;
        } else {
            sportWatchBridge = this;
            j2 = sessionId;
            zR0 = sportWatchBridge.r0(j2);
        }
        if (!zR0) {
            sportWatchBridge.z0("[1.6] reject phone status: sessionId=" + j2 + ", state=" + state);
            return false;
        }
        boolean zM1 = sportWatchBridge.m1(new MessageEvent(t, 6, ScreenMirrorSportProto.ScreenMirrorStatusNotify.newBuilder().setHeader(sportWatchBridge.G1(j2)).setSport(J1(sportWatchBridge, CastEndpoint.PHONE, sportType, null, 4, null)).setStatus(state).setFeatureConfig(a.a.c()).build().toByteArray()));
        sportWatchBridge.y0("[1.6] reportPhoneSportStatus: sportType=" + sportType + ", state=" + state + ", sent=" + zM1);
        return zM1;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T, kotlinx.coroutines.Job] */
    public final void R0(@NotNull String reason) {
        Job job;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.reconnectStopped) {
            y0("[1.10] skip session recheck after stopAll: reason=" + reason);
            return;
        }
        CoroutineScope coroutineScope = this.requestScope;
        if (coroutineScope == null) {
            z0("[1.10] skip session recheck: owner requestScope missing, reason=" + reason);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (y2k.a.a(jCurrentTimeMillis, this.lastSessionRecheckAtMs, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
            y0("[1.10] skip session recheck: throttled, reason=" + reason);
            return;
        }
        this.lastSessionRecheckAtMs = jCurrentTimeMillis;
        j0("recheck:" + reason);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Job job2 = null;
        ?? Launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.LAZY, new SportWatchBridge$requestSessionRecheck$1(this, objectRef, reason, null), 1, null);
        objectRef.element = Launch$default;
        if (Launch$default == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
            job = null;
        } else {
            job = (Job) Launch$default;
        }
        this.reconnectQueryJob = job;
        T t2 = objectRef.element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
        } else {
            job2 = (Job) t2;
        }
        job2.start();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlinx.coroutines.Job] */
    public final void S0() {
        Job job;
        CoroutineScope coroutineScope = this.requestScope;
        if (coroutineScope == null) {
            j0("missing owner scope");
            z0("[1.10] skip reconnect query: owner requestScope is missing");
            return;
        }
        j0("replaced");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Job job2 = null;
        ?? Launch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.LAZY, new SportWatchBridge$restoreRegistrationAndQuerySessionOnReconnect$1(this, objectRef, null), 1, null);
        objectRef.element = Launch$default;
        if (Launch$default == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
            job = null;
        } else {
            job = (Job) Launch$default;
        }
        this.reconnectQueryJob = job;
        T t2 = objectRef.element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
        } else {
            job2 = (Job) t2;
        }
        job2.start();
    }

    @Nullable
    public final Object T0(@NotNull Continuation<? super V1CommandResult> continuation) {
        return c0(new Function1() { // from class: com.oplus.aiunit.vision.bxk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.U0(this.i, (Function1) obj);
            }
        }, continuation);
    }

    @Nullable
    public final Object V0(@NotNull final CastControlAction castControlAction, @NotNull Continuation<? super V1CommandResult> continuation) {
        return castControlAction == CastControlAction.END ? c0(new Function1() { // from class: com.oplus.aiunit.vision.ywk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.W0(this.i, (Function1) obj);
            }
        }, continuation) : c0(new Function1() { // from class: com.oplus.aiunit.vision.zwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.X0(this.i, castControlAction, (Function1) obj);
            }
        }, continuation);
    }

    public final void Y0(final CastControlAction action, final Function1<? super V1CommandResult, Unit> onResult) {
        ScreenMirrorSportProto.ExerciseControlAction exerciseControlAction;
        int i2 = b.$EnumSwitchMapping$0[action.ordinal()];
        if (i2 == 1) {
            exerciseControlAction = ScreenMirrorSportProto.ExerciseControlAction.EXERCISE_CONTROL_ACTION_PAUSE;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            exerciseControlAction = ScreenMirrorSportProto.ExerciseControlAction.EXERCISE_CONTROL_ACTION_RESUME;
        }
        ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderL0 = l0(4);
        if (screenMirrorHeaderL0 == null) {
            onResult.invoke(s1());
            return;
        }
        MessageEvent messageEvent = new MessageEvent(t, 4, ScreenMirrorSportProto.ExerciseControlRequest.newBuilder().setHeader(screenMirrorHeaderL0).setAction(exerciseControlAction).setSport(J1(this, CastEndpoint.PHONE, this.activeV1SportType, null, 4, null)).setActionTimestamp(K1()).setSource(ScreenMirrorSportProto.ScreenMirrorOperateSource.SCREEN_MIRROR_SOURCE_APP).build().toByteArray());
        y0("[1.4] sendControl: action=" + action + ", v1Action=" + exerciseControlAction);
        o1(messageEvent, 20000L, new Function1() { // from class: com.oplus.aiunit.vision.pwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.Z0(this.i, action, onResult, (CallException) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.qwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.a1(this.i, action, onResult, (MessageEvent) obj);
            }
        });
    }

    public final String Z() {
        return this.commandClient.a();
    }

    @Override // com.oplus.aiunit.vision.x3h
    @Nullable
    public Object a(@NotNull final ReverseStartRequest reverseStartRequest, @NotNull Continuation<? super ReverseStartSportResult> continuation) {
        return d0(new Function1() { // from class: com.oplus.aiunit.vision.cxk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.v1(this.i, reverseStartRequest, (Function1) obj);
            }
        }, continuation);
    }

    public final void a0() {
        this.commandClient.d(this.nodeListener);
        y0("addDeviceConnectListener");
    }

    public final void b0() {
        hxk hxkVar = this.commandClient;
        int i2 = t;
        hxkVar.c(i2, 7, this.v1SampleDataListener);
        this.commandClient.c(i2, 8, this.v1DataSyncListener);
        this.commandClient.c(i2, 6, this.v1StatusNotifyListener);
        this.commandClient.c(i2, 9, this.v1StatsDataListener);
        this.commandClient.c(i2, 11, this.v1GoalRemindListener);
        y0("addMessageListeners: V1 1.6/1.7/1.8/1.9/1.11");
    }

    @Nullable
    public final Object b1(@Nullable final Integer num, @Nullable final Integer num2, @NotNull Continuation<? super V1CommandResult> continuation) {
        return c0(new Function1() { // from class: com.oplus.aiunit.vision.dxk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.c1(this.i, num, num2, (Function1) obj);
            }
        }, continuation);
    }

    public final <T> Object c0(Function1<? super Function1<? super T, Unit>, Unit> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        function1.invoke(new c(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final <T> Object d0(Function1<? super Function1<? super T, Unit>, ? extends Function0<Unit>> function1, Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        cancellableContinuationImpl.invokeOnCancellation(new d(objectRef));
        objectRef.element = (T) function1.invoke(new e(cancellableContinuationImpl));
        if (!cancellableContinuationImpl.isActive()) {
            ((Function0) objectRef.element).invoke();
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object d1(@NotNull Continuation<? super V1CommandResult> continuation) {
        return c0(new Function1() { // from class: com.oplus.aiunit.vision.jwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.e1(this.i, (Function1) obj);
            }
        }, continuation);
    }

    public final SessionBindingAttempt e0() {
        return this.sessionGate.b();
    }

    public final boolean f0(long sessionId, String source, SessionBindingAttempt bindingAttempt) {
        return this.sessionGate.c(sessionId, source, bindingAttempt);
    }

    @Nullable
    public final Object f1(@NotNull Continuation<? super V1CommandResult> continuation) {
        return c0(new Function1() { // from class: com.oplus.aiunit.vision.xwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.g1(this.i, (Function1) obj);
            }
        }, continuation);
    }

    public final boolean h0(long sessionId) {
        return this.sessionGate.h(sessionId);
    }

    public final boolean h1(ScreenMirrorSportProto.ScreenMirrorDataSync sync, long correctSeq, boolean sessionAccepted) {
        boolean zM1 = m1(new MessageEvent(t, 8, ScreenMirrorSportProto.ScreenMirrorDataSyncResponse.newBuilder().setHeader(sync.getHeader()).setResultCode(sessionAccepted ? ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SUCCESS : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SESSION_MISMATCH).setState(sessionAccepted ? ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_SUCCESS : ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED).setCorrectSeq((int) RangesKt.coerceIn(correctSeq, 0L, 4294967295L)).build().toByteArray()));
        y0("[1.8] sendV1DataSyncAck: correctSeq=" + correctSeq + ", sent=" + zM1);
        return zM1;
    }

    public final boolean i0(long sessionId) {
        return com.heytap.sports.cast.watch.protocol.c.e(this.sessionGate, sessionId, "reconnect-same-session", null, 4, null);
    }

    public final void j0(String reason) {
        Job job = this.reconnectQueryJob;
        this.reconnectQueryJob = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        y0("[1.10] cancel reconnect query: reason=" + reason);
    }

    public final void j1(final ScreenMirrorSportProto.ExerciseEndAction endAction, Integer distanceMeters, Integer floorLayers, ScreenMirrorSportProto.ExerciseSaveType saveType, final Function1<? super V1CommandResult, Unit> onResult) {
        ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderL0 = l0(5);
        if (screenMirrorHeaderL0 == null) {
            onResult.invoke(s1());
            return;
        }
        ScreenMirrorSportProto.ExerciseEndRequest.Builder source = ScreenMirrorSportProto.ExerciseEndRequest.newBuilder().setHeader(screenMirrorHeaderL0).setAction(endAction).setSport(J1(this, CastEndpoint.PHONE, this.activeV1SportType, null, 4, null)).setActionTimestamp(K1()).setSource(ScreenMirrorSportProto.ScreenMirrorOperateSource.SCREEN_MIRROR_SOURCE_APP);
        if (saveType != null) {
            source.setSaveType(saveType);
        }
        ScreenMirrorSportProto.DataCellArr dataCellArrA = a.a.a(distanceMeters, floorLayers);
        if (dataCellArrA != null) {
            source.setModifyData(dataCellArrA);
        }
        ScreenMirrorSportProto.ExerciseEndRequest exerciseEndRequestBuild = source.build();
        MessageEvent messageEvent = new MessageEvent(t, 5, exerciseEndRequestBuild.toByteArray());
        y0("[1.5] sendEndRequest: action=" + endAction + ", distanceMeters=" + distanceMeters + ", floorLayers=" + floorLayers + ", hasModifyData=" + exerciseEndRequestBuild.hasModifyData());
        o1(messageEvent, 20000L, new Function1() { // from class: com.oplus.aiunit.vision.rwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.k1(this.i, onResult, (CallException) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.swk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.l1(this.i, onResult, endAction, (MessageEvent) obj);
            }
        });
    }

    public final V1CommandResult k0(ScreenMirrorSportProto.ExerciseControlResponse response) {
        ScreenMirrorSportProto.ScreenMirrorHeader header = response.getHeader();
        Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
        return x(header, 4) ? a.a.s(response) : s1();
    }

    public final ScreenMirrorSportProto.ScreenMirrorHeader l0(int commandId) {
        long activeSessionId = this.sessionGate.getActiveSessionId();
        if (v0(activeSessionId)) {
            return G1(activeSessionId);
        }
        z0("[1." + commandId + "] reject send without active session");
        return null;
    }

    public final V1CommandResult m0(ScreenMirrorSportProto.ExerciseEndResponse response) {
        ScreenMirrorSportProto.ScreenMirrorHeader header = response.getHeader();
        Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
        return x(header, 5) ? a.a.v(response) : s1();
    }

    public final boolean m1(MessageEvent event) {
        String strZ = Z();
        if (strZ != null) {
            return this.commandClient.i(strZ, event);
        }
        z0("sendV1Message failed: active node empty, sid=" + event.getServiceId() + ", cid=" + event.getCommandId());
        return false;
    }

    public final void n0(SessionBindingAttempt attempt) {
        this.sessionGate.k(attempt);
    }

    public final boolean n1(ScreenMirrorSportProto.ScreenMirrorRegisterAction action) {
        ScreenMirrorSportProto.ScreenMirrorHeader screenMirrorHeaderL0 = l0(3);
        if (screenMirrorHeaderL0 == null) {
            return false;
        }
        boolean zM1 = m1(new MessageEvent(t, 3, ScreenMirrorSportProto.ScreenMirrorRegisterRequest.newBuilder().setHeader(screenMirrorHeaderL0).setAction(action).setParams(ScreenMirrorSportProto.ScreenMirrorRegisterParams.newBuilder().setRealtimeData(H1()).setFullData(F1())).build().toByteArray()));
        y0("[1.3] registerAction: action=" + action + ", sent=" + zM1);
        return zM1;
    }

    public final void o0(final boolean connected) {
        this.onEvent.invoke(new b.DeviceConnectionChanged(connected));
        this.mainDispatcher.a(new Function0() { // from class: com.oplus.aiunit.vision.vwk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportWatchBridge.p0(this.i, connected);
            }
        });
    }

    public final void o1(MessageEvent event, long timeoutMs, final Function1<? super CallException, Unit> onFailure, Function1<? super MessageEvent, Unit> onSuccess) {
        String strZ = Z();
        if (strZ == null) {
            this.mainDispatcher.a(new Function0() { // from class: com.oplus.aiunit.vision.wwk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportWatchBridge.p1(onFailure);
                }
            });
        } else {
            this.commandClient.j(strZ, event, new g(onSuccess, onFailure), timeoutMs);
        }
    }

    public final void q0(Node node, boolean connected) {
        boolean zE = this.commandClient.e(node);
        y0("notifyConnectionState: connected=" + connected + ", sameDevice=" + zE);
        if (zE) {
            o0(connected);
        }
    }

    public final boolean q1(ScreenMirrorSportProto.ExerciseStatsData stats, StatsRecordAssembleResult assembleResult) {
        ScreenMirrorSportProto.ExerciseStatsDataResponse exerciseStatsDataResponseBuild = ScreenMirrorSportProto.ExerciseStatsDataResponse.newBuilder().setHeader(stats.getHeader()).setResultCode(assembleResult.getResultCode()).setState(assembleResult.getState()).setCorrectIndex(assembleResult.getCorrectIndex()).build();
        boolean zM1 = m1(new MessageEvent(t, 9, exerciseStatsDataResponseBuild.toByteArray()));
        y0("[1.9] sendV1StatsDataAck: result=" + exerciseStatsDataResponseBuild.getResultCode() + ", state=" + exerciseStatsDataResponseBuild.getState() + ", correctIndex=" + exerciseStatsDataResponseBuild.getCorrectIndex() + ", sent=" + zM1);
        return zM1;
    }

    public final boolean r0(long sessionId) {
        return this.sessionGate.m(sessionId);
    }

    public final StatsRecordAssembleResult r1() {
        return new StatsRecordAssembleResult(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SESSION_MISMATCH, ScreenMirrorSportProto.ScreenMirrorReceiveState.SCREEN_MIRROR_RECEIVE_STATE_DATA_CLEARED, 0, null, null, false, null, false, false, false, 1016, null);
    }

    public final boolean s0(SessionBindingAttempt attempt) {
        return this.sessionGate.n(attempt);
    }

    public final V1CommandResult s1() {
        return new V1CommandResult(100005, null, null, null, 14, null);
    }

    public final boolean t0(SportSessionStartSnapshot snapshot) {
        long sessionId = snapshot.getSessionId();
        return 1 <= sessionId && sessionId < 4294967296L && snapshot.getSportType() > 0 && snapshot.getSessionSource() != SportSessionSource.UNKNOWN;
    }

    public final void t1() {
        this.reconnectStopped = false;
        b0();
        a0();
    }

    public final boolean u0(ScreenMirrorSportProto.ExerciseMCUState state) {
        int i2 = b.$EnumSwitchMapping$2[state.ordinal()];
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
    }

    public final ReverseStartSportResult u1(ScreenMirrorSportProto.StartExerciseResponse response, SessionBindingAttempt bindingAttempt, ReverseStartRequest expectedRequest) {
        if (!s0(bindingAttempt)) {
            z0("[1.2] ignore stale response attempt=" + bindingAttempt.getToken());
            return new ReverseStartSportResult(100005, null, 2, null);
        }
        ReverseStartSportResult reverseStartSportResultK = a.a.K(response);
        if (!reverseStartSportResultK.c()) {
            return reverseStartSportResultK;
        }
        SportSessionStartSnapshot sessionSnapshot = reverseStartSportResultK.getSessionSnapshot();
        if (sessionSnapshot == null || !t0(sessionSnapshot)) {
            ScreenMirrorSportProto.ScreenMirrorHeader header = response.getHeader();
            Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
            z0("[1.2] reject malformed success response: sessionId=" + D1(header) + ", hasSport=" + response.hasSport() + ", status=" + response.getStatus());
            return new ReverseStartSportResult(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, null, 2, null);
        }
        if (sessionSnapshot.getSessionOwner() == expectedRequest.getEndpoint() && sessionSnapshot.getSportType() == expectedRequest.getSportType()) {
            if (!this.sessionGate.i(sessionSnapshot.getSessionId(), bindingAttempt)) {
                return new ReverseStartSportResult(100005, null, 2, null);
            }
            this.activeV1SportType = sessionSnapshot.getSportType();
            return reverseStartSportResultK;
        }
        z0("[1.2] reject response snapshot mismatch: expectedEndpoint=" + expectedRequest.getEndpoint() + ", actualEndpoint=" + sessionSnapshot.getSessionOwner() + ", expectedSport=" + expectedRequest.getSportType() + ", actualSport=" + sessionSnapshot.getSportType());
        return new ReverseStartSportResult(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, null, 2, null);
    }

    public final boolean v0(long sessionId) {
        return com.heytap.sports.cast.watch.protocol.c.INSTANCE.a(sessionId);
    }

    public final void w0(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            f2b.c("SportWatchBridge", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Function0<Unit> w1(final ReverseStartRequest request, final Function1<? super ReverseStartSportResult, Unit> onResult) {
        final SessionBindingAttempt sessionBindingAttemptE0 = e0();
        ScreenMirrorSportProto.StartExerciseRequest.Builder fullData = ScreenMirrorSportProto.StartExerciseRequest.newBuilder().setHeader(G1(0L)).setAction(ScreenMirrorSportProto.StartExerciseAction.START_EXERCISE_ACTION_START).setSport(I1(request.getEndpoint(), request.getSportType(), request.getSportDurationSeconds())).setActionTimestamp(K1()).setRealtimeData(H1()).setFullData(F1());
        a aVar = a.a;
        ScreenMirrorSportProto.StartExerciseRequest.Builder featureConfig = fullData.setFeatureConfig(aVar.c());
        ScreenMirrorSportProto.GoalConfig goalConfigE = aVar.e(request.getGoalType(), request.getGoalValue());
        if (goalConfigE != null) {
            featureConfig.setGoalData(goalConfigE);
        }
        MessageEvent messageEvent = new MessageEvent(t, 2, featureConfig.build().toByteArray());
        y0("[1.2] startSport: endpoint=" + request.getEndpoint() + ", sportType=" + request.getSportType() + ", courseId=" + request.getCourseId() + ", sportDurationSeconds=" + request.getSportDurationSeconds());
        o1(messageEvent, 10000L, new Function1() { // from class: com.oplus.aiunit.vision.mwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.x1(this.i, sessionBindingAttemptE0, onResult, (CallException) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.nwk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportWatchBridge.y1(this.i, sessionBindingAttemptE0, request, onResult, (MessageEvent) obj);
            }
        });
        return new Function0() { // from class: com.oplus.aiunit.vision.owk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportWatchBridge.z1(this.i, sessionBindingAttemptE0);
            }
        };
    }

    public final boolean x(ScreenMirrorSportProto.ScreenMirrorHeader header, int commandId) {
        long jD1 = D1(header);
        boolean zR0 = r0(jD1);
        if (!zR0) {
            z0("[1." + commandId + "] reject sessionId=" + jD1 + ", active=" + this.sessionGate.getActiveSessionId());
        }
        return zR0;
    }

    public final void x0(String message, Throwable throwable) {
        try {
            Result.Companion companion = Result.INSTANCE;
            f2b.h("SportWatchBridge", message, throwable);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final ScreenMirrorSportProto.ExerciseStateResponse y(ScreenMirrorSportProto.ExerciseStateResponse response, SessionBindingAttempt bindingAttempt, boolean relaxStartLikeSportRequirement) {
        if (bindingAttempt != null && !s0(bindingAttempt)) {
            z0("[1.10] ignore stale response attempt=" + bindingAttempt.getToken());
            return null;
        }
        ScreenMirrorSportProto.ExerciseMCUState state = response.getState();
        Intrinsics.checkNotNullExpressionValue(state, "getState(...)");
        if (!u0(state)) {
            return response;
        }
        if (!response.hasSport()) {
            if (relaxStartLikeSportRequirement) {
                ScreenMirrorSportProto.ScreenMirrorHeader header = response.getHeader();
                Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
                y0("[1.10] accept active response without sport for reconnect: sessionId=" + D1(header));
                return response;
            }
            ScreenMirrorSportProto.ScreenMirrorHeader header2 = response.getHeader();
            Intrinsics.checkNotNullExpressionValue(header2, "getHeader(...)");
            z0("[1.10] reject active response without sport: sessionId=" + D1(header2));
            return null;
        }
        SportSessionStartSnapshot sportSessionStartSnapshotF = a.a.F(response);
        if (t0(sportSessionStartSnapshotF)) {
            if (!f0(sportSessionStartSnapshotF.getSessionId(), "command-10-response", bindingAttempt)) {
                return null;
            }
            this.activeV1SportType = sportSessionStartSnapshotF.getSportType();
            return response;
        }
        z0("[1.10] reject malformed active response: sessionId=" + sportSessionStartSnapshotF.getSessionId() + ", sportType=" + sportSessionStartSnapshotF.getSportType() + ", source=" + sportSessionStartSnapshotF.getSessionSource());
        return null;
    }

    public final void y0(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            f2b.o("SportWatchBridge", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean z(ScreenMirrorSportProto.ScreenMirrorStatusNotify notify) {
        ScreenMirrorSportProto.ScreenMirrorHeader header = notify.getHeader();
        Intrinsics.checkNotNullExpressionValue(header, "getHeader(...)");
        long jD1 = D1(header);
        boolean z = notify.hasCastState() && notify.getCastState() == ScreenMirrorSportProto.ScreenMirrorCastState.SCREEN_MIRROR_CAST_STATE_OFF;
        if (notify.hasEndRejectReason() || notify.hasEndConfirmDecision()) {
            ScreenMirrorSportProto.ScreenMirrorHeader header2 = notify.getHeader();
            Intrinsics.checkNotNullExpressionValue(header2, "getHeader(...)");
            return x(header2, 6);
        }
        if (!z) {
            ScreenMirrorSportProto.ExerciseMCUState status = notify.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
            if (u0(status)) {
                if (!notify.hasSport()) {
                    z0("[1.6] reject active status without sport: sessionId=" + jD1);
                    return false;
                }
                SportSessionStartSnapshot sportSessionStartSnapshotH = a.a.H(notify);
                if (t0(sportSessionStartSnapshotH)) {
                    if (!h0(sportSessionStartSnapshotH.getSessionId())) {
                        return false;
                    }
                    this.activeV1SportType = sportSessionStartSnapshotH.getSportType();
                    return true;
                }
                z0("[1.6] reject malformed active status: sessionId=" + sportSessionStartSnapshotH.getSessionId() + ", sportType=" + sportSessionStartSnapshotH.getSportType() + ", source=" + sportSessionStartSnapshotH.getSessionSource());
                return false;
            }
        }
        if (!z || this.sessionGate.getActiveSessionId() != 0 || !v0(jD1)) {
            ScreenMirrorSportProto.ScreenMirrorHeader header3 = notify.getHeader();
            Intrinsics.checkNotNullExpressionValue(header3, "getHeader(...)");
            return x(header3, 6);
        }
        y0("[1.6] accept cast off before session bind: sessionId=" + jD1);
        return true;
    }

    public final void z0(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            f2b.v("SportWatchBridge", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public /* synthetic */ SportWatchBridge(Function1 function1, r1k r1kVar, CoroutineScope coroutineScope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i2 & 2) != 0 ? new qc0() : r1kVar, (i2 & 4) != 0 ? null : coroutineScope);
    }
}
