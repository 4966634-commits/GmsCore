package com.heytap.sports.cast.manager;

import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaSessionService;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.sport.services.CourseProjectionSurfaceMode;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.cast.floatwindow.FloatWindowFullscreenLaunchPolicy;
import com.heytap.sports.cast.manager.SportCastScreenPowerState;
import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.manager.WatchSportRealtimeAutoLaunchPolicy;
import com.heytap.sports.cast.manager.a;
import com.heytap.sports.cast.manager.d;
import com.heytap.sports.cast.manager.g;
import com.heytap.sports.cast.manager.i;
import com.heytap.sports.cast.manager.n;
import com.heytap.sports.cast.manager.q;
import com.heytap.sports.cast.manager.v;
import com.heytap.sports.cast.notification.SportCastAlwaysAllowDialogLauncher;
import com.heytap.sports.cast.util.SportCastTimeoutJob;
import com.heytap.sports.cast.watch.ipc.SportCastTransportApiProvider;
import com.heytap.sports.cast.watch.lifecycle.a;
import com.heytap.sports.cast.watch.protocol.EndConfirmDecision;
import com.heytap.sports.cast.watch.protocol.SportCastOperateSource;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import com.heytap.sports.cast.watch.protocol.SportWatchBridge;
import com.heytap.sports.cast.watch.protocol.StatsRecordAssembleError;
import com.heytap.sports.cast.watch.protocol.V1CommandResult;
import com.heytap.sports.cast.watch.protocol.WatchSportLifecycleState;
import com.heytap.sports.cast.watch.protocol.b;
import com.heytap.sports.cast.watch.routing.CastControlAction;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.heytap.sports.sportcast.R$string;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.AssembledSportRecord;
import com.oplus.aiunit.vision.CastTrackBatch;
import com.oplus.aiunit.vision.CourseProjectionResumeSnapshot;
import com.oplus.aiunit.vision.EndRejection;
import com.oplus.aiunit.vision.RecordingStateSnapshot;
import com.oplus.aiunit.vision.SportCastConnectionResult;
import com.oplus.aiunit.vision.SportCastConnectionState;
import com.oplus.aiunit.vision.SportCastControlState;
import com.oplus.aiunit.vision.SportCastKeyguardSurfaceInput;
import com.oplus.aiunit.vision.SportCastLaunchConsentInput;
import com.oplus.aiunit.vision.SportCastLaunchConsentState;
import com.oplus.aiunit.vision.SportCastPersistedSportIdentity;
import com.oplus.aiunit.vision.SportCastRegisterGateInput;
import com.oplus.aiunit.vision.SportCastSessionStartResult;
import com.oplus.aiunit.vision.SportCastSyncResult;
import com.oplus.aiunit.vision.SportSessionEnvelope;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import com.oplus.aiunit.vision.TrackMergeResult;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.WatchSportStatusNotify;
import com.oplus.aiunit.vision.a13;
import com.oplus.aiunit.vision.a66;
import com.oplus.aiunit.vision.a94;
import com.oplus.aiunit.vision.b0k;
import com.oplus.aiunit.vision.b13;
import com.oplus.aiunit.vision.c13;
import com.oplus.aiunit.vision.d2k;
import com.oplus.aiunit.vision.d94;
import com.oplus.aiunit.vision.e3k;
import com.oplus.aiunit.vision.e94;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f2k;
import com.oplus.aiunit.vision.f5k;
import com.oplus.aiunit.vision.h2k;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j1k;
import com.oplus.aiunit.vision.j2k;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l1k;
import com.oplus.aiunit.vision.n1k;
import com.oplus.aiunit.vision.orn;
import com.oplus.aiunit.vision.ox6;
import com.oplus.aiunit.vision.p1k;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.rqn;
import com.oplus.aiunit.vision.s0k;
import com.oplus.aiunit.vision.t0k;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.t3p;
import com.oplus.aiunit.vision.t5k;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w1k;
import com.oplus.aiunit.vision.x0k;
import com.oplus.aiunit.vision.x3h;
import com.oplus.aiunit.vision.x84;
import com.oplus.aiunit.vision.x8k;
import com.oplus.aiunit.vision.xik;
import com.oplus.aiunit.vision.xok;
import com.oplus.aiunit.vision.y03;
import com.oplus.aiunit.vision.y1k;
import com.oplus.aiunit.vision.y2k;
import com.oplus.aiunit.vision.z03;
import com.oplus.aiunit.vision.z1k;
import com.oplus.aiunit.vision.z84;
import com.oplus.aiunit.vision.zde;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000î\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010#\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ÷\u00032\u00020\u0001:\bø\u0003Ð\u0002Ó\u0002Î\u0002B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J1\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b(\u0010\u0015J\u0019\u0010)\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b)\u0010\u0015J-\u0010,\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010\u00192\b\u0010+\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b.\u0010/J+\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\b\u0010*\u001a\u0004\u0018\u00010\u00192\b\u00102\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b5\u0010/J\u0017\u00107\u001a\u00020\u00062\u0006\u0010\n\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0002¢\u0006\u0004\b9\u0010\bJ\u0017\u0010;\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u00062\b\b\u0002\u0010@\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0017H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010L\u001a\u00020\u00062\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00122\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bN\u0010HJ\u0019\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010T\u001a\u00020\u00062\b\u0010S\u001a\u0004\u0018\u00010RH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0006H\u0002¢\u0006\u0004\bV\u0010\bJ9\u0010Y\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020=2\b\u0010*\u001a\u0004\u0018\u00010\u00192\u0016\b\u0002\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0006\u0018\u00010WH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b[\u0010/J-\u0010_\u001a\u00020\u00062\b\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010^\u001a\u0004\u0018\u00010\\2\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b_\u0010`J\u0019\u0010c\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bg\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bh\u0010fJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bi\u0010fJ\u0017\u0010j\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bj\u0010fJO\u0010p\u001a\u00020\u00062\u0006\u0010b\u001a\u00020a2\u001c\u0010m\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0k\u0012\u0006\u0012\u0004\u0018\u00010\u00010W2\u0018\u0010o\u001a\u0014\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020\u00060nH\u0002¢\u0006\u0004\bp\u0010qJ\u001f\u0010t\u001a\u00020\u00062\u0006\u0010b\u001a\u00020a2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\bt\u0010uJ\u001f\u0010v\u001a\u00020\u00062\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bx\u0010fJ\u0011\u0010y\u001a\u0004\u0018\u00010aH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020{2\u0006\u0010\u001f\u001a\u00020=H\u0002¢\u0006\u0004\b|\u0010}J\u001a\u0010\u007f\u001a\u0004\u0018\u00010=2\u0006\u0010~\u001a\u00020{H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020=H\u0002¢\u0006\u0005\b\u0081\u0001\u0010?J\u0011\u0010\u0082\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0082\u0001\u0010\bJ\u001a\u0010\u0084\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0084\u0001\u0010BJ%\u0010\u0086\u0001\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00192\u0007\u0010\u0085\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J%\u0010\u0088\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J%\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010\u008a\u0001\u001a\u00020l2\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008d\u0001\u0010\bJ\u001b\u0010\u008f\u0001\u001a\u00020\u00172\u0007\u0010\u008e\u0001\u001a\u00020\\H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00062\u0007\u0010\u0091\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u0092\u0001\u0010BJ\u001b\u0010\u0093\u0001\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010EH\u0002¢\u0006\u0005\b\u0093\u0001\u0010HJ\u0011\u0010\u0094\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0094\u0001\u0010\bJ\u001c\u0010\u0097\u0001\u001a\u00020\u00172\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0012\u0010\u0099\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J$\u0010\u009d\u0001\u001a\u00020\u00172\u0007\u0010\u009b\u0001\u001a\u00020\u00192\u0007\u0010\u009c\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0019\u0010\u009f\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u009f\u0001\u0010\u0015J\u001a\u0010 \u0001\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0019\u0010¤\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0005\b¤\u0001\u0010\u0015J\u001c\u0010§\u0001\u001a\u00020\u00062\b\u0010¦\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001a\u0010©\u0001\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0011\u0010«\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b«\u0001\u0010\bJ\u0011\u0010¬\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b¬\u0001\u0010\bJ(\u0010¯\u0001\u001a\u00020\u00062\b\u0010®\u0001\u001a\u00030\u00ad\u00012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J1\u0010³\u0001\u001a\u00020\u00062\b\u0010²\u0001\u001a\u00030±\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J;\u0010¸\u0001\u001a\u00020\u00172\u0006\u0010F\u001a\u00020E2\t\b\u0002\u0010µ\u0001\u001a\u00020\u00172\t\b\u0002\u0010¶\u0001\u001a\u00020\u00172\t\b\u0002\u0010·\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J%\u0010»\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\t\u0010º\u0001\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0019\u0010½\u0001\u001a\u00020\u00062\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0005\b½\u0001\u0010HJ\u001c\u0010¾\u0001\u001a\u00020\u00062\b\u0010¦\u0001\u001a\u00030¥\u0001H\u0002¢\u0006\u0006\b¾\u0001\u0010¨\u0001J'\u0010À\u0001\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E2\u000b\b\u0002\u0010¿\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0011\u0010Â\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÂ\u0001\u0010\bJ\u0011\u0010Ã\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÃ\u0001\u0010\bJ\u001b\u0010Å\u0001\u001a\u00020\u00062\u0007\u0010Ä\u0001\u001a\u00020OH\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J%\u0010È\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\t\b\u0002\u0010Ç\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÈ\u0001\u0010É\u0001J/\u0010Í\u0001\u001a\u00020\u00062\u001b\u0010Ì\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\\0Ë\u00010Ê\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J#\u0010Ð\u0001\u001a\u00020\u00062\u000f\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010Ê\u0001H\u0002¢\u0006\u0006\bÐ\u0001\u0010Î\u0001J\u001c\u0010Ó\u0001\u001a\u00020\u00062\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0002¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u001d\u0010Õ\u0001\u001a\u00030Ñ\u00012\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0002¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001c\u0010Ø\u0001\u001a\u00020\u00062\t\b\u0002\u0010×\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bØ\u0001\u0010BJ\u0011\u0010Ù\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÙ\u0001\u0010\bJ\u0019\u0010Ú\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0005\bÚ\u0001\u0010\u0015J\u0011\u0010Û\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÛ\u0001\u0010DJ\u001b\u0010Ü\u0001\u001a\u00020\u00062\u0007\u0010Ä\u0001\u001a\u00020OH\u0002¢\u0006\u0006\bÜ\u0001\u0010Æ\u0001J\u0011\u0010Ý\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bÝ\u0001\u0010\bJ\u0014\u0010Þ\u0001\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0011\u0010à\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bà\u0001\u0010\bJ\u0011\u0010á\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bá\u0001\u0010\bJ\u0011\u0010â\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bâ\u0001\u0010\bJ\u0011\u0010ã\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bã\u0001\u0010\bJ\u0011\u0010ä\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bä\u0001\u0010\bJ\u0019\u0010å\u0001\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0005\bå\u0001\u0010\u0015J\u001b\u0010æ\u0001\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0005\bæ\u0001\u0010\u0015J\u001a\u0010ç\u0001\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001b\u0010é\u0001\u001a\u00020\u00062\u0007\u0010\u008e\u0001\u001a\u00020\\H\u0002¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u0013\u0010ì\u0001\u001a\u00030ë\u0001H\u0002¢\u0006\u0006\bì\u0001\u0010í\u0001J\u0011\u0010î\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bî\u0001\u0010DJ\u001c\u0010ï\u0001\u001a\u00020\u00172\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0002¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u0011\u0010ñ\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bñ\u0001\u0010DJ\u0011\u0010ò\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bò\u0001\u0010DJ\u0019\u0010ó\u0001\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0005\bó\u0001\u0010\u0015J\u0013\u0010õ\u0001\u001a\u00030ô\u0001H\u0002¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u001c\u0010ø\u0001\u001a\u00020\u00062\t\b\u0002\u0010÷\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bø\u0001\u0010BJ\u0011\u0010ù\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bù\u0001\u0010\bJ\u0011\u0010ú\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bú\u0001\u0010\bJ\u0011\u0010û\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bû\u0001\u0010\bJ\u0011\u0010ü\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bü\u0001\u0010\bJ\u001c\u0010þ\u0001\u001a\u00020\u00062\t\b\u0002\u0010ý\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bþ\u0001\u0010BJ\u001c\u0010ÿ\u0001\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\bÿ\u0001\u0010ª\u0001J'\u0010\u0081\u0002\u001a\u00020\u00062\b\u0010\u0096\u0001\u001a\u00030ë\u00012\t\b\u0002\u0010\u0080\u0002\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u0011\u0010\u0083\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0083\u0002\u0010\bJ>\u0010\u0088\u0002\u001a\u00020\u00062\t\b\u0002\u0010\u0084\u0002\u001a\u00020\u00172\t\b\u0002\u0010\u0085\u0002\u001a\u00020\u00172\t\b\u0002\u0010\u0086\u0002\u001a\u00020\u00172\t\b\u0002\u0010\u0087\u0002\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J\u001a\u0010\u008a\u0002\u001a\u00020\u00062\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u001a\u0010\u008d\u0002\u001a\u00020\u00062\u0007\u0010\u008c\u0002\u001a\u00020\u0017H\u0002¢\u0006\u0005\b\u008d\u0002\u0010BJ\u0011\u0010\u008e\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\bJ\u0011\u0010\u008f\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u008f\u0002\u0010\bJ\u0011\u0010\u0090\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0090\u0002\u0010\bJ\u0011\u0010\u0091\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0091\u0002\u0010\bJ\u001a\u0010\u0093\u0002\u001a\u00020\u00062\u0007\u0010\u0092\u0002\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0093\u0002\u0010\u0015J\u0011\u0010\u0094\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0094\u0002\u0010\bJ\u0011\u0010\u0096\u0002\u001a\u00030\u0095\u0002¢\u0006\u0006\b\u0096\u0002\u0010\u0097\u0002J+\u0010\u0099\u0002\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0007\u0010\u0098\u0002\u001a\u00020\\2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001¢\u0006\u0006\b\u0099\u0002\u0010\u009a\u0002J!\u0010\u009b\u0002\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0005\b\u009b\u0002\u0010#J*\u0010\u009c\u0002\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u000f\u0010\u009e\u0002\u001a\u00020\u0006¢\u0006\u0005\b\u009e\u0002\u0010\bJ$\u0010¡\u0002\u001a\u00020\u00062\u0007\u0010\u009f\u0002\u001a\u00020\u00172\t\b\u0002\u0010 \u0002\u001a\u00020\u0017¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u0019\u0010£\u0002\u001a\u00020\u00062\u0007\u0010Ä\u0001\u001a\u00020\\¢\u0006\u0006\b£\u0002\u0010ê\u0001J'\u0010¥\u0002\u001a\u00020\u00062\u0015\u0010¤\u0002\u001a\u0010\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u0017\u0018\u00010W¢\u0006\u0006\b¥\u0002\u0010¦\u0002J\u0013\u0010¨\u0002\u001a\u00030§\u0002H\u0000¢\u0006\u0006\b¨\u0002\u0010©\u0002J\u001a\u0010¬\u0002\u001a\u00020\u00062\b\u0010«\u0002\u001a\u00030ª\u0002¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J\u0018\u0010¯\u0002\u001a\u00020\u00062\u0007\u0010®\u0002\u001a\u00020\u0017¢\u0006\u0005\b¯\u0002\u0010BJ\u001a\u0010²\u0002\u001a\u00020\u00062\b\u0010±\u0002\u001a\u00030°\u0002¢\u0006\u0006\b²\u0002\u0010³\u0002J\u000f\u0010´\u0002\u001a\u00020\u0006¢\u0006\u0005\b´\u0002\u0010\bJ%\u0010¶\u0002\u001a\u00020\u00062\u0013\u0010µ\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060W¢\u0006\u0006\b¶\u0002\u0010¦\u0002J\u000f\u0010·\u0002\u001a\u00020\u0017¢\u0006\u0005\b·\u0002\u0010DJ\u000f\u0010¸\u0002\u001a\u00020\u0006¢\u0006\u0005\b¸\u0002\u0010\bJ\u000f\u0010¹\u0002\u001a\u00020\u0006¢\u0006\u0005\b¹\u0002\u0010\bJ\u0018\u0010»\u0002\u001a\u00020\u00062\u0007\u0010º\u0002\u001a\u00020\u0017¢\u0006\u0005\b»\u0002\u0010BJ\u0018\u0010¼\u0002\u001a\u00020\u00062\u0007\u0010º\u0002\u001a\u00020\u0017¢\u0006\u0005\b¼\u0002\u0010BJ4\u0010Á\u0002\u001a\u00020\u00062\u0007\u0010½\u0002\u001a\u00020\\2\u0007\u0010¾\u0002\u001a\u00020\\2\u0007\u0010¿\u0002\u001a\u00020\\2\u0007\u0010À\u0002\u001a\u00020\\¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J\u000f\u0010Ã\u0002\u001a\u00020\u0006¢\u0006\u0005\bÃ\u0002\u0010\bJ\u0017\u0010Ä\u0002\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E¢\u0006\u0005\bÄ\u0002\u0010HJ \u0010Å\u0002\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\\¢\u0006\u0006\bÅ\u0002\u0010Æ\u0002J\u0018\u0010Ç\u0002\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0006\bÇ\u0002\u0010ª\u0001J$\u0010È\u0002\u001a\u00020\u00062\b\u0010Ò\u0001\u001a\u00030Ñ\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0006\bÈ\u0002\u0010É\u0002J\u000f\u0010Ê\u0002\u001a\u00020\u0006¢\u0006\u0005\bÊ\u0002\u0010\bJ\u000f\u0010Ë\u0002\u001a\u00020\u0006¢\u0006\u0005\bË\u0002\u0010\bJ\u0013\u0010Ì\u0002\u001a\u00030ë\u0001H\u0000¢\u0006\u0006\bÌ\u0002\u0010í\u0001J\u000f\u0010Í\u0002\u001a\u00020\u0006¢\u0006\u0005\bÍ\u0002\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0002\u0010Ï\u0002R\u0017\u0010Ñ\u0002\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0002\u0010 \u0001R\u0018\u0010Õ\u0002\u001a\u00030Ò\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0002\u0010Ô\u0002R\u0019\u0010Ø\u0002\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0002\u0010×\u0002R\u0019\u0010Ú\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010 \u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0002\u0010 \u0001R\u0019\u0010Ý\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0002\u0010 \u0001R\u001c\u0010à\u0002\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u0019\u0010â\u0002\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0002\u0010×\u0002R\u001a\u0010æ\u0002\u001a\u00030ã\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0002\u0010å\u0002R\u001c\u0010ê\u0002\u001a\u0005\u0018\u00010ç\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0002\u0010é\u0002R!\u0010ð\u0002\u001a\u00030ë\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0002\u0010í\u0002\u001a\u0006\bî\u0002\u0010ï\u0002R!\u0010õ\u0002\u001a\u00030ñ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bò\u0002\u0010í\u0002\u001a\u0006\bó\u0002\u0010ô\u0002R\u0018\u0010ù\u0002\u001a\u00030ö\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0002\u0010ø\u0002R\u0019\u0010û\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0002\u0010 \u0001R\u0018\u0010ÿ\u0002\u001a\u00030ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0002\u0010þ\u0002R\u0018\u0010\u0083\u0003\u001a\u00030\u0080\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0003\u0010\u0082\u0003R\u0018\u0010\u0087\u0003\u001a\u00030\u0084\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0003\u0010\u0086\u0003R\u001a\u0010\u008b\u0003\u001a\u00030\u0088\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0003\u0010\u008a\u0003R\u0019\u0010\u008d\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0003\u0010 \u0001R\u0019\u0010\u008f\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0003\u0010 \u0001R!\u0010\u0094\u0003\u001a\u00030\u0090\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0003\u0010í\u0002\u001a\u0006\b\u0092\u0003\u0010\u0093\u0003R\u0018\u0010\u0098\u0003\u001a\u00030\u0095\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0003\u0010\u0097\u0003R\u0018\u0010\u009a\u0003\u001a\u00030\u0095\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0003\u0010\u0097\u0003R\u0018\u0010\u009c\u0003\u001a\u00030\u0095\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0003\u0010\u0097\u0003R\u001b\u0010\u009f\u0003\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0003\u0010\u009e\u0003R\u0019\u0010¡\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0003\u0010 \u0001R\u0019\u0010£\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0003\u0010 \u0001R\u0019\u0010¥\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0003\u0010 \u0001R\u0019\u0010§\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0003\u0010 \u0001R\u001e\u0010«\u0003\u001a\t\u0012\u0004\u0012\u00020\u00190¨\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0003\u0010ª\u0003R\u0019\u0010\u00ad\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0003\u0010 \u0001R\u0019\u0010°\u0003\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0003\u0010¯\u0003R\u0019\u0010²\u0003\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0003\u0010¯\u0003R\u001b\u0010´\u0003\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0002\u0010³\u0003R\u001b\u0010µ\u0003\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0003\u0010\u009e\u0003R\u0019\u0010·\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0003\u0010 \u0001R\u001b\u0010º\u0003\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0003\u0010¹\u0003R\u0019\u0010¼\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0003\u0010 \u0001R\u0019\u0010¾\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0003\u0010 \u0001R\u0019\u0010À\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0003\u0010 \u0001R\u0019\u0010Â\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0003\u0010 \u0001R\u001c\u0010Å\u0003\u001a\u0005\u0018\u00010ª\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0003\u0010Ä\u0003R\u0019\u0010Ç\u0003\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0003\u0010 \u0001R\u001a\u0010Ê\u0003\u001a\u00030°\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0003\u0010É\u0003R\u0018\u0010Î\u0003\u001a\u00030Ë\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0003\u0010Í\u0003R'\u0010Ñ\u0003\u001a\u0010\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u0017\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0003\u0010Ð\u0003R\u0018\u0010Õ\u0003\u001a\u00030Ò\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0003\u0010Ô\u0003R\u0018\u0010Ù\u0003\u001a\u00030Ö\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0003\u0010Ø\u0003R!\u0010Þ\u0003\u001a\u00030Ú\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0003\u0010í\u0002\u001a\u0006\bÜ\u0003\u0010Ý\u0003R\u0018\u0010â\u0003\u001a\u00030ß\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0003\u0010á\u0003R\u0018\u0010å\u0003\u001a\u00030ã\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010ä\u0003R\u0018\u0010è\u0003\u001a\u00030æ\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010ç\u0003R\u0018\u0010ì\u0003\u001a\u00030é\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\bê\u0003\u0010ë\u0003R\u0016\u0010î\u0003\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bí\u0003\u0010DR\u0018\u0010ò\u0003\u001a\u00030ï\u00038@X\u0080\u0004¢\u0006\b\u001a\u0006\bð\u0003\u0010ñ\u0003R\u0015\u0010ö\u0003\u001a\u00030ó\u00038F¢\u0006\b\u001a\u0006\bô\u0003\u0010õ\u0003¨\u0006ù\u0003"}, d2 = {"Lcom/heytap/sports/cast/manager/SportNotifyManager;", "", "Lcom/oplus/aiunit/vision/t2k;", "coroutineRuntime", "<init>", "(Lcom/oplus/aiunit/vision/t2k;)V", "", "d3", "()V", "Lcom/heytap/sports/cast/watch/protocol/b;", NotificationCompat.CATEGORY_EVENT, "w3", "(Lcom/heytap/sports/cast/watch/protocol/b;)V", "", "Lcom/heytap/sports/cast/manager/a;", "effects", "H0", "(Ljava/util/List;)V", "", "reason", "p1", "(Ljava/lang/String;)V", "C4", "", "isFloatSwitch", "", "sessionId", "outcome", "detail", "U2", "(ZJLjava/lang/String;Ljava/lang/String;)V", Constants.EXTRA_INTENT_ACTION, "Landroid/os/Bundle;", "extras", "K1", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Lcom/heytap/sports/cast/manager/g;", "r2", "(Lcom/heytap/sports/cast/manager/g;)V", "source", "E2", "z3", "realtimeActionToken", "requestedAction", "u2", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "C2", "(Ljava/lang/Long;)V", "Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;", "kind", "requestedSessionId", "t2", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;Ljava/lang/Long;Ljava/lang/Long;)V", "v2", "Lcom/heytap/sports/cast/manager/g$n;", "D2", "(Lcom/heytap/sports/cast/manager/g$n;)V", "A2", "Lcom/heytap/sports/cast/manager/g$j;", "x2", "(Lcom/heytap/sports/cast/manager/g$j;)V", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "Y3", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;)V", "unregisterFromWatch", "A4", "(Z)V", "I2", "()Z", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "q3", "(Lcom/oplus/aiunit/vision/wok;)V", "Lcom/oplus/aiunit/vision/wn0;", "record", "deviceMac", "t3", "(Lcom/oplus/aiunit/vision/wn0;Ljava/lang/String;Lcom/oplus/aiunit/vision/wok;)V", "r3", "Lcom/heytap/sports/cast/manager/b;", "E1", "(Lcom/oplus/aiunit/vision/wok;)Lcom/heytap/sports/cast/manager/b;", "Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", StravaActivity.ERROR, "s3", "(Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;)V", "u3", "Lkotlin/Function1;", "courseEndCallback", "e4", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "d4", "", "distanceMeters", "floorLayers", "g4", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "Lcom/heytap/sports/cast/manager/SportNotifyManager$b;", "request", "K3", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$b;)Lcom/heytap/sports/cast/manager/SportNotifyManager$b;", "P1", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$b;)V", "V1", Node.I_TAG, "N1", "T1", "Lkotlin/coroutines/Continuation;", "Lcom/heytap/sports/cast/watch/protocol/d;", zzfjs.zzaD, "Lkotlin/Function2;", "onResult", "M2", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlinx/coroutines/Job;", "job", "d2", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$b;Lkotlinx/coroutines/Job;)V", "G3", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$b;Ljava/lang/String;)V", "T0", "q1", "()Lcom/heytap/sports/cast/manager/SportNotifyManager$b;", "Lcom/oplus/aiunit/vision/a13;", "l1", "(Lcom/heytap/sports/cast/watch/routing/CastControlAction;)Lcom/oplus/aiunit/vision/a13;", "intent", "z1", "(Lcom/oplus/aiunit/vision/a13;)Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "O0", "F3", "isPaused", "U0", "success", "c1", "(Ljava/lang/Long;Z)V", "b1", "(ZLjava/lang/Long;)V", "result", "Z0", "(Lcom/heytap/sports/cast/watch/protocol/d;Ljava/lang/Long;)V", "y4", "status", "L2", "(I)Z", "connected", "c3", "w2", "b2", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "state", "K2", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)Z", "a3", "()J", "activeSessionId", "persistedActiveSessionId", "x4", "(JJ)Z", "a0", "Z", "(J)Z", "w1", "(JLjava/lang/String;)V", "c4", "Lcom/oplus/aiunit/vision/r3p;", "notify", "x3", "(Lcom/oplus/aiunit/vision/r3p;)V", "e3", "(J)V", "g1", "j1", "Lcom/oplus/aiunit/vision/nx6;", "rejection", "W0", "(Lcom/oplus/aiunit/vision/nx6;Ljava/lang/Long;)V", "Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;", "decision", "V0", "(Lcom/heytap/sports/cast/watch/protocol/EndConfirmDecision;ZLjava/lang/Long;)V", "fromReverseStart", "resumeLocalDisplay", "allowTerminalIdReuse", "o3", "(Lcom/oplus/aiunit/vision/wok;ZZZ)Z", "sessionToken", "P3", "(Ljava/lang/String;Lcom/heytap/sports/cast/manager/b;)V", "W2", "X2", "forceMainAppForeground", "D3", "(Lcom/oplus/aiunit/vision/wok;Ljava/lang/Boolean;)V", "O2", "A3", zzfjs.zzad, "R3", "(Lcom/heytap/sports/cast/manager/b;)V", "skipLaunchConsentAck", "P2", "(Ljava/lang/String;Z)V", "Lcom/oplus/aiunit/vision/vok;", "", "envelope", "n3", "(Lcom/oplus/aiunit/vision/vok;)V", "Lcom/oplus/aiunit/vision/f13;", "v3", "Lcom/oplus/aiunit/vision/o3p;", "data", "L1", "(Lcom/oplus/aiunit/vision/o3p;)V", "K0", "(Lcom/oplus/aiunit/vision/o3p;)Lcom/oplus/aiunit/vision/o3p;", "skipWaitingNotification", "Y1", "c2", "a2", "J2", "C3", "J3", "V2", "()Lcom/heytap/sports/cast/manager/b;", "v1", "T3", "i1", "s2", "K4", "j3", "H4", "y3", "(Ljava/lang/String;)Z", "B2", "(I)V", "Lcom/oplus/aiunit/vision/f0k;", "D1", "()Lcom/oplus/aiunit/vision/f0k;", "h1", "X1", "(Lcom/oplus/aiunit/vision/o3p;)Z", "G2", "Q3", "Z2", "Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "C1", "()Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "showAlwaysAllowGuide", "M0", "U3", "Y2", "L0", "k1", "cancelPrompt", "N3", "I1", "syncEndState", "R0", "(Lcom/oplus/aiunit/vision/f0k;Z)V", "H1", "clearSession", "resetSurface", "resetLaunchConsent", "suspendAodTransport", "L3", "(ZZZZ)V", "B3", "(Lcom/oplus/aiunit/vision/wn0;)V", "valid", "b3", "a1", "Y0", "S2", "f1", "recordId", "d1", "e1", "Lcom/oplus/aiunit/vision/x3h;", "S3", "()Lcom/oplus/aiunit/vision/x3h;", "sportMode", "H3", "(JILcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)V", "o2", "y2", "(JLjava/lang/String;Landroid/os/Bundle;)V", "D0", "visible", "isChangingConfigurations", "k3", "(ZZ)V", "x1", "consumer", "v4", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/oplus/aiunit/vision/c94;", "A1", "()Lcom/oplus/aiunit/vision/c94;", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, "p4", "(Landroid/app/PendingIntent;)V", "isCourseFatBurn", "n4", "Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "mode", "r4", "(Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;)V", "r1", "callback", "e2", "H2", "a4", "b4", DownloadService.KEY_FOREGROUND, "l4", "j4", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "t4", "(IIII)V", "t1", "P0", "h3", "(JI)V", "f3", "M1", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "D4", "F4", "B1", "F1", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/t2k;", "b", "useFluidCloud", "Lcom/oplus/aiunit/vision/e3k;", "c", "Lcom/oplus/aiunit/vision/e3k;", "surfaceCoordinator", "d", "I", "lastSportStatus", "e", "exerciseActive", "f", "g", "isWatchConnected", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/o3p;", "lastDisplayData", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "currentTrackSportMode", "Lcom/oplus/aiunit/vision/rqn;", "j", "Lcom/oplus/aiunit/vision/rqn;", "trackPointMerger", "Lcom/heytap/sports/cast/manager/SportNotifyManager$c;", "k", "Lcom/heytap/sports/cast/manager/SportNotifyManager$c;", "latestPhoneSportStatus", "Lcom/heytap/sports/cast/manager/r;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "n2", "()Lcom/heytap/sports/cast/manager/r;", "sessionStore", "Lcom/heytap/sports/cast/manager/p;", CmcdData.OBJECT_TYPE_MANIFEST, "m2", "()Lcom/heytap/sports/cast/manager/p;", "sessionCoordinator", "Lcom/oplus/aiunit/vision/d2k;", "n", "Lcom/oplus/aiunit/vision/d2k;", "recordSessionGate", "o", "destroyed", "Lcom/heytap/sports/cast/manager/SportCastRecordCoordinator;", TtmlNode.TAG_P, "Lcom/heytap/sports/cast/manager/SportCastRecordCoordinator;", "recordCoordinator", "Lcom/heytap/sports/cast/manager/j;", "q", "Lcom/heytap/sports/cast/manager/j;", "connectionReducer", "Lcom/oplus/aiunit/vision/n1k;", "r", "Lcom/oplus/aiunit/vision/n1k;", "launchConsentStore", "Lcom/oplus/aiunit/vision/m1k;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/m1k;", "launchConsentState", "t", "pendingColdSameSessionRestore", "u", "alwaysAllowDialogShownForSession", "Lcom/heytap/sports/cast/notification/SportCastAlwaysAllowDialogLauncher;", "v", "g2", "()Lcom/heytap/sports/cast/notification/SportCastAlwaysAllowDialogLauncher;", "alwaysAllowDialogLauncher", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "w", "Lcom/heytap/sports/cast/util/SportCastTimeoutJob;", "disconnectedAutoDismissTimeout", "x", "aodDebounceTimeout", "y", "aodSyncFallbackTimeout", "z", "Lkotlinx/coroutines/Job;", "aodDebounceQueryJob", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "uiSuppressedByUser", "B", "suppressEndWaitingAfterInvalid", "C", "ignoreRecordImportForLocalStop", "D", "terminalLatched", "", ExifInterface.LONGITUDE_EAST, "Ljava/util/Set;", "reconnectSuppressedSessionIds", UserInfo.SEX_FEMALE, "coldRestoreAbandonedForPhoneSport", "G", "J", "castOffBeforeRestoreSessionId", "H", "phonePauseResumeAppliedAtMs", "Lcom/heytap/sports/cast/manager/SportNotifyManager$b;", "pendingControl", "controlJob", "K", "realTimeActivityLaunchedForSession", "L", "Lcom/heytap/sports/cast/manager/b;", "pendingWatchRealtimePageToken", "M", "mainAppInForeground", "N", "realtimePageVisible", UserInfo.SEX_OTHER, "watchRealtimeAutoLaunchInFlight", "P", "coursePageForeground", "Q", "Landroid/app/PendingIntent;", "courseProjectionReturnIntent", "R", "courseProjectionIsFatBurn", "S", "Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "courseProjectionSurfaceMode", "Lcom/heytap/sports/cast/manager/t;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/sports/cast/manager/t;", "stateSynchronizer", "U", "Lkotlin/jvm/functions/Function1;", "reverseStartSessionConsumer", "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/heytap/sports/cast/watch/protocol/SportWatchBridge;", "watchBridge", "Lcom/heytap/sports/cast/manager/h;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/sports/cast/manager/h;", "aodTransportCoordinator", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerObserver;", "X", "l2", "()Lcom/heytap/sports/cast/manager/SportCastScreenPowerObserver;", "screenPowerObserver", "Lcom/oplus/aiunit/vision/b13;", "Y", "Lcom/oplus/aiunit/vision/b13;", "castIntentSink", "Lcom/oplus/aiunit/vision/c13;", "Lcom/oplus/aiunit/vision/c13;", "castRouter", "Lcom/heytap/sports/cast/manager/SportCastActionDispatcher;", "Lcom/heytap/sports/cast/manager/SportCastActionDispatcher;", "actionDispatcher", "Landroid/content/Context;", "h2", "()Landroid/content/Context;", "context", "i2", "controlInFlight", "Lkotlinx/coroutines/CoroutineScope;", "k2", "()Lkotlinx/coroutines/CoroutineScope;", "runtimeScope", "Lcom/heytap/sports/cast/notification/e;", "j2", "()Lcom/heytap/sports/cast/notification/e;", "notificationHelper", "b0", "ControlKind", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportNotifyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportNotifyManager.kt\ncom/heytap/sports/cast/manager/SportNotifyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3986:1\n1869#2,2:3987\n1869#2,2:3990\n1869#2,2:3992\n1869#2,2:3994\n1761#2,3:3996\n1869#2,2:3999\n1869#2,2:4001\n1#3:3989\n*S KotlinDebug\n*F\n+ 1 SportNotifyManager.kt\ncom/heytap/sports/cast/manager/SportNotifyManager\n*L\n442#1:3987,2\n1811#1:3990,2\n1954#1:3992,2\n2491#1:3994,2\n2540#1:3996,3\n3314#1:3999,2\n3462#1:4001,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportNotifyManager {

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean uiSuppressedByUser;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean suppressEndWaitingAfterInvalid;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean ignoreRecordImportForLocalStop;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean terminalLatched;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Set<Long> reconnectSuppressedSessionIds;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean coldRestoreAbandonedForPhoneSport;

    /* renamed from: G, reason: from kotlin metadata */
    public long castOffBeforeRestoreSessionId;

    /* renamed from: H, reason: from kotlin metadata */
    public long phonePauseResumeAppliedAtMs;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public PendingControl pendingControl;

    /* renamed from: J, reason: from kotlin metadata */
    @Nullable
    public Job controlJob;

    /* renamed from: K, reason: from kotlin metadata */
    public boolean realTimeActivityLaunchedForSession;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken pendingWatchRealtimePageToken;

    /* renamed from: M, reason: from kotlin metadata */
    public boolean mainAppInForeground;

    /* renamed from: N, reason: from kotlin metadata */
    public boolean realtimePageVisible;

    /* renamed from: O, reason: from kotlin metadata */
    public boolean watchRealtimeAutoLaunchInFlight;

    /* renamed from: P, reason: from kotlin metadata */
    public boolean coursePageForeground;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public volatile PendingIntent courseProjectionReturnIntent;

    /* renamed from: R, reason: from kotlin metadata */
    public boolean courseProjectionIsFatBurn;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public CourseProjectionSurfaceMode courseProjectionSurfaceMode;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public final t stateSynchronizer;

    /* renamed from: U, reason: from kotlin metadata */
    @Nullable
    public Function1<? super SportSessionStartSnapshot, Boolean> reverseStartSessionConsumer;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public final SportWatchBridge watchBridge;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final h aodTransportCoordinator;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final Lazy screenPowerObserver;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public final b13 castIntentSink;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final c13 castRouter;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final t2k coroutineRuntime;

    /* renamed from: a0, reason: from kotlin metadata */
    @NotNull
    public final SportCastActionDispatcher actionDispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean useFluidCloud;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final e3k surfaceCoordinator;

    /* renamed from: d, reason: from kotlin metadata */
    public int lastSportStatus;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean exerciseActive;

    /* renamed from: f, reason: from kotlin metadata */
    public volatile boolean isPaused;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isWatchConnected;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public WatchSportDisplayData lastDisplayData;

    /* renamed from: i, reason: from kotlin metadata */
    public int currentTrackSportMode;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public rqn trackPointMerger;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public PhoneSportStatus latestPhoneSportStatus;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionStore;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionCoordinator;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final d2k recordSessionGate;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean destroyed;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final SportCastRecordCoordinator recordCoordinator;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final j connectionReducer;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final n1k launchConsentStore;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public SportCastLaunchConsentState launchConsentState;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean pendingColdSameSessionRestore;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean alwaysAllowDialogShownForSession;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy alwaysAllowDialogLauncher;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob disconnectedAutoDismissTimeout;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob aodDebounceTimeout;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final SportCastTimeoutJob aodSyncFallbackTimeout;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public Job aodDebounceQueryJob;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;", "", "<init>", "(Ljava/lang/String;I)V", "CONTROL", "PRE_END", "CALIBRATED_END", "CANCEL_END_CONFIRMATION", "END_WITHOUT_SAVE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ControlKind {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ControlKind[] $VALUES;
        public static final ControlKind CONTROL = new ControlKind("CONTROL", 0);
        public static final ControlKind PRE_END = new ControlKind("PRE_END", 1);
        public static final ControlKind CALIBRATED_END = new ControlKind("CALIBRATED_END", 2);
        public static final ControlKind CANCEL_END_CONFIRMATION = new ControlKind("CANCEL_END_CONFIRMATION", 3);
        public static final ControlKind END_WITHOUT_SAVE = new ControlKind("END_WITHOUT_SAVE", 4);

        private static final /* synthetic */ ControlKind[] $values() {
            return new ControlKind[]{CONTROL, PRE_END, CALIBRATED_END, CANCEL_END_CONFIRMATION, END_WITHOUT_SAVE};
        }

        static {
            ControlKind[] controlKindArr$values = $values();
            $VALUES = controlKindArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(controlKindArr$values);
        }

        private ControlKind(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ControlKind> getEntries() {
            return $ENTRIES;
        }

        public static ControlKind valueOf(String str) {
            return (ControlKind) Enum.valueOf(ControlKind.class, str);
        }

        public static ControlKind[] values() {
            return (ControlKind[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/heytap/sports/cast/manager/SportNotifyManager$a;", "", "<init>", "()V", "", "status", "", "b", "(I)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "", "DISCONNECT_AUTO_DISMISS_MS", "J", "SCREEN_OFF_PAUSE_DELAY_MS", "SCREEN_OFF_SYNC_FALLBACK_MS", "PAUSE_RESUME_STALE_GRACE_MS", "SPORT_STATUS_UNKNOWN", "I", "SPORT_STATUS_ACTIVE", "SPORT_STATUS_PAUSED", "SPORT_STATUS_ENDED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.SportNotifyManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String b(int status) {
            if (status == -1) {
                return "UNKNOWN(-1)";
            }
            if (status == 0) {
                return "ACTIVE(0)";
            }
            if (status == 1) {
                return "PAUSED(1)";
            }
            if (status == 2) {
                return "ENDED(2)";
            }
            return "OTHER(" + status + ")";
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/manager/SportNotifyManager$c;", "", "", "sessionId", "", "sportMode", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "mcuState", "<init>", "(JILcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "I", "c", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "()Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.SportNotifyManager$c, reason: from toString */
    public static final /* data */ class PhoneSportStatus {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long sessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int sportMode;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ScreenMirrorSportProto.ExerciseMCUState mcuState;

        public PhoneSportStatus(long j, int i, @NotNull ScreenMirrorSportProto.ExerciseMCUState mcuState) {
            Intrinsics.checkNotNullParameter(mcuState, "mcuState");
            this.sessionId = j;
            this.sportMode = i;
            this.mcuState = mcuState;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ScreenMirrorSportProto.ExerciseMCUState getMcuState() {
            return this.mcuState;
        }

        /* renamed from: b, reason: from getter */
        public final long getSessionId() {
            return this.sessionId;
        }

        /* renamed from: c, reason: from getter */
        public final int getSportMode() {
            return this.sportMode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhoneSportStatus)) {
                return false;
            }
            PhoneSportStatus phoneSportStatus = (PhoneSportStatus) other;
            return this.sessionId == phoneSportStatus.sessionId && this.sportMode == phoneSportStatus.sportMode && this.mcuState == phoneSportStatus.mcuState;
        }

        public int hashCode() {
            return (((Long.hashCode(this.sessionId) * 31) + Integer.hashCode(this.sportMode)) * 31) + this.mcuState.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneSportStatus(sessionId=" + this.sessionId + ", sportMode=" + this.sportMode + ", mcuState=" + this.mcuState + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;
        public static final /* synthetic */ int[] $EnumSwitchMapping$9;

        static {
            int[] iArr = new int[AodTransportCommand.values().length];
            try {
                iArr[AodTransportCommand.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AodTransportCommand.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ControlKind.values().length];
            try {
                iArr2[ControlKind.CONTROL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ControlKind.PRE_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ControlKind.CALIBRATED_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ControlKind.CANCEL_END_CONFIRMATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ControlKind.END_WITHOUT_SAVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CastControlAction.values().length];
            try {
                iArr3[CastControlAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[CastControlAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[CastControlAction.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[WatchSportLifecycleState.values().length];
            try {
                iArr4[WatchSportLifecycleState.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[WatchSportLifecycleState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[WatchSportLifecycleState.STOPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[WatchSportLifecycleState.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[WatchSportLifecycleState.PRE_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[WatchSportLifecycleState.PREPARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[WatchSportLifecycleState.PRE_STOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[WatchSportRealtimeAutoLaunchPolicy.Decision.values().length];
            try {
                iArr5[WatchSportRealtimeAutoLaunchPolicy.Decision.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[WatchSportRealtimeAutoLaunchPolicy.Decision.IMMEDIATELY.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr5[WatchSportRealtimeAutoLaunchPolicy.Decision.WHEN_APP_FOREGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[SportCastRegisterGateDecision.values().length];
            try {
                iArr6[SportCastRegisterGateDecision.REGISTER_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr6[SportCastRegisterGateDecision.SHOW_FOREGROUND_DIALOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr6[SportCastRegisterGateDecision.SHOW_BACKGROUND_PROMPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr6[SportCastRegisterGateDecision.SUPPRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[SportCastRegisterGateDecision.WAIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[SportCastKeyguardSurfaceCommand.values().length];
            try {
                iArr7[SportCastKeyguardSurfaceCommand.PARK_FLOAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr7[SportCastKeyguardSurfaceCommand.RESTORE_FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr7[SportCastKeyguardSurfaceCommand.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[SportCastLaunchConsentDecision.values().length];
            try {
                iArr8[SportCastLaunchConsentDecision.ALLOW_CAST_UI.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr8[SportCastLaunchConsentDecision.SHOW_PROMPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr8[SportCastLaunchConsentDecision.SUPPRESS_CAST_UI.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            $EnumSwitchMapping$7 = iArr8;
            int[] iArr9 = new int[SportSessionSource.values().length];
            try {
                iArr9[SportSessionSource.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr9[SportSessionSource.TABLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused33) {
            }
            $EnumSwitchMapping$8 = iArr9;
            int[] iArr10 = new int[SportCastConsentLandingSchedule.values().length];
            try {
                iArr10[SportCastConsentLandingSchedule.LAUNCH_IMMEDIATELY.ordinal()] = 1;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr10[SportCastConsentLandingSchedule.DEFER_UNTIL_FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused35) {
            }
            $EnumSwitchMapping$9 = iArr10;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"com/heytap/sports/cast/manager/SportNotifyManager$e", "Lcom/oplus/aiunit/vision/z1k;", "", "b", "()V", "d", "", "recordId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements z1k {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.z1k
        public void a(String recordId) {
            Intrinsics.checkNotNullParameter(recordId, "recordId");
            SportNotifyManager.this.uiSuppressedByUser = false;
            SportNotifyManager.this.d1(recordId);
        }

        @Override // com.oplus.aiunit.vision.z1k
        public void b() {
            SportNotifyManager.this.i1();
        }

        @Override // com.oplus.aiunit.vision.z1k
        public void c() {
            SportNotifyManager.this.e1();
            SportNotifyManager.this.b3(false);
        }

        @Override // com.oplus.aiunit.vision.z1k
        public void d() {
            SportNotifyManager.this.Y0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportNotifyManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void B4(SportNotifyManager sportNotifyManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        sportNotifyManager.A4(z);
    }

    public static final Unit E0(SportNotifyManager sportNotifyManager) {
        CastSessionToken castSessionTokenC = sportNotifyManager.m2().c();
        if (castSessionTokenC == null || sportNotifyManager.m2().f() || sportNotifyManager.J2()) {
            f2b.o("SportNotifyManager", "acknowledgeRealtimePageVisible ignored: token=" + castSessionTokenC + ", terminal=" + sportNotifyManager.m2().f() + ", endState=" + sportNotifyManager.recordCoordinator.getEndState());
            return Unit.INSTANCE;
        }
        WatchSportDisplayData pendingDisplayData = sportNotifyManager.lastDisplayData;
        if (pendingDisplayData == null) {
            pendingDisplayData = sportNotifyManager.launchConsentState.getPendingDisplayData();
        }
        sportNotifyManager.surfaceCoordinator.d();
        sportNotifyManager.launchConsentState = SportCastLaunchConsentState.b(l1k.a.a(sportNotifyManager.launchConsentState), false, false, false, null, null, 23, null);
        sportNotifyManager.n2().i(castSessionTokenC.getSessionId());
        f2b.o("SportNotifyManager", "realtime page acknowledged current session: token=" + castSessionTokenC);
        if (pendingDisplayData == null) {
            return Unit.INSTANCE;
        }
        sportNotifyManager.surfaceCoordinator.C(true);
        sportNotifyManager.M1(pendingDisplayData, "realtime_page_visible");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void E3(SportNotifyManager sportNotifyManager, SportSessionStartSnapshot sportSessionStartSnapshot, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        sportNotifyManager.D3(sportSessionStartSnapshot, bool);
    }

    public static final Unit E4(SportNotifyManager sportNotifyManager) {
        sportNotifyManager.surfaceCoordinator.Q();
        return Unit.INSTANCE;
    }

    public static final Unit F0(SportNotifyManager sportNotifyManager, g event) throws PendingIntent.CanceledException {
        Intrinsics.checkNotNullParameter(event, "event");
        sportNotifyManager.r2(event);
        return Unit.INSTANCE;
    }

    public static final Unit F2(Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_switch_to_float", true);
        return Unit.INSTANCE;
    }

    public static final SportCastAlwaysAllowDialogLauncher G0(SportNotifyManager sportNotifyManager) {
        return new SportCastAlwaysAllowDialogLauncher(sportNotifyManager.h2());
    }

    public static final Unit G1(SportNotifyManager sportNotifyManager) {
        if (sportNotifyManager.destroyed) {
            return Unit.INSTANCE;
        }
        sportNotifyManager.destroyed = true;
        sportNotifyManager.p1("destroy");
        sportNotifyManager.l2().m();
        sportNotifyManager.q1();
        sportNotifyManager.uiSuppressedByUser = false;
        sportNotifyManager.reconnectSuppressedSessionIds.clear();
        sportNotifyManager.coldRestoreAbandonedForPhoneSport = false;
        sportNotifyManager.castOffBeforeRestoreSessionId = 0L;
        sportNotifyManager.H1();
        sportNotifyManager.watchBridge.A1();
        sportNotifyManager.surfaceCoordinator.l();
        sportNotifyManager.actionDispatcher.d();
        sportNotifyManager.coroutineRuntime.b();
        f2b.o("SportNotifyManager", "destroyed");
        return Unit.INSTANCE;
    }

    public static final Unit G4(SportNotifyManager sportNotifyManager) {
        sportNotifyManager.surfaceCoordinator.R();
        return Unit.INSTANCE;
    }

    public static final Unit I0(SportNotifyManager sportNotifyManager) {
        Job job = sportNotifyManager.aodDebounceQueryJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        sportNotifyManager.aodDebounceQueryJob = BuildersKt__Builders_commonKt.launch$default(sportNotifyManager.k2(), null, null, new SportNotifyManager$applyAodTransportEffects$1$1$1(sportNotifyManager, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit I3(long j, SportNotifyManager sportNotifyManager, int i, ScreenMirrorSportProto.ExerciseMCUState exerciseMCUState) {
        if (CastSessionToken.INSTANCE.b(j)) {
            sportNotifyManager.latestPhoneSportStatus = new PhoneSportStatus(j, i, exerciseMCUState);
            if (sportNotifyManager.K2(exerciseMCUState)) {
                sportNotifyManager.a0("phone_sport_started");
            }
            sportNotifyManager.c4("phone_state_changed");
            return Unit.INSTANCE;
        }
        f2b.v("SportNotifyManager", "[1.6] ignore phone status with invalid sessionId=" + j);
        return Unit.INSTANCE;
    }

    public static final Unit I4(final String str, SportNotifyManager sportNotifyManager) {
        if (str == null) {
            str = "float_window";
        }
        FloatWindowFullscreenLaunchPolicy.Decision aVarA = FloatWindowFullscreenLaunchPolicy.a.a(sportNotifyManager.courseProjectionReturnIntent != null);
        if (Intrinsics.areEqual(str, "float_window") && aVarA.getTarget() == FloatWindowFullscreenLaunchPolicy.Target.COURSE_PAGE && sportNotifyManager.y3(str)) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(str, "float_window")) {
            sportNotifyManager.h2().startActivity(xik.b(sportNotifyManager.h2(), new Function1() { // from class: com.oplus.aiunit.vision.chk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportNotifyManager.J4(str, (Intent) obj);
                }
            }));
        }
        if (sportNotifyManager.surfaceCoordinator.v(SportCastDisplayMode.FLOAT_WINDOW)) {
            qz7.a.h("switchToRealTime_dismissFloat", "source=" + str);
            sportNotifyManager.surfaceCoordinator.R();
        }
        f2b.o("SportNotifyManager", "switchToRealTime from " + str);
        return Unit.INSTANCE;
    }

    public static final Unit J0(SportNotifyManager sportNotifyManager) {
        sportNotifyManager.H0(sportNotifyManager.aodTransportCoordinator.h());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void J1(SportNotifyManager sportNotifyManager, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            CastSessionToken castSessionTokenC = sportNotifyManager.m2().c();
            j = castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L;
        }
        sportNotifyManager.I1(j);
    }

    public static final Unit J4(String str, Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_source", str);
        return Unit.INSTANCE;
    }

    public static final Unit L4(final SportNotifyManager sportNotifyManager, final com.heytap.sports.cast.watch.protocol.b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        sportNotifyManager.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.tgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.M4(this.i, event);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void M3(SportNotifyManager sportNotifyManager, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        sportNotifyManager.L3(z, z2, z3, z4);
    }

    public static final Unit M4(SportNotifyManager sportNotifyManager, com.heytap.sports.cast.watch.protocol.b bVar) {
        sportNotifyManager.w3(bVar);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void N0(SportNotifyManager sportNotifyManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        sportNotifyManager.M0(z);
    }

    public static final Unit N2(SportNotifyManager sportNotifyManager, PendingControl pendingControl, Ref.ObjectRef objectRef, Throwable th) {
        Job job;
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("job");
            job = null;
        } else {
            job = (Job) t;
        }
        sportNotifyManager.d2(pendingControl, job);
        return Unit.INSTANCE;
    }

    public static final Unit O1(SportNotifyManager sportNotifyManager, PendingControl current, V1CommandResult commandResult) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(commandResult, "commandResult");
        boolean z = false;
        boolean z2 = commandResult.getResCode() == 100013;
        boolean z3 = commandResult.getEndRejection() != null;
        EndRejection nx6VarC = commandResult.getEndRejection();
        if (nx6VarC != null) {
            X0(sportNotifyManager, nx6VarC, null, 2, null);
        }
        if ((commandResult.e() || z2) && !z3) {
            z = true;
        }
        if (!z && !z3) {
            sportNotifyManager.y4();
        }
        sportNotifyManager.c1(current.getRealtimeActionToken(), z);
        sportNotifyManager.V0(EndConfirmDecision.CONTINUE, z, current.getSessionId());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void O3(SportNotifyManager sportNotifyManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        sportNotifyManager.N3(z);
    }

    public static final Unit Q0(SportNotifyManager sportNotifyManager, SportSessionStartSnapshot sportSessionStartSnapshot) {
        p3(sportNotifyManager, sportSessionStartSnapshot, true, false, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q1(CastControlAction castControlAction, SportNotifyManager sportNotifyManager, PendingControl current, V1CommandResult commandResult) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(commandResult, "commandResult");
        int iD = commandResult.getResCode();
        CastControlAction castControlAction2 = CastControlAction.END;
        boolean z = false;
        boolean z2 = castControlAction == castControlAction2 && commandResult.getEndRejection() != null;
        if (z2) {
            EndRejection nx6VarC = commandResult.getEndRejection();
            if (nx6VarC == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            X0(sportNotifyManager, nx6VarC, null, 2, null);
        } else if (castControlAction == castControlAction2 && iD == 100002) {
            sportNotifyManager.u3();
        }
        if (commandResult.e() && !z2) {
            z = true;
        }
        f2b.o("SportNotifyManager", "[V1] result: action=" + castControlAction + ", resCode=" + iD + ", success=" + z + ", localIsPaused=" + sportNotifyManager.isPaused + ", mode=" + sportNotifyManager.surfaceCoordinator.x());
        if (z) {
            sportNotifyManager.O0(castControlAction);
        } else if (z2) {
            f2b.o("SportNotifyManager", "[V1] END rejected by minimum condition, keep current state");
        } else if (iD == 100002) {
            f2b.o("SportNotifyManager", "[V1] result: resCode=100002, skip local state update");
        } else {
            f2b.v("SportNotifyManager", "[V1] result: failed resCode=" + iD + ", show toast, state unchanged");
            sportNotifyManager.y4();
            if (y2k.a.b(castControlAction, iD)) {
                sportNotifyManager.watchBridge.R0("end_control_failed:" + iD);
            }
        }
        sportNotifyManager.c1(current.getRealtimeActionToken(), z);
        Function1<Boolean, Unit> function1B = current.b();
        if (function1B != null) {
            function1B.invoke(Boolean.valueOf(z));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Q2(SportNotifyManager sportNotifyManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        sportNotifyManager.P2(str, z);
    }

    public static final Unit R2(boolean z, Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_entry_mode", "running");
        if (z) {
            createSportRealTimeLaunchIntent.putExtra("extra_skip_launch_consent_ack", true);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void S0(SportNotifyManager sportNotifyManager, SportCastControlState sportCastControlState, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        sportNotifyManager.R0(sportCastControlState, z);
    }

    public static final Unit S1(SportNotifyManager sportNotifyManager, PendingControl pendingControl, PendingControl current, V1CommandResult commandResult) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(commandResult, "commandResult");
        boolean z = commandResult.getEndRejection() != null;
        if (z) {
            EndRejection nx6VarC = commandResult.getEndRejection();
            if (nx6VarC == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            X0(sportNotifyManager, nx6VarC, null, 2, null);
        } else if (commandResult.getResCode() == 100002) {
            sportNotifyManager.u3();
        }
        f2b.o("SportNotifyManager", "[V1] calibration end result: resCode=" + commandResult.getResCode() + ", success=" + commandResult.e() + ", distanceMeters=" + pendingControl.getDistanceMeters() + ", floorLayers=" + pendingControl.getFloorLayers());
        if (commandResult.e() && !z) {
            sportNotifyManager.O0(CastControlAction.END);
        } else if (z) {
            f2b.o("SportNotifyManager", "[V1] calibrated END rejected by minimum condition");
        } else if (commandResult.getResCode() == 100002) {
            f2b.o("SportNotifyManager", "[V1] calibration end result: resCode=100002, skip local state update");
        } else {
            f2b.v("SportNotifyManager", "[V1] calibration end result failed, show toast");
            sportNotifyManager.y4();
            if (y2k.a.b(CastControlAction.END, commandResult.getResCode())) {
                sportNotifyManager.watchBridge.R0("calibration_end_failed:" + commandResult.getResCode());
            }
        }
        sportNotifyManager.Z0(commandResult, current.getRealtimeActionToken());
        return Unit.INSTANCE;
    }

    public static final Unit T2(Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_entry_mode", "watch_disconnect_timeout_exit");
        return Unit.INSTANCE;
    }

    public static final Unit U1(SportNotifyManager sportNotifyManager, PendingControl current, V1CommandResult commandResult) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(commandResult, "commandResult");
        boolean z = false;
        boolean z2 = commandResult.getResCode() == 100013;
        boolean z3 = commandResult.getEndRejection() != null;
        EndRejection nx6VarC = commandResult.getEndRejection();
        if (nx6VarC != null) {
            X0(sportNotifyManager, nx6VarC, null, 2, null);
        }
        if ((commandResult.e() || z2) && !z3) {
            z = true;
        }
        if (!z && !z3) {
            sportNotifyManager.y4();
        }
        sportNotifyManager.c1(current.getRealtimeActionToken(), z);
        sportNotifyManager.V0(EndConfirmDecision.END_WITHOUT_SAVE, z, current.getSessionId());
        if (commandResult.e() && !z3) {
            sportNotifyManager.a2("command5");
        }
        return Unit.INSTANCE;
    }

    public static final SportCastScreenPowerObserver V3(final SportNotifyManager sportNotifyManager) {
        return new SportCastScreenPowerObserver(sportNotifyManager.h2(), sportNotifyManager.k2(), new SportNotifyManager$screenPowerObserver$2$1(sportNotifyManager.coroutineRuntime), new Function1() { // from class: com.oplus.aiunit.vision.mgk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.W3(this.i, (SportCastScreenPowerState) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.ngk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.X3(this.i, (String) obj);
            }
        });
    }

    public static final Unit W1(SportNotifyManager sportNotifyManager, PendingControl current, V1CommandResult commandResult) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(commandResult, "commandResult");
        boolean z = false;
        boolean z2 = commandResult.getEndRejection() != null;
        f2b.o("SportNotifyManager", "[V1] pre-end result: resCode=" + commandResult.getResCode() + ", success=" + (commandResult.e() && !z2));
        EndRejection nx6VarC = commandResult.getEndRejection();
        if (nx6VarC != null) {
            X0(sportNotifyManager, nx6VarC, null, 2, null);
        }
        if (!commandResult.e() && !z2) {
            sportNotifyManager.y4();
        }
        if (commandResult.e() && !z2) {
            z = true;
        }
        sportNotifyManager.b1(z, current.getRealtimeActionToken());
        return Unit.INSTANCE;
    }

    public static final Unit W3(SportNotifyManager sportNotifyManager, SportCastScreenPowerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        sportNotifyManager.H0(sportNotifyManager.aodTransportCoordinator.f(state));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void X0(SportNotifyManager sportNotifyManager, EndRejection nx6Var, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            CastSessionToken castSessionTokenC = sportNotifyManager.m2().c();
            l = castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null;
        }
        sportNotifyManager.W0(nx6Var, l);
    }

    public static final Unit X3(SportNotifyManager sportNotifyManager, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        sportNotifyManager.j3(action);
        return Unit.INSTANCE;
    }

    public static final boolean Y(SportNotifyManager sportNotifyManager) {
        return !sportNotifyManager.G2();
    }

    public static /* synthetic */ void Z1(SportNotifyManager sportNotifyManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sportNotifyManager.Y1(z);
    }

    public static final Unit Z3(SportNotifyManager sportNotifyManager, CastControlAction castControlAction) {
        if (sportNotifyManager.courseProjectionReturnIntent == null) {
            return Unit.INSTANCE;
        }
        if (sportNotifyManager.isWatchConnected && !sportNotifyManager.i2()) {
            BuildersKt__Builders_commonKt.launch$default(sportNotifyManager.k2(), null, null, new SportNotifyManager$sendCourseProjectionControlFromVideo$1$1(sportNotifyManager, castControlAction, null), 3, null);
            return Unit.INSTANCE;
        }
        f2b.c("SportNotifyManager", "[V1] course projection " + castControlAction + " from video skipped: connected=" + sportNotifyManager.isWatchConnected + ", controlInFlight=" + sportNotifyManager.i2());
        return Unit.INSTANCE;
    }

    public static final Unit f2(SportNotifyManager sportNotifyManager, Function1 function1) {
        if (sportNotifyManager.isWatchConnected && !sportNotifyManager.i2()) {
            f2b.o("SportNotifyManager", "[V1] finishCourseProjection: send END");
            sportNotifyManager.e4(CastControlAction.END, null, function1);
            return Unit.INSTANCE;
        }
        f2b.o("SportNotifyManager", "[V1] finishCourseProjection rejected: connected=" + sportNotifyManager.isWatchConnected + ", controlInFlight=" + sportNotifyManager.i2());
        function1.invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f4(SportNotifyManager sportNotifyManager, CastControlAction castControlAction, Long l, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        sportNotifyManager.e4(castControlAction, l, function1);
    }

    public static final Unit g3(SportNotifyManager sportNotifyManager, long j) {
        if (!sportNotifyManager.m2().e(j)) {
            f2b.v("SportNotifyManager", "onForegroundConsentDialogUnavailable ignored: session mismatch got=" + j);
            return Unit.INSTANCE;
        }
        SportSessionStartSnapshot sportSessionStartSnapshotD = sportNotifyManager.m2().getStaticSnapshot();
        if (sportSessionStartSnapshotD == null) {
            f2b.v("SportNotifyManager", "onForegroundConsentDialogUnavailable: no static snapshot");
            return Unit.INSTANCE;
        }
        sportNotifyManager.launchConsentState = SportCastLaunchConsentState.b(sportNotifyManager.launchConsentState, false, false, false, null, SportCastConsentSurface.NONE, 15, null);
        f2b.o("SportNotifyManager", "dialog unavailable, re-run gate as background sessionId=" + j);
        sportNotifyManager.D3(sportSessionStartSnapshotD, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static final p h4(SportNotifyManager sportNotifyManager) {
        Long lValueOf = Long.valueOf(sportNotifyManager.n2().l());
        if (!sportNotifyManager.n2().e()) {
            lValueOf = null;
        }
        return new p(null, null, lValueOf, 3, null);
    }

    public static final Unit i3(SportNotifyManager sportNotifyManager, long j, int i) {
        if (!sportNotifyManager.m2().e(j)) {
            f2b.v("SportNotifyManager", "onForegroundConsentResult ignored: session mismatch got=" + j + " active=" + sportNotifyManager.m2().c());
            return Unit.INSTANCE;
        }
        if (!l1k.a.f(sportNotifyManager.launchConsentState.getConsentSurface(), sportNotifyManager.m2().f())) {
            f2b.v("SportNotifyManager", "onForegroundConsentResult ignored: surface=" + sportNotifyManager.launchConsentState.getConsentSurface() + ", terminal=" + sportNotifyManager.m2().f() + ", sessionId=" + j);
            return Unit.INSTANCE;
        }
        if (i == 0) {
            f2b.o("SportNotifyManager", "onForegroundConsentResult ALLOW_ONCE sessionId=" + j);
            sportNotifyManager.M0(false);
        } else if (i == 1) {
            f2b.o("SportNotifyManager", "onForegroundConsentResult ALLOW_ALWAYS sessionId=" + j);
            sportNotifyManager.launchConsentStore.d(sportNotifyManager.h2());
            sportNotifyManager.M0(false);
        } else if (i != 2) {
            f2b.v("SportNotifyManager", "onForegroundConsentResult unknown action=" + i);
        } else {
            f2b.o("SportNotifyManager", "onForegroundConsentResult CLOSE sessionId=" + j);
            sportNotifyManager.L0();
        }
        return Unit.INSTANCE;
    }

    public static final r i4(SportNotifyManager sportNotifyManager) {
        return new r(sportNotifyManager.h2());
    }

    public static final Unit k4(SportNotifyManager sportNotifyManager, boolean z) {
        sportNotifyManager.surfaceCoordinator.H(z);
        if (!z) {
            sportNotifyManager.surfaceCoordinator.h();
        }
        f2b.c("SportNotifyManager", "setCourseActivityForeground: foreground=" + z);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void l3(SportNotifyManager sportNotifyManager, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        sportNotifyManager.k3(z, z2);
    }

    public static final void m1(SportNotifyManager sportNotifyManager, a13 intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        PendingControl pendingControl = sportNotifyManager.pendingControl;
        ControlKind kind = pendingControl != null ? pendingControl.getKind() : null;
        int i = kind == null ? -1 : d.$EnumSwitchMapping$1[kind.ordinal()];
        if (i == -1) {
            if (intent instanceof a13.SwitchTarget) {
                f2b.o("SportNotifyManager", "[CastRouter] SwitchTarget pending reviewed per-device cast protocol, ignored: " + ((a13.SwitchTarget) intent).getTarget());
                return;
            }
            if (intent instanceof a13.Launch) {
                f2b.o("SportNotifyManager", "[CastRouter] Launch is handled by V1 reverse-start transaction, ignored here");
                return;
            }
            f2b.v("SportNotifyManager", "[CastRouter] control sink has no reserved attempt: " + intent);
            return;
        }
        if (i == 1) {
            CastControlAction action = pendingControl.getAction();
            if (action != null && action == sportNotifyManager.z1(intent)) {
                sportNotifyManager.P1(pendingControl);
                return;
            }
            sportNotifyManager.G3(pendingControl, "unexpected control intent=" + intent);
            return;
        }
        if (i == 2) {
            sportNotifyManager.V1(pendingControl);
            return;
        }
        if (i == 3) {
            sportNotifyManager.R1(pendingControl);
        } else if (i == 4) {
            sportNotifyManager.N1(pendingControl);
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            sportNotifyManager.T1(pendingControl);
        }
    }

    public static final Unit m3(SportNotifyManager sportNotifyManager, boolean z, boolean z2) {
        sportNotifyManager.realtimePageVisible = z;
        if (z) {
            sportNotifyManager.watchRealtimeAutoLaunchInFlight = false;
            sportNotifyManager.surfaceCoordinator.k();
            return Unit.INSTANCE;
        }
        if (l1k.a.k(z2)) {
            f2b.o("SportNotifyManager", "skip deferred launch consent: configuration change");
            return Unit.INSTANCE;
        }
        sportNotifyManager.Z2("realtime_page_stopped");
        if (sportNotifyManager.h1()) {
            sportNotifyManager.surfaceCoordinator.L();
        }
        return Unit.INSTANCE;
    }

    public static final Unit m4(SportNotifyManager sportNotifyManager, boolean z) {
        boolean z2 = sportNotifyManager.coursePageForeground;
        sportNotifyManager.coursePageForeground = z;
        if (l1k.a.i(z, sportNotifyManager.launchConsentState.getPromptVisible())) {
            sportNotifyManager.surfaceCoordinator.d();
            SportCastLaunchConsentState sportCastLaunchConsentState = sportNotifyManager.launchConsentState;
            WatchSportDisplayData pendingDisplayData = sportNotifyManager.lastDisplayData;
            if (pendingDisplayData == null) {
                pendingDisplayData = sportCastLaunchConsentState.getPendingDisplayData();
            }
            sportNotifyManager.launchConsentState = SportCastLaunchConsentState.b(sportCastLaunchConsentState, false, false, false, pendingDisplayData, null, 19, null);
            f2b.o("SportNotifyManager", "dismiss watch launch consent: course page foreground");
        }
        if (z2 && !z) {
            sportNotifyManager.Z2("course_page_background");
        }
        f2b.c("SportNotifyManager", "setCoursePageForeground: foreground=" + z);
        return Unit.INSTANCE;
    }

    public static final RecordingStateSnapshot n1(SportNotifyManager sportNotifyManager) {
        boolean z = sportNotifyManager.exerciseActive;
        CastEndpoint castEndpoint = z ? CastEndpoint.PHONE : CastEndpoint.NONE;
        CastSessionToken castSessionTokenC = sportNotifyManager.m2().c();
        return new RecordingStateSnapshot(z, castEndpoint, 0, castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L, false, 20, null);
    }

    public static final long o1() {
        return SystemClock.elapsedRealtime();
    }

    public static final Unit o4(SportNotifyManager sportNotifyManager, boolean z) {
        sportNotifyManager.courseProjectionIsFatBurn = z;
        WatchSportDisplayData watchSportDisplayData = sportNotifyManager.lastDisplayData;
        if (watchSportDisplayData != null) {
            sportNotifyManager.M1(watchSportDisplayData, "course_fat_burn_identity");
        }
        f2b.c("SportNotifyManager", "setCourseProjectionIsFatBurn: " + z);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void p2(SportNotifyManager sportNotifyManager, String str, Bundle EMPTY, int i, Object obj) {
        if ((i & 2) != 0) {
            EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        }
        sportNotifyManager.o2(str, EMPTY);
    }

    public static /* synthetic */ boolean p3(SportNotifyManager sportNotifyManager, SportSessionStartSnapshot sportSessionStartSnapshot, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        return sportNotifyManager.o3(sportSessionStartSnapshot, z, z2, z3);
    }

    public static final Unit q2(SportNotifyManager sportNotifyManager, String str, Bundle bundle) {
        sportNotifyManager.K1(str, bundle);
        return Unit.INSTANCE;
    }

    public static final Unit q4(SportNotifyManager sportNotifyManager, PendingIntent pendingIntent) {
        sportNotifyManager.courseProjectionReturnIntent = pendingIntent;
        sportNotifyManager.surfaceCoordinator.I(pendingIntent);
        sportNotifyManager.surfaceCoordinator.H(true);
        f2b.o("SportNotifyManager", "setCourseProjectionReturnIntent: course projection entry active");
        return Unit.INSTANCE;
    }

    public static final Unit s1(SportNotifyManager sportNotifyManager) {
        sportNotifyManager.courseProjectionReturnIntent = null;
        sportNotifyManager.courseProjectionIsFatBurn = false;
        sportNotifyManager.courseProjectionSurfaceMode = CourseProjectionSurfaceMode.FLOAT;
        sportNotifyManager.surfaceCoordinator.I(null);
        sportNotifyManager.surfaceCoordinator.H(false);
        f2b.o("SportNotifyManager", "clearCourseProjectionReturnIntent");
        return Unit.INSTANCE;
    }

    public static final Unit s4(SportNotifyManager sportNotifyManager, CourseProjectionSurfaceMode courseProjectionSurfaceMode) {
        sportNotifyManager.courseProjectionSurfaceMode = courseProjectionSurfaceMode;
        f2b.o("SportNotifyManager", "setCourseProjectionSurfaceMode: " + courseProjectionSurfaceMode);
        return Unit.INSTANCE;
    }

    public static final Unit u1(SportNotifyManager sportNotifyManager) {
        sportNotifyManager.surfaceCoordinator.h();
        f2b.o("SportNotifyManager", "clearCourseVideoDragBounds");
        return Unit.INSTANCE;
    }

    public static final Unit u4(SportNotifyManager sportNotifyManager, int i, int i2, int i3, int i4) {
        sportNotifyManager.surfaceCoordinator.J(i, i2, i3, i4);
        f2b.c("SportNotifyManager", "setCourseVideoDragBounds: [" + i + Consistents.CONTACT_DOS + i2 + Consistents.CONTACT_DOS + i3 + Consistents.CONTACT_DOS + i4 + "]");
        return Unit.INSTANCE;
    }

    public static final Unit w4(SportNotifyManager sportNotifyManager, Function1 function1) {
        sportNotifyManager.reverseStartSessionConsumer = function1;
        return Unit.INSTANCE;
    }

    public static final Unit y1(SportNotifyManager sportNotifyManager, int i) {
        if (!sportNotifyManager.destroyed) {
            w1k.a.d(i);
            return Unit.INSTANCE;
        }
        f2b.c("SportNotifyManager", "ignore consumed countdown after destroy: token=" + i);
        return Unit.INSTANCE;
    }

    public static final Unit z2(SportNotifyManager sportNotifyManager, long j, String str, Bundle bundle, boolean z) {
        Pair pair;
        if (sportNotifyManager.n2().g(j) && (!sportNotifyManager.m2().e(j) || sportNotifyManager.m2().f())) {
            BuildersKt__Builders_commonKt.launch$default(sportNotifyManager.k2(), null, null, new SportNotifyManager$handleSessionBoundAction$1$1(sportNotifyManager, j, str, bundle, z, null), 3, null);
            return Unit.INSTANCE;
        }
        if (sportNotifyManager.n2().g(j)) {
            sportNotifyManager.K1(str, bundle);
            pair = TuplesKt.to("dispatch_hot", "");
        } else {
            f2b.v("SportNotifyManager", "drop session-bound action: persisted session mismatch, sid=" + j);
            pair = TuplesKt.to("drop_persisted_mismatch", "persisted=" + sportNotifyManager.n2().l());
        }
        sportNotifyManager.U2(z, j, (String) pair.component1(), (String) pair.component2());
        return Unit.INSTANCE;
    }

    public static final long z4() {
        return SystemClock.elapsedRealtime();
    }

    @NotNull
    public final CourseProjectionResumeSnapshot A1() {
        boolean z = this.courseProjectionReturnIntent != null;
        boolean z2 = this.exerciseActive;
        WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
        return new CourseProjectionResumeSnapshot(z, z2, watchSportDisplayData != null ? Integer.valueOf(watchSportDisplayData.getSportMode()) : null);
    }

    public final void A2() {
        f2b.o("SportNotifyManager", "received ACTION_SPORT_RES_INVALID: result invalid, dismiss sport UI");
        SportCastSyncResult m3kVarD = this.stateSynchronizer.d(D1());
        S0(this, m3kVarD.getState(), false, 2, null);
        if (m3kVarD.a().contains(v.b.a)) {
            f2b.o("SportNotifyManager", "invalid end confirmed: latched terminal token=" + V2());
            this.uiSuppressedByUser = false;
            M3(this, false, false, false, false, 15, null);
        }
    }

    public final void A3() {
        String strT = this.recordCoordinator.t();
        if (f5k.a.a(this.recordCoordinator.getEndState(), strT) && strT != null) {
            f2b.o("SportNotifyManager", "main app foreground: open pending view-record details recordId=" + strT);
            try {
                u1.c().a("/sports/RecordDetailsActivity").withString("EXTRA_KEY_RECORD_SPORT", strT).withFlags(268435456).navigation(h2());
                this.recordCoordinator.B(strT);
            } catch (Exception e2) {
                f2b.g("SportNotifyManager", "open pending view-record details failed: " + e2.getMessage());
            }
        }
    }

    public final void A4(boolean unregisterFromWatch) {
        C4("local_stop");
        CastSessionToken castSessionTokenC = m2().c();
        Long lValueOf = castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null;
        this.surfaceCoordinator.m();
        m2().k();
        n2().b(lValueOf);
        this.surfaceCoordinator.c(0L);
        this.ignoreRecordImportForLocalStop = true;
        if (unregisterFromWatch) {
            this.watchBridge.C1();
        }
        this.uiSuppressedByUser = true;
        L3(false, false, false, true);
        a1();
        f2b.o("SportNotifyManager", "all UI dismissed for local display stop, unregisterFromWatch=" + unregisterFromWatch + ", ready for next exercise");
    }

    @NotNull
    public final SportCastControlState B1() {
        return D1();
    }

    public final void B2(int status) {
        if (L2(status)) {
            return;
        }
        SportCastControlState sportCastControlStateD1 = D1();
        SportCastSyncResult m3kVarH = this.stateSynchronizer.h(sportCastControlStateD1, status);
        if (Intrinsics.areEqual(m3kVarH.getState(), sportCastControlStateD1)) {
            return;
        }
        R0(m3kVarH.getState(), !m3kVarH.a().contains(v.c.a));
        for (v vVar : m3kVarH.a()) {
            if (Intrinsics.areEqual(vVar, v.c.a)) {
                Y1(this.uiSuppressedByUser);
            } else if (Intrinsics.areEqual(vVar, v.d.a)) {
                F3();
            } else if (vVar instanceof v.BroadcastControlStateApplied) {
                U0(((v.BroadcastControlStateApplied) vVar).getIsPaused());
            } else if (!Intrinsics.areEqual(vVar, v.e.a) && !Intrinsics.areEqual(vVar, v.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Companion companion = INSTANCE;
        f2b.o("SportNotifyManager", "[1.7] sport state transition: " + companion.b(sportCastControlStateD1.getLastSportStatus()) + " -> " + companion.b(status) + ", localIsPaused=" + this.isPaused);
        if (sportCastControlStateD1.getExerciseActive() || !this.exerciseActive) {
            return;
        }
        f2b.o("SportNotifyManager", "[1.7] exercise started, UI activated");
    }

    public final void B3(AssembledSportRecord record) {
        b3(true);
        record.getFile().delete();
        this.recordCoordinator.v();
        H1();
    }

    public final SportCastLaunchSource C1() {
        if (this.courseProjectionReturnIntent != null) {
            return SportCastLaunchSource.COURSE_PROJECTION;
        }
        SportSessionStartSnapshot sportSessionStartSnapshotD = m2().getStaticSnapshot();
        SportSessionSource sessionSource = sportSessionStartSnapshotD != null ? sportSessionStartSnapshotD.getSessionSource() : null;
        int i = sessionSource == null ? -1 : d.$EnumSwitchMapping$8[sessionSource.ordinal()];
        return (i == 1 || i == 2) ? SportCastLaunchSource.REVERSE_START : SportCastLaunchSource.WATCH_LINKAGE;
    }

    public final void C2(Long realtimeActionToken) {
        if (!this.isWatchConnected) {
            f2b.o("SportNotifyManager", "[V1] ACTION_STOP ignored: watch disconnected");
            c1(realtimeActionToken, false);
            return;
        }
        if (i2()) {
            f2b.o("SportNotifyManager", "[V1] ACTION_STOP ignored: control in flight, endState=" + this.recordCoordinator.getEndState());
            c1(realtimeActionToken, false);
            return;
        }
        f2b.o("SportNotifyManager", "[V1] ACTION_STOP: send END, endState=" + this.recordCoordinator.getEndState() + ", mode=" + this.surfaceCoordinator.x());
        f4(this, CastControlAction.END, realtimeActionToken, null, 4, null);
    }

    public final void C3(CastSessionToken token) {
        H0(CollectionsKt.plus((Collection) this.aodTransportCoordinator.b(), (Iterable) this.aodTransportCoordinator.a(token.getSessionId())));
        boolean z = this.terminalLatched || J2();
        this.reconnectSuppressedSessionIds.clear();
        this.coldRestoreAbandonedForPhoneSport = false;
        this.castOffBeforeRestoreSessionId = 0L;
        PendingControl pendingControlQ1 = q1();
        if (pendingControlQ1 != null) {
            f2b.o("SportNotifyManager", "cancel control for new generation: kind=" + pendingControlQ1.getKind());
            T0(pendingControlQ1);
        }
        this.recordSessionGate.d();
        v1();
        w1k.a.b();
        this.lastDisplayData = null;
        boolean zG = n2().g(token.getSessionId());
        boolean zD = n2().d(token.getSessionId());
        this.pendingColdSameSessionRestore = zG;
        O3(this, false, 1, null);
        if (zD) {
            this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, true, false, false, null, null, 30, null);
            f2b.o("SportNotifyManager", "[V1] restore session allow for same session: sessionId=" + token.getSessionId());
        } else {
            n2().c();
        }
        R0(this.stateSynchronizer.g(D1()).getState(), false);
        this.ignoreRecordImportForLocalStop = false;
        this.uiSuppressedByUser = false;
        this.realTimeActivityLaunchedForSession = false;
        this.pendingWatchRealtimePageToken = null;
        z.a(token, new SportNotifyManager$prepareNewSessionGeneration$2(n2()), new SportNotifyManager$prepareNewSessionGeneration$3(this.surfaceCoordinator));
        this.surfaceCoordinator.i();
        this.surfaceCoordinator.j();
        if (z) {
            this.surfaceCoordinator.s();
        }
        if (!zG) {
            J3();
        }
        f2b.o("SportNotifyManager", "prepareNewSessionGeneration: token=" + token + ", replacedTerminal=" + z + ", coldSameSession=" + zG);
    }

    public final void C4(String reason) {
        H0(this.aodTransportCoordinator.o());
        f2b.o("SportNotifyManager", "[ScreenPower] suspend temporary transport state for local stop: reason=" + reason);
    }

    public final void D0() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.mhk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.E0(this.i);
            }
        });
    }

    public final SportCastControlState D1() {
        return new SportCastControlState(this.exerciseActive, this.isPaused, this.lastSportStatus, this.recordCoordinator.getEndState(), this.suppressEndWaitingAfterInvalid, this.terminalLatched, this.phonePauseResumeAppliedAtMs);
    }

    public final void D2(g.StopWithCalibration event) {
        Integer calibrationValue;
        Integer calibrationValue2;
        if (!this.isWatchConnected) {
            f2b.o("SportNotifyManager", "[V1] ACTION_STOP_WITH_CALIBRATION ignored: watch disconnected");
            Z0(new V1CommandResult(-1, null, null, null, 14, null), event.getRealtimeActionToken());
            return;
        }
        if (i2()) {
            f2b.o("SportNotifyManager", "[V1] ACTION_STOP_WITH_CALIBRATION ignored: control in flight, endState=" + this.recordCoordinator.getEndState());
            Z0(new V1CommandResult(-1, null, null, null, 14, null), event.getRealtimeActionToken());
            return;
        }
        Integer num = null;
        if (!Intrinsics.areEqual(event.getCalibrationType(), "DISTANCE") || (calibrationValue = event.getCalibrationValue()) == null || calibrationValue.intValue() <= 0) {
            calibrationValue = null;
        }
        if (Intrinsics.areEqual(event.getCalibrationType(), "FLOOR_LAYER") && (calibrationValue2 = event.getCalibrationValue()) != null && calibrationValue2.intValue() > 0) {
            num = calibrationValue2;
        }
        f2b.o("SportNotifyManager", "[V1] ACTION_STOP_WITH_CALIBRATION: type=" + event.getCalibrationType() + ", value=" + event.getCalibrationValue() + ", distanceMeters=" + calibrationValue + ", floorLayers=" + num);
        g4(calibrationValue, num, event.getRealtimeActionToken());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(SportSessionStartSnapshot snapshot, Boolean forceMainAppForeground) {
        boolean z;
        if (this.courseProjectionReturnIntent != null) {
            z = true;
        } else {
            PendingControl pendingControl = this.pendingControl;
            if ((pendingControl != null ? pendingControl.b() : null) == null) {
                z = false;
            }
        }
        boolean zBooleanValue = forceMainAppForeground != null ? forceMainAppForeground.booleanValue() : Q3();
        SportCastRegisterGateDecision sportCastRegisterGateDecisionA = h2k.a.a(new SportCastRegisterGateInput(snapshot.getSessionSource(), snapshot.getOperateSource(), this.launchConsentStore.a(), this.launchConsentState.getSessionAllowed(), this.launchConsentState.getSessionSuppressed(), this.launchConsentState.getConsentSurface(), zBooleanValue, z));
        f2b.o("SportNotifyManager", "[V1] processWatchRegisterGate: decision=" + sportCastRegisterGateDecisionA + ", sessionId=" + snapshot.getSessionId() + ", operateSource=" + snapshot.getOperateSource() + ", mainFg=" + zBooleanValue + ", surface=" + this.launchConsentState.getConsentSurface() + ", coldSameSession=" + this.pendingColdSameSessionRestore);
        if (sportCastRegisterGateDecisionA != SportCastRegisterGateDecision.REGISTER_NOW) {
            this.pendingColdSameSessionRestore = false;
        }
        int i = d.$EnumSwitchMapping$5[sportCastRegisterGateDecisionA.ordinal()];
        if (i == 1) {
            if (m2().b()) {
                this.watchBridge.N0();
                f2b.o("SportNotifyManager", "[V1] register after gate REGISTER_NOW: sessionId=" + snapshot.getSessionId());
            }
            boolean sessionAllowed = this.launchConsentState.getSessionAllowed();
            boolean zB = this.launchConsentStore.b();
            if (zB || snapshot.getOperateSource() == SportCastOperateSource.AUTO) {
                this.launchConsentState = SportCastLaunchConsentState.b(l1k.a.a(this.launchConsentState), false, false, false, null, SportCastConsentSurface.NONE, 15, null);
            }
            if (this.pendingColdSameSessionRestore) {
                this.pendingColdSameSessionRestore = false;
                this.surfaceCoordinator.r();
                if (b0k.a.a(Q3())) {
                    P2("cold_restore_foreground", false);
                    return;
                }
                return;
            }
            if (!this.launchConsentStore.c() && Q3() && snapshot.getSessionSource() == SportSessionSource.WATCH) {
                P2("watch_register_authorized", false);
                return;
            }
            if (l1k.a.g(snapshot.getSessionSource() == SportSessionSource.WATCH, this.launchConsentStore.c(), zB, sessionAllowed, Q3())) {
                U3();
                return;
            }
            return;
        }
        if (i == 2) {
            this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, false, false, null, SportCastConsentSurface.DIALOG, 15, null);
            h2().sendBroadcast(new Intent("com.heytap.sports.ACTION_SHOW_FOREGROUND_CONSENT_DIALOG").setPackage(h2().getPackageName()).putExtra("extra_session_id", snapshot.getSessionId()));
            f2b.o("SportNotifyManager", "[V1] broadcast SHOW_FOREGROUND_CONSENT_DIALOG sessionId=" + snapshot.getSessionId());
            return;
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                f2b.o("SportNotifyManager", "[V1] register gate WAIT: no register");
                return;
            }
            if (this.launchConsentStore.c()) {
                n2().c();
                this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, false, false, null, SportCastConsentSurface.NONE, 2, null);
            }
            f2b.o("SportNotifyManager", "[V1] register gate SUPPRESS: no register queryMode=" + this.launchConsentStore.a());
            return;
        }
        xok xokVar = xok.a;
        WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
        if (watchSportDisplayData == null) {
            watchSportDisplayData = new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null);
        }
        WatchSportDisplayData watchSportDisplayDataA = xokVar.a(watchSportDisplayData, snapshot);
        k1();
        boolean zN = this.surfaceCoordinator.N(watchSportDisplayDataA);
        this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, !zN, zN, zN ? watchSportDisplayDataA : null, SportCastConsentSurface.PANEL, 1, null);
        f2b.o("SportNotifyManager", "[V1] SHOW_BACKGROUND_PROMPT: shown=" + zN + " sessionId=" + snapshot.getSessionId());
    }

    public final void D4() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ggk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.E4(this.i);
            }
        });
    }

    public final CastSessionToken E1(SportSessionStartSnapshot snapshot) {
        return CastSessionToken.INSTANCE.a(snapshot.getSessionId());
    }

    public final void E2(String source) throws PendingIntent.CanceledException {
        boolean zJ = zde.j(5, "android.permission.SYSTEM_ALERT_WINDOW");
        if (Intrinsics.areEqual(source, "notification")) {
            pqc.a().a("pageid", "cast.SportNotificationHelper").a("moduleid", 3).b();
        }
        if (zJ) {
            D4();
            return;
        }
        if (this.courseProjectionReturnIntent != null) {
            f2b.o("SportNotifyManager", "switchToFloat: Keep course without overlay -> course page + toast surfaceMode=" + this.courseProjectionSurfaceMode + " source=" + source);
            z3(source);
            return;
        }
        f2b.o("SportNotifyManager", "switchToFloat: no built-in permission, launching activity for authorization");
        x8k.a.c("manager_handle_switch_to_float", "outcome=launch_realtime source=" + source + " systemCanDrawOverlays=" + Settings.canDrawOverlays(h2()) + " mode=" + this.surfaceCoordinator.x());
        h2().startActivity(xik.b(h2(), new Function1() { // from class: com.oplus.aiunit.vision.zgk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.F2((Intent) obj);
            }
        }));
    }

    public final void F1() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.vgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.G1(this.i);
            }
        });
    }

    public final void F3() {
        WatchSportDisplayData watchSportDisplayDataB;
        if (!this.exerciseActive) {
            f2b.v("SportNotifyManager", "[V1] refreshDisplayDataPausedState skipped: exerciseActive=false");
            return;
        }
        WatchSportDisplayData watchSportDisplayData = this.lastDisplayData;
        if (watchSportDisplayData == null || (watchSportDisplayDataB = WatchSportDisplayData.b(watchSportDisplayData, null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, this.isPaused, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -4194305, 32767, null)) == null) {
            f2b.v("SportNotifyManager", "[V1] refreshDisplayDataPausedState skipped: lastDisplayData=null");
        } else {
            M1(watchSportDisplayDataB, "v1_pause_resume");
        }
    }

    public final void F4() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.pgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.G4(this.i);
            }
        });
    }

    public final boolean G2() {
        return l1k.a.c(Q3(), this.realtimePageVisible, this.watchRealtimeAutoLaunchInFlight, this.coursePageForeground);
    }

    public final void G3(PendingControl request, String reason) {
        if (this.pendingControl != request) {
            return;
        }
        this.pendingControl = null;
        Job job = this.controlJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.controlJob = null;
        f2b.o("SportNotifyManager", "[V1] reject control: kind=" + request.getKind() + ", reason=" + reason);
        T0(request);
    }

    public final void H0(List<? extends a> effects) {
        ScreenMirrorSportProto.ScreenMirrorTransportState screenMirrorTransportState;
        for (a aVar : effects) {
            if (Intrinsics.areEqual(aVar, a.c.a)) {
                this.aodDebounceTimeout.c(30000L, new Function0() { // from class: com.oplus.aiunit.vision.wgk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportNotifyManager.I0(this.i);
                    }
                });
            } else if (Intrinsics.areEqual(aVar, a.C0475a.a)) {
                this.aodDebounceTimeout.b();
                Job job = this.aodDebounceQueryJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.aodDebounceQueryJob = null;
            } else if (Intrinsics.areEqual(aVar, a.d.a)) {
                this.aodSyncFallbackTimeout.c(30000L, new Function0() { // from class: com.oplus.aiunit.vision.xgk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SportNotifyManager.J0(this.i);
                    }
                });
            } else if (Intrinsics.areEqual(aVar, a.b.a)) {
                this.aodSyncFallbackTimeout.b();
            } else {
                if (!(aVar instanceof a.Send)) {
                    throw new NoWhenBranchMatchedException();
                }
                a.Send send = (a.Send) aVar;
                int i = d.$EnumSwitchMapping$0[send.getCommand().ordinal()];
                if (i == 1) {
                    screenMirrorTransportState = ScreenMirrorSportProto.ScreenMirrorTransportState.SCREEN_MIRROR_TRANPORT_PAUSE;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    screenMirrorTransportState = ScreenMirrorSportProto.ScreenMirrorTransportState.SCREEN_MIRROR_TRANPORT_RESUME;
                }
                boolean zE1 = this.watchBridge.E1(screenMirrorTransportState);
                AodTransportCommand command = send.getCommand();
                CastSessionToken castSessionTokenC = m2().c();
                f2b.o("SportNotifyManager", "[ScreenPower] cmd3 transport=" + command + ", session=" + (castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null) + ", sent=" + zE1);
                H0(this.aodTransportCoordinator.i(send.getCommand(), zE1));
            }
        }
    }

    public final void H1() {
        M3(this, false, false, false, false, 15, null);
        a1();
        f2b.o("SportNotifyManager", "all UI dismissed, ready for next exercise");
    }

    public final boolean H2() {
        return this.courseProjectionReturnIntent != null && this.isPaused;
    }

    public final void H3(final long sessionId, final int sportMode, @NotNull final ScreenMirrorSportProto.ExerciseMCUState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ugk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.I3(sessionId, this, sportMode, state);
            }
        });
    }

    public final void H4(final String source) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ygk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.I4(source, this);
            }
        });
    }

    public final void I1(long sessionId) {
        h2().sendBroadcast(new Intent("com.heytap.sports.ACTION_DISMISS_FOREGROUND_CONSENT_DIALOG").setPackage(h2().getPackageName()).putExtra("extra_session_id", sessionId));
        f2b.o("SportNotifyManager", "broadcast DISMISS_FOREGROUND_CONSENT_DIALOG sessionId=" + sessionId);
    }

    public final boolean I2() {
        return false;
    }

    public final boolean J2() {
        return this.recordCoordinator.s();
    }

    public final void J3() {
        x0k.a.b(h2());
    }

    public final WatchSportDisplayData K0(WatchSportDisplayData data) {
        boolean z = data.getSportMode() == 9;
        return WatchSportDisplayData.b(data, null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, z ? false : data.getIsFatBurnMode(), this.courseProjectionIsFatBurn, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32719, null);
    }

    public final void K1(String action, Bundle extras) {
        Intent intent = new Intent(action);
        intent.putExtras(extras);
        this.actionDispatcher.b(intent);
        f2b.o("SportNotifyManager", "handleAction: " + action);
    }

    public final boolean K2(ScreenMirrorSportProto.ExerciseMCUState state) {
        return state == ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_ACTIVE || state == ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_PAUSED;
    }

    public final PendingControl K3(PendingControl request) {
        if (this.pendingControl != null) {
            return null;
        }
        this.pendingControl = request;
        return request;
    }

    public final void K4() {
        p1("disconnect_timeout");
        CastSessionToken castSessionTokenC = m2().c();
        Long lValueOf = castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null;
        m2().k();
        n2().b(lValueOf);
        this.surfaceCoordinator.c(0L);
        this.ignoreRecordImportForLocalStop = true;
        this.watchBridge.C1();
    }

    public final void L0() {
        this.surfaceCoordinator.d();
        n2().c();
        this.launchConsentState = this.launchConsentState.a(false, true, false, null, SportCastConsentSurface.NONE);
        k1();
        f2b.o("SportNotifyManager", "applyLaunchConsentClose: suppressed, no register");
    }

    public final void L1(WatchSportDisplayData data) {
        Bundle bundleB = d94.a.b(e94.a.a(h2(), data, true));
        SportCastTransportApiProvider sportCastTransportApiProviderA = SportCastTransportApiProvider.INSTANCE.a();
        if (sportCastTransportApiProviderA != null) {
            sportCastTransportApiProviderA.A(bundleB);
        }
    }

    public final boolean L2(int status) {
        boolean zC = this.stateSynchronizer.c(D1(), status);
        if (zC) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.phonePauseResumeAppliedAtMs;
            f2b.c("SportNotifyManager", "[1.7] ignore stale pause/resume status: watch=" + INSTANCE.b(status) + ", localIsPaused=" + this.isPaused + ", elapsed=" + jElapsedRealtime + "ms");
        }
        return zC;
    }

    public final void L3(boolean clearSession, boolean resetSurface, boolean resetLaunchConsent, boolean suspendAodTransport) {
        if (suspendAodTransport) {
            C4("reset_ui");
        } else {
            p1("reset_ui");
        }
        v1();
        if (resetLaunchConsent) {
            O3(this, false, 1, null);
        } else {
            boolean z = this.launchConsentState.getConsentSurface() == SportCastConsentSurface.DIALOG;
            this.launchConsentState = l1k.a.e(this.launchConsentState);
            this.surfaceCoordinator.d();
            if (z) {
                J1(this, 0L, 1, null);
            }
        }
        w1k.a.b();
        this.exerciseActive = false;
        this.isPaused = false;
        this.isWatchConnected = true;
        this.lastDisplayData = null;
        this.currentTrackSportMode = 0;
        this.trackPointMerger = new rqn();
        this.reverseStartSessionConsumer = null;
        if (clearSession && !this.terminalLatched) {
            CastSessionToken castSessionTokenC = m2().c();
            Long lB = z.b(castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null);
            if (lB != null) {
                n2().b(lB);
            }
            m2().a();
            this.ignoreRecordImportForLocalStop = false;
        }
        this.lastSportStatus = -1;
        this.phonePauseResumeAppliedAtMs = 0L;
        q1();
        this.realTimeActivityLaunchedForSession = false;
        this.pendingWatchRealtimePageToken = null;
        this.courseProjectionReturnIntent = null;
        this.courseProjectionIsFatBurn = false;
        this.surfaceCoordinator.I(null);
        this.surfaceCoordinator.c(0L);
        this.surfaceCoordinator.j();
        if (resetSurface) {
            this.surfaceCoordinator.B();
        }
    }

    public final void M0(boolean showAlwaysAllowGuide) {
        this.surfaceCoordinator.d();
        WatchSportDisplayData pendingDisplayData = this.lastDisplayData;
        if (pendingDisplayData == null) {
            pendingDisplayData = this.launchConsentState.getPendingDisplayData();
        }
        this.launchConsentState = SportCastLaunchConsentState.b(l1k.a.a(this.launchConsentState), false, false, false, null, SportCastConsentSurface.NONE, 7, null);
        CastSessionToken castSessionTokenC = m2().c();
        if (castSessionTokenC != null) {
            n2().i(castSessionTokenC.getSessionId());
        }
        if (m2().b()) {
            this.watchBridge.N0();
            f2b.o("SportNotifyManager", "[V1] register after launch consent allow");
        }
        if (pendingDisplayData == null) {
            f2b.v("SportNotifyManager", "applyLaunchConsentView: no cached data, wait for next sample");
            this.surfaceCoordinator.C(G2());
            U3();
            if (showAlwaysAllowGuide) {
                Y2();
                return;
            }
            return;
        }
        this.lastDisplayData = pendingDisplayData;
        this.surfaceCoordinator.C(G2());
        M1(pendingDisplayData, "launch_consent_view");
        U3();
        if (showAlwaysAllowGuide) {
            Y2();
        }
    }

    public final void M1(@NotNull WatchSportDisplayData data, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        WatchSportDisplayData watchSportDisplayDataK0 = K0(data);
        this.lastDisplayData = watchSportDisplayDataK0;
        if (!h1()) {
            f2b.o("SportNotifyManager", "dispatchToUI suppressed by launch consent: reason=" + reason + ", source=" + C1() + ", queryMode=" + this.launchConsentStore.a() + ", sessionAllowed=" + this.launchConsentState.getSessionAllowed() + ", sessionSuppressed=" + this.launchConsentState.getSessionSuppressed() + ", promptVisible=" + this.launchConsentState.getPromptVisible() + ", mode=" + this.surfaceCoordinator.x());
            return;
        }
        f2b.o("SportNotifyManager", "dispatchToUI: reason=" + reason + ", mode=" + this.surfaceCoordinator.x() + ", sportMode=" + watchSportDisplayDataK0.getSportMode() + ", isPaused=" + watchSportDisplayDataK0.getIsPaused() + ", duration=" + watchSportDisplayDataK0.getDuration() + ", isFatBurnMode=" + watchSportDisplayDataK0.getIsFatBurnMode() + ", isCourseFatBurn=" + watchSportDisplayDataK0.getIsCourseFatBurn());
        if (this.courseProjectionReturnIntent != null && this.courseProjectionSurfaceMode == CourseProjectionSurfaceMode.INLINE) {
            L1(watchSportDisplayDataK0);
        }
        this.surfaceCoordinator.o(watchSportDisplayDataK0, reason);
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T, kotlinx.coroutines.Job] */
    public final void M2(final PendingControl request, Function1<? super Continuation<? super V1CommandResult>, ? extends Object> operation, Function2<? super PendingControl, ? super V1CommandResult, Unit> onResult) {
        Job job;
        Job job2;
        if (this.pendingControl == request && this.controlJob == null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Launch$default = BuildersKt__Builders_commonKt.launch$default(k2(), null, CoroutineStart.LAZY, new SportNotifyManager$launchControl$1(operation, this, request, objectRef, onResult, null), 1, null);
            objectRef.element = Launch$default;
            Job job3 = null;
            if (Launch$default == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job = null;
            } else {
                job = (Job) Launch$default;
            }
            this.controlJob = job;
            T t = objectRef.element;
            if (t == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
                job2 = null;
            } else {
                job2 = (Job) t;
            }
            job2.invokeOnCompletion(new Function1() { // from class: com.oplus.aiunit.vision.khk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportNotifyManager.N2(this.i, request, objectRef, (Throwable) obj);
                }
            });
            T t2 = objectRef.element;
            if (t2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("job");
            } else {
                job3 = (Job) t2;
            }
            job3.start();
        }
    }

    public final void N1(PendingControl request) {
        f2b.o("SportNotifyManager", "[V1] doSendCancelEndConfirmation");
        M2(request, new SportNotifyManager$doSendCancelEndConfirmation$1(this.watchBridge), new Function2() { // from class: com.oplus.aiunit.vision.hhk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportNotifyManager.O1(this.i, (SportNotifyManager.PendingControl) obj, (V1CommandResult) obj2);
            }
        });
    }

    public final void N3(boolean cancelPrompt) {
        if (cancelPrompt) {
            this.surfaceCoordinator.d();
            J1(this, 0L, 1, null);
        }
        this.launchConsentState = new SportCastLaunchConsentState(false, false, false, null, null, 31, null);
        this.alwaysAllowDialogShownForSession = false;
        g2().f();
        this.watchRealtimeAutoLaunchInFlight = false;
    }

    public final void O0(CastControlAction action) {
        boolean z = this.isPaused;
        int i = this.lastSportStatus;
        SportCastEndState sportCastEndStateR = this.recordCoordinator.getEndState();
        SportCastSyncResult m3kVarF = this.stateSynchronizer.f(D1(), action);
        R0(m3kVarF.getState(), !m3kVarF.a().contains(v.c.a));
        if (m3kVarF.a().isEmpty() && action == CastControlAction.END) {
            f2b.o("SportNotifyManager", "[V1] applyLocalControlResult: END ignored, endState=" + sportCastEndStateR);
            return;
        }
        for (v vVar : m3kVarF.a()) {
            if (Intrinsics.areEqual(vVar, v.d.a)) {
                boolean z2 = this.isPaused;
                Companion companion = INSTANCE;
                f2b.o("SportNotifyManager", "[V1] applyLocalControlResult: action=" + action + ", isPaused " + z + "->" + z2 + ", lastSportStatus=" + companion.b(i) + "->" + companion.b(this.lastSportStatus) + ", mode=" + this.surfaceCoordinator.x());
                F3();
            } else if (vVar instanceof v.BroadcastControlStateApplied) {
                U0(((v.BroadcastControlStateApplied) vVar).getIsPaused());
            } else if (Intrinsics.areEqual(vVar, v.c.a)) {
                Y1(this.uiSuppressedByUser);
                f2b.o("SportNotifyManager", "[V1] applyLocalControlResult: END -> end waiting, mode=" + this.surfaceCoordinator.x());
            } else if (!Intrinsics.areEqual(vVar, v.e.a) && !Intrinsics.areEqual(vVar, v.b.a)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O2() {
        boolean z;
        CastSessionToken castSessionToken = this.pendingWatchRealtimePageToken;
        if (castSessionToken == null) {
            return;
        }
        if (this.courseProjectionReturnIntent != null) {
            z = true;
        } else {
            PendingControl pendingControl = this.pendingControl;
            if ((pendingControl != null ? pendingControl.b() : null) == null) {
                z = false;
            }
        }
        if (Intrinsics.areEqual(castSessionToken, m2().c()) && this.exerciseActive && !m2().f() && !this.uiSuppressedByUser && !z) {
            this.pendingWatchRealtimePageToken = null;
            P2("consent_allow_app_returned_foreground", false);
            return;
        }
        f2b.o("SportNotifyManager", "drop deferred SportRealTimeActivity: pending=" + castSessionToken + ", active=" + m2().c() + ", activeSport=" + this.exerciseActive + ", terminal=" + m2().f() + ", suppressed=" + this.uiSuppressedByUser + ", course=" + z);
        this.pendingWatchRealtimePageToken = null;
    }

    public final void P0(@NotNull final SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.bhk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.Q0(this.i, snapshot);
            }
        });
    }

    public final void P1(PendingControl request) {
        final CastControlAction action = request.getAction();
        if (action == null) {
            G3(request, "missing control action");
            return;
        }
        f2b.o("SportNotifyManager", "[V1] doSendControl: action=" + action + ", request started");
        M2(request, new SportNotifyManager$doSendControl$1(this, action, null), new Function2() { // from class: com.oplus.aiunit.vision.jhk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportNotifyManager.Q1(action, this, (SportNotifyManager.PendingControl) obj, (V1CommandResult) obj2);
            }
        });
    }

    public final void P2(String reason, final boolean skipLaunchConsentAck) {
        if (this.realTimeActivityLaunchedForSession || this.uiSuppressedByUser) {
            return;
        }
        Intent intentB = xik.b(h2(), new Function1() { // from class: com.oplus.aiunit.vision.dhk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.R2(skipLaunchConsentAck, (Intent) obj);
            }
        });
        if (skipLaunchConsentAck) {
            try {
                this.watchRealtimeAutoLaunchInFlight = true;
            } catch (Exception e2) {
                this.watchRealtimeAutoLaunchInFlight = false;
                f2b.g("SportNotifyManager", "launch SportRealTimeActivity failed: " + e2.getMessage() + ", reason=" + reason);
                return;
            }
        }
        h2().startActivity(intentB);
        this.realTimeActivityLaunchedForSession = true;
        f2b.o("SportNotifyManager", "launch SportRealTimeActivity for watch sport, reason=" + reason);
    }

    public final void P3(String reason, CastSessionToken sessionToken) {
        this.trackPointMerger = new rqn();
        w1k.a.c();
        f2b.o("SportNotifyManager", "[track] reset for new sport session: reason=" + reason + ", token=" + sessionToken);
    }

    public final boolean Q3() {
        p1k p1kVar = p1k.a;
        a.Companion bVar = com.heytap.sports.cast.watch.lifecycle.a.INSTANCE;
        boolean zA = p1kVar.a(bVar.b(), bVar.c(false), this.mainAppInForeground);
        boolean z = this.mainAppInForeground;
        if (zA != z) {
            f2b.o("SportNotifyManager", "resolveMainAppForeground: store/cache diverge, use=" + zA + " cache=" + z + " hasStore=" + bVar.b());
            this.mainAppInForeground = zA;
        }
        return zA;
    }

    public final void R0(SportCastControlState state, boolean syncEndState) {
        this.exerciseActive = state.getExerciseActive();
        this.isPaused = state.getIsPaused();
        this.lastSportStatus = state.getLastSportStatus();
        if (syncEndState) {
            this.recordCoordinator.H(state.getEndState());
        }
        this.suppressEndWaitingAfterInvalid = state.getSuppressEndWaitingAfterInvalid();
        this.terminalLatched = state.getTerminalLatched();
        this.phonePauseResumeAppliedAtMs = state.getPhonePauseResumeAppliedAtMs();
    }

    public final void R1(final PendingControl request) {
        f2b.o("SportNotifyManager", "[V1] doSendEndWithCalibration: distanceMeters=" + request.getDistanceMeters() + ", floorLayers=" + request.getFloorLayers() + ", request started");
        M2(request, new SportNotifyManager$doSendEndWithCalibration$1(this, request, null), new Function2() { // from class: com.oplus.aiunit.vision.fhk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportNotifyManager.S1(this.i, request, (SportNotifyManager.PendingControl) obj, (V1CommandResult) obj2);
            }
        });
    }

    public final void R3(CastSessionToken token) {
        if (this.courseProjectionReturnIntent == null) {
            PendingControl pendingControl = this.pendingControl;
            if ((pendingControl != null ? pendingControl.b() : null) == null) {
                if (Q3()) {
                    Q2(this, "cast_on_resumed_foreground", false, 2, null);
                    return;
                }
                this.pendingWatchRealtimePageToken = token;
                f2b.o("SportNotifyManager", "defer SportRealTimeActivity until app foreground: token=" + token);
                return;
            }
        }
        f2b.o("SportNotifyManager", "skip realtime page restore for course projection: token=" + token);
    }

    public final void S2() {
        try {
            h2().startActivity(xik.b(h2(), new Function1() { // from class: com.oplus.aiunit.vision.hgk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportNotifyManager.T2((Intent) obj);
                }
            }));
            f2b.o("SportNotifyManager", "launch SportRealTimeActivity for disconnect timeout exit");
        } catch (Exception e2) {
            f2b.g("SportNotifyManager", "launch disconnect timeout exit failed: " + e2.getMessage());
            f1();
        }
    }

    @NotNull
    public final x3h S3() {
        return this.watchBridge;
    }

    public final void T0(PendingControl request) {
        int i = d.$EnumSwitchMapping$1[request.getKind().ordinal()];
        if (i == 1) {
            c1(request.getRealtimeActionToken(), false);
            Function1<Boolean, Unit> function1B = request.b();
            if (function1B != null) {
                function1B.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (i == 2) {
            b1(false, request.getRealtimeActionToken());
            return;
        }
        if (i == 3) {
            Z0(new V1CommandResult(-1, null, null, null, 14, null), request.getRealtimeActionToken());
            return;
        }
        if (i == 4) {
            c1(request.getRealtimeActionToken(), false);
            V0(EndConfirmDecision.CONTINUE, false, request.getSessionId());
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            c1(request.getRealtimeActionToken(), false);
            V0(EndConfirmDecision.END_WITHOUT_SAVE, false, request.getSessionId());
        }
    }

    public final void T1(PendingControl request) {
        f2b.o("SportNotifyManager", "[V1] doSendEndWithoutSave");
        M2(request, new SportNotifyManager$doSendEndWithoutSave$1(this.watchBridge), new Function2() { // from class: com.oplus.aiunit.vision.ghk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportNotifyManager.U1(this.i, (SportNotifyManager.PendingControl) obj, (V1CommandResult) obj2);
            }
        });
    }

    public final void T3() {
        i1();
        this.disconnectedAutoDismissTimeout.c(MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS, new SportNotifyManager$scheduleDisconnectedAutoDismiss$1(this));
        f2b.o("SportNotifyManager", "scheduleDisconnectedAutoDismiss: timeout=600000ms");
    }

    public final void U0(boolean isPaused) {
        w1k w1kVar = w1k.a;
        w1kVar.i(WatchSportDisplayData.b(w1kVar.f().getValue().getData(), null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, isPaused, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -4194305, 32767, null), false);
        f2b.o("SportNotifyManager", "[V1] broadcastControlStateApplied: isPaused=" + isPaused);
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_SPORT_CONTROL_APPLIED").setPackage(h2().getPackageName()).putExtra("extra_is_paused", isPaused);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        h2().sendBroadcast(intentPutExtra);
    }

    public final void U2(boolean isFloatSwitch, long sessionId, String outcome, String detail) {
        String str;
        if (isFloatSwitch) {
            if (detail.length() == 0) {
                str = "";
            } else {
                str = " " + detail;
            }
            String str2 = "outcome=" + outcome + " sessionId=" + sessionId + " mode=" + this.surfaceCoordinator.x() + str;
            if (StringsKt.startsWith$default(outcome, "drop", false, 2, (Object) null)) {
                x8k.a.d("manager_session_bound", str2);
            } else {
                x8k.a.c("manager_session_bound", str2);
            }
        }
    }

    public final void U3() {
        int i = d.$EnumSwitchMapping$9[l1k.a.d(Q3()).ordinal()];
        if (i == 1) {
            this.pendingWatchRealtimePageToken = null;
            P2("consent_allow_foreground", false);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            CastSessionToken castSessionTokenC = m2().c();
            this.pendingWatchRealtimePageToken = castSessionTokenC;
            f2b.o("SportNotifyManager", "defer SportRealTimeActivity after consent until app foreground: token=" + castSessionTokenC);
        }
    }

    public final void V0(EndConfirmDecision decision, boolean success, Long sessionId) {
        if (sessionId == null || sessionId.longValue() == 0) {
            f2b.o("SportNotifyManager", "[V1] skip end confirmation result without active session");
        } else {
            h2().sendBroadcast(new Intent("com.heytap.sports.ACTION_END_CONFIRM_RESOLVED").setPackage(h2().getPackageName()).putExtra("extra_session_id", sessionId.longValue()).putExtra("extra_end_confirm_decision", decision.name()).putExtra("extra_end_confirm_success", success));
        }
    }

    public final void V1(PendingControl request) {
        f2b.o("SportNotifyManager", "[V1] doSendPreEnd: request started");
        M2(request, new SportNotifyManager$doSendPreEnd$1(this.watchBridge), new Function2() { // from class: com.oplus.aiunit.vision.ihk
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SportNotifyManager.W1(this.i, (SportNotifyManager.PendingControl) obj, (V1CommandResult) obj2);
            }
        });
    }

    public final CastSessionToken V2() {
        CastSessionToken castSessionTokenG = m2().g();
        p1("session_terminal");
        n2().f(castSessionTokenG != null ? Long.valueOf(castSessionTokenG.getSessionId()) : null);
        return castSessionTokenG;
    }

    public final void W0(EndRejection rejection, Long sessionId) {
        if (sessionId == null || sessionId.longValue() == 0) {
            f2b.o("SportNotifyManager", "[V1] skip end rejection without active session");
            return;
        }
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_END_REJECTED").setPackage(h2().getPackageName()).putExtra("extra_session_id", sessionId.longValue());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        h2().sendBroadcast(ox6.b(intentPutExtra, rejection));
    }

    public final void W2(SportSessionStartSnapshot snapshot) {
        if (snapshot.getSessionOwner() != CastEndpoint.PHONE) {
            return;
        }
        PendingControl pendingControl = this.pendingControl;
        boolean z = (pendingControl != null ? pendingControl.b() : null) != null;
        if (!a94.a.a(this.courseProjectionReturnIntent != null, z)) {
            Q2(this, "4.90_session_start", false, 2, null);
            return;
        }
        f2b.o("SportNotifyManager", "skip SportRealTimeActivity auto launch for course projection: hasReturnIntent=" + (this.courseProjectionReturnIntent != null) + ", courseEndInFlight=" + z);
    }

    public final boolean X1(WatchSportDisplayData data) {
        if (this.launchConsentState.getConsentSurface() == SportCastConsentSurface.DIALOG) {
            f2b.o("SportNotifyManager", "launch consent skip PANEL: DIALOG occupying");
            return false;
        }
        l1k l1kVar = l1k.a;
        SportCastLaunchConsentDecision sportCastLaunchConsentDecisionB = l1kVar.b(new SportCastLaunchConsentInput(C1(), this.launchConsentStore.a(), this.launchConsentState.getSessionAllowed(), this.launchConsentState.getSessionSuppressed(), this.launchConsentState.getPromptVisible()));
        int i = d.$EnumSwitchMapping$7[sportCastLaunchConsentDecisionB.ordinal()];
        if (i == 1) {
            if (this.launchConsentState.getPromptVisible()) {
                this.surfaceCoordinator.d();
                this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, false, false, null, null, 19, null);
            }
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f2b.o("SportNotifyManager", "launch consent SUPPRESS_CAST_UI: source=" + C1() + ", queryMode=" + this.launchConsentStore.a() + ", sessionAllowed=" + this.launchConsentState.getSessionAllowed() + ", sessionSuppressed=" + this.launchConsentState.getSessionSuppressed() + ", promptVisible=" + this.launchConsentState.getPromptVisible());
            k1();
            return false;
        }
        if (l1kVar.h(sportCastLaunchConsentDecisionB, G2())) {
            k1();
            this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, false, false, data, null, 23, null);
            f2b.o("SportNotifyManager", "launch consent SHOW_PROMPT deferred: in-app UI visible");
            return false;
        }
        WatchSportDisplayData watchSportDisplayData = data;
        k1();
        boolean zN = this.surfaceCoordinator.N(watchSportDisplayData);
        SportCastLaunchConsentState sportCastLaunchConsentState = this.launchConsentState;
        boolean z = !zN;
        if (!zN) {
            watchSportDisplayData = null;
        }
        this.launchConsentState = SportCastLaunchConsentState.b(sportCastLaunchConsentState, false, z, zN, watchSportDisplayData, zN ? SportCastConsentSurface.PANEL : SportCastConsentSurface.NONE, 1, null);
        f2b.o("SportNotifyManager", "launch consent SHOW_PROMPT: shown=" + zN + ", notifEnabled=" + this.surfaceCoordinator.getNotificationHelper().M() + ", source=" + C1());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X2(WatchSportStatusNotify notify) {
        boolean z;
        if (this.courseProjectionReturnIntent != null) {
            z = true;
        } else {
            PendingControl pendingControl = this.pendingControl;
            if ((pendingControl != null ? pendingControl.b() : null) == null) {
                z = false;
            }
        }
        int i = d.$EnumSwitchMapping$4[WatchSportRealtimeAutoLaunchPolicy.a.a(notify.getSession().getSessionSource(), notify.getLifecycleState(), notify.getCastState(), Q3(), z).ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.pendingWatchRealtimePageToken = null;
                P2("watch_started_app_foreground", true);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                CastSessionToken castSessionTokenC = m2().c();
                this.pendingWatchRealtimePageToken = castSessionTokenC;
                f2b.o("SportNotifyManager", "defer SportRealTimeActivity until app foreground: token=" + castSessionTokenC);
            }
        }
    }

    public final void Y0() {
        Intent intent = new Intent("com.heytap.sports.ACTION_ENTER_END_WAITING");
        intent.setPackage(h2().getPackageName());
        h2().sendBroadcast(intent);
    }

    public final void Y1(boolean skipWaitingNotification) {
        O3(this, false, 1, null);
        if (x84.a.a()) {
            r1();
        }
        this.recordSessionGate.c(m2().c());
        CastSessionToken castSessionTokenV2 = V2();
        this.exerciseActive = false;
        this.isPaused = false;
        this.lastSportStatus = -1;
        this.terminalLatched = true;
        boolean z = skipWaitingNotification || this.surfaceCoordinator.w() || (this.courseProjectionReturnIntent != null);
        this.recordCoordinator.q(this.lastDisplayData, z);
        if (s0k.a.a(z)) {
            Y0();
        }
        f2b.o("SportNotifyManager", "enterEndWaitingState: latched terminal token=" + castSessionTokenV2 + ", skipWaitingNotification=" + z);
    }

    public final void Y2() {
        if (this.alwaysAllowDialogShownForSession) {
            f2b.c("SportNotifyManager", "maybeShowAlwaysAllowDialog: already shown this session");
            return;
        }
        if (this.launchConsentStore.b()) {
            f2b.c("SportNotifyManager", "maybeShowAlwaysAllowDialog: already always-allow, skip");
            return;
        }
        this.alwaysAllowDialogShownForSession = true;
        try {
            g2().h();
            f2b.o("SportNotifyManager", "maybeShowAlwaysAllowDialog: overlay dialog requested");
        } catch (Exception e2) {
            f2b.g("SportNotifyManager", "maybeShowAlwaysAllowDialog failed: " + e2.getMessage());
        }
    }

    public final void Y3(final CastControlAction action) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.fgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.Z3(this.i, action);
            }
        });
    }

    public final boolean Z(long sessionId) {
        CastSessionToken castSessionTokenC = m2().c();
        if (!n.a.b(castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L, a3(), sessionId)) {
            return false;
        }
        w1(sessionId, "cast_off_before_restore");
        this.coldRestoreAbandonedForPhoneSport = true;
        this.castOffBeforeRestoreSessionId = sessionId;
        f2b.o("SportNotifyManager", "[1.6] watch cast_state=OFF before restore, clear persisted session=" + sessionId);
        return true;
    }

    public final void Z0(V1CommandResult result, Long realtimeActionToken) {
        SportCastEndResultPayload lVarA = SportCastEndResultPayload.INSTANCE.a(result);
        f2b.o("SportNotifyManager", "[V1] broadcastFinalEndCalibrationResult: success=" + lVarA.getSuccess() + ", reasonCode=" + lVarA.getReasonCode() + ", reason=" + lVarA.getReason());
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_FINAL_END_CALIBRATION_RESULT").setPackage(h2().getPackageName()).putExtra("extra_final_end_success", lVarA.getSuccess());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        Integer numB = lVarA.getReasonCode();
        if (numB != null) {
            intentPutExtra.putExtra("extra_end_reason_code", numB.intValue());
        }
        if (realtimeActionToken != null) {
            intentPutExtra.putExtra("extra_realtime_action_token", realtimeActionToken.longValue());
        }
        h2().sendBroadcast(intentPutExtra);
    }

    public final void Z2(String reason) {
        if (G2()) {
            return;
        }
        if (this.launchConsentState.getConsentSurface() == SportCastConsentSurface.DIALOG) {
            f2b.o("SportNotifyManager", "maybeShowDeferredLaunchConsentPrompt skip: DIALOG occupying reason=" + reason);
            return;
        }
        if (!this.exerciseActive || J2() || m2().f() || h1() || this.launchConsentState.getSessionSuppressed()) {
            return;
        }
        WatchSportDisplayData pendingDisplayData = this.lastDisplayData;
        if (pendingDisplayData == null && (pendingDisplayData = this.launchConsentState.getPendingDisplayData()) == null) {
            return;
        }
        f2b.o("SportNotifyManager", "maybeShowDeferredLaunchConsentPrompt: reason=" + reason);
        X1(pendingDisplayData);
    }

    public final void a0(String reason) {
        CastSessionToken castSessionTokenC = m2().c();
        long sessionId = castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L;
        long jA3 = a3();
        if (n.a.c(sessionId, jA3, true)) {
            w1(jA3, reason);
            this.coldRestoreAbandonedForPhoneSport = true;
        }
    }

    public final void a1() {
        Intent intent = new Intent("com.heytap.sports.ACTION_FINISH_REAL_TIME");
        intent.setPackage(h2().getPackageName());
        h2().sendBroadcast(intent);
    }

    public final void a2(String reason) {
        if (this.terminalLatched && !this.exerciseActive) {
            f2b.o("SportNotifyManager", "ignore duplicate end-without-save: reason=" + reason);
            return;
        }
        r1();
        CastSessionToken castSessionTokenV2 = V2();
        this.terminalLatched = true;
        this.exerciseActive = false;
        this.isPaused = false;
        this.lastSportStatus = 2;
        this.phonePauseResumeAppliedAtMs = 0L;
        this.suppressEndWaitingAfterInvalid = false;
        this.uiSuppressedByUser = false;
        this.recordCoordinator.v();
        H1();
        f2b.o("SportNotifyManager", "end without save finalized: reason=" + reason + ", terminal=" + castSessionTokenV2);
    }

    public final long a3() {
        Long lValueOf = Long.valueOf(n2().l());
        if (lValueOf.longValue() <= 0 || n2().e()) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public final void a4() {
        Y3(CastControlAction.PAUSE);
    }

    public final void b1(boolean success, Long realtimeActionToken) {
        f2b.o("SportNotifyManager", "[V1] broadcastPreEndCalibrationResult: success=" + success);
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_PRE_END_CALIBRATION_RESULT").setPackage(h2().getPackageName()).putExtra("extra_pre_end_success", success);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        if (realtimeActionToken != null) {
            intentPutExtra.putExtra("extra_realtime_action_token", realtimeActionToken.longValue());
        }
        h2().sendBroadcast(intentPutExtra);
    }

    public final void b2() {
        boolean z = this.courseProjectionReturnIntent != null;
        CastSessionToken castSessionTokenV2 = V2();
        this.terminalLatched = true;
        this.exerciseActive = false;
        this.isPaused = false;
        this.lastSportStatus = 2;
        this.phonePauseResumeAppliedAtMs = 0L;
        q1();
        this.realTimeActivityLaunchedForSession = false;
        this.pendingWatchRealtimePageToken = null;
        if (z) {
            b3(false);
            r1();
        }
        n2().b(castSessionTokenV2 != null ? Long.valueOf(castSessionTokenV2.getSessionId()) : null);
        this.surfaceCoordinator.c(0L);
        this.surfaceCoordinator.j();
        this.recordCoordinator.v();
        H1();
        this.watchBridge.C1();
        f2b.o("SportNotifyManager", "[1.10] stale session finalized on reconnect: terminal=" + castSessionTokenV2 + ", isCourse=" + z);
    }

    public final void b3(boolean valid) {
        if (this.courseProjectionReturnIntent == null) {
            f2b.v("SportNotifyManager", "notify course projection skipped: no return intent, valid=" + valid);
            return;
        }
        Intent intentPutExtra = new Intent("com.heytap.health.sport.action.COURSE_PROJECTION_TERMINATED").setPackage(h2().getPackageName()).putExtra("extra_watch_record_valid", valid);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        h2().sendBroadcast(intentPutExtra);
        r1();
        f2b.o("SportNotifyManager", "notify course projection terminated: valid=" + valid);
    }

    public final void b4() {
        Y3(CastControlAction.RESUME);
    }

    public final void c1(Long realtimeActionToken, boolean success) {
        if (realtimeActionToken == null) {
            return;
        }
        f2b.o("SportNotifyManager", "[V1] broadcastRealtimeControlResolved: token=" + realtimeActionToken + ", success=" + success);
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_REALTIME_CONTROL_RESOLVED").setPackage(h2().getPackageName()).putExtra("extra_realtime_action_token", realtimeActionToken.longValue()).putExtra("extra_realtime_action_success", success);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        h2().sendBroadcast(intentPutExtra);
    }

    public final void c2() {
        V2();
        this.exerciseActive = false;
        this.isPaused = false;
        this.lastSportStatus = 2;
        this.terminalLatched = true;
        this.phonePauseResumeAppliedAtMs = 0L;
        q1();
        this.realTimeActivityLaunchedForSession = false;
        Y1(true);
        f2b.o("SportNotifyManager", "finalizeSuppressedExercise: silent WAITING_RECORD for view-record force-show");
    }

    public final void c3(boolean connected) {
        f2b.o("SportNotifyManager", "onDeviceConnectionChanged: connected=" + connected + ", exerciseActive=" + this.exerciseActive);
        if (connected) {
            i1();
            w1k.a.h(true);
            c4("device_reconnected");
        }
        if (!connected) {
            w1k.a.a();
        }
        SportCastConnectionResult c0kVarB = this.connectionReducer.b(new SportCastConnectionState(this.exerciseActive, this.isWatchConnected, this.lastDisplayData), connected);
        this.exerciseActive = c0kVarB.getState().getExerciseActive();
        this.isWatchConnected = c0kVarB.getState().getIsWatchConnected();
        this.lastDisplayData = c0kVarB.getState().getLastDisplayData();
        for (i iVar : c0kVarB.a()) {
            if (iVar instanceof i.DispatchDisconnectedData) {
                M1(((i.DispatchDisconnectedData) iVar).getData(), "device_disconnected");
            } else if (Intrinsics.areEqual(iVar, i.d.a)) {
                T3();
            } else if (!Intrinsics.areEqual(iVar, i.e.a) && !Intrinsics.areEqual(iVar, i.c.a) && !Intrinsics.areEqual(iVar, i.a.a)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void c4(String reason) {
        PhoneSportStatus phoneSportStatus = this.latestPhoneSportStatus;
        if (phoneSportStatus == null) {
            return;
        }
        boolean zQ0 = this.watchBridge.Q0(phoneSportStatus.getSessionId(), phoneSportStatus.getSportMode(), phoneSportStatus.getMcuState());
        f2b.o("SportNotifyManager", "[1.6] report phone sport status: reason=" + reason + ", sessionId=" + phoneSportStatus.getSessionId() + ", sportMode=" + phoneSportStatus.getSportMode() + ", state=" + phoneSportStatus.getMcuState() + ", sent=" + zQ0);
    }

    public final void d1(String recordId) {
        Intent intentPutExtra = new Intent("com.heytap.sports.ACTION_RECORD_READY").setPackage(h2().getPackageName()).putExtra("extra_record_id", recordId);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        h2().sendBroadcast(intentPutExtra);
    }

    public final void d2(PendingControl request, Job job) {
        if (this.pendingControl == request && this.controlJob == job) {
            this.pendingControl = null;
            this.controlJob = null;
        }
    }

    public final void d3() {
        if (this.isWatchConnected || this.recordCoordinator.s()) {
            return;
        }
        f2b.o("SportNotifyManager", "disconnect timeout reached, stop local display and show exit dialog");
        s2();
    }

    public final void d4(Long realtimeActionToken) {
        PendingControl pendingControlK3 = K3(new PendingControl(ControlKind.PRE_END, null, null, null, realtimeActionToken, null, null, 110, null));
        if (pendingControlK3 == null) {
            f2b.v("SportNotifyManager", "[V1] sendPreEnd reserve rejected");
            b1(false, realtimeActionToken);
            return;
        }
        z03 z03VarB = this.castRouter.b(a13.d.a);
        if (z03VarB instanceof z03.Send) {
            return;
        }
        f2b.o("SportNotifyManager", "[V1] sendPreEnd gated by CastRouter: " + z03VarB);
        G3(pendingControlK3, "CastRouter decision=" + z03VarB);
    }

    public final void e1() {
        Intent intent = new Intent("com.heytap.sports.ACTION_RECORD_SYNC_FAILED").setPackage(h2().getPackageName());
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        h2().sendBroadcast(intent);
    }

    public final void e2(@NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.qgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.f2(this.i, callback);
            }
        });
    }

    public final void e3(long sessionId) {
        CastSessionToken castSessionTokenC = m2().c();
        long sessionId2 = castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L;
        long jL = n2().l();
        if (t0k.a.a(this.exerciseActive, this.terminalLatched, sessionId, sessionId2, jL)) {
            f2b.v("SportNotifyManager", "[1.9] external terminal while exercising: session=" + sessionId + ", finalize");
            c2();
            return;
        }
        f2b.o("SportNotifyManager", "[1.9] external terminal ignored: session=" + sessionId + ", local=" + sessionId2 + ", persisted=" + jL);
    }

    public final void e4(CastControlAction action, Long realtimeActionToken, Function1<? super Boolean, Unit> courseEndCallback) {
        PendingControl pendingControlK3 = K3(new PendingControl(ControlKind.CONTROL, action, null, null, realtimeActionToken, courseEndCallback, null, 76, null));
        if (pendingControlK3 == null) {
            f2b.v("SportNotifyManager", "[V1] sendSportControl reserve rejected: action=" + action);
            c1(realtimeActionToken, false);
            if (courseEndCallback != null) {
                courseEndCallback.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        z03 z03VarB = this.castRouter.b(l1(action));
        if (z03VarB instanceof z03.Send) {
            return;
        }
        f2b.o("SportNotifyManager", "[V1] sendSportControl gated by CastRouter: " + z03VarB + ", action=" + action);
        StringBuilder sb = new StringBuilder();
        sb.append("CastRouter decision=");
        sb.append(z03VarB);
        G3(pendingControlK3, sb.toString());
    }

    public final void f1() {
        Intent intent = new Intent("com.heytap.sports.ACTION_WATCH_DISCONNECT_TIMEOUT_EXIT").setPackage(h2().getPackageName());
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        h2().sendBroadcast(intent);
    }

    public final void f3(final long sessionId) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.jgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.g3(this.i, sessionId);
            }
        });
    }

    public final void g1() {
        h2().sendBroadcast(new Intent("com.heytap.sports.ACTION_WATCH_PRE_STOP").setPackage(h2().getPackageName()));
    }

    public final SportCastAlwaysAllowDialogLauncher g2() {
        return (SportCastAlwaysAllowDialogLauncher) this.alwaysAllowDialogLauncher.getValue();
    }

    public final void g4(Integer distanceMeters, Integer floorLayers, Long realtimeActionToken) {
        PendingControl pendingControlK3 = K3(new PendingControl(ControlKind.CALIBRATED_END, null, distanceMeters, floorLayers, realtimeActionToken, null, null, 98, null));
        if (pendingControlK3 == null) {
            f2b.v("SportNotifyManager", "[V1] sendSportEndWithCalibration reserve rejected");
            Z0(new V1CommandResult(-1, null, null, null, 14, null), realtimeActionToken);
            return;
        }
        z03 z03VarB = this.castRouter.b(a13.d.a);
        if (z03VarB instanceof z03.Send) {
            return;
        }
        f2b.o("SportNotifyManager", "[V1] sendSportEndWithCalibration gated by CastRouter: " + z03VarB);
        G3(pendingControlK3, "CastRouter decision=" + z03VarB);
    }

    public final boolean h1() {
        return l1k.a.b(new SportCastLaunchConsentInput(C1(), this.launchConsentStore.a(), this.launchConsentState.getSessionAllowed(), this.launchConsentState.getSessionSuppressed(), this.launchConsentState.getPromptVisible())) == SportCastLaunchConsentDecision.ALLOW_CAST_UI;
    }

    public final Context h2() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        return contextA;
    }

    public final void h3(final long sessionId, final int action) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.tfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.i3(this.i, sessionId, action);
            }
        });
    }

    public final void i1() {
        this.disconnectedAutoDismissTimeout.b();
    }

    public final boolean i2() {
        return this.pendingControl != null;
    }

    public final void j1() {
        PendingControl pendingControl = this.pendingControl;
        if (pendingControl == null) {
            return;
        }
        if (pendingControl.getKind() == ControlKind.CANCEL_END_CONFIRMATION || pendingControl.getKind() == ControlKind.END_WITHOUT_SAVE) {
            q1();
            c1(pendingControl.getRealtimeActionToken(), true);
        }
    }

    @NotNull
    public final com.heytap.sports.cast.notification.e j2() {
        return this.surfaceCoordinator.getNotificationHelper();
    }

    public final void j3(String action) {
        Object systemService = h2().getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        boolean zIsKeyguardLocked = keyguardManager != null ? keyguardManager.isKeyguardLocked() : true;
        SportCastKeyguardSurfaceCommand sportCastKeyguardSurfaceCommandA = j1k.a.a(new SportCastKeyguardSurfaceInput(action, this.surfaceCoordinator.v(SportCastDisplayMode.FLOAT_WINDOW), this.surfaceCoordinator.getLockParkedFromFloat(), j2().M(), this.exerciseActive, J2(), this.uiSuppressedByUser, h1(), this.surfaceCoordinator.w(), zIsKeyguardLocked));
        f2b.c("SportNotifyManager", "keyguard surface: action=" + action + " command=" + sportCastKeyguardSurfaceCommandA + " parked=" + this.surfaceCoordinator.getLockParkedFromFloat() + " keyguardLocked=" + zIsKeyguardLocked);
        int i = d.$EnumSwitchMapping$6[sportCastKeyguardSurfaceCommandA.ordinal()];
        if (i == 1) {
            f2b.c("SportNotifyManager", "keyguard park float -> notification");
            this.surfaceCoordinator.z();
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            f2b.c("SportNotifyManager", "keyguard restore float, realtimeVisible=" + this.realtimePageVisible);
            this.surfaceCoordinator.E(this.realtimePageVisible);
        }
    }

    public final void j4(final boolean foreground) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.egk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.k4(this.i, foreground);
            }
        });
    }

    public final void k1() {
        this.surfaceCoordinator.f();
    }

    @NotNull
    public final CoroutineScope k2() {
        return this.coroutineRuntime;
    }

    public final void k3(final boolean visible, final boolean isChangingConfigurations) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.igk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.m3(this.i, visible, isChangingConfigurations);
            }
        });
    }

    public final a13 l1(CastControlAction action) {
        int i = d.$EnumSwitchMapping$2[action.ordinal()];
        if (i == 1) {
            return a13.b.a;
        }
        if (i == 2) {
            return a13.c.a;
        }
        if (i == 3) {
            return a13.d.a;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final SportCastScreenPowerObserver l2() {
        return (SportCastScreenPowerObserver) this.screenPowerObserver.getValue();
    }

    public final void l4(final boolean foreground) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.dgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.m4(this.i, foreground);
            }
        });
    }

    public final p m2() {
        return (p) this.sessionCoordinator.getValue();
    }

    public final r n2() {
        return (r) this.sessionStore.getValue();
    }

    public final void n3(SportSessionEnvelope<Map<Integer, Integer>> envelope) {
        o oVar = o.a;
        if (!oVar.b(envelope.getSessionId(), m2().c(), m2().f())) {
            f2b.o("SportNotifyManager", "[1.7] drop sample outside active generation: frameSessionId=" + envelope.getSessionId() + ", active=" + m2().c() + ", terminal=" + m2().f());
            return;
        }
        Map<Integer, Integer> mapA = envelope.a();
        Integer num = mapA.get(4);
        int iIntValue = num != null ? num.intValue() : -1;
        if (!oVar.a(iIntValue, m2().c(), m2().f())) {
            f2b.o("SportNotifyManager", "[1.7] drop lifecycle sample without live authoritative generation: status=" + INSTANCE.b(iIntValue) + ", token=" + m2().c() + ", terminal=" + m2().f());
            return;
        }
        boolean z = this.uiSuppressedByUser;
        if (z) {
            if (!oVar.c(z, iIntValue)) {
                f2b.c("SportNotifyManager", "onSampleData: UI suppressed by user, skip non-terminal sample");
                return;
            } else {
                f2b.o("SportNotifyManager", "[1.7] consume ENDED while UI suppressed and persist terminal tombstone");
                c2();
                return;
            }
        }
        i1();
        B2(iIntValue);
        if (this.exerciseActive) {
            SportSessionStartSnapshot sportSessionStartSnapshotD = m2().getStaticSnapshot();
            WatchSportDisplayData watchSportDisplayDataA = xok.a.a(WatchSportDisplayData.b(t5k.a.a(mapA, this.isPaused, sportSessionStartSnapshotD != null ? Integer.valueOf(sportSessionStartSnapshotD.getSportType()) : null), null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, this.isWatchConnected, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32759, null), sportSessionStartSnapshotD);
            a66.f(a66.a, mapA, watchSportDisplayDataA.getSportMode(), 0L, 4, null);
            this.currentTrackSportMode = watchSportDisplayDataA.getSportMode();
            this.lastDisplayData = watchSportDisplayDataA;
            f2b.c("SportNotifyManager", "[1.7] onSampleData: watchStatus=" + INSTANCE.b(iIntValue) + ", localIsPaused=" + this.isPaused + ", mode=" + this.surfaceCoordinator.x() + ", duration=" + watchSportDisplayDataA.getDuration() + ", sportMode=" + watchSportDisplayDataA.getSportMode() + ", rawPace=" + mapA.get(37) + ", pace=" + watchSportDisplayDataA.getPace());
            if (X1(watchSportDisplayDataA)) {
                M1(watchSportDisplayDataA, "v1_sample");
                return;
            }
            w1k.j(w1k.a, watchSportDisplayDataA, false, 2, null);
            if (this.launchConsentState.getPromptVisible() || G2()) {
                this.launchConsentState = SportCastLaunchConsentState.b(this.launchConsentState, false, false, false, watchSportDisplayDataA, null, 23, null);
            }
        }
    }

    public final void n4(final boolean isCourseFatBurn) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.lgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.o4(this.i, isCourseFatBurn);
            }
        });
    }

    public final void o2(@NotNull final String action, @NotNull final Bundle extras) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ahk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.q2(this.i, action, extras);
            }
        });
    }

    public final boolean o3(SportSessionStartSnapshot snapshot, boolean fromReverseStart, boolean resumeLocalDisplay, boolean allowTerminalIdReuse) {
        boolean z;
        if (this.reconnectSuppressedSessionIds.contains(Long.valueOf(snapshot.getSessionId()))) {
            if (!resumeLocalDisplay || snapshot.getSessionId() != this.castOffBeforeRestoreSessionId) {
                f2b.o("SportNotifyManager", "[1.10] skip session start for reconnect-suppressed session=" + snapshot.getSessionId());
                return false;
            }
            this.reconnectSuppressedSessionIds.remove(Long.valueOf(snapshot.getSessionId()));
            this.castOffBeforeRestoreSessionId = 0L;
        }
        CastSessionToken castSessionTokenC = m2().c();
        long sessionId = castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L;
        long jA3 = a3();
        if (!fromReverseStart && !resumeLocalDisplay && !allowTerminalIdReuse && x4(sessionId, jA3)) {
            if (jA3 > 0) {
                w1(jA3, "session_start");
            }
            this.coldRestoreAbandonedForPhoneSport = true;
            this.reconnectSuppressedSessionIds.add(Long.valueOf(snapshot.getSessionId()));
            f2b.o("SportNotifyManager", "[1.10] skip cold restore, phone sport started before restore: persisted=" + jA3 + ", watch=" + snapshot.getSessionId());
            return false;
        }
        if (!fromReverseStart) {
            n nVar = n.a;
            CastSessionToken castSessionTokenC2 = m2().c();
            long sessionId2 = castSessionTokenC2 != null ? castSessionTokenC2.getSessionId() : 0L;
            long sessionId3 = snapshot.getSessionId();
            Long lValueOf = Long.valueOf(n2().l());
            if (lValueOf.longValue() <= 0 || n2().e()) {
                lValueOf = null;
            }
            if (nVar.d(sessionId2, sessionId3, lValueOf != null ? lValueOf.longValue() : 0L)) {
                f2b.o("SportNotifyManager", "[1.10] suppress different session before reconnect query: persisted=" + n2().l() + ", watch=" + snapshot.getSessionId());
                this.reconnectSuppressedSessionIds.add(Long.valueOf(snapshot.getSessionId()));
                b2();
                return false;
            }
        }
        SportCastSessionStartResult sportCastSessionStartResultL = fromReverseStart ? m2().l(snapshot) : allowTerminalIdReuse ? m2().h(snapshot, resumeLocalDisplay) : resumeLocalDisplay ? m2().j(snapshot) : m2().m(snapshot);
        CastSessionToken castSessionTokenC3 = m2().c();
        if (sportCastSessionStartResultL.a().contains(q.h.a)) {
            f2b.o("SportNotifyManager", "[V1] ignore session snapshot with invalid session_id=" + snapshot.getSessionId());
            return false;
        }
        if (sportCastSessionStartResultL.a().contains(q.i.a)) {
            f2b.o("SportNotifyManager", "[1.3] skip register and UI for locally stopped session: token=" + castSessionTokenC3);
            return false;
        }
        if (sportCastSessionStartResultL.a().contains(q.j.a)) {
            f2b.o("SportNotifyManager", "[V1] ignore duplicate snapshot for terminal generation: token=" + castSessionTokenC3);
            return false;
        }
        if (!w.a.b(this.uiSuppressedByUser, sportCastSessionStartResultL)) {
            f2b.o("SportNotifyManager", "[1.3] skip session while UI suppressed for current generation: token=" + castSessionTokenC3);
            return false;
        }
        for (q qVar : sportCastSessionStartResultL.a()) {
            if (qVar instanceof q.NewGeneration) {
                C3(((q.NewGeneration) qVar).getToken());
            } else if (qVar instanceof q.ResumeLocalDisplay) {
                this.uiSuppressedByUser = false;
                this.ignoreRecordImportForLocalStop = false;
                this.realTimeActivityLaunchedForSession = false;
                q.ResumeLocalDisplay resumeLocalDisplay2 = (q.ResumeLocalDisplay) qVar;
                z.a(resumeLocalDisplay2.getToken(), new SportNotifyManager$onSessionStartNotify$2$1(n2()), new SportNotifyManager$onSessionStartNotify$2$2(this.surfaceCoordinator));
                this.surfaceCoordinator.j();
                this.surfaceCoordinator.F(resumeLocalDisplay2.getToken().getSessionId(), G2(), h1());
                R3(resumeLocalDisplay2.getToken());
                f2b.o("SportNotifyManager", "[1.6] resume local display for explicit cast ON: token=" + resumeLocalDisplay2.getToken());
            } else if (Intrinsics.areEqual(qVar, q.d.a)) {
                this.watchBridge.N0();
                f2b.o("SportNotifyManager", "[1.3] register for active session: token=" + castSessionTokenC3);
            } else if (qVar instanceof q.PendingRegister) {
                f2b.o("SportNotifyManager", "[V1] pending register until consent: token=" + ((q.PendingRegister) qVar).getToken());
            } else if (!Intrinsics.areEqual(qVar, q.h.a) && !Intrinsics.areEqual(qVar, q.i.a) && !Intrinsics.areEqual(qVar, q.j.a)) {
                if (qVar instanceof q.ResetTrack) {
                    P3("v1_session_start", ((q.ResetTrack) qVar).getToken());
                } else if (!(qVar instanceof q.RequestStartCountdown)) {
                    if (!(qVar instanceof q.ApplyStaticSnapshot)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.currentTrackSportMode = ((q.ApplyStaticSnapshot) qVar).getSnapshot().getSportType();
                } else if (this.pendingColdSameSessionRestore) {
                    f2b.o("SportNotifyManager", "[V1] skip start countdown for cold restore: session=" + ((q.RequestStartCountdown) qVar).getToken());
                } else {
                    f2b.o("SportNotifyManager", "[V1] request start countdown: uiToken=" + w1k.a.g() + ", session=" + ((q.RequestStartCountdown) qVar).getToken());
                }
            }
        }
        List<q> listA = sportCastSessionStartResultL.a();
        if ((listA instanceof Collection) && listA.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                if (((q) it.next()) instanceof q.PendingRegister) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z) {
            E3(this, snapshot, null, 2, null);
        }
        if (this.pendingColdSameSessionRestore) {
            this.pendingColdSameSessionRestore = false;
            this.surfaceCoordinator.r();
            if (b0k.a.a(Q3())) {
                P2("cold_restore_foreground", false);
            }
        }
        Function1<? super SportSessionStartSnapshot, Boolean> function1 = this.reverseStartSessionConsumer;
        if ((function1 == null || !function1.invoke(snapshot).booleanValue()) && !z) {
            W2(snapshot);
        }
        if (snapshot.getSessionOwner() != CastEndpoint.NONE) {
            this.castRouter.e(new RecordingStateSnapshot(true, snapshot.getSessionOwner(), snapshot.getSportType(), snapshot.getSessionId(), false, 16, null));
        }
        WatchSportDisplayData data = this.lastDisplayData;
        if (data == null) {
            data = w1k.a.f().getValue().getData();
        }
        WatchSportDisplayData watchSportDisplayDataA = xok.a.a(data, snapshot);
        this.lastDisplayData = watchSportDisplayDataA;
        M1(watchSportDisplayDataA, "v1_session_start");
        n2().j(snapshot.getSessionId(), snapshot.getSportType(), snapshot.getSessionSource());
        f2b.o("SportNotifyManager", "[V1] onSessionStartNotify: sessionId=" + snapshot.getSessionId() + ", owner=" + snapshot.getSessionSource() + ", endpoint=" + snapshot.getSessionOwner() + ", messageTs=" + snapshot.getMessageTimestampMs() + ", token=" + castSessionTokenC3);
        return true;
    }

    public final void p1(String reason) {
        H0(this.aodTransportCoordinator.b());
        f2b.o("SportNotifyManager", "[ScreenPower] clear temporary transport state: reason=" + reason);
    }

    public final void p4(@NotNull final PendingIntent pendingIntent) {
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ogk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.q4(this.i, pendingIntent);
            }
        });
    }

    public final PendingControl q1() {
        PendingControl pendingControl = this.pendingControl;
        this.pendingControl = null;
        Job job = this.controlJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.controlJob = null;
        return pendingControl;
    }

    public final void q3(SportSessionStartSnapshot snapshot) {
        CastSessionToken castSessionTokenC = m2().c();
        CastSessionToken castSessionTokenG = this.recordSessionGate.g(E1(snapshot), castSessionTokenC);
        if (castSessionTokenG == null || !Intrinsics.areEqual(castSessionTokenG, castSessionTokenC)) {
            f2b.o("SportNotifyManager", "[1.9] onSportEndReport ignored: transfer does not match active generation, sessionId=" + snapshot.getSessionId() + ", transfer=" + castSessionTokenG + ", active=" + castSessionTokenC);
            return;
        }
        this.recordSessionGate.c(castSessionTokenG);
        if (this.suppressEndWaitingAfterInvalid) {
            f2b.o("SportNotifyManager", "[1.9] onSportEndReport ignored: invalid result pending dismiss");
            return;
        }
        if (this.terminalLatched) {
            f2b.o("SportNotifyManager", "[1.9] onSportEndReport ignored: current generation already terminal");
            return;
        }
        if (this.uiSuppressedByUser) {
            f2b.o("SportNotifyManager", "[1.9] onSportEndReport: UI suppressed by user, skip end-state notification");
            c2();
        } else {
            if (!this.recordCoordinator.s()) {
                f2b.o("SportNotifyManager", "[1.9] onSportEndReport: watch-initiated end, enter waiting state");
                Z1(this, false, 1, null);
                return;
            }
            f2b.o("SportNotifyManager", "[1.9] onSportEndReport ignored: already in endState=" + this.recordCoordinator.getEndState());
        }
    }

    public final void r1() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.cgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.s1(this.i);
            }
        });
    }

    public final void r2(g event) throws PendingIntent.CanceledException {
        if (event instanceof g.SwitchToFloat) {
            E2(((g.SwitchToFloat) event).getSource());
            return;
        }
        if (Intrinsics.areEqual(event, g.p.a)) {
            if (this.courseProjectionReturnIntent != null) {
                j4(false);
            }
            F4();
            return;
        }
        if (event instanceof g.SwitchToRealTime) {
            H4(((g.SwitchToRealTime) event).getSource());
            return;
        }
        if (event instanceof g.PauseResume) {
            g.PauseResume pauseResume = (g.PauseResume) event;
            u2(pauseResume.getSource(), pauseResume.getRealtimeActionToken(), pauseResume.getRequestedAction());
            return;
        }
        if (event instanceof g.Stop) {
            C2(((g.Stop) event).getRealtimeActionToken());
            return;
        }
        if (event instanceof g.CancelEndConfirmation) {
            g.CancelEndConfirmation cancelEndConfirmation = (g.CancelEndConfirmation) event;
            t2(ControlKind.CANCEL_END_CONFIRMATION, cancelEndConfirmation.getRealtimeActionToken(), cancelEndConfirmation.getSessionId());
            return;
        }
        if (event instanceof g.EndWithoutSave) {
            g.EndWithoutSave endWithoutSave = (g.EndWithoutSave) event;
            t2(ControlKind.END_WITHOUT_SAVE, endWithoutSave.getRealtimeActionToken(), endWithoutSave.getSessionId());
            return;
        }
        if (event instanceof g.PreEndCalibration) {
            v2(((g.PreEndCalibration) event).getRealtimeActionToken());
            return;
        }
        if (event instanceof g.StopWithCalibration) {
            D2((g.StopWithCalibration) event);
            return;
        }
        if (Intrinsics.areEqual(event, g.m.a)) {
            f2b.o("SportNotifyManager", "[V1] ACTION_STOP_LOCAL_DISPLAY: unregister current local display");
            B4(this, false, 1, null);
            return;
        }
        if (Intrinsics.areEqual(event, g.k.a)) {
            A2();
            return;
        }
        if (event instanceof g.RecordReadyClicked) {
            x2((g.RecordReadyClicked) event);
            return;
        }
        if (Intrinsics.areEqual(event, g.C0476g.a)) {
            if (this.surfaceCoordinator.K()) {
                f2b.o("SportNotifyManager", "ignore ACTION_NOTIFICATION_DISMISSED after surface-switch cancel");
                return;
            }
            f2b.o("SportNotifyManager", "received ACTION_NOTIFICATION_DISMISSED: suppress sport notification only (keep realtime page / float / session)");
            this.surfaceCoordinator.P();
            this.recordCoordinator.D();
            return;
        }
        if (Intrinsics.areEqual(event, g.d.a)) {
            f2b.o("SportNotifyManager", "received ACTION_CAST_CONSENT_VIEW");
            pqc.a().a("pageid", "cast.Authorization").a("moduleid", 1).a("position1", 2).b();
            N0(this, false, 1, null);
            return;
        }
        if (Intrinsics.areEqual(event, g.b.a)) {
            f2b.o("SportNotifyManager", "received ACTION_CAST_CONSENT_CLOSE");
            L0();
            pqc.a().a("pageid", "cast.Authorization").a("moduleid", 1).a("position1", 1).b();
            return;
        }
        if (Intrinsics.areEqual(event, g.c.a)) {
            f2b.o("SportNotifyManager", "received ACTION_CAST_CONSENT_DISMISSED");
            L0();
            pqc.a().a("pageid", "cast.Authorization").a("moduleid", 1).a("position1", 1).b();
            return;
        }
        if (!(event instanceof g.MainAppForegroundChanged)) {
            if (!Intrinsics.areEqual(event, g.r.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.recordCoordinator.C();
            return;
        }
        g.MainAppForegroundChanged mainAppForegroundChanged = (g.MainAppForegroundChanged) event;
        f2b.o("SportNotifyManager", "received main app foreground=" + mainAppForegroundChanged.getForeground());
        this.mainAppInForeground = mainAppForegroundChanged.getForeground();
        this.surfaceCoordinator.y(mainAppForegroundChanged.getForeground());
        if (!mainAppForegroundChanged.getForeground()) {
            Z2("main_app_background");
        } else {
            O2();
            A3();
        }
    }

    public final void r3(SportSessionStartSnapshot snapshot) {
        CastSessionToken castSessionTokenC = m2().c();
        CastSessionToken castSessionTokenG = this.recordSessionGate.g(E1(snapshot), castSessionTokenC);
        SportCastRecordImportDecision sportCastRecordImportDecisionF = this.recordSessionGate.f(castSessionTokenC, castSessionTokenG, this.suppressEndWaitingAfterInvalid);
        if (sportCastRecordImportDecisionF != SportCastRecordImportDecision.ACCEPT) {
            f2b.o("SportNotifyManager", "[1.9] reject no-record completion: decision=" + sportCastRecordImportDecisionF + ", active=" + castSessionTokenC + ", transfer=" + castSessionTokenG + ", sessionId=" + snapshot.getSessionId());
            return;
        }
        CastSessionToken castSessionTokenV2 = V2();
        this.terminalLatched = true;
        this.exerciseActive = false;
        this.isPaused = false;
        this.lastSportStatus = 2;
        this.recordCoordinator.v();
        b3(false);
        H1();
        f2b.o("SportNotifyManager", "[1.9] no-record completion accepted, terminal=" + castSessionTokenV2);
    }

    public final void r4(@NotNull final CourseProjectionSurfaceMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.nhk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.s4(this.i, mode);
            }
        });
    }

    public final void s2() {
        SportNotifyManager sportNotifyManager;
        SportCastConnectionResult c0kVarC = this.connectionReducer.c(new SportCastConnectionState(this.exerciseActive, this.isWatchConnected, this.lastDisplayData));
        for (i iVar : c0kVarC.a()) {
            if (Intrinsics.areEqual(iVar, i.e.a)) {
                this.K4();
                sportNotifyManager = this;
            } else if (Intrinsics.areEqual(iVar, i.c.a)) {
                this.uiSuppressedByUser = true;
                sportNotifyManager = this;
                M3(sportNotifyManager, false, false, false, false, 14, null);
            } else {
                sportNotifyManager = this;
                if (Intrinsics.areEqual(iVar, i.a.a)) {
                    sportNotifyManager.S2();
                } else if (!(iVar instanceof i.DispatchDisconnectedData) && !Intrinsics.areEqual(iVar, i.d.a)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            this = sportNotifyManager;
        }
        SportNotifyManager sportNotifyManager2 = this;
        sportNotifyManager2.exerciseActive = c0kVarC.getState().getExerciseActive();
        sportNotifyManager2.isWatchConnected = c0kVarC.getState().getIsWatchConnected();
        sportNotifyManager2.lastDisplayData = c0kVarC.getState().getLastDisplayData();
    }

    public final void s3(StatsRecordAssembleError error) {
        if (!this.ignoreRecordImportForLocalStop) {
            this.recordCoordinator.w(error);
            return;
        }
        f2b.o("SportNotifyManager", "[1.9] ignore sport record failure after local display stop: error=" + error);
    }

    public final void t1() {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.lhk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.u1(this.i);
            }
        });
    }

    public final void t2(ControlKind kind, Long realtimeActionToken, Long requestedSessionId) {
        EndConfirmDecision endConfirmDecision;
        int i = d.$EnumSwitchMapping$1[kind.ordinal()];
        if (i == 4) {
            endConfirmDecision = EndConfirmDecision.CONTINUE;
        } else if (i != 5) {
            return;
        } else {
            endConfirmDecision = EndConfirmDecision.END_WITHOUT_SAVE;
        }
        CastSessionToken castSessionTokenC = m2().c();
        Long lValueOf = castSessionTokenC != null ? Long.valueOf(castSessionTokenC.getSessionId()) : null;
        if (lValueOf == null || lValueOf.longValue() == 0 || requestedSessionId == null || !Intrinsics.areEqual(requestedSessionId, lValueOf)) {
            f2b.o("SportNotifyManager", "[V1] end confirmation ignored: requestedSession=" + requestedSessionId + ", activeSession=" + lValueOf);
            c1(realtimeActionToken, false);
            V0(endConfirmDecision, false, requestedSessionId);
            return;
        }
        if (this.isWatchConnected && !i2()) {
            PendingControl pendingControlK3 = K3(new PendingControl(kind, null, null, null, realtimeActionToken, null, lValueOf, 46, null));
            if (pendingControlK3 == null) {
                return;
            }
            z03 z03VarB = this.castRouter.b(a13.d.a);
            if (z03VarB instanceof z03.Send) {
                return;
            }
            G3(pendingControlK3, "CastRouter decision=" + z03VarB);
            return;
        }
        f2b.o("SportNotifyManager", "[V1] end confirmation ignored: decision=" + endConfirmDecision + ", connected=" + this.isWatchConnected + ", controlInFlight=" + i2());
        c1(realtimeActionToken, false);
        V0(endConfirmDecision, false, lValueOf);
    }

    public final void t3(AssembledSportRecord record, String deviceMac, SportSessionStartSnapshot snapshot) {
        if (this.ignoreRecordImportForLocalStop) {
            f2b.o("SportNotifyManager", "[1.9] ignore sport record file after local display stop: file=" + record.getFile().getName());
            record.getFile().delete();
            return;
        }
        CastSessionToken castSessionTokenG = this.recordSessionGate.g(E1(snapshot), m2().c());
        SportCastRecordImportDecision sportCastRecordImportDecisionE = this.recordSessionGate.e(m2().c(), castSessionTokenG, this.suppressEndWaitingAfterInvalid);
        if (sportCastRecordImportDecisionE == SportCastRecordImportDecision.ACCEPT) {
            if (x84.a.b(this.courseProjectionReturnIntent != null)) {
                this.recordCoordinator.x(record, deviceMac);
                return;
            } else {
                B3(record);
                return;
            }
        }
        f2b.o("SportNotifyManager", "[1.9] reject sport record file: decision=" + sportCastRecordImportDecisionE + ", active=" + m2().c() + ", transfer=" + castSessionTokenG + ", sessionId=" + snapshot.getSessionId() + ", file=" + record.getFile().getName());
        record.getFile().delete();
    }

    public final void t4(final int left, final int top, final int right, final int bottom) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.kgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.u4(this.i, left, top, right, bottom);
            }
        });
    }

    public final void u2(String source, Long realtimeActionToken, String requestedAction) {
        if (!this.isWatchConnected) {
            f2b.o("SportNotifyManager", "[V1] ACTION_PAUSE_RESUME ignored: watch disconnected");
            c1(realtimeActionToken, false);
            return;
        }
        if (i2()) {
            f2b.o("SportNotifyManager", "[V1] ACTION_PAUSE_RESUME ignored: control in flight, isPaused=" + this.isPaused + ", mode=" + this.surfaceCoordinator.x());
            c1(realtimeActionToken, false);
            return;
        }
        String str = source == null ? "unknown" : source;
        com.heytap.sports.cast.manager.d dVarA = com.heytap.sports.cast.manager.e.a(requestedAction, this.isPaused);
        if (dVarA instanceof d.Send) {
            d.Send send = (d.Send) dVarA;
            f2b.o("SportNotifyManager", "[V1] ACTION_PAUSE_RESUME: source=" + str + ", requested=" + requestedAction + ", localIsPaused=" + this.isPaused + ", willSend=" + send.getAction() + ", mode=" + this.surfaceCoordinator.x());
            f4(this, send.getAction(), realtimeActionToken, null, 4, null);
        } else {
            if (!(dVarA instanceof d.AlreadyApplied)) {
                if (!Intrinsics.areEqual(dVarA, d.b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                f2b.v("SportNotifyManager", "[V1] ACTION_PAUSE_RESUME rejected: invalid requested=" + requestedAction + ", source=" + str);
                c1(realtimeActionToken, false);
                return;
            }
            f2b.o("SportNotifyManager", "[V1] ACTION_PAUSE_RESUME already applied: source=" + str + ", requested=" + requestedAction + ", localIsPaused=" + this.isPaused);
            U0(((d.AlreadyApplied) dVarA).getIsPaused());
            c1(realtimeActionToken, true);
        }
        if (Intrinsics.areEqual(source, "notification")) {
            pqc.a().a("pageid", "cast.SportNotificationHelper").a("moduleid", 1).b();
        }
    }

    public final void u3() {
        f2b.o("SportNotifyManager", "[1.5] onSportResInvalidFromWatch: resCode=100002, broadcast show invalid dialog");
        SportCastSyncResult m3kVarE = this.stateSynchronizer.e(D1());
        S0(this, m3kVarE.getState(), false, 2, null);
        if (m3kVarE.a().contains(v.e.a)) {
            Intent intent = new Intent("com.heytap.sports.ACTION_SPORT_RES_INVALID_SHOW").setPackage(h2().getPackageName());
            Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
            h2().sendBroadcast(intent);
        }
    }

    public final void v1() {
        boolean z = this.recordCoordinator.getEndState() == SportCastEndState.RECORD_READY;
        this.recordCoordinator.l();
        if (z) {
            this.surfaceCoordinator.g();
            f2b.o("SportNotifyManager", "clearEndState: cancel stale promoted view-record(10090)");
        }
    }

    public final void v2(Long realtimeActionToken) {
        if (!this.isWatchConnected) {
            f2b.o("SportNotifyManager", "[V1] ACTION_PRE_END_CALIBRATION ignored: watch disconnected");
            b1(false, realtimeActionToken);
            return;
        }
        if (i2()) {
            f2b.o("SportNotifyManager", "[V1] ACTION_PRE_END_CALIBRATION ignored: control in flight, endState=" + this.recordCoordinator.getEndState());
            b1(false, realtimeActionToken);
            return;
        }
        f2b.o("SportNotifyManager", "[V1] ACTION_PRE_END_CALIBRATION: send PRE_END, mode=" + this.surfaceCoordinator.x());
        d4(realtimeActionToken);
    }

    public final void v3(SportSessionEnvelope<CastTrackBatch> envelope) {
        if (!o.a.b(envelope.getSessionId(), m2().c(), m2().f())) {
            f2b.o("SportNotifyManager", "[1.7/1.8] drop track outside active generation: frameSessionId=" + envelope.getSessionId() + ", active=" + m2().c() + ", terminal=" + m2().f());
            return;
        }
        CastTrackBatch castTrackBatchA = envelope.a();
        if (!orn.a.b(this.currentTrackSportMode, !castTrackBatchA.a().isEmpty())) {
            f2b.c("SportNotifyManager", "[track] onTrackBatch ignored: sportMode=" + this.currentTrackSportMode + ", points=" + castTrackBatchA.a().size());
            return;
        }
        TrackMergeResult trackMergeResultB = this.trackPointMerger.b(castTrackBatchA);
        f2b.c("SportNotifyManager", "[track] onTrackBatch: incoming=" + castTrackBatchA.a().size() + ", inserted=" + trackMergeResultB.b().size() + ", duplicate=" + trackMergeResultB.getDuplicateCount() + ", gaps=" + trackMergeResultB.e().size());
        Integer numK = w1k.a.k(trackMergeResultB.c(), trackMergeResultB.getRequiresFullRedraw());
        if (numK != null) {
            f2b.o("SportNotifyManager", "[track] request camera fit after gap patch: token=" + numK);
        }
    }

    public final void v4(@Nullable final Function1<? super SportSessionStartSnapshot, Boolean> consumer) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.rgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.w4(this.i, consumer);
            }
        });
    }

    public final void w1(long sessionId, String reason) {
        this.reconnectSuppressedSessionIds.add(Long.valueOf(sessionId));
        n2().b(Long.valueOf(sessionId));
        f2b.o("SportNotifyManager", "[1.10] clear persisted cast session=" + sessionId + " before restore, reason=" + reason);
    }

    public final void w2(SportSessionStartSnapshot snapshot) {
        long j;
        SportSessionSource source;
        CastSessionToken castSessionTokenC = m2().c();
        long sessionId = castSessionTokenC != null ? castSessionTokenC.getSessionId() : 0L;
        long jA3 = a3();
        if (x4(sessionId, jA3)) {
            if (jA3 > 0) {
                w1(jA3, "reconnect_query");
            }
            this.coldRestoreAbandonedForPhoneSport = true;
            j = 0;
        } else {
            j = jA3;
        }
        long sessionId2 = snapshot != null ? snapshot.getSessionId() : 0L;
        f2b.o("SportNotifyManager", "[1.10] reconnect snapshot: memory=" + sessionId + ", persisted=" + j + ", watch=" + sessionId2);
        n.a aVarA = n.a.a(sessionId, sessionId2, j);
        if (Intrinsics.areEqual(aVarA, n.a.c.a)) {
            f2b.o("SportNotifyManager", "[1.10] reconnect: no local active, watch idle");
        } else if (aVarA instanceof n.a.SuppressNewOnly) {
            n.a.SuppressNewOnly suppressNewOnly = (n.a.SuppressNewOnly) aVarA;
            this.reconnectSuppressedSessionIds.add(Long.valueOf(suppressNewOnly.getSessionId()));
            f2b.o("SportNotifyManager", "[1.10] reconnect: no local active, suppress watch session=" + suppressNewOnly.getSessionId());
        } else if (aVarA instanceof n.a.ResumeSameSession) {
            if (snapshot != null && snapshot.getSportType() > 0 && snapshot.getSessionSource() != SportSessionSource.UNKNOWN) {
                f2b.o("SportNotifyManager", "[1.10] reconnect: same session resume with sport, sessionId=" + ((n.a.ResumeSameSession) aVarA).getSessionId());
                p3(this, snapshot, false, false, false, 14, null);
            } else if (snapshot != null) {
                this.watchBridge.i0(snapshot.getSessionId());
                SportCastPersistedSportIdentity sportCastPersistedSportIdentityK = n2().k(snapshot.getSessionId());
                int sportType = sportCastPersistedSportIdentityK != null ? sportCastPersistedSportIdentityK.getSportType() : 0;
                if (sportCastPersistedSportIdentityK == null || (source = sportCastPersistedSportIdentityK.getSource()) == null) {
                    source = SportSessionSource.UNKNOWN;
                }
                SportSessionStartSnapshot sportSessionStartSnapshotA = y1k.a(snapshot, sportType, source);
                f2b.o("SportNotifyManager", "[1.10] reconnect: same session resume without sport, sessionId=" + sportSessionStartSnapshotA.getSessionId() + ", sportType=" + sportSessionStartSnapshotA.getSportType() + ", source=" + sportSessionStartSnapshotA.getSessionSource());
                p3(this, sportSessionStartSnapshotA, false, false, false, 14, null);
            } else {
                f2b.o("SportNotifyManager", "[1.10] reconnect: same session resume without snapshot, sessionId=" + ((n.a.ResumeSameSession) aVarA).getSessionId());
            }
        } else if (Intrinsics.areEqual(aVarA, n.a.b.a)) {
            b2();
        } else {
            if (!(aVarA instanceof n.a.FinalizeStaleAndSuppressNew)) {
                throw new NoWhenBranchMatchedException();
            }
            b2();
            n.a.FinalizeStaleAndSuppressNew finalizeStaleAndSuppressNew = (n.a.FinalizeStaleAndSuppressNew) aVarA;
            this.reconnectSuppressedSessionIds.add(Long.valueOf(finalizeStaleAndSuppressNew.getSessionId()));
            f2b.o("SportNotifyManager", "[1.10] reconnect: stale finalized, suppress new session=" + finalizeStaleAndSuppressNew.getSessionId());
        }
        if (sessionId > 0 || !this.coldRestoreAbandonedForPhoneSport) {
            return;
        }
        this.coldRestoreAbandonedForPhoneSport = false;
    }

    public final void w3(com.heytap.sports.cast.watch.protocol.b event) {
        if (event instanceof b.SampleData) {
            n3(((b.SampleData) event).a());
            return;
        }
        if (event instanceof b.TrackBatch) {
            v3(((b.TrackBatch) event).a());
            return;
        }
        if (event instanceof b.DataSyncStatus) {
            b.DataSyncStatus c0486b = (b.DataSyncStatus) event;
            H0(this.aodTransportCoordinator.d(c0486b.getSessionId(), c0486b.getStatus() == ScreenMirrorSportProto.ScreenMirrorSyncStatus.SCREEN_MIRROR_SYNC_STATUS_COMPLETE, c0486b.getAckSent()));
            return;
        }
        if (event instanceof b.DataRegistrationSent) {
            H0(this.aodTransportCoordinator.g(((b.DataRegistrationSent) event).getSessionId()));
            return;
        }
        if (event instanceof b.StatusNotify) {
            x3(((b.StatusNotify) event).getNotify());
            return;
        }
        if (event instanceof b.SportEndReport) {
            q3(((b.SportEndReport) event).getSnapshot());
            return;
        }
        if (event instanceof b.NoRecordCompleted) {
            r3(((b.NoRecordCompleted) event).getSnapshot());
            return;
        }
        if (event instanceof b.RecordFileReady) {
            b.RecordFileReady hVar = (b.RecordFileReady) event;
            t3(hVar.getRecord(), hVar.getDeviceMac(), hVar.getSnapshot());
            return;
        }
        if (event instanceof b.RecordFileFailed) {
            s3(((b.RecordFileFailed) event).getError());
            return;
        }
        if (event instanceof b.DeviceConnectionChanged) {
            c3(((b.DeviceConnectionChanged) event).getConnected());
        } else if (event instanceof b.ReconnectSessionSnapshot) {
            w2(((b.ReconnectSessionSnapshot) event).getSnapshot());
        } else {
            if (!(event instanceof b.ExternalTerminalSignal)) {
                throw new NoWhenBranchMatchedException();
            }
            e3(((b.ExternalTerminalSignal) event).getSessionId());
        }
    }

    public final void x1(final int token) {
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.ehk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.y1(this.i, token);
            }
        });
    }

    public final void x2(g.RecordReadyClicked event) {
        this.recordCoordinator.B(event.getRecordId());
    }

    public final void x3(WatchSportStatusNotify notify) {
        f2b.o("SportNotifyManager", "[1.6] onWatchStatusNotify: sessionId=" + notify.getSession().getSessionId() + ", lifecycle=" + notify.getLifecycleState() + ", castState=" + notify.getCastState() + ", source=" + notify.getSession().getSessionSource() + ", sportType=" + notify.getSession().getSportType() + ", exerciseActive=" + this.exerciseActive + ", uiSuppressed=" + this.uiSuppressedByUser + ", active=" + m2().c());
        EndConfirmDecision endConfirmDecisionB = notify.getEndConfirmDecision();
        int i = 1;
        if (endConfirmDecisionB != null) {
            if (m2().e(notify.getSession().getSessionId())) {
                j1();
                V0(endConfirmDecisionB, true, Long.valueOf(notify.getSession().getSessionId()));
                if (endConfirmDecisionB == EndConfirmDecision.END_WITHOUT_SAVE) {
                    b3(false);
                    a2("command6");
                    return;
                }
                return;
            }
            f2b.o("SportNotifyManager", "[1.6] ignore stale end decision: sessionId=" + notify.getSession().getSessionId() + ", active=" + m2().c());
            return;
        }
        EndRejection nx6VarC = notify.getEndRejection();
        if (nx6VarC != null) {
            if (m2().e(notify.getSession().getSessionId())) {
                W0(nx6VarC, Long.valueOf(notify.getSession().getSessionId()));
                return;
            }
            f2b.o("SportNotifyManager", "[1.6] ignore stale end rejection: sessionId=" + notify.getSession().getSessionId() + ", active=" + m2().c());
            return;
        }
        if (notify.getLifecycleState() == WatchSportLifecycleState.STOPPING) {
            if (!m2().e(notify.getSession().getSessionId())) {
                f2b.o("SportNotifyManager", "[1.6] watch STOPPING ignored for invalid/stale session: sessionId=" + notify.getSession().getSessionId() + ", active=" + m2().c());
                return;
            }
            if (x84.a.c()) {
                b3(false);
            } else {
                f2b.o("SportNotifyManager", "[1.6] course STOPPING waits for Command 9 validity");
            }
        }
        w wVar = w.a;
        if (wVar.d(notify.getCastState())) {
            if (m2().e(notify.getSession().getSessionId())) {
                f2b.o("SportNotifyManager", "[1.6] watch cast_state=OFF: exit local projection");
                A4(false);
                return;
            } else {
                if (Z(notify.getSession().getSessionId())) {
                    return;
                }
                f2b.o("SportNotifyManager", "[1.6] watch cast_state=OFF ignored for invalid/stale session: sessionId=" + notify.getSession().getSessionId() + ", active=" + m2().c());
                return;
            }
        }
        if (wVar.e(notify.getLifecycleState(), this.exerciseActive)) {
            if (J2() || this.terminalLatched) {
                f2b.o("SportNotifyManager", "[1.6] status=UNKNOWN ignored: already terminal/end-waiting");
                return;
            }
            if (!m2().e(notify.getSession().getSessionId())) {
                f2b.o("SportNotifyManager", "[1.6] status=UNKNOWN ignored for stale session: sessionId=" + notify.getSession().getSessionId());
                return;
            }
            f2b.o("SportNotifyManager", "[1.6] status=UNKNOWN: watch reports no exercise, finalize local display, sessionId=" + notify.getSession().getSessionId() + ", exerciseActive=" + this.exerciseActive);
            c2();
            return;
        }
        if (wVar.f(notify.getLifecycleState())) {
            if (m2().e(notify.getSession().getSessionId())) {
                f2b.o("SportNotifyManager", "[1.6] watch PRE_STOP: pre-end is effective, notify calibration UI");
                g1();
                return;
            }
            f2b.o("SportNotifyManager", "[1.6] watch PRE_STOP ignored for invalid/stale session: sessionId=" + notify.getSession().getSessionId() + ", active=" + m2().c());
            return;
        }
        if (!wVar.c(notify.getLifecycleState())) {
            f2b.o("SportNotifyManager", "[1.6] status notify ignored: unknown lifecycle");
            return;
        }
        if (!p3(this, notify.getSession(), false, wVar.g(notify.getLifecycleState(), notify.getCastState()), wVar.a(notify.getLifecycleState()), 2, null)) {
            if (this.uiSuppressedByUser) {
                f2b.c("SportNotifyManager", "[1.6] status notify ignored: UI suppressed by user");
                return;
            }
            return;
        }
        switch (d.$EnumSwitchMapping$3[notify.getLifecycleState().ordinal()]) {
            case 1:
                i = 0;
                break;
            case 2:
                break;
            case 3:
                i = 2;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
        B2(i);
        X2(notify);
    }

    public final boolean x4(long activeSessionId, long persistedActiveSessionId) {
        long j;
        long j2;
        boolean z;
        ScreenMirrorSportProto.ExerciseMCUState mcuState;
        if (activeSessionId > 0) {
            return false;
        }
        if (this.coldRestoreAbandonedForPhoneSport) {
            return true;
        }
        n nVar = n.a;
        PhoneSportStatus phoneSportStatus = this.latestPhoneSportStatus;
        if (phoneSportStatus == null || (mcuState = phoneSportStatus.getMcuState()) == null || !K2(mcuState)) {
            j = activeSessionId;
            j2 = persistedActiveSessionId;
            z = false;
        } else {
            j = activeSessionId;
            j2 = persistedActiveSessionId;
            z = true;
        }
        return nVar.c(j, j2, z);
    }

    public final void y2(final long sessionId, @NotNull final String action, @NotNull final Bundle extras) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(extras, "extras");
        final boolean zAreEqual = Intrinsics.areEqual(action, "com.heytap.sports.ACTION_SWITCH_TO_FLOAT");
        this.coroutineRuntime.c(new Function0() { // from class: com.oplus.aiunit.vision.sgk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.z2(this.i, sessionId, action, extras, zAreEqual);
            }
        });
    }

    public final boolean y3(String source) throws PendingIntent.CanceledException {
        PendingIntent pendingIntent = this.courseProjectionReturnIntent;
        if (pendingIntent == null) {
            return false;
        }
        try {
            pendingIntent.send();
            f2b.o("SportNotifyManager", "open course projection page from " + source);
            return true;
        } catch (PendingIntent.CanceledException e2) {
            f2b.g("SportNotifyManager", "open course projection page failed: " + e2.getMessage());
            return false;
        }
    }

    public final void y4() {
        iin.e(h2().getString(R$string.sport_cast_watch_control_failed));
    }

    public final CastControlAction z1(a13 intent) {
        if (Intrinsics.areEqual(intent, a13.b.a)) {
            return CastControlAction.PAUSE;
        }
        if (Intrinsics.areEqual(intent, a13.c.a)) {
            return CastControlAction.RESUME;
        }
        if (Intrinsics.areEqual(intent, a13.d.a)) {
            return CastControlAction.END;
        }
        return null;
    }

    public final void z3(String source) throws PendingIntent.CanceledException {
        PendingIntent pendingIntent = this.courseProjectionReturnIntent;
        if (pendingIntent == null) {
            return;
        }
        try {
            z84.a();
            pendingIntent.send();
            f2b.o("SportNotifyManager", "open course projection page with overlay toast from " + source);
        } catch (PendingIntent.CanceledException e2) {
            f2b.g("SportNotifyManager", "open course projection page with toast failed: " + e2.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportNotifyManager(@NotNull t2k coroutineRuntime) {
        Intrinsics.checkNotNullParameter(coroutineRuntime, "coroutineRuntime");
        this.coroutineRuntime = coroutineRuntime;
        boolean zI2 = I2();
        this.useFluidCloud = zI2;
        e3k e3kVar = new e3k(h2(), zI2, null, null, null, 28, null);
        this.surfaceCoordinator = e3kVar;
        this.lastSportStatus = -1;
        this.isWatchConnected = true;
        this.trackPointMerger = new rqn();
        this.sessionStore = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ohk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.i4(this.i);
            }
        });
        this.sessionCoordinator = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qhk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.h4(this.i);
            }
        });
        this.recordSessionGate = new d2k();
        this.recordCoordinator = new SportCastRecordCoordinator(k2(), new j2k(), new f2k(e3kVar), new e(), null, null, null, 112, null);
        this.connectionReducer = new j();
        this.launchConsentStore = new n1k();
        this.launchConsentState = new SportCastLaunchConsentState(false, false, false, null, 0 == true ? 1 : 0, 31, 0 == true ? 1 : 0);
        this.alwaysAllowDialogLauncher = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ufk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.G0(this.i);
            }
        });
        this.disconnectedAutoDismissTimeout = new SportCastTimeoutJob(k2());
        this.aodDebounceTimeout = new SportCastTimeoutJob(k2());
        this.aodSyncFallbackTimeout = new SportCastTimeoutJob(k2());
        this.reconnectSuppressedSessionIds = new LinkedHashSet();
        this.courseProjectionSurfaceMode = CourseProjectionSurfaceMode.FLOAT;
        this.stateSynchronizer = new t(new Function0() { // from class: com.oplus.aiunit.vision.vfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(SportNotifyManager.z4());
            }
        }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        SportWatchBridge sportWatchBridge = new SportWatchBridge(new Function1() { // from class: com.oplus.aiunit.vision.wfk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.L4(this.i, (com.heytap.sports.cast.watch.protocol.b) obj);
            }
        }, 0 == true ? 1 : 0, k2(), 2, 0 == true ? 1 : 0);
        this.watchBridge = sportWatchBridge;
        this.aodTransportCoordinator = new h();
        this.screenPowerObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportNotifyManager.V3(this.i);
            }
        });
        b13 b13Var = new b13() { // from class: com.oplus.aiunit.vision.yfk
            @Override // com.oplus.aiunit.vision.b13
            public final void a(a13 a13Var) {
                SportNotifyManager.m1(this.a, a13Var);
            }
        };
        this.castIntentSink = b13Var;
        this.castRouter = new c13(CastEndpoint.PHONE, false, new t3p() { // from class: com.oplus.aiunit.vision.zfk
            @Override // com.oplus.aiunit.vision.t3p
            public final RecordingStateSnapshot b() {
                return SportNotifyManager.n1(this.a);
            }
        }, new y03() { // from class: com.oplus.aiunit.vision.agk
            @Override // com.oplus.aiunit.vision.y03
            public final long a() {
                return SportNotifyManager.o1();
            }
        }, b13Var, 0L, 32, null);
        SportCastActionDispatcher sportCastActionDispatcher = new SportCastActionDispatcher(h2(), new Function1() { // from class: com.oplus.aiunit.vision.bgk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportNotifyManager.F0(this.i, (com.heytap.sports.cast.manager.g) obj);
            }
        });
        this.actionDispatcher = sportCastActionDispatcher;
        j2().e0(new Function0() { // from class: com.oplus.aiunit.vision.phk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SportNotifyManager.Y(this.i));
            }
        });
        sportCastActionDispatcher.c();
        sportWatchBridge.t1();
        l2().l();
        f2b.o("SportNotifyManager", "init: useFluidCloud=" + zI2 + ", mode=" + e3kVar.x());
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lcom/heytap/sports/cast/manager/SportNotifyManager$b;", "", "Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;", "kind", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", Constants.EXTRA_INTENT_ACTION, "", "distanceMeters", "floorLayers", "", "realtimeActionToken", "Lkotlin/Function1;", "", "", "courseEndCallback", "sessionId", "<init>", "(Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;Lcom/heytap/sports/cast/watch/routing/CastControlAction;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;", "e", "()Lcom/heytap/sports/cast/manager/SportNotifyManager$ControlKind;", "b", "Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "()Lcom/heytap/sports/cast/watch/routing/CastControlAction;", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Ljava/lang/Long;", "f", "()Ljava/lang/Long;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "g", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.SportNotifyManager$b, reason: from toString */
    public static final /* data */ class PendingControl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ControlKind kind;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final CastControlAction action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer distanceMeters;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer floorLayers;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long realtimeActionToken;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Function1<Boolean, Unit> courseEndCallback;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long sessionId;

        /* JADX WARN: Multi-variable type inference failed */
        public PendingControl(@NotNull ControlKind kind, @Nullable CastControlAction castControlAction, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l, @Nullable Function1<? super Boolean, Unit> function1, @Nullable Long l2) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.action = castControlAction;
            this.distanceMeters = num;
            this.floorLayers = num2;
            this.realtimeActionToken = l;
            this.courseEndCallback = function1;
            this.sessionId = l2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final CastControlAction getAction() {
            return this.action;
        }

        @Nullable
        public final Function1<Boolean, Unit> b() {
            return this.courseEndCallback;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Integer getDistanceMeters() {
            return this.distanceMeters;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final Integer getFloorLayers() {
            return this.floorLayers;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final ControlKind getKind() {
            return this.kind;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingControl)) {
                return false;
            }
            PendingControl pendingControl = (PendingControl) other;
            return this.kind == pendingControl.kind && this.action == pendingControl.action && Intrinsics.areEqual(this.distanceMeters, pendingControl.distanceMeters) && Intrinsics.areEqual(this.floorLayers, pendingControl.floorLayers) && Intrinsics.areEqual(this.realtimeActionToken, pendingControl.realtimeActionToken) && Intrinsics.areEqual(this.courseEndCallback, pendingControl.courseEndCallback) && Intrinsics.areEqual(this.sessionId, pendingControl.sessionId);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final Long getRealtimeActionToken() {
            return this.realtimeActionToken;
        }

        @Nullable
        /* renamed from: g, reason: from getter */
        public final Long getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            int iHashCode = this.kind.hashCode() * 31;
            CastControlAction castControlAction = this.action;
            int iHashCode2 = (iHashCode + (castControlAction == null ? 0 : castControlAction.hashCode())) * 31;
            Integer num = this.distanceMeters;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.floorLayers;
            int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Long l = this.realtimeActionToken;
            int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
            Function1<Boolean, Unit> function1 = this.courseEndCallback;
            int iHashCode6 = (iHashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Long l2 = this.sessionId;
            return iHashCode6 + (l2 != null ? l2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PendingControl(kind=" + this.kind + ", action=" + this.action + ", distanceMeters=" + this.distanceMeters + ", floorLayers=" + this.floorLayers + ", realtimeActionToken=" + this.realtimeActionToken + ", courseEndCallback=" + this.courseEndCallback + ", sessionId=" + this.sessionId + ")";
        }

        public /* synthetic */ PendingControl(ControlKind controlKind, CastControlAction castControlAction, Integer num, Integer num2, Long l, Function1 function1, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(controlKind, (i & 2) != 0 ? null : castControlAction, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : function1, (i & 64) != 0 ? null : l2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SportNotifyManager(t2k t2kVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new t2k(null, 1, 0 == true ? 1 : 0) : t2kVar);
    }
}
