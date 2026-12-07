package com.heytap.sports.cast.phone;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.heytap.health.sport.moving.MoveLifecycleManager;
import com.heytap.health.sport.services.PhoneSportDataService;
import com.heytap.health.sport.services.PhoneSportFloatWindowResult;
import com.heytap.sports.cast.phone.PhoneSportCastManager;
import com.oplus.aiunit.vision.ahe;
import com.oplus.aiunit.vision.dge;
import com.oplus.aiunit.vision.dhe;
import com.oplus.aiunit.vision.ege;
import com.oplus.aiunit.vision.ehe;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gge;
import com.oplus.aiunit.vision.hge;
import com.oplus.aiunit.vision.ige;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.lge;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.r2k;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.vhe;
import com.oplus.aiunit.vision.whe;
import com.oplus.aiunit.vision.x0k;
import com.oplus.aiunit.vision.xhe;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002dh\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0003J\u001f\u0010)\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u0003J\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u0017\u00103\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00101J\u0017\u00104\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010\u0003J\u0017\u0010:\u001a\n 9*\u0004\u0018\u00010808H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010\u0003R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010B\u001a\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010\u001bR\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\u001bR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010V\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00102R\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010B\u001a\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u001bR\u0016\u0010_\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\u001bR\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010o\u001a\u00020l8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0016\u0010s\u001a\u0004\u0018\u00010p8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneSportCastManager;", "Lcom/heytap/health/sport/moving/ISportLifecycle;", "<init>", "()V", "", ExifInterface.LONGITUDE_WEST, "()Z", "r0", "willAttachFluidCloudCard", "q0", "(Z)Z", "visible", "", "p0", "(Z)V", "J", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, TtmlNode.START, "pause", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "stop", "h0", "Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "m0", "()Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "b0", "Z", "a0", "c0", "H", "", "mcuState", "j0", "(I)V", "s0", "U", "n0", "Lcom/oplus/aiunit/vision/uyk;", "display", "paceSeconds", "Y", "(Lcom/oplus/aiunit/vision/uyk;I)V", "t0", "v0", "l0", "", "reason", "k0", "(Ljava/lang/String;)V", "I", "o0", "g0", "u0", "d0", "e0", "Lcom/alibaba/android/arouter/facade/Postcard;", "kotlin.jvm.PlatformType", "X", "()Lcom/alibaba/android/arouter/facade/Postcard;", "i0", "Lcom/oplus/aiunit/vision/t2k;", "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "Lcom/oplus/aiunit/vision/ahe;", "c", "Lkotlin/Lazy;", "R", "()Lcom/oplus/aiunit/vision/ahe;", "floatWindowHelper", "Lcom/oplus/aiunit/vision/kge;", "d", "Q", "()Lcom/oplus/aiunit/vision/kge;", "floatSurfaceCoordinator", "e", "started", "f", "active", "Lcom/heytap/health/sport/services/PhoneSportDataService;", "g", "Lcom/heytap/health/sport/services/PhoneSportDataService;", "dataService", CmcdData.STREAMING_FORMAT_HLS, "snapshotService", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lastSportMode", "Lcom/oplus/aiunit/vision/vhe;", "j", ExifInterface.GPS_DIRECTION_TRUE, "()Lcom/oplus/aiunit/vision/vhe;", "phoneSportSessionIds", "k", "floatShowing", CmcdData.STREAM_TYPE_LIVE, "realtimePageVisible", "Lcom/oplus/aiunit/vision/r2k;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/r2k;", "runningFluidCloudPanelExpand", "com/heytap/sports/cast/phone/PhoneSportCastManager$b", "n", "Lcom/heytap/sports/cast/phone/PhoneSportCastManager$b;", "dataObserver", "com/heytap/sports/cast/phone/PhoneSportCastManager$controlReceiver$1", "o", "Lcom/heytap/sports/cast/phone/PhoneSportCastManager$controlReceiver$1;", "controlReceiver", "Landroid/content/Context;", "P", "()Landroid/content/Context;", "context", "Landroid/app/NotificationManager;", "S", "()Landroid/app/NotificationManager;", "notificationManager", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,608:1\n500#1,2:609\n500#1,2:611\n500#1,2:613\n500#1,2:615\n500#1,2:617\n500#1,2:619\n1#2:621\n*S KotlinDebug\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n148#1:609,2\n168#1:611,2\n206#1:613,2\n207#1:615,2\n208#1:617,2\n210#1:619,2\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneSportCastManager implements ISportLifecycle {

    /* renamed from: e, reason: from kotlin metadata */
    public static boolean started;

    /* renamed from: f, reason: from kotlin metadata */
    public static volatile boolean active;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static PhoneSportDataService dataService;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public static PhoneSportDataService snapshotService;

    /* renamed from: i, reason: from kotlin metadata */
    public static int lastSportMode;

    /* renamed from: k, reason: from kotlin metadata */
    public static volatile boolean floatShowing;

    /* renamed from: l, reason: from kotlin metadata */
    public static volatile boolean realtimePageVisible;

    @NotNull
    public static final PhoneSportCastManager a = new PhoneSportCastManager();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final t2k mainScope = new t2k(null, 1, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy floatWindowHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wfe
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneSportCastManager.L();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy floatSurfaceCoordinator = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xfe
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneSportCastManager.K();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Lazy phoneSportSessionIds = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yfe
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoneSportCastManager.f0();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final r2k runningFluidCloudPanelExpand = new r2k(null, 1, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final b dataObserver = new b();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final PhoneSportCastManager$controlReceiver$1 controlReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.phone.PhoneSportCastManager$controlReceiver$1
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctx, Intent intent) {
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -1770697770:
                        if (action.equals("com.heytap.sports.phone.ACTION_STOP") && PhoneSportCastManager.active) {
                            f2b.o("PhoneSportCastManager", "control: stop");
                            PhoneSportCastManager.a.U();
                            MoveLifecycleManager.l(MoveLifecycleManager.a, ISportLifecycle.State.STOP, 0, 2, null);
                            break;
                        }
                        break;
                    case -1527974907:
                        if (action.equals("com.heytap.sports.phone.ACTION_CONTENT")) {
                            PhoneSportCastManager phoneSportCastManager = PhoneSportCastManager.a;
                            if (!phoneSportCastManager.W()) {
                                phoneSportCastManager.d0();
                                break;
                            } else {
                                phoneSportCastManager.n0();
                                break;
                            }
                        }
                        break;
                    case -760699254:
                        if (action.equals("com.heytap.sports.phone.ACTION_PAUSE_RESUME") && PhoneSportCastManager.active) {
                            PhoneSportCastManager.a.u0();
                            break;
                        }
                        break;
                    case -71857330:
                        if (action.equals("com.heytap.sports.phone.ACTION_SHOW_FLOAT")) {
                            PhoneSportCastManager.a.s0();
                            break;
                        }
                        break;
                }
            }
        }
    };
    public static final int p = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhoneSportFloatWindowResult.values().length];
            try {
                iArr[PhoneSportFloatWindowResult.PERMISSION_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/sports/cast/phone/PhoneSportCastManager$b", "Lcom/oplus/aiunit/vision/ege;", "Lcom/oplus/aiunit/vision/uyk;", "data", "", "paceSeconds", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/uyk;I)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$dataObserver$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n500#2,2:609\n*S KotlinDebug\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$dataObserver$1\n*L\n175#1:609,2\n*E\n"})
    public static final class b implements ege {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$dataObserver$1\n*L\n1#1,608:1\n175#2:609\n*E\n"})
        public static final class a implements Function0<Unit> {
            public final /* synthetic */ uyk i;
            public final /* synthetic */ int j;

            public a(uyk uykVar, int i) {
                this.i = uykVar;
                this.j = i;
            }

            public final void a() {
                PhoneSportCastManager.a.Y(this.i, this.j);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        @Override // com.oplus.aiunit.vision.ege
        public void a(uyk data, int paceSeconds) {
            Intrinsics.checkNotNullParameter(data, "data");
            PhoneSportCastManager.mainScope.c(new a(data, paceSeconds));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n169#2,3:609\n*E\n"})
    public static final class c implements Function0<Unit> {
        public final void a() {
            if (PhoneSportCastManager.floatShowing || PhoneSportCastManager.a.Q().getShowing()) {
                PhoneSportCastManager.a.U();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/heytap/sports/cast/phone/PhoneSportCastManager$d", "Lcom/oplus/aiunit/vision/lge;", "", "f", "()Z", "", "e", "()V", "Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", "g", "()Lcom/heytap/sports/cast/phone/PhoneSportOverlayAddResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "b", CmcdData.STREAMING_FORMAT_HLS, "visible", "c", "(Z)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$floatSurfaceCoordinator$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,608:1\n1#2:609\n*E\n"})
    public static final class d implements lge {
        @Override // com.oplus.aiunit.vision.lge
        public boolean a() {
            return PhoneSportCastManager.a.R().x();
        }

        @Override // com.oplus.aiunit.vision.lge
        public void b() {
            PhoneSportCastManager.a.v0();
        }

        @Override // com.oplus.aiunit.vision.lge
        public void c(boolean visible) {
            PhoneSportCastManager.floatShowing = visible;
            PhoneSportCastManager phoneSportCastManager = PhoneSportCastManager.a;
            phoneSportCastManager.k0(visible ? "shown" : "hidden");
            if (visible) {
                phoneSportCastManager.l0();
            }
        }

        @Override // com.oplus.aiunit.vision.lge
        public boolean d() {
            return PhoneSportCastManager.a.t0();
        }

        @Override // com.oplus.aiunit.vision.lge
        public void e() {
            PhoneSportCastManager.floatShowing = true;
            PhoneSportCastManager.a.I("show_starting");
        }

        @Override // com.oplus.aiunit.vision.lge
        public boolean f() {
            return Settings.canDrawOverlays(PhoneSportCastManager.a.P());
        }

        @Override // com.oplus.aiunit.vision.lge
        public PhoneSportOverlayAddResult g() {
            MoveLifecycleManager moveLifecycleManager = MoveLifecycleManager.a;
            Integer numValueOf = Integer.valueOf(moveLifecycleManager.o());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            return PhoneSportCastManager.a.R().g0(gge.a(numValueOf != null ? numValueOf.intValue() : PhoneSportCastManager.lastSportMode, moveLifecycleManager.p()));
        }

        @Override // com.oplus.aiunit.vision.lge
        public void h() {
            PhoneSportCastManager.a.d0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n207#2:609\n*E\n"})
    public static final class e implements Function0<Unit> {
        public final void a() {
            PhoneSportCastManager.a.Z();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n208#2:609\n*E\n"})
    public static final class f implements Function0<Unit> {
        public final void a() {
            PhoneSportCastManager.a.a0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n149#2,17:609\n*E\n"})
    public static final class g implements Function0<Unit> {
        public final /* synthetic */ boolean i;

        public g(boolean z) {
            this.i = z;
        }

        public final void a() {
            boolean z = PhoneSportCastManager.realtimePageVisible;
            boolean z2 = this.i;
            if (z == z2) {
                if (z2) {
                    PhoneSportCastManager.a.I("realtime_page_still_visible");
                    return;
                }
                return;
            }
            PhoneSportCastManager.realtimePageVisible = z2;
            if (this.i) {
                PhoneSportCastManager phoneSportCastManager = PhoneSportCastManager.a;
                phoneSportCastManager.I("realtime_page_visible");
                phoneSportCastManager.J();
            } else {
                if (PhoneSportCastManager.floatShowing) {
                    return;
                }
                f2b.o("PhoneSportCastManager", "realtime page hidden: restore LiveUpdate");
                jge.a.b();
                PhoneSportCastManager.a.k0("realtime_page_hidden");
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n206#2:609\n*E\n"})
    public static final class h implements Function0<Unit> {
        public final void a() {
            PhoneSportCastManager.a.b0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager$runOnMain$1\n+ 2 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportCastManager\n*L\n1#1,608:1\n210#2:609\n*E\n"})
    public static final class i implements Function0<Unit> {
        public final void a() {
            PhoneSportCastManager.a.c0();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final kge K() {
        return new kge(new d());
    }

    public static final ahe L() {
        return new ahe(a.P(), new Function0() { // from class: com.oplus.aiunit.vision.zfe
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneSportCastManager.M();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.age
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneSportCastManager.N();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.bge
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneSportCastManager.O();
            }
        });
    }

    public static final Unit M() {
        a.u0();
        return Unit.INSTANCE;
    }

    public static final Unit N() {
        a.U();
        return Unit.INSTANCE;
    }

    public static final Unit O() {
        a.n0();
        return Unit.INSTANCE;
    }

    public static final vhe f0() {
        return new vhe(new xhe(a.P()));
    }

    public final void H() {
        NotificationManager notificationManagerS;
        Set<PhoneSportEndSurfaceEffect> setA = ige.a.a();
        if (setA.contains(PhoneSportEndSurfaceEffect.DISMISS_FLOAT)) {
            U();
        }
        if (!setA.contains(PhoneSportEndSurfaceEffect.CANCEL_END_NOTIFICATION) || (notificationManagerS = S()) == null) {
            return;
        }
        notificationManagerS.cancel(10089);
    }

    public final void I(String reason) {
        f2b.o("PhoneSportCastManager", "demoteLiveUpdateForFloatSurface: reason=" + reason + ", hubRefresh=" + jge.a.b());
        g0(reason);
        k0(reason);
    }

    public final void J() {
        mainScope.c(new c());
    }

    public final Context P() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        return contextA;
    }

    public final kge Q() {
        return (kge) floatSurfaceCoordinator.getValue();
    }

    public final ahe R() {
        return (ahe) floatWindowHelper.getValue();
    }

    public final NotificationManager S() {
        Object systemService = P().getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    public final vhe T() {
        return (vhe) phoneSportSessionIds.getValue();
    }

    public final void U() {
        if (floatShowing || Q().getShowing()) {
            if (Q().b()) {
                f2b.o("PhoneSportCastManager", "hideFloat: float dismissed + data unsubscribed (LiveUpdate restored)");
            } else {
                f2b.g("PhoneSportCastManager", "hideFloat: window removal failed; keep committed for retry");
            }
        }
    }

    public final void V() {
        if (started) {
            return;
        }
        started = true;
        i0();
        MoveLifecycleManager.a.q(this);
        f2b.o("PhoneSportCastManager", "init: observing lifecycle");
    }

    public final boolean W() {
        return floatShowing;
    }

    public final Postcard X() {
        Postcard postcardWithFlags = u1.c().a("/sports/MovingActivity").withFlags(268435456);
        MovingGoal movingGoalA = ehe.a.a();
        if (movingGoalA != null) {
            postcardWithFlags.withParcelable("EXTRA_KEY_MOVEMENT_GOAL", movingGoalA);
        }
        return postcardWithFlags;
    }

    public final void Y(uyk display, int paceSeconds) {
        if (R().getShowing()) {
            hge hgeVar = hge.a;
            MoveLifecycleManager moveLifecycleManager = MoveLifecycleManager.a;
            R().m0(hge.b(hgeVar, display, paceSeconds, moveLifecycleManager.o(), moveLifecycleManager.p(), null, 16, null));
        }
    }

    public final void Z() {
        if (lastSportMode <= 0) {
            return;
        }
        j0(3);
    }

    @Override // com.heytap.health.sport.moving.ISportLifecycle
    public void a() {
    }

    public final void a0() {
        if (lastSportMode <= 0) {
            return;
        }
        j0(2);
    }

    @Override // com.heytap.health.sport.moving.ISportLifecycle
    public void b() {
        mainScope.c(new f());
    }

    public final void b0() {
        int iO = MoveLifecycleManager.a.o();
        if (iO > 0) {
            lastSportMode = iO;
            T().d();
            j0(2);
        }
        if (!dge.a.a(iO)) {
            f2b.o("PhoneSportCastManager", "start ignored: unsupported sportMode=" + iO);
            return;
        }
        if (active) {
            return;
        }
        active = true;
        x0k.a.b(P());
        runningFluidCloudPanelExpand.c();
        NotificationManager notificationManagerS = S();
        if (notificationManagerS != null) {
            notificationManagerS.cancel(10089);
        }
        f2b.o("PhoneSportCastManager", "start: phone cast active, sportMode=" + iO);
    }

    public final void c0() {
        if (lastSportMode > 0 && T().b() != 0) {
            j0(0);
        }
        T().a();
        if (active) {
            active = false;
            H();
            f2b.o("PhoneSportCastManager", "stop: phone cast released, surfaces cleared");
        }
    }

    public final void d0() {
        try {
            X().navigation();
        } catch (Exception e2) {
            f2b.g("PhoneSportCastManager", "openMovingPage failed: " + e2.getMessage());
        }
    }

    public final void e0() {
        try {
            X().withBoolean("extra_phone_sport_switch_to_float", true).navigation();
        } catch (Exception e2) {
            f2b.g("PhoneSportCastManager", "openMovingPageForOverlayPermission failed: " + e2.getMessage());
        }
    }

    public final void g0(String reason) {
        Object objM4889constructorimpl;
        NotificationManager notificationManager;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = P().getSystemService("notification");
            notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (notificationManager == null) {
            return;
        }
        notificationManager.notify(2, dhe.d(dhe.a, P(), null, 2, null));
        f2b.o("PhoneSportCastManager", "postFloatSurfacePlaceholderNow: reason=" + reason);
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("PhoneSportCastManager", "postFloatSurfacePlaceholderNow failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
        }
    }

    public final void h0() {
        if (active) {
            if (floatShowing) {
                I("prepare_already_showing");
            } else {
                floatShowing = true;
                I("prepare_switch");
            }
        }
    }

    public final void i0() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.phone.ACTION_PAUSE_RESUME");
        intentFilter.addAction("com.heytap.sports.phone.ACTION_STOP");
        intentFilter.addAction("com.heytap.sports.phone.ACTION_CONTENT");
        intentFilter.addAction("com.heytap.sports.phone.ACTION_SHOW_FLOAT");
        orf.a(P(), controlReceiver, intentFilter, 4);
    }

    public final void j0(int mcuState) {
        long jB = T().b();
        if (!whe.a.a(jB)) {
            f2b.v("PhoneSportCastManager", "reportPhoneSportStatus ignored: no active session, state=" + mcuState);
            return;
        }
        Integer numValueOf = Integer.valueOf(lastSportMode);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : MoveLifecycleManager.a.o();
        if (iIntValue <= 0) {
            f2b.v("PhoneSportCastManager", "reportPhoneSportStatus ignored: no sport mode, state=" + mcuState);
            return;
        }
        f2b.o("PhoneSportCastManager", "reportPhoneSportStatus: sessionId=" + jB + ", mode=" + iIntValue + ", state=" + mcuState + ", sent=" + com.heytap.sports.cast.watch.ipc.a.a.y(jB, iIntValue, mcuState));
    }

    public final void k0(String reason) {
        Object objM4889constructorimpl;
        f2b.o("PhoneSportCastManager", "requestFgsNotificationRefresh: reason=" + reason + ", floatShowing=" + floatShowing);
        try {
            Result.Companion companion = Result.INSTANCE;
            P().sendBroadcast(new Intent("com.heytap.sports.phone.ACTION_REFRESH_FGS_NOTIFICATION").setPackage(P().getPackageName()));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("PhoneSportCastManager", "requestFgsNotificationRefresh failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
        }
    }

    public final void l0() {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        PhoneSportDataService phoneSportDataService = snapshotService;
        Unit unit = null;
        if (phoneSportDataService == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl((PhoneSportDataService) u1.c().g(PhoneSportDataService.class));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.h("PhoneSportCastManager", "resolve snapshot service failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                objM4889constructorimpl2 = null;
            }
            phoneSportDataService = (PhoneSportDataService) objM4889constructorimpl2;
            if (phoneSportDataService != null) {
                snapshotService = phoneSportDataService;
            } else {
                phoneSportDataService = null;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            if (phoneSportDataService != null) {
                phoneSportDataService.O1();
                unit = Unit.INSTANCE;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl2 != null) {
            f2b.h("PhoneSportCastManager", "replay paused snapshot failed: " + thM4892exceptionOrNullimpl2.getMessage(), thM4892exceptionOrNullimpl2);
        }
    }

    @NotNull
    public final PhoneSportFloatWindowResult m0() {
        PhoneSportFloatWindowResult phoneSportFloatWindowResultD = Q().d(active, T().b());
        if (phoneSportFloatWindowResultD != PhoneSportFloatWindowResult.SHOWN && !Q().getShowing()) {
            o0("show_result_" + phoneSportFloatWindowResultD);
        }
        f2b.o("PhoneSportCastManager", "requestShowFloatWindow: result=" + phoneSportFloatWindowResultD + ", showing=" + floatShowing);
        return phoneSportFloatWindowResultD;
    }

    public final void n0() {
        realtimePageVisible = true;
        I("return_to_fullscreen");
        if (Q().e()) {
            f2b.o("PhoneSportCastManager", "returnToFullscreen: float removed before MovingActivity navigation");
        } else {
            f2b.g("PhoneSportCastManager", "returnToFullscreen: window removal failed; keep overlay for retry");
        }
    }

    public final void o0(String reason) {
        if (floatShowing) {
            floatShowing = false;
            f2b.o("PhoneSportCastManager", "rollbackFloatSurfaceClaim: " + reason);
            jge.a.b();
            k0(reason);
        }
    }

    public final void p0(boolean visible) {
        mainScope.c(new g(visible));
    }

    @Override // com.heytap.health.sport.moving.ISportLifecycle
    public void pause() {
        mainScope.c(new e());
    }

    public final boolean q0(boolean willAttachFluidCloudCard) {
        if (willAttachFluidCloudCard) {
            return runningFluidCloudPanelExpand.d(!r0());
        }
        return false;
    }

    public final boolean r0() {
        return floatShowing || realtimePageVisible;
    }

    public final void s0() {
        if (a.$EnumSwitchMapping$0[m0().ordinal()] == 1) {
            f2b.v("PhoneSportCastManager", "showFloat: no overlay permission, open MovingActivity for auth dialog");
            e0();
        }
    }

    @Override // com.heytap.health.sport.moving.ISportLifecycle
    public void start() {
        mainScope.c(new h());
    }

    @Override // com.heytap.health.sport.moving.ISportLifecycle
    public void stop() {
        mainScope.c(new i());
    }

    public final boolean t0() {
        PhoneSportDataService phoneSportDataService;
        Unit unit;
        if (dataService != null) {
            return true;
        }
        try {
            phoneSportDataService = (PhoneSportDataService) u1.c().g(PhoneSportDataService.class);
            if (phoneSportDataService == null) {
                return false;
            }
            try {
                phoneSportDataService.B0(dataObserver);
                dataService = phoneSportDataService;
                snapshotService = phoneSportDataService;
                return true;
            } catch (Exception e2) {
                e = e2;
                f2b.h("PhoneSportCastManager", "subscribeData failed: " + e.getMessage(), e);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (phoneSportDataService != null) {
                        phoneSportDataService.b3(dataObserver);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m4889constructorimpl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                dataService = null;
                return false;
            }
        } catch (Exception e3) {
            e = e3;
            phoneSportDataService = null;
        }
    }

    public final void u0() {
        MoveLifecycleManager moveLifecycleManager = MoveLifecycleManager.a;
        ISportLifecycle.State state = moveLifecycleManager.p() ? ISportLifecycle.State.RECOVERY : ISportLifecycle.State.PAUSE;
        f2b.o("PhoneSportCastManager", "control: pause/resume -> " + state);
        MoveLifecycleManager.l(moveLifecycleManager, state, 0, 2, null);
    }

    public final void v0() {
        Object objM4889constructorimpl;
        PhoneSportDataService phoneSportDataService = dataService;
        Unit unit = null;
        dataService = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (phoneSportDataService != null) {
                phoneSportDataService.b3(dataObserver);
                unit = Unit.INSTANCE;
            }
            objM4889constructorimpl = Result.m4889constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.h("PhoneSportCastManager", "unsubscribeData failed: " + thM4892exceptionOrNullimpl.getMessage(), thM4892exceptionOrNullimpl);
        }
    }
}
