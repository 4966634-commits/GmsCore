package com.oplus.aiunit.core.service;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.IService;
import com.oplus.aiunit.core.IUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IUnitStatusListener;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.aiunit.vision.cg0;
import com.oplus.aiunit.vision.cp5;
import com.oplus.aiunit.vision.den;
import com.oplus.aiunit.vision.gu0;
import com.oplus.aiunit.vision.ju0;
import com.oplus.aiunit.vision.jx3;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.p1;
import com.oplus.aiunit.vision.s1;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0002\u0096\u0001\u0018\u0000 \u009a\u00012\u00020\u00012\u00020\u0002:\u0005E\u009b\u0001\u009c\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010$\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010+J-\u00100\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010,2\u0006\u0010-\u001a\u00020\u001d2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.H\u0002¢\u0006\u0004\b0\u00101J#\u00103\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00072\u0006\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010\u0004J\u0017\u0010<\u001a\u00020\r2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0007H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0002¢\u0006\u0004\b@\u0010?J\u001b\u0010B\u001a\u00020\u001d*\u00020!2\u0006\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\bB\u00106J)\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020C2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\bI\u0010HJ\u001f\u0010K\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u000202H\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010,\u001a\u00020\u00102\b\u0010M\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b,\u0010NJ+\u0010R\u001a\u00020\u00102\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010Q\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\u00102\b\u0010T\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bU\u0010VJ!\u0010Y\u001a\u00020\u00102\b\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\rH\u0016¢\u0006\u0004\b[\u0010\u0004J\r\u0010\\\u001a\u00020\u001f¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\rH\u0016¢\u0006\u0004\b^\u0010\u0004J\u000f\u0010_\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010?J\u0017\u0010`\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\be\u0010aR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010fR\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010jR\u0016\u0010m\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010lR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010nR\u0016\u0010q\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010pR\u0016\u0010t\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010uR \u0010z\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020x0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010yR&\u0010}\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0{0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010yR\"\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050~0{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R-\u0010Q\u001a\u001a\u0012\u0004\u0012\u00020\u001d\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020~0{0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010yR\u001c\u0010\u0086\u0001\u001a\u00070\u0083\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager;", "Lcom/oplus/aiunit/core/service/IServiceManager;", "Landroid/os/IBinder$DeathRecipient;", "<init>", "()V", "Lcom/oplus/aiunit/vision/jx3;", "callback", "", ExifInterface.LONGITUDE_WEST, "(Lcom/oplus/aiunit/vision/jx3;)Z", "", "Z", "()Ljava/util/List;", "", "q0", "m0", "", NotificationCompat.CATEGORY_ERROR, "k0", "(I)V", "o0", "Lcom/oplus/aiunit/core/data/ServiceType;", "type", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/core/data/ServiceType;)V", "x0", "Lcom/oplus/aiunit/core/IService;", "b0", "()Lcom/oplus/aiunit/core/IService;", "", "detectName", "Lcom/oplus/aiunit/core/ParamPackage;", "param", "Lcom/oplus/aiunit/core/IUnit;", "Y", "(Ljava/lang/String;Lcom/oplus/aiunit/core/ParamPackage;)Lcom/oplus/aiunit/core/IUnit;", "removeDestroy", "P", "(Ljava/lang/String;Z)Lcom/oplus/aiunit/core/IUnit;", "s0", "(Ljava/lang/String;)V", DBIndicatorStat.UNIT, "S", "(Ljava/lang/String;Lcom/oplus/aiunit/core/IUnit;)V", ExifInterface.GPS_DIRECTION_TRUE, "id", "Lkotlin/Function0;", Constants.EXTRA_INTENT_ACTION, "v0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/cp5;", "y0", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/cp5;)V", "d0", "(Lcom/oplus/aiunit/core/IUnit;Ljava/lang/String;)Ljava/lang/String;", "c0", "(Lcom/oplus/aiunit/core/IUnit;)Z", "e0", "Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;", "state", "w0", "(Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;)V", "i0", "()Z", "h0", "default", "a0", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/jx3;Lcom/oplus/aiunit/core/data/ServiceType;)V", "R", "(Lcom/oplus/aiunit/vision/jx3;)V", "b", "name", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/cp5;)Z", "paramPackage", "(Lcom/oplus/aiunit/core/ParamPackage;)I", "Lcom/oplus/aiunit/core/ConfigPackage;", "configPackage", "detectStateCallback", "e", "(Lcom/oplus/aiunit/core/ConfigPackage;Ljava/lang/String;Lcom/oplus/aiunit/vision/cp5;)I", "configUuid", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)I", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "g", "(Lcom/oplus/aiunit/core/FramePackage;Ljava/lang/String;)I", "X", "U", "()Lcom/oplus/aiunit/core/ParamPackage;", "binderDied", "isConnected", "d", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "c", "(Ljava/lang/String;)Landroid/os/Bundle;", "f", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/ju0;", "Lcom/oplus/aiunit/vision/ju0;", "authClient", "Lcom/oplus/aiunit/core/IService;", "mService", "Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;", ServiceNodeBundleKeys.CONNECT_STATE, "I", "serviceProtocol", "Lcom/oplus/aiunit/core/data/ServiceType;", "serviceType", "Ljava/util/concurrent/CountDownLatch;", "Ljava/util/concurrent/CountDownLatch;", "serviceLatch", "Ljava/lang/Boolean;", "isUnitActive", "", "", "Ljava/util/Map;", "lockMap", "", "j", "detectorMap", "Ljava/lang/ref/WeakReference;", "k", "Ljava/util/List;", "connectionCallbackList", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy;", "unitStatusProxy", "n", "Ljava/lang/Object;", "serviceLock", "Lcom/oplus/aiunit/vision/den;", "o", "Lcom/oplus/aiunit/vision/den;", "timeMonitor", "Landroid/os/Handler;", TtmlNode.TAG_P, "Landroid/os/Handler;", "mainHandler", "Ljava/util/concurrent/Executor;", "q", "Ljava/util/concurrent/Executor;", "executor", "com/oplus/aiunit/core/service/ServiceManager$b", "r", "Lcom/oplus/aiunit/core/service/ServiceManager$b;", "serviceConnection", "Companion", "ConnectState", "UnitStatusProxy", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AILog.kt\ncom/oplus/aiunit/core/utils/AILog\n*L\n1#1,829:1\n1#2:830\n1#2:844\n1747#3,3:831\n1603#3,9:834\n1855#3:843\n1856#3:845\n1612#3:846\n1747#3,3:859\n1855#3,2:862\n1855#3,2:868\n1855#3,2:870\n1855#3,2:872\n74#4,4:847\n74#4,4:851\n74#4,4:855\n74#4,4:864\n*S KotlinDebug\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager\n*L\n244#1:844\n238#1:831,3\n244#1:834,9\n244#1:843\n244#1:845\n244#1:846\n613#1:859,3\n632#1:862,2\n253#1:868,2\n258#1:870,2\n263#1:872,2\n290#1:847,4\n399#1:851,4\n406#1:855,4\n756#1:864,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ServiceManager implements IServiceManager, IBinder.DeathRecipient {

    /* renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public ju0 authClient;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public volatile IService mService;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile int serviceProtocol;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public volatile Boolean isUnitActive;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final b serviceConnection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public volatile ConnectState connectState = ConnectState.DISCONNECT;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public volatile ServiceType serviceType = ServiceType.AIUNIT;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public volatile CountDownLatch serviceLatch = new CountDownLatch(1);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> lockMap = new HashMap();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<IUnit>> detectorMap = new ConcurrentHashMap();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<WeakReference<jx3>> connectionCallbackList = new CopyOnWriteArrayList();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<WeakReference<cp5>>> detectStateCallback = new ConcurrentHashMap();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final UnitStatusProxy unitStatusProxy = new UnitStatusProxy();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Object serviceLock = new Object();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final den timeMonitor = new den(false);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.z3i
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return ServiceManager.j0(this.i, message);
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager$ConnectState;", "", "(Ljava/lang/String;I)V", "DISCONNECT", "CONNECTING", "CONNECTED", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ConnectState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConnectState[] $VALUES;
        public static final ConnectState DISCONNECT = new ConnectState("DISCONNECT", 0);
        public static final ConnectState CONNECTING = new ConnectState("CONNECTING", 1);
        public static final ConnectState CONNECTED = new ConnectState("CONNECTED", 2);

        private static final /* synthetic */ ConnectState[] $values() {
            return new ConnectState[]{DISCONNECT, CONNECTING, CONNECTED};
        }

        static {
            ConnectState[] connectStateArr$values = $values();
            $VALUES = connectStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(connectStateArr$values);
        }

        private ConnectState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ConnectState> getEntries() {
            return $ENTRIES;
        }

        public static ConnectState valueOf(String str) {
            return (ConnectState) Enum.valueOf(ConnectState.class, str);
        }

        public static ConnectState[] values() {
            return (ConnectState[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J*\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy;", "Lcom/oplus/aiunit/core/callback/IUnitStatusListener$Stub;", "(Lcom/oplus/aiunit/core/service/ServiceManager;)V", "onDestroy", "", "detectName", "", "unitName", "onFail", "errCode", "", "onFailSpec", NotificationCompat.CATEGORY_MESSAGE, "onStart", DBIndicatorStat.UNIT, "Lcom/oplus/aiunit/core/IUnit;", "onStop", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,829:1\n1855#2,2:830\n1855#2,2:832\n1855#2,2:835\n1855#2,2:837\n1855#2,2:839\n1855#2,2:841\n1#3:834\n*S KotlinDebug\n*F\n+ 1 ServiceManager.kt\ncom/oplus/aiunit/core/service/ServiceManager$UnitStatusProxy\n*L\n670#1:830,2\n679#1:832,2\n692#1:835,2\n703#1:837,2\n717#1:839,2\n728#1:841,2\n*E\n"})
    public final class UnitStatusProxy extends IUnitStatusListener.Stub {
        public UnitStatusProxy() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onDestroy$lambda$9(Function1 tmp0, Object obj) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return ((Boolean) tmp0.invoke(obj)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean onFailSpec$lambda$5(Function1 tmp0, Object obj) {
            Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
            return ((Boolean) tmp0.invoke(obj)).booleanValue();
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onDestroy(@NotNull final String detectName, @NotNull final String unitName) {
            List list;
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            Intrinsics.checkNotNullParameter(unitName, "unitName");
            o1.n("ServiceManager", "onDestroy: detectName = " + detectName + ", unitName = " + unitName);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            if (p1.o(ServiceManager.this.serviceProtocol)) {
                List list2 = (List) ServiceManager.this.detectorMap.get(detectName);
                Object obj = null;
                if (list2 != null) {
                    ServiceManager serviceManager = ServiceManager.this;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(serviceManager.a0((IUnit) next, detectName), unitName)) {
                            obj = next;
                            break;
                        }
                    }
                    obj = (IUnit) obj;
                }
                if (obj != null) {
                    Bundle bundleC = ServiceManager.this.c(detectName);
                    if (bundleC == null) {
                        bundleC = new Bundle();
                    }
                    AIConfig aIConfig = AIConfig.INSTANCE.get(bundleC);
                    List list3 = (List) ServiceManager.this.detectStateCallback.get(detectName);
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            cp5 cp5Var = (cp5) ((WeakReference) it2.next()).get();
                            if (cp5Var != null) {
                                cp5Var.h(aIConfig);
                            }
                        }
                    }
                }
            }
            List list4 = (List) ServiceManager.this.detectorMap.get(detectName);
            if (list4 != null) {
                final ServiceManager serviceManager2 = ServiceManager.this;
                final Function1<IUnit, Boolean> function1 = new Function1<IUnit, Boolean>() { // from class: com.oplus.aiunit.core.service.ServiceManager$UnitStatusProxy$onDestroy$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull IUnit it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        return Boolean.valueOf(Intrinsics.areEqual(serviceManager2.d0(it3, detectName), unitName) || !serviceManager2.c0(it3));
                    }
                };
                list4.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.h4i
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ServiceManager.UnitStatusProxy.onDestroy$lambda$9(function1, obj2);
                    }
                });
            }
            Collection collection = (Collection) ServiceManager.this.detectorMap.get(detectName);
            if ((collection == null || collection.isEmpty()) && (list = (List) ServiceManager.this.detectStateCallback.get(detectName)) != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    cp5 cp5Var2 = (cp5) ((WeakReference) it3.next()).get();
                    if (cp5Var2 != null) {
                        cp5Var2.d(detectName);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onFail(@NotNull String detectName, int errCode) {
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            o1.c("ServiceManager", "onFail: detectName = " + detectName + ", errCode = " + errCode);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            ServiceManager.this.detectorMap.remove(detectName);
            List list = (List) ServiceManager.this.detectStateCallback.get(detectName);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    cp5 cp5Var = (cp5) ((WeakReference) it.next()).get();
                    if (cp5Var != null) {
                        cp5Var.c(detectName, errCode, "onFail");
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onFailSpec(@NotNull final String detectName, @NotNull final String unitName, int errCode, @Nullable String msg) {
            List list;
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            Intrinsics.checkNotNullParameter(unitName, "unitName");
            o1.c("ServiceManager", "onFailSpec: detectName = " + detectName + ", unitName = " + unitName + ", errCode = " + errCode + ", msg = " + msg);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            if (p1.o(ServiceManager.this.serviceProtocol)) {
                List list2 = (List) ServiceManager.this.detectorMap.get(detectName);
                Object obj = null;
                if (list2 != null) {
                    ServiceManager serviceManager = ServiceManager.this;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(serviceManager.a0((IUnit) next, detectName), unitName)) {
                            obj = next;
                            break;
                        }
                    }
                    obj = (IUnit) obj;
                }
                if (obj != null) {
                    Bundle bundleC = ServiceManager.this.c(detectName);
                    if (bundleC == null) {
                        bundleC = new Bundle();
                    }
                    AIConfig aIConfig = AIConfig.INSTANCE.get(bundleC);
                    aIConfig.setDetectName(detectName);
                    List list3 = (List) ServiceManager.this.detectStateCallback.get(detectName);
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            cp5 cp5Var = (cp5) ((WeakReference) it2.next()).get();
                            if (cp5Var != null) {
                                cp5Var.f(aIConfig, errCode, msg);
                            }
                        }
                    }
                }
            }
            List list4 = (List) ServiceManager.this.detectorMap.get(detectName);
            if (list4 != null) {
                final ServiceManager serviceManager2 = ServiceManager.this;
                final Function1<IUnit, Boolean> function1 = new Function1<IUnit, Boolean>() { // from class: com.oplus.aiunit.core.service.ServiceManager$UnitStatusProxy$onFailSpec$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull IUnit it3) {
                        Intrinsics.checkNotNullParameter(it3, "it");
                        return Boolean.valueOf(Intrinsics.areEqual(serviceManager2.d0(it3, detectName), unitName) || !serviceManager2.c0(it3));
                    }
                };
                list4.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.g4i
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ServiceManager.UnitStatusProxy.onFailSpec$lambda$5(function1, obj2);
                    }
                });
            }
            Collection collection = (Collection) ServiceManager.this.detectorMap.get(detectName);
            if ((collection == null || collection.isEmpty()) && (list = (List) ServiceManager.this.detectStateCallback.get(detectName)) != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    cp5 cp5Var2 = (cp5) ((WeakReference) it3.next()).get();
                    if (cp5Var2 != null) {
                        cp5Var2.c(detectName, errCode, msg);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onStart(@NotNull IUnit unit, @NotNull String detectName) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            o1.f("ServiceManager", "onStart: unit = " + unit + ", detectName = " + detectName);
            ServiceManager.this.isUnitActive = Boolean.TRUE;
            ServiceManager.this.S(detectName, unit);
        }

        @Override // com.oplus.aiunit.core.callback.IUnitStatusListener
        public void onStop(@NotNull String detectName) {
            Intrinsics.checkNotNullParameter(detectName, "detectName");
            o1.n("ServiceManager", "onStop: detectName = " + detectName);
            ServiceManager.this.isUnitActive = Boolean.FALSE;
            ServiceManager.this.detectorMap.remove(detectName);
            List list = (List) ServiceManager.this.detectStateCallback.get(detectName);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    cp5 cp5Var = (cp5) ((WeakReference) it.next()).get();
                    if (cp5Var != null) {
                        cp5Var.d(detectName);
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/core/service/ServiceManager$b", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements ServiceConnection {

        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/core/service/ServiceManager$b$a", "Lcom/oplus/aiunit/vision/gu0;", "", "onSuccess", "()V", "", "code", "onFail", "(I)V", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class a implements gu0 {
            public final /* synthetic */ ServiceManager a;

            public a(ServiceManager serviceManager) {
                this.a = serviceManager;
            }

            @Override // com.oplus.aiunit.vision.gu0
            public void onFail(int code) {
                this.a.k0(ErrorCode.kErrorAuthorizeFail.value());
                this.a.X();
            }

            @Override // com.oplus.aiunit.vision.gu0
            public void onSuccess() {
                this.a.m0();
            }
        }

        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0111 A[Catch: RemoteException -> 0x00c7, TRY_LEAVE, TryCatch #2 {RemoteException -> 0x00c7, blocks: (B:23:0x008e, B:25:0x00a2, B:29:0x00c9, B:31:0x00e2, B:33:0x00eb, B:34:0x00f1, B:36:0x00f7, B:38:0x00ff, B:40:0x0106, B:41:0x0111), top: B:52:0x008e }] */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onServiceConnected(@Nullable ComponentName name, @Nullable IBinder service) throws RemoteException {
            IService iService;
            boolean z;
            ParamPackage paramPackageU;
            int paramInt;
            o1.f("ServiceManager", "onServiceConnected");
            ServiceManager.this.mainHandler.removeMessages(100);
            Object obj = ServiceManager.this.serviceLock;
            ServiceManager serviceManager = ServiceManager.this;
            synchronized (obj) {
                try {
                    serviceManager.mService = IService.Stub.asInterface(service);
                    serviceManager.serviceLatch.countDown();
                    iService = serviceManager.mService;
                    if (iService == null) {
                        o1.c("ServiceManager", "current app can't get service, please check permission");
                        z = true;
                    } else {
                        z = false;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                ServiceManager.this.k0(ErrorCode.kErrorAuthorizeFail.value());
                ServiceManager.this.X();
                return;
            }
            if (iService != null) {
                try {
                    IBinder iBinderAsBinder = iService.asBinder();
                    if (iBinderAsBinder != null) {
                        iBinderAsBinder.linkToDeath(ServiceManager.this, 0);
                    }
                } catch (RemoteException e) {
                    o1.c("ServiceManager", "linkToDeath failed: " + e.getMessage());
                    ServiceManager.this.k0(ErrorCode.kErrorInvalidServiceState.value());
                    ServiceManager.this.X();
                    return;
                }
            }
            try {
                paramPackageU = ServiceManager.this.U();
                paramInt = paramPackageU.getParamInt("package::error_code");
            } catch (RemoteException e2) {
                o1.c("ServiceManager", "onServiceConnected exception: " + e2.getMessage());
            }
            if (paramInt != ErrorCode.kErrorNone.value()) {
                o1.c("ServiceManager", "authorizeAfterConnect failed, code = " + paramInt);
                ServiceManager.this.serviceLatch.countDown();
                ServiceManager.this.k0(paramInt);
                ServiceManager.this.X();
                return;
            }
            boolean paramBoolean = paramPackageU.getParamBoolean("package::aiunit_ocs_switch");
            o1.f("ServiceManager", "onServiceConnected serverOcsAuthEnable = " + paramBoolean);
            if (paramBoolean) {
                ju0 ju0Var = ServiceManager.this.authClient;
                ju0 ju0Var2 = null;
                if (ju0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authClient");
                    ju0Var = null;
                }
                if (ju0Var.f()) {
                    ju0 ju0Var3 = ServiceManager.this.authClient;
                    if (ju0Var3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("authClient");
                    } else {
                        ju0Var2 = ju0Var3;
                    }
                    ju0Var2.d(new a(ServiceManager.this));
                } else {
                    ServiceManager.this.m0();
                }
            }
            ServiceManager.this.w0(ConnectState.CONNECTED);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@Nullable ComponentName name) {
            o1.n("ServiceManager", "onServiceDisconnected");
            ServiceManager.this.detectorMap.clear();
            if (ServiceManager.this.isConnected()) {
                ServiceManager.this.o0();
            }
            ServiceManager.this.w0(ConnectState.DISCONNECT);
            ServiceManager.this.x0();
        }
    }

    public ServiceManager() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = executorServiceNewSingleThreadExecutor;
        this.serviceConnection = new b();
    }

    public static /* synthetic */ IUnit Q(ServiceManager serviceManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return serviceManager.P(str, z);
    }

    public static final void f0(jx3 jx3Var) {
        if (jx3Var != null) {
            jx3Var.b();
        }
    }

    public static final void g0(jx3 jx3Var) {
        if (jx3Var != null) {
            jx3Var.g();
        }
    }

    public static final boolean j0(ServiceManager this$0, Message msg) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 100) {
            this$0.e0();
            return true;
        }
        o1.n("ServiceManager", "handleMessage no usable msg for " + msg.what);
        return true;
    }

    public static final void l0(List cList, int i) {
        Intrinsics.checkNotNullParameter(cList, "$cList");
        Iterator it = cList.iterator();
        while (it.hasNext()) {
            ((jx3) it.next()).a(i);
        }
    }

    public static final void n0(List cList) {
        Intrinsics.checkNotNullParameter(cList, "$cList");
        Iterator it = cList.iterator();
        while (it.hasNext()) {
            ((jx3) it.next()).b();
        }
    }

    public static final void p0(List cList) {
        Intrinsics.checkNotNullParameter(cList, "$cList");
        Iterator it = cList.iterator();
        while (it.hasNext()) {
            ((jx3) it.next()).onServiceDisconnect();
        }
    }

    public static final boolean r0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    public static final boolean t0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    public static final boolean u0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    public final IUnit P(String detectName, boolean removeDestroy) {
        if (removeDestroy) {
            s0(detectName);
        }
        List<IUnit> list = this.detectorMap.get(detectName);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public void R(@NotNull jx3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!W(callback)) {
            this.connectionCallbackList.add(new WeakReference<>(callback));
        }
        o1.f("ServiceManager", "addCallback: size = " + this.connectionCallbackList.size());
    }

    public final void S(final String detectName, final IUnit unit) {
        v0(detectName, new Function0<Unit>() { // from class: com.oplus.aiunit.core.service.ServiceManager$addUnit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List list = (List) this.this$0.detectorMap.get(detectName);
                if (list == null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(unit);
                    this.this$0.detectorMap.put(detectName, copyOnWriteArrayList);
                    o1.a("ServiceManager", "addUnit first [" + detectName + " - " + this.this$0.a0(unit, detectName) + "]. " + unit);
                    return;
                }
                String strD0 = this.this$0.d0(unit, detectName);
                if (list.contains(unit)) {
                    return;
                }
                ServiceManager serviceManager = this.this$0;
                String str = detectName;
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (Intrinsics.areEqual(serviceManager.d0((IUnit) it.next(), str), strD0)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    list.add(unit);
                    o1.a("ServiceManager", "addUnit new [" + detectName + " - " + this.this$0.a0(unit, detectName) + "]. " + unit);
                    return;
                }
                list.set(i, unit);
                o1.a("ServiceManager", "addUnit replace [" + detectName + " - " + this.this$0.a0(unit, detectName) + "]. " + unit);
            }
        });
    }

    public int T(@Nullable ParamPackage paramPackage) {
        int iAuthorize;
        o1.f("ServiceManager", "authorize");
        synchronized (this.serviceLock) {
            try {
                try {
                    IService iService = this.mService;
                    iAuthorize = iService != null ? iService.authorize(paramPackage) : ErrorCode.kErrorInvalidServiceState.value();
                } catch (RemoteException e) {
                    o1.c("ServiceManager", "Authorize failed: " + e.getMessage());
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iAuthorize;
    }

    @NotNull
    public final ParamPackage U() {
        o1.a("ServiceManager", "authorizeAfterConnect");
        int iValue = ErrorCode.kErrorNone.value();
        ParamPackage paramPackage = new ParamPackage();
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Bundle bundleC = p1.c(context);
        Set<String> setKeySet = bundleC.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            paramPackage.setParam(str, bundleC.get(str));
        }
        paramPackage.setParam("package::start_time", Long.valueOf(this.timeMonitor.getStartTime()));
        paramPackage.setParam("package::cost_time", Long.valueOf(this.timeMonitor.d()));
        try {
            iValue = T(paramPackage);
        } catch (RemoteException e) {
            o1.c("ServiceManager", "authorizeAfterConnect occurred error. " + e.getMessage());
        }
        paramPackage.setParam("package::error_code", Integer.valueOf(iValue));
        return paramPackage;
    }

    @SuppressLint({"InlinedApi"})
    public final void V(ServiceType type) {
        Intent intent = new Intent();
        String str = type == ServiceType.OCRSERVICE ? "com.coloros.ocrservice" : "com.oplus.aiunit";
        this.serviceType = type;
        Context context = null;
        if (this.serviceProtocol == 0) {
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            this.serviceProtocol = p1.d(context2, str);
        }
        intent.setComponent(new ComponentName(str, "com.oplus.aiunit.core.AIUnitService"));
        intent.setAction("oplus.intent.action.AIUNIT_SERVICE");
        Context context3 = this.context;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        intent.setType(context3.getPackageName());
        String str2 = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault()).format(Calendar.getInstance().getTime());
        if (cg0.b()) {
            intent.setIdentifier(str2);
        }
        Context context4 = this.context;
        if (context4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context4 = null;
        }
        intent.putExtras(p1.c(context4));
        o1 o1Var = o1.a;
        if (o1Var.e() || o1Var.h()) {
            Context context5 = this.context;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context5 = null;
            }
            o1.j("ServiceManager", "start connect " + new Triple(type, str, Integer.valueOf(s1.g(context5, str))) + " protocol = " + this.serviceProtocol + " at " + str2);
        }
        o1.f("ServiceManager", "connectService before bindService type:" + type);
        this.timeMonitor.b();
        Context context6 = this.context;
        if (context6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        } else {
            context = context6;
        }
        context.bindService(intent, 513, this.executor, this.serviceConnection);
        w0(ConnectState.CONNECTING);
        this.mainHandler.removeMessages(100);
        this.mainHandler.sendEmptyMessageDelayed(100, 4000L);
    }

    public final boolean W(jx3 callback) {
        List<WeakReference<jx3>> list = this.connectionCallbackList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == callback) {
                return true;
            }
        }
        return false;
    }

    public synchronized void X() {
        o1.f("ServiceManager", "destroy: state = " + this.connectState + ", connect size = " + this.connectionCallbackList.size());
        if (this.connectionCallbackList.size() > 1) {
            o1.f("ServiceManager", "skip destroy: current connect size > 1");
            return;
        }
        if (!i0()) {
            w0(ConnectState.DISCONNECT);
            o0();
            x0();
            this.mainHandler.removeMessages(100);
            this.detectorMap.clear();
            this.detectStateCallback.clear();
            q0();
            ju0 ju0Var = this.authClient;
            if (ju0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authClient");
                ju0Var = null;
            }
            ju0Var.g();
        }
    }

    public final IUnit Y(final String detectName, final ParamPackage param) {
        return (IUnit) v0(detectName, new Function0<IUnit>() { // from class: com.oplus.aiunit.core.service.ServiceManager$driveUnit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final IUnit invoke() {
                boolean z = true;
                IUnit iUnitP = this.this$0.P(detectName, true);
                if (iUnitP == null) {
                    try {
                        ParamPackage paramPackage = param;
                        if (paramPackage == null) {
                            o1.n("ServiceManager", "driveUnit create new param!");
                            paramPackage = new ParamPackage();
                        }
                        Context context = this.this$0.context;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        paramPackage.setParam("package::package_name", context.getPackageName());
                        Context context2 = this.this$0.context;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = null;
                        }
                        paramPackage.setParam("package::package_version", Integer.valueOf(s1.f(context2)));
                        paramPackage.setParam("package::sdk_version", Integer.valueOf(p1.b()));
                        paramPackage.setParam("package::sdk_version_name", "2.0.7-betad58795f");
                        paramPackage.setParam("package::unit_name", detectName);
                        paramPackage.setParam("package::unit_listener", this.this$0.unitStatusProxy);
                        IService iServiceB0 = this.this$0.b0();
                        String str = detectName;
                        o1 o1Var = o1.a;
                        if (o1Var.i() || o1Var.e()) {
                            StringBuilder sb = new StringBuilder("driveUnit ");
                            sb.append(str);
                            sb.append(' ');
                            sb.append(paramPackage);
                            sb.append(". init = ");
                            sb.append(iServiceB0 != null);
                            o1.k("ServiceManager", sb.toString());
                        }
                        if (iServiceB0 == null) {
                            paramPackage.setParam("package::error_code", Integer.valueOf(ErrorCode.kErrorNotInit.value()));
                        }
                        iUnitP = iServiceB0 != null ? iServiceB0.drive(paramPackage) : null;
                        StringBuilder sb2 = new StringBuilder("driveUnit: success = ");
                        if (iUnitP == null) {
                            z = false;
                        }
                        sb2.append(z);
                        o1.f("ServiceManager", sb2.toString());
                        if (iUnitP != null) {
                            this.this$0.S(detectName, iUnitP);
                        }
                        return iUnitP;
                    } catch (RemoteException e) {
                        o1.d("ServiceManager", "driveUnit " + detectName + " err", e);
                    }
                }
                return iUnitP;
            }
        });
    }

    public final List<jx3> Z() {
        List<WeakReference<jx3>> list = this.connectionCallbackList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jx3 jx3Var = (jx3) ((WeakReference) it.next()).get();
            if (jx3Var != null) {
                arrayList.add(jx3Var);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public synchronized void a(@NotNull Context context, @Nullable final jx3 callback, @NotNull ServiceType type) {
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            if (context instanceof Application) {
                this.context = context;
            } else {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.context = applicationContext;
            }
            if (callback != null) {
                R(callback);
            }
            if (this.authClient == null) {
                Context context2 = this.context;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                this.authClient = new ju0(context2);
            }
            if (isConnected()) {
                o1.f("ServiceManager", "init with service has connected.");
                this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.t3i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceManager.f0(callback);
                    }
                });
            } else if (h0()) {
                o1.f("ServiceManager", "init with service is connecting.");
                this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.v3i
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceManager.g0(callback);
                    }
                });
            } else if (i0()) {
                o1.f("ServiceManager", "init with service is isDisconnect. type:" + type);
                V(type);
            } else {
                o1.f("ServiceManager", "init else type:" + type);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String a0(IUnit iUnit, String str) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(iUnit.getName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        String str2 = (String) objM4889constructorimpl;
        return str2 == null ? str : str2;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public void b(@NotNull final jx3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<WeakReference<jx3>> list = this.connectionCallbackList;
        final Function1<WeakReference<jx3>, Boolean> function1 = new Function1<WeakReference<jx3>, Boolean>() { // from class: com.oplus.aiunit.core.service.ServiceManager$removeConnectionCallback$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull WeakReference<jx3> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                jx3 jx3Var = weakReference.get();
                return Boolean.valueOf(jx3Var == null || jx3Var == callback);
            }
        };
        list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.c4i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ServiceManager.r0(function1, obj);
            }
        });
        if (this.connectionCallbackList.isEmpty()) {
            o1.f("ServiceManager", "remove: connectionCallbackList is empty, could destroy");
            X();
        }
    }

    public final IService b0() {
        synchronized (this.serviceLock) {
            if (this.mService != null) {
                return this.mService;
            }
            o1.n("ServiceManager", "getService: service is invalid, need to rebind");
            if (!Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                if (this.serviceLatch.getCount() <= 0) {
                    this.serviceLatch = new CountDownLatch(1);
                }
                V(this.serviceType);
                try {
                    this.serviceLatch.await(4000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    o1.c("ServiceManager", "getService connect wait exception. " + e.getMessage());
                }
            }
            Unit unit = Unit.INSTANCE;
            return this.mService;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        IBinder iBinderAsBinder;
        o1.n("ServiceManager", "binderDied");
        w0(ConnectState.DISCONNECT);
        o0();
        synchronized (this.serviceLock) {
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    IService iService = this.mService;
                    Result.m4889constructorimpl((iService == null || (iBinderAsBinder = iService.asBinder()) == null) ? null : Boolean.valueOf(iBinderAsBinder.unlinkToDeath(this, 0)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                ju0 ju0Var = this.authClient;
                if (ju0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authClient");
                    ju0Var = null;
                }
                ju0Var.g();
                this.detectorMap.clear();
                this.mService = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    @Nullable
    public Bundle c(@NotNull String detectName) {
        Object objM4889constructorimpl;
        Bundle bundle;
        IUnit iUnitP;
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (!p1.g(this.serviceProtocol) || (iUnitP = P(detectName, true)) == null) {
                bundle = null;
            } else {
                bundle = new Bundle();
                iUnitP.getRunningInfo(bundle);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(bundle);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            o1.d("ServiceManager", "getRunningUnitInfo " + detectName + " err", thM4892exceptionOrNullimpl);
        }
        return (Bundle) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final boolean c0(IUnit unit) {
        try {
            if (!p1.f(this.serviceProtocol)) {
                return true;
            }
            o1 o1Var = o1.a;
            if (o1Var.e() || o1Var.h()) {
                o1.j("ServiceManager", "getUnitActiveCompat isAIGCCloud isUnitActive:" + this.isUnitActive);
            }
            Boolean bool = this.isUnitActive;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean zIsActive = unit.isActive();
            this.isUnitActive = Boolean.valueOf(zIsActive);
            return zIsActive;
        } catch (DeadObjectException e) {
            o1.c("ServiceManager", "getUnitActiveCompat DeadObjectException " + e.getMessage());
            return false;
        } catch (Throwable th) {
            o1.c("ServiceManager", "getUnitActiveCompat " + unit + " call isActive err. " + th.getMessage());
            return true;
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean d(@NotNull String detectName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        return P(detectName, true) != null;
    }

    public final String d0(IUnit unit, String detectName) {
        String name;
        try {
            if (p1.f(this.serviceProtocol) && (name = unit.getName()) != null && name.length() != 0) {
                Intrinsics.checkNotNull(name);
                return name;
            }
        } catch (Throwable th) {
            o1.c("ServiceManager", "getUnitNameCompat " + detectName + " err. " + th.getMessage());
        }
        return detectName;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int e(@Nullable ConfigPackage configPackage, @NotNull String detectName, @Nullable cp5 detectStateCallback) {
        ParamPackage paramPackage;
        ParamPackage paramPackage2;
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        o1.f("ServiceManager", "driveAndAttach " + detectName);
        y0(detectName, detectStateCallback);
        IUnit iUnitY = Y(detectName, configPackage != null ? configPackage.getParamPackage() : null);
        int iValue = (configPackage == null || (paramPackage2 = configPackage.getParamPackage()) == null) ? ErrorCode.kErrorNone.value() : paramPackage2.getParamInt("package::error_code");
        o1.f("ServiceManager", "driveAndAttach " + detectName + " driveCode: " + iValue);
        ErrorCode errorCode = ErrorCode.kErrorNone;
        if (iValue == errorCode.value()) {
            iValue = iUnitY != null ? iUnitY.attach(configPackage) : (configPackage == null || (paramPackage = configPackage.getParamPackage()) == null) ? ErrorCode.kErrorNotReady.value() : paramPackage.getParamInt("package::error_code");
        }
        o1.f("ServiceManager", "driveAndAttach " + detectName + " attachCode: " + iValue + ", unit: " + iUnitY);
        if (iUnitY == null || iValue != errorCode.value()) {
            this.detectorMap.remove(detectName);
            if (detectStateCallback != null) {
                detectStateCallback.c(detectName, iValue, "driveAndAttach failed");
            }
        } else if (p1.o(this.serviceProtocol)) {
            Bundle bundleC = c(detectName);
            if (bundleC == null) {
                bundleC = new Bundle();
            }
            if (detectStateCallback != null) {
                AIConfig aIConfig = AIConfig.INSTANCE.get(bundleC);
                aIConfig.setDetectName(detectName);
                detectStateCallback.e(aIConfig);
                return iValue;
            }
        } else if (detectStateCallback != null) {
            detectStateCallback.onStart();
            return iValue;
        }
        return iValue;
    }

    public final void e0() {
        if (h0()) {
            o1.c("ServiceManager", "handleConnectTimeout");
            w0(ConnectState.DISCONNECT);
            k0(ErrorCode.kErrorTimeOut.value());
        }
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean f(@NotNull String detectName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        boolean z = this.detectorMap.remove(detectName) != null;
        o1.a("ServiceManager", "removeUnit: detectName = " + detectName + ", result = " + z);
        return z;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int g(@Nullable FramePackage framePackage, @NotNull String detectName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        IUnit iUnitQ = Q(this, detectName, false, 2, null);
        if (iUnitQ == null) {
            if (framePackage != null) {
                framePackage.setErrorCode(ErrorCode.kErrorDetectNotInit);
            }
            if (framePackage != null) {
                framePackage.setParam("ai::key::process_retry", 1);
            }
            StringBuilder sb = new StringBuilder("process failed: ");
            sb.append(detectName);
            sb.append(", errCode = ");
            ErrorCode errorCode = ErrorCode.kErrorDetectNotInit;
            sb.append(errorCode);
            o1.n("ServiceManager", sb.toString());
            return errorCode.value();
        }
        if (!p1.n(this.serviceProtocol) && p1.f(this.serviceProtocol) && Intrinsics.areEqual(this.isUnitActive, Boolean.FALSE)) {
            s0(detectName);
            if (framePackage != null) {
                framePackage.setErrorCode(ErrorCode.kErrorDetectNotAvailable);
            }
            if (framePackage != null) {
                framePackage.setParam("ai::key::process_retry", 1);
            }
            o1.n("ServiceManager", "process " + detectName + " isActive = " + this.isUnitActive + '!');
            return ErrorCode.kErrorDetectNotAvailable.value();
        }
        o1 o1Var = o1.a;
        if (o1Var.e() || o1Var.h()) {
            StringBuilder sb2 = new StringBuilder("process ");
            sb2.append(detectName);
            sb2.append(' ');
            sb2.append(framePackage != null ? framePackage.getParamPackage() : null);
            sb2.append(". acquire = ");
            sb2.append(iUnitQ);
            o1.j("ServiceManager", sb2.toString());
        }
        if (framePackage != null) {
            framePackage.setParam("ai::key::process_service_protocol", Integer.valueOf(this.serviceProtocol));
        }
        int iProcess = iUnitQ.process(framePackage);
        if (p1.n(this.serviceProtocol) && iProcess != ErrorCode.kErrorNone.value()) {
            s0(detectName);
            ErrorCode errorCodeFind = ErrorCode.find(iProcess);
            if (framePackage != null) {
                framePackage.setErrorCode(errorCodeFind);
            }
            if (o1Var.e() || o1Var.h()) {
                o1.j("ServiceManager", "process: code:" + iProcess + " getRunningInfo errCode = " + iProcess);
            }
        }
        return iProcess;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public boolean h(@NotNull String name, @NotNull final cp5 callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<WeakReference<cp5>> list = this.detectStateCallback.get(name);
        if (list == null) {
            return false;
        }
        final Function1<WeakReference<cp5>, Boolean> function1 = new Function1<WeakReference<cp5>, Boolean>() { // from class: com.oplus.aiunit.core.service.ServiceManager$removeStateCallback$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull WeakReference<cp5> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
                cp5 cp5Var = weakReference.get();
                return Boolean.valueOf(cp5Var == null || cp5Var == callback);
            }
        };
        return list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.r3i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ServiceManager.u0(function1, obj);
            }
        });
    }

    public final synchronized boolean h0() {
        return this.connectState == ConnectState.CONNECTING;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public int i(@Nullable final String configUuid, @NotNull final String detectName) {
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        Integer num = (Integer) v0(detectName, new Function0<Integer>() { // from class: com.oplus.aiunit.core.service.ServiceManager$detach$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                IUnit iUnitQ = ServiceManager.Q(this.this$0, detectName, false, 2, null);
                int iDetach = iUnitQ != null ? iUnitQ.detach(configUuid) : ErrorCode.kErrorInvalidServiceState.value();
                o1.f("ServiceManager", "detach " + detectName + " errCode: " + iDetach);
                this.this$0.f(detectName);
                return Integer.valueOf(iDetach);
            }
        });
        return num != null ? num.intValue() : ErrorCode.kErrorNone.value();
    }

    public final synchronized boolean i0() {
        return this.connectState == ConnectState.DISCONNECT;
    }

    @Override // com.oplus.aiunit.core.service.IServiceManager
    public synchronized boolean isConnected() {
        return this.connectState == ConnectState.CONNECTED;
    }

    public final void k0(final int err) {
        final List<jx3> listZ = Z();
        this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.d4i
            @Override // java.lang.Runnable
            public final void run() {
                ServiceManager.l0(listZ, err);
            }
        });
    }

    public final void m0() {
        final List<jx3> listZ = Z();
        this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.e4i
            @Override // java.lang.Runnable
            public final void run() {
                ServiceManager.n0(listZ);
            }
        });
    }

    public final void o0() {
        final List<jx3> listZ = Z();
        this.executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.b4i
            @Override // java.lang.Runnable
            public final void run() {
                ServiceManager.p0(listZ);
            }
        });
    }

    public final void q0() {
        this.connectionCallbackList.clear();
    }

    public final void s0(String detectName) {
        List<IUnit> list = this.detectorMap.get(detectName);
        if (list != null) {
            final Function1<IUnit, Boolean> function1 = new Function1<IUnit, Boolean>() { // from class: com.oplus.aiunit.core.service.ServiceManager$removeDestroyUnit$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull IUnit it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!this.this$0.c0(it));
                }
            };
            list.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.x3i
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ServiceManager.t0(function1, obj);
                }
            });
        }
    }

    public final <T> T v0(String id, Function0<? extends T> action) {
        Object obj;
        T tInvoke;
        synchronized (this.lockMap) {
            try {
                obj = this.lockMap.get(id);
                if (obj == null) {
                    obj = new Object();
                    this.lockMap.put(id, obj);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (obj) {
            tInvoke = action.invoke();
        }
        return tInvoke;
    }

    public final synchronized void w0(ConnectState state) {
        this.connectState = state;
    }

    public final void x0() {
        synchronized (this.serviceLock) {
            IService iService = this.mService;
            if (iService != null) {
                o1.f("ServiceManager", "unbind");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    IBinder iBinderAsBinder = iService.asBinder();
                    Result.m4889constructorimpl(iBinderAsBinder != null ? Boolean.valueOf(iBinderAsBinder.unlinkToDeath(this, 0)) : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Context context = this.context;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    context.unbindService(this.serviceConnection);
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                this.mService = null;
            }
        }
    }

    public final void y0(String detectName, cp5 callback) {
        if (callback != null) {
            List<WeakReference<cp5>> list = this.detectStateCallback.get(detectName);
            if (list == null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(new WeakReference(callback));
                this.detectStateCallback.put(detectName, copyOnWriteArrayList);
            } else {
                if (!list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((WeakReference) it.next()).get() == callback) {
                            return;
                        }
                    }
                }
                list.add(new WeakReference<>(callback));
            }
        }
    }
}
