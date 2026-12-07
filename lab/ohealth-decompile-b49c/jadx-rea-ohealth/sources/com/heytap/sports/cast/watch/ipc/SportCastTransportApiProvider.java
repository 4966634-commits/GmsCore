package com.heytap.sports.cast.watch.ipc;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.watch.course.CourseProjectionSessionStore;
import com.heytap.sports.cast.watch.ipc.SportCastTransportApiProvider;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.heytap.sports.cast.watch.protocol.CastFailureReason;
import com.heytap.sports.cast.watch.reverse.ReverseStartArbiter;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureAction;
import com.heytap.sports.cast.watch.reverse.ReverseStartFailureKind;
import com.heytap.sports.cast.watch.reverse.ReverseStartTransactionCoordinator;
import com.heytap.sports.cast.watch.reverse.a;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.CourseProjectionResumeSnapshot;
import com.oplus.aiunit.vision.ReverseStartFailureDecision;
import com.oplus.aiunit.vision.ReverseStartRequest;
import com.oplus.aiunit.vision.b94;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k2k;
import com.oplus.aiunit.vision.l0k;
import com.oplus.aiunit.vision.q8b;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.vo9;
import com.oplus.aiunit.vision.w3h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0087\u0001\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u0007*\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019Jo\u0010(\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u00112\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100J9\u00108\u001a\u00020\u00072\u0006\u00102\u001a\u0002012\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00072\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010<2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b@\u0010AJ\u001d\u0010D\u001a\u00020\u00072\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00070BH\u0002¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00020?*\u00020\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u0013\u0010I\u001a\u00020\u001c*\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u00020\u001c*\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020\u0007*\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020\u0007*\u0004\u0018\u00010&H\u0002¢\u0006\u0004\bP\u0010OJ%\u0010T\u001a\u00020\u0007*\u0004\u0018\u00010&2\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UR\u001e\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010\\\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00130Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\"\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R(\u0010b\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR.\u0010g\u001a\u001a\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u00070c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010[R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR \u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002030q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010x\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010&0q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010sR \u0010|\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00110q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010sR \u0010~\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002050q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010sR\u0017\u0010\u0082\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001e\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u008b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u008d\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/sports/cast/watch/ipc/ISportCastTransportAidl;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/os/Bundle;)V", ExifInterface.LONGITUDE_EAST, "()Lcom/heytap/sports/cast/watch/ipc/ISportCastTransportAidl;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", zzfjs.zzad, "", "Y", "(Ljava/lang/String;)Z", "Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback;", "success", "z", "(Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback;Ljava/lang/String;Z)V", "requestToken", "expectedDeviceId", "", "endpoint", "sportMode", "goalType", "goalValue", "courseId", "sportDurationSeconds", "isCourseFatBurn", "Landroid/app/PendingIntent;", "courseReturnIntent", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;", "callback", "R", "(Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;IZLandroid/app/PendingIntent;Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;)V", "y", "(Ljava/lang/String;)V", "", "sessionId", "mcuState", "K", "(JII)V", "Lcom/heytap/sports/cast/watch/reverse/a;", NotificationCompat.CATEGORY_EVENT, "Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;", "owner", "Lcom/oplus/aiunit/vision/k2k;", "runtimeOwner", "isCourseProjection", "B", "(Lcom/heytap/sports/cast/watch/reverse/a;Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;Lcom/oplus/aiunit/vision/k2k;Z)V", "C", "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;Lcom/oplus/aiunit/vision/k2k;)V", "Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$b;", "D", "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;)Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$b;", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "H", "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;)Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "Lkotlin/Function0;", "block", "N", "(Lkotlin/jvm/functions/Function0;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(I)Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;", "X", "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;)I", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureAction;", ExifInterface.LONGITUDE_WEST, "(Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureAction;)I", "Q", "(Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;)V", "P", "kind", "", DBWristTemperatureStat.ACTIONS, UserInfo.SEX_OTHER, "(Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;I[I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function0;", "reverseRuntimeOwnerProvider", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "sportCastSupportedProvider", "k", "reverseLog", "Lkotlin/Function2;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/jvm/functions/Function2;", "phoneSportStatusLog", "Lkotlin/Function3;", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ExerciseMCUState;", CmcdData.OBJECT_TYPE_MANIFEST, "Lkotlin/jvm/functions/Function3;", "phoneSportStatusReporter", "n", "mainAppForegroundReporter", "Lcom/oplus/aiunit/vision/t2k;", "o", "Lcom/oplus/aiunit/vision/t2k;", "mainScope", TtmlNode.TAG_P, "Lcom/heytap/sports/cast/watch/reverse/ReverseStartTransactionCoordinator;", "reverseCoordinator", "", "q", "Ljava/util/Map;", "requestTokens", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter;", "r", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter;", "reverseArbiter", CmcdData.STREAMING_FORMAT_SS, "callbacks", "t", "ownerTokens", "u", "runtimeOwners", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore;", "v", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore;", "courseSessions", "", "w", "Ljava/util/Set;", "courseTokens", "com/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$binder$1", "x", "Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$binder$1;", "binder", "Landroid/os/RemoteCallbackList;", "Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;", "Landroid/os/RemoteCallbackList;", "overlayCallbacks", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastTransportApiProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastTransportApiProvider.kt\ncom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,774:1\n1#2:775\n1#2:806\n1869#3,2:776\n1869#3,2:778\n1869#3,2:780\n1869#3,2:782\n1869#3,2:784\n1869#3:786\n1563#3:787\n1634#3,3:788\n1870#3:791\n1869#3,2:792\n1869#3,2:794\n1617#3,9:796\n1869#3:805\n1870#3:807\n1626#3:808\n865#3,2:809\n774#3:811\n865#3,2:812\n1563#3:814\n1634#3,3:815\n1869#3,2:818\n1869#3,2:820\n*S KotlinDebug\n*F\n+ 1 SportCastTransportApiProvider.kt\ncom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider\n*L\n693#1:806\n618#1:776,2\n622#1:778,2\n639#1:780,2\n640#1:782,2\n646#1:784,2\n650#1:786\n653#1:787\n653#1:788,3\n650#1:791\n668#1:792,2\n669#1:794,2\n693#1:796,9\n693#1:805\n693#1:807\n693#1:808\n694#1:809,2\n695#1:811\n695#1:812,2\n695#1:814\n695#1:815,3\n695#1:818,2\n698#1:820,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastTransportApiProvider implements vo9<ISportCastTransportAidl> {

    @Nullable
    public static volatile SportCastTransportApiProvider B;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ReverseStartTransactionCoordinator reverseCoordinator;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int A = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends k2k> reverseRuntimeOwnerProvider = new Function0() { // from class: com.oplus.aiunit.vision.q3k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportCastTransportApiProvider.M();
        }
    };

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Function1<? super String, Boolean> sportCastSupportedProvider = new SportCastTransportApiProvider$sportCastSupportedProvider$1(l0k.a);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function1<? super String, Unit> reverseLog = new Function1() { // from class: com.oplus.aiunit.vision.r3k
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SportCastTransportApiProvider.L((String) obj);
        }
    };

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Function2<? super Boolean, ? super String, Unit> phoneSportStatusLog = new Function2() { // from class: com.oplus.aiunit.vision.s3k
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return SportCastTransportApiProvider.I(((Boolean) obj).booleanValue(), (String) obj2);
        }
    };

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Function3<? super Long, ? super Integer, ? super ScreenMirrorSportProto.ExerciseMCUState, Unit> phoneSportStatusReporter = new Function3() { // from class: com.oplus.aiunit.vision.t3k
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return SportCastTransportApiProvider.J(((Long) obj).longValue(), ((Integer) obj2).intValue(), (ScreenMirrorSportProto.ExerciseMCUState) obj3);
        }
    };

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public Function1<? super Boolean, Boolean> mainAppForegroundReporter = new Function1() { // from class: com.oplus.aiunit.vision.u3k
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(SportCastTransportApiProvider.F(((Boolean) obj).booleanValue()));
        }
    };

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope = new t2k(null, 1, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ReverseStartTransactionCoordinator> requestTokens = new LinkedHashMap();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final ReverseStartArbiter reverseArbiter = new ReverseStartArbiter();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ISportCastReverseCallback> callbacks = new LinkedHashMap();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Map<ReverseStartTransactionCoordinator, String> ownerTokens = new LinkedHashMap();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Map<ReverseStartTransactionCoordinator, k2k> runtimeOwners = new LinkedHashMap();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final CourseProjectionSessionStore courseSessions = new CourseProjectionSessionStore();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Set<String> courseTokens = new LinkedHashSet();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final SportCastTransportApiProvider$binder$1 binder = new SportCastTransportApiProvider$binder$1(this);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<ICourseWatchOverlayCallback> overlayCallbacks = new RemoteCallbackList<>();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$a;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider;", "value", "instance", "Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider;", "", "TAG", "Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.ipc.SportCastTransportApiProvider$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final SportCastTransportApiProvider a() {
            return SportCastTransportApiProvider.B;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$b;", "", "", "", "tokens", "", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;", "callbacks", "courseTokens", "<init>", "(Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/Set;", "c", "()Ljava/util/Set;", "b", "Ljava/util/List;", "()Ljava/util/List;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.ipc.SportCastTransportApiProvider$b, reason: from toString */
    public static final /* data */ class FinishedReverse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<String> tokens;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ISportCastReverseCallback> callbacks;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<String> courseTokens;

        /* JADX WARN: Multi-variable type inference failed */
        public FinishedReverse(@NotNull Set<String> tokens, @NotNull List<? extends ISportCastReverseCallback> callbacks, @NotNull Set<String> courseTokens) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            Intrinsics.checkNotNullParameter(courseTokens, "courseTokens");
            this.tokens = tokens;
            this.callbacks = callbacks;
            this.courseTokens = courseTokens;
        }

        @NotNull
        public final List<ISportCastReverseCallback> a() {
            return this.callbacks;
        }

        @NotNull
        public final Set<String> b() {
            return this.courseTokens;
        }

        @NotNull
        public final Set<String> c() {
            return this.tokens;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishedReverse)) {
                return false;
            }
            FinishedReverse finishedReverse = (FinishedReverse) other;
            return Intrinsics.areEqual(this.tokens, finishedReverse.tokens) && Intrinsics.areEqual(this.callbacks, finishedReverse.callbacks) && Intrinsics.areEqual(this.courseTokens, finishedReverse.courseTokens);
        }

        public int hashCode() {
            return (((this.tokens.hashCode() * 31) + this.callbacks.hashCode()) * 31) + this.courseTokens.hashCode();
        }

        @NotNull
        public String toString() {
            return "FinishedReverse(tokens=" + this.tokens + ", callbacks=" + this.callbacks + ", courseTokens=" + this.courseTokens + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ReverseStartFailureKind.values().length];
            try {
                iArr[ReverseStartFailureKind.WATCH_ALREADY_RECORDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReverseStartFailureKind.RETRYABLE_ON_PHONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReverseStartFailureKind.UNSUPPORTED_LINKAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ReverseStartFailureAction.values().length];
            try {
                iArr2[ReverseStartFailureAction.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ReverseStartFailureAction.START_ON_PHONE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ReverseStartFailureAction.SHOW_BASELINE_DEVICE_PICKER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final boolean F(boolean z) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            String strD = com.heytap.sports.cast.watch.lifecycle.a.INSTANCE.d(z);
            Bundle EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            sportNotifyManagerB.o2(strD, EMPTY);
            return true;
        }
        f2b.c("SportCastTransportApi", "drop main foreground sync: no transport owner, foreground=" + z);
        return false;
    }

    public static final Unit G(SportCastTransportApiProvider sportCastTransportApiProvider) {
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator = sportCastTransportApiProvider.reverseCoordinator;
        if (reverseStartTransactionCoordinator != null) {
            sportCastTransportApiProvider.C(reverseStartTransactionCoordinator, sportCastTransportApiProvider.runtimeOwners.get(reverseStartTransactionCoordinator));
            reverseStartTransactionCoordinator.j();
        }
        sportCastTransportApiProvider.reverseLog.invoke("onDestroy transport api provider");
        return Unit.INSTANCE;
    }

    public static final Unit I(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (z) {
            f2b.v("SportCastTransportApi", message);
        } else {
            f2b.o("SportCastTransportApi", message);
        }
        return Unit.INSTANCE;
    }

    public static final Unit J(long j, int i, ScreenMirrorSportProto.ExerciseMCUState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.H3(j, i, state);
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f2b.o("SportCastTransportApi", message);
        return Unit.INSTANCE;
    }

    public static final q8b M() {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            return new q8b(sportNotifyManagerB);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit S(SportCastTransportApiProvider sportCastTransportApiProvider, ISportCastReverseCallback iSportCastReverseCallback, Ref.ObjectRef objectRef, k2k k2kVar, PendingIntent pendingIntent, com.heytap.sports.cast.watch.reverse.a event) {
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator;
        Intrinsics.checkNotNullParameter(event, "event");
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            reverseStartTransactionCoordinator = null;
        } else {
            reverseStartTransactionCoordinator = (ReverseStartTransactionCoordinator) t;
        }
        sportCastTransportApiProvider.B(event, iSportCastReverseCallback, reverseStartTransactionCoordinator, k2kVar, pendingIntent != null);
        return Unit.INSTANCE;
    }

    public static final Unit T(final SportCastTransportApiProvider sportCastTransportApiProvider, final Ref.ObjectRef objectRef, final k2k k2kVar, Throwable th) {
        if (th instanceof CancellationException) {
            sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.v3k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportCastTransportApiProvider.U(this.i, objectRef, k2kVar);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit U(SportCastTransportApiProvider sportCastTransportApiProvider, Ref.ObjectRef objectRef, k2k k2kVar) {
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator;
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            reverseStartTransactionCoordinator = null;
        } else {
            reverseStartTransactionCoordinator = (ReverseStartTransactionCoordinator) t;
        }
        sportCastTransportApiProvider.C(reverseStartTransactionCoordinator, k2kVar);
        return Unit.INSTANCE;
    }

    public final void A(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int iBeginBroadcast = this.overlayCallbacks.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            try {
                try {
                    ((ICourseWatchOverlayCallback) this.overlayCallbacks.getBroadcastItem(i)).onOverlayUpdate(bundle);
                } catch (RemoteException e) {
                    f2b.v("SportCastTransportApi", "dispatchCourseWatchOverlay RemoteException: " + e.getMessage());
                }
            } finally {
                this.overlayCallbacks.finishBroadcast();
            }
        }
    }

    public final void B(com.heytap.sports.cast.watch.reverse.a event, ISportCastReverseCallback callback, ReverseStartTransactionCoordinator owner, k2k runtimeOwner, boolean isCourseProjection) {
        if (this.reverseCoordinator != owner) {
            f2b.o("SportCastTransportApi", "ignore stale reverse event: " + event);
            return;
        }
        if (event instanceof a.Started) {
            FinishedReverse finishedReverseD = D(owner);
            if (finishedReverseD == null) {
                return;
            }
            Iterator<T> it = finishedReverseD.b().iterator();
            while (it.hasNext()) {
                this.courseSessions.e((String) it.next());
            }
            runtimeOwner.a(((a.Started) event).getSnapshot());
            Iterator<T> it2 = finishedReverseD.a().iterator();
            while (it2.hasNext()) {
                P((ISportCastReverseCallback) it2.next());
            }
            return;
        }
        if (!(event instanceof a.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        FinishedReverse finishedReverseD2 = D(owner);
        if (finishedReverseD2 == null) {
            return;
        }
        boolean z = !finishedReverseD2.b().isEmpty() || isCourseProjection;
        CourseProjectionResumeSnapshot courseProjectionResumeSnapshotB = runtimeOwner.b();
        a.Failed failed = (a.Failed) event;
        if (failed.getReason() == CastFailureReason.ALREADY_RECORDING) {
            if (b94.a.a(z, courseProjectionResumeSnapshotB.getHasReturnIntent() || z, courseProjectionResumeSnapshotB.getExerciseActive(), courseProjectionResumeSnapshotB.getSportMode(), failed.getRequest().getSportType())) {
                this.reverseLog.invoke("startReverse: already recording treated as course resume");
                Iterator<T> it3 = finishedReverseD2.b().iterator();
                while (it3.hasNext()) {
                    this.courseSessions.e((String) it3.next());
                }
                Iterator<T> it4 = finishedReverseD2.a().iterator();
                while (it4.hasNext()) {
                    P((ISportCastReverseCallback) it4.next());
                }
                return;
            }
        }
        if (z) {
            runtimeOwner.e();
        }
        Iterator<T> it5 = finishedReverseD2.b().iterator();
        while (it5.hasNext()) {
            this.courseSessions.a((String) it5.next());
        }
        ReverseStartFailureDecision reverseStartFailureDecisionA = w3h.a.a(failed.getReason());
        for (ISportCastReverseCallback iSportCastReverseCallback : finishedReverseD2.a()) {
            int iX = X(reverseStartFailureDecisionA.getKind());
            List<ReverseStartFailureAction> listA = reverseStartFailureDecisionA.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            Iterator<T> it6 = listA.iterator();
            while (it6.hasNext()) {
                arrayList.add(Integer.valueOf(W((ReverseStartFailureAction) it6.next())));
            }
            O(iSportCastReverseCallback, iX, CollectionsKt.toIntArray(arrayList));
        }
    }

    public final void C(ReverseStartTransactionCoordinator owner, k2k runtimeOwner) {
        FinishedReverse finishedReverseD = D(owner);
        if (finishedReverseD == null) {
            return;
        }
        if (!finishedReverseD.b().isEmpty() && runtimeOwner != null) {
            runtimeOwner.e();
        }
        Iterator<T> it = finishedReverseD.c().iterator();
        while (it.hasNext()) {
            this.courseSessions.a((String) it.next());
        }
        Iterator<T> it2 = finishedReverseD.a().iterator();
        while (it2.hasNext()) {
            O((ISportCastReverseCallback) it2.next(), 2, new int[]{1});
        }
    }

    public final FinishedReverse D(ReverseStartTransactionCoordinator owner) {
        if (this.reverseCoordinator != owner) {
            return null;
        }
        this.reverseCoordinator = null;
        String strRemove = this.ownerTokens.remove(owner);
        this.runtimeOwners.remove(owner);
        Set<String> setC = strRemove != null ? this.reverseArbiter.c(H(owner), strRemove) : this.reverseArbiter.d(H(owner));
        Set<String> set = setC;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            ISportCastReverseCallback iSportCastReverseCallback = this.callbacks.get((String) it.next());
            if (iSportCastReverseCallback != null) {
                arrayList.add(iSportCastReverseCallback);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (this.courseTokens.contains((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        Set<Map.Entry<String, ReverseStartTransactionCoordinator>> setEntrySet = this.requestTokens.entrySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setEntrySet) {
            if (((Map.Entry) obj2).getValue() == owner) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((String) ((Map.Entry) it2.next()).getKey());
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            this.requestTokens.remove((String) it3.next());
        }
        for (String str : set) {
            this.callbacks.remove(str);
            this.courseTokens.remove(str);
        }
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.v4(null);
        }
        return new FinishedReverse(setC, arrayList, linkedHashSet);
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public ISportCastTransportAidl c() {
        return this.binder;
    }

    public final CastEndpoint H(ReverseStartTransactionCoordinator owner) {
        return owner.getEndpoint();
    }

    public final void K(long sessionId, int sportMode, int mcuState) {
        ScreenMirrorSportProto.ExerciseMCUState exerciseMCUStateForNumber = ScreenMirrorSportProto.ExerciseMCUState.forNumber(mcuState);
        if (exerciseMCUStateForNumber == null) {
            exerciseMCUStateForNumber = ScreenMirrorSportProto.ExerciseMCUState.EXERCISE_MCU_STATE_UNKNOWN;
        }
        this.phoneSportStatusLog.invoke(Boolean.FALSE, "reportPhoneSportStatus: sessionId=" + sessionId + ", sportMode=" + sportMode + ", state=" + exerciseMCUStateForNumber);
        this.phoneSportStatusReporter.invoke(Long.valueOf(sessionId), Integer.valueOf(sportMode), exerciseMCUStateForNumber);
    }

    public final void N(Function0<Unit> block) {
        this.mainScope.c(block);
    }

    public final void O(ISportCastReverseCallback iSportCastReverseCallback, int i, int[] iArr) {
        if (iSportCastReverseCallback != null) {
            try {
                iSportCastReverseCallback.onFailed(i, iArr);
            } catch (RemoteException e) {
                f2b.g("SportCastTransportApi", "reverse failed callback failed: " + e.getMessage());
            }
        }
    }

    public final void P(ISportCastReverseCallback iSportCastReverseCallback) {
        if (iSportCastReverseCallback != null) {
            try {
                iSportCastReverseCallback.onStarted();
            } catch (RemoteException e) {
                f2b.g("SportCastTransportApi", "reverse started callback failed: " + e.getMessage());
            }
        }
    }

    public final void Q(ISportCastReverseCallback iSportCastReverseCallback) {
        if (iSportCastReverseCallback != null) {
            try {
                iSportCastReverseCallback.onWaiting();
            } catch (RemoteException e) {
                f2b.g("SportCastTransportApi", "reverse waiting callback failed: " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, com.heytap.sports.cast.watch.reverse.ReverseStartTransactionCoordinator, java.lang.Object] */
    public final void R(String requestToken, String expectedDeviceId, int endpoint, int sportMode, int goalType, int goalValue, String courseId, int sportDurationSeconds, boolean isCourseFatBurn, final PendingIntent courseReturnIntent, final ISportCastReverseCallback callback) {
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator;
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator2;
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator3;
        if (StringsKt.isBlank(requestToken) || this.callbacks.containsKey(requestToken) || this.requestTokens.containsKey(requestToken)) {
            O(callback, 2, new int[]{1});
            return;
        }
        if (!this.sportCastSupportedProvider.invoke(expectedDeviceId).booleanValue()) {
            O(callback, 3, new int[]{1, 3});
            return;
        }
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator4 = null;
        CourseProjectionSessionStore.c(this.courseSessions, requestToken, null, 2, null);
        if (courseReturnIntent != null) {
            this.courseTokens.add(requestToken);
        }
        final k2k k2kVarInvoke = this.reverseRuntimeOwnerProvider.invoke();
        if (k2kVarInvoke == null) {
            this.courseTokens.remove(requestToken);
            this.courseSessions.a(requestToken);
            O(callback, 2, new int[]{1});
            return;
        }
        if (courseReturnIntent != null) {
            CourseProjectionResumeSnapshot courseProjectionResumeSnapshotB = k2kVarInvoke.b();
            if (b94.a.b(true, courseProjectionResumeSnapshotB.getHasReturnIntent(), courseProjectionResumeSnapshotB.getExerciseActive(), courseProjectionResumeSnapshotB.getSportMode(), sportMode)) {
                k2kVarInvoke.d(courseReturnIntent);
                k2kVarInvoke.g(isCourseFatBurn);
                this.courseSessions.e(requestToken);
                this.reverseLog.invoke("startReverse: resume existing course projection token=" + requestToken);
                P(callback);
                return;
            }
            k2kVarInvoke.d(courseReturnIntent);
            k2kVarInvoke.g(isCourseFatBurn);
        } else {
            k2kVarInvoke.g(false);
        }
        CastEndpoint castEndpointV = V(endpoint);
        Integer numValueOf = Integer.valueOf(sportDurationSeconds);
        ReverseStartRequest reverseStartRequest = new ReverseStartRequest(castEndpointV, sportMode, goalType, goalValue, courseId, numValueOf.intValue() > 0 ? numValueOf : null);
        ReverseStartArbiter.Decision decisionA = this.reverseArbiter.a(requestToken, new ReverseStartArbiter.Key(castEndpointV, sportMode, goalType, goalValue, courseId));
        this.callbacks.put(requestToken, callback);
        if (decisionA == ReverseStartArbiter.Decision.BUSY) {
            this.courseTokens.remove(requestToken);
            this.courseSessions.a(requestToken);
            O(callback, 2, new int[]{1});
            this.callbacks.remove(requestToken);
            return;
        }
        if (decisionA == ReverseStartArbiter.Decision.COALESCED) {
            Q(callback);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? reverseStartTransactionCoordinator5 = new ReverseStartTransactionCoordinator(castEndpointV, k2kVarInvoke.getReverseStartGateway(), k2kVarInvoke.c(), new Function1() { // from class: com.oplus.aiunit.vision.o3k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportCastTransportApiProvider.S(this.i, callback, objectRef, k2kVarInvoke, courseReturnIntent, (com.heytap.sports.cast.watch.reverse.a) obj);
            }
        });
        objectRef.element = reverseStartTransactionCoordinator5;
        this.requestTokens.put(requestToken, reverseStartTransactionCoordinator5);
        Map<ReverseStartTransactionCoordinator, String> map = this.ownerTokens;
        T t = objectRef.element;
        if (t == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            reverseStartTransactionCoordinator = null;
        } else {
            reverseStartTransactionCoordinator = (ReverseStartTransactionCoordinator) t;
        }
        map.put(reverseStartTransactionCoordinator, requestToken);
        Map<ReverseStartTransactionCoordinator, k2k> map2 = this.runtimeOwners;
        T t2 = objectRef.element;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            reverseStartTransactionCoordinator2 = null;
        } else {
            reverseStartTransactionCoordinator2 = (ReverseStartTransactionCoordinator) t2;
        }
        map2.put(reverseStartTransactionCoordinator2, k2kVarInvoke);
        T t3 = objectRef.element;
        if (t3 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
            reverseStartTransactionCoordinator3 = null;
        } else {
            reverseStartTransactionCoordinator3 = (ReverseStartTransactionCoordinator) t3;
        }
        this.reverseCoordinator = reverseStartTransactionCoordinator3;
        this.reverseLog.invoke("startReverse: endpoint=" + castEndpointV + ", sportMode=" + sportMode + ", goalType=" + goalType + ", courseId=" + courseId + ", sportDurationSeconds=" + sportDurationSeconds);
        Q(callback);
        T t4 = objectRef.element;
        if (t4 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("owner");
        } else {
            reverseStartTransactionCoordinator4 = (ReverseStartTransactionCoordinator) t4;
        }
        reverseStartTransactionCoordinator4.q(reverseStartRequest).invokeOnCompletion(new Function1() { // from class: com.oplus.aiunit.vision.p3k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportCastTransportApiProvider.T(this.i, objectRef, k2kVarInvoke, (Throwable) obj);
            }
        });
    }

    public final CastEndpoint V(int i) {
        return i == 2 ? CastEndpoint.TABLET : CastEndpoint.PHONE;
    }

    public final int W(ReverseStartFailureAction reverseStartFailureAction) {
        int i = c.$EnumSwitchMapping$1[reverseStartFailureAction.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return i2;
    }

    public final int X(ReverseStartFailureKind reverseStartFailureKind) {
        int i = c.$EnumSwitchMapping$0[reverseStartFailureKind.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i == 3) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return i2;
    }

    public final boolean Y(String token) {
        return this.courseSessions.f(token) == CourseProjectionSessionStore.State.ACTIVE;
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (B == this) {
            B = null;
        }
        N(new Function0() { // from class: com.oplus.aiunit.vision.n3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider.G(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        B = this;
        this.reverseLog.invoke("onCreate transport api provider");
    }

    public final void y(String requestToken) {
        ReverseStartTransactionCoordinator reverseStartTransactionCoordinator = this.requestTokens.get(requestToken);
        if (this.reverseArbiter.b(requestToken)) {
            ISportCastReverseCallback iSportCastReverseCallbackRemove = this.callbacks.remove(requestToken);
            this.requestTokens.remove(requestToken);
            this.courseTokens.remove(requestToken);
            this.courseSessions.a(requestToken);
            O(iSportCastReverseCallbackRemove, 2, new int[]{1});
            if (reverseStartTransactionCoordinator != null) {
                reverseStartTransactionCoordinator.j();
            }
        }
    }

    public final void z(ISportCastOperationCallback iSportCastOperationCallback, String str, boolean z) {
        if (iSportCastOperationCallback != null) {
            try {
                iSportCastOperationCallback.onResult(str, z, !z ? 1 : 0);
            } catch (RemoteException e) {
                f2b.v("SportCastTransportApi", "courseResult RemoteException token=" + str + " success=" + z + ": " + e.getMessage());
            }
        }
    }
}
