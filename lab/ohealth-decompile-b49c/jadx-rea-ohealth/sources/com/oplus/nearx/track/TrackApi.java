package com.oplus.nearx.track;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.EventTimer;
import com.oplus.aiunit.vision.TrackEvent;
import com.oplus.aiunit.vision.fvg;
import com.oplus.aiunit.vision.khg;
import com.oplus.aiunit.vision.l5l;
import com.oplus.aiunit.vision.li0;
import com.oplus.aiunit.vision.m17;
import com.oplus.aiunit.vision.mm8;
import com.oplus.aiunit.vision.nv9;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.od5;
import com.oplus.aiunit.vision.ose;
import com.oplus.aiunit.vision.p17;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.qpn;
import com.oplus.aiunit.vision.qr9;
import com.oplus.aiunit.vision.ts9;
import com.oplus.aiunit.vision.uj3;
import com.oplus.aiunit.vision.upn;
import com.oplus.aiunit.vision.yrn;
import com.oplus.aiunit.vision.zr9;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.internal.balance.TrackBalanceManager;
import com.oplus.nearx.track.internal.common.AppLifeManager;
import com.oplus.nearx.track.internal.common.TrackEnv;
import com.oplus.nearx.track.internal.common.content.ContextManager;
import com.oplus.nearx.track.internal.common.content.DefaultApkBuildInfo;
import com.oplus.nearx.track.internal.common.ntp.NtpHelper;
import com.oplus.nearx.track.internal.record.TrackBean;
import com.oplus.nearx.track.internal.record.TrackRecordManager;
import com.oplus.nearx.track.internal.remoteconfig.RemoteAppConfigManager;
import com.oplus.nearx.track.internal.remoteconfig.RemoteGlobalConfigManager;
import com.oplus.nearx.track.internal.storage.db.TrackCommonDbManager;
import com.oplus.nearx.track.internal.storage.db.TrackDbManager;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.nearx.track.internal.storage.sp.SharePreferenceHelper;
import com.oplus.nearx.track.internal.utils.Logger;
import com.oplus.nearx.track.internal.utils.NetworkUtil;
import com.oplus.nearx.track.internal.utils.TrackTypeHelper;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Z2\u00020\u0001:\u0004z{DGB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\u00162\u0014\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u00160!H\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J1\u00103\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000102¢\u0006\u0004\b3\u00104J3\u00107\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b9\u0010\u000bJ\u0015\u0010;\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\t¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b=\u0010\u000bJ\u0015\u0010?\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\t¢\u0006\u0004\b?\u0010<J\u000f\u0010@\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b@\u0010\u000bR\u0018\u0010C\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010K\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010E\u001a\u0004\bH\u0010\b\"\u0004\bI\u0010JR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010W\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bY\u0010N\u001a\u0004\bZ\u0010[R\u001b\u0010^\u001a\u00020\u000f8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\b]\u0010\u0011R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010N\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bd\u0010N\u001a\u0004\be\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010i\u001a\u0004\bj\u0010kR\u001b\u0010p\u001a\u00020m8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010N\u001a\u0004\bn\u0010oR\"\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010tR\u0016\u0010x\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\by\u00103\u001a\u0004\bd\u0010\u000e¨\u0006|"}, d2 = {"Lcom/oplus/nearx/track/TrackApi;", "", "", "appId", "<init>", "(J)V", "", "g", "()Z", "", "j", "()Ljava/lang/String;", "k", "r", "()J", "Lcom/oplus/aiunit/vision/khg;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/khg;", "Lcom/oplus/nearx/track/TrackApi$Config;", DBTableConstants.BreathRateTable.CONFIG, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/nearx/track/TrackApi$Config;)Z", "", "G", "(Lcom/oplus/nearx/track/TrackApi$Config;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "Lcom/oplus/aiunit/vision/qr9;", "process", "D", "(Lcom/oplus/aiunit/vision/qr9;)V", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/qr9;", "Lkotlin/Function1;", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "callback", "n", "(Lkotlin/jvm/functions/Function1;)V", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "eventGroup", "eventId", "Lorg/json/JSONObject;", "properties", "K", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/oplus/nearx/track/TrackApi$c;", "callBack", "L", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lcom/oplus/nearx/track/TrackApi$c;)V", CmcdData.STREAM_TYPE_LIVE, "userId", UserInfo.SEX_FEMALE, "(Ljava/lang/String;)V", "z", "customClientId", "C", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "cacheAppConfig", "b", "Z", "isInit", "c", "B", ExifInterface.LONGITUDE_EAST, "(Z)V", "isFirstRequestEventRule", "Lcom/oplus/aiunit/vision/qpn;", "d", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/qpn;", "collector", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/kpn;", "Lcom/oplus/aiunit/vision/v07;", "e", "Ljava/util/concurrent/ConcurrentHashMap;", "trackTimerMap", "Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;", "f", "w", "()Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;", "trackDbManager", "t", "recordCountManager", "Lcom/oplus/nearx/track/internal/record/TrackRecordManager;", "x", "()Lcom/oplus/nearx/track/internal/record/TrackRecordManager;", "trackRecordManager", "Lcom/oplus/aiunit/vision/nx9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "y", "()Lcom/oplus/aiunit/vision/nx9;", "trackUploadManager", "Lcom/oplus/aiunit/vision/nv9;", "Lcom/oplus/aiunit/vision/nv9;", "u", "()Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "v", "()Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;", "trackBalanceManager", "Lkotlin/Pair;", "Lkotlin/Pair;", "keyAndSecret", "Ljava/lang/String;", "cacheUserId", "cacheClientId", "cacheCustomClientId", "maxCacheSize", "q", "Companion", "Config", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class TrackApi {
    public static boolean u;

    /* renamed from: a, reason: from kotlin metadata */
    public AppConfig cacheAppConfig;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isInit;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isFirstRequestEventRule;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final nv9 remoteConfigManager;

    /* renamed from: m, reason: from kotlin metadata */
    public volatile String cacheUserId;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile String cacheClientId;

    /* renamed from: o, reason: from kotlin metadata */
    public volatile String cacheCustomClientId;

    /* renamed from: q, reason: from kotlin metadata */
    public final long appId;
    public static final /* synthetic */ KProperty[] r = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "collector", "getCollector()Lcom/oplus/nearx/track/TrackExceptionCollector;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "trackDbManager", "getTrackDbManager$core_statistics_release()Lcom/oplus/nearx/track/internal/storage/db/TrackDbManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "recordCountManager", "getRecordCountManager$core_statistics_release()Lcom/oplus/nearx/track/internal/record/RecordCountManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "trackRecordManager", "getTrackRecordManager()Lcom/oplus/nearx/track/internal/record/TrackRecordManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "trackUploadManager", "getTrackUploadManager$core_statistics_release()Lcom/oplus/nearx/track/internal/upload/ITrackUpload;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackApi.class), "trackBalanceManager", "getTrackBalanceManager$core_statistics_release()Lcom/oplus/nearx/track/internal/balance/TrackBalanceManager;"))};

    /* renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static String s = "Track.TrackApi";
    public static final Handler t = new Handler(Looper.getMainLooper());
    public static final a v = new a();

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy collector = LazyKt.lazy(new Function0<qpn>() { // from class: com.oplus.nearx.track.TrackApi$collector$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final qpn invoke() {
            return qpn.a(pf8.m.c(), this.this$0.getAppId());
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    public ConcurrentHashMap<TrackEvent, EventTimer> trackTimerMap = new ConcurrentHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackDbManager = LazyKt.lazy(new Function0<TrackDbManager>() { // from class: com.oplus.nearx.track.TrackApi$trackDbManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TrackDbManager invoke() {
            return new TrackDbManager(this.this$0.getAppId());
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy recordCountManager = LazyKt.lazy(new Function0<khg>() { // from class: com.oplus.nearx.track.TrackApi$recordCountManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final khg invoke() {
            return new khg(this.this$0.w().i());
        }
    });

    /* renamed from: h, reason: from kotlin metadata */
    public final Lazy trackRecordManager = LazyKt.lazy(new Function0<TrackRecordManager>() { // from class: com.oplus.nearx.track.TrackApi$trackRecordManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TrackRecordManager invoke() {
            return new TrackRecordManager(this.this$0.getAppId(), this.this$0.w().i(), this.this$0.getRemoteConfigManager());
        }
    });

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUploadManager = LazyKt.lazy(new Function0<yrn>() { // from class: com.oplus.nearx.track.TrackApi$trackUploadManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final yrn invoke() {
            return new yrn(this.this$0.getAppId(), this.this$0.w().i(), this.this$0.getRemoteConfigManager());
        }
    });

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackBalanceManager = LazyKt.lazy(new Function0<TrackBalanceManager>() { // from class: com.oplus.nearx.track.TrackApi$trackBalanceManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TrackBalanceManager invoke() {
            return new TrackBalanceManager(this.this$0.getAppId(), this.this$0.w().e(), this.this$0.getRemoteConfigManager());
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    public Pair<String, String> keyAndSecret = new Pair<>("", "");

    /* renamed from: p, reason: from kotlin metadata */
    public long maxCacheSize = 33554432;

    @Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/oplus/nearx/track/TrackApi$Companion;", "", "<init>", "()V", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Lcom/oplus/nearx/track/TrackApi$b;", "staticConfig", "", "k", "(Landroid/app/Application;Lcom/oplus/nearx/track/TrackApi$b;)V", CmcdData.STREAM_TYPE_LIVE, "", "appId", "Lcom/oplus/nearx/track/TrackApi;", CmcdData.STREAMING_FORMAT_HLS, "(J)Lcom/oplus/nearx/track/TrackApi;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/nearx/track/TrackApi;", "j", "e", CmcdData.OBJECT_TYPE_MANIFEST, "f", "g", "", "DURATION", "Ljava/lang/String;", "ERROR_MSG_NOT_EMPTY", "TAG", "com/oplus/nearx/track/TrackApi$a", "backGroundListener", "Lcom/oplus/nearx/track/TrackApi$a;", "", "hasFlushAll", "Z", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion() {
        }

        public final void e() {
            AppLifeManager.INSTANCE.a().f(TrackApi.v);
        }

        public final void f() {
            if (pf8.m.k()) {
                upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$Companion$flushAll$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Long[] lArrD = ContextManager.b.d();
                        if (lArrD != null) {
                            for (Long l : lArrD) {
                                TrackApi.INSTANCE.h(l.longValue()).y().d();
                            }
                        }
                    }
                });
            }
        }

        public final void g() {
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$Companion$flushAllWhenNetConnect$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Long[] lArrD = ContextManager.b.d();
                    if (lArrD != null) {
                        for (Long l : lArrD) {
                            long jLongValue = l.longValue();
                            TrackApi.Companion companion = TrackApi.INSTANCE;
                            if (!companion.h(jLongValue).isInit || companion.h(jLongValue).getRemoteConfigManager().m()) {
                                Logger.b(upn.b(), TrackApi.s, "appId=[" + jLongValue + "] isInit = " + companion.h(jLongValue).isInit + ", disableNetConnectedFlush = " + companion.h(jLongValue).getRemoteConfigManager().m(), null, null, 12, null);
                            } else {
                                companion.h(jLongValue).y().d();
                            }
                        }
                    }
                }
            });
        }

        @JvmStatic
        @NotNull
        public final TrackApi h(long appId) {
            return ContextManager.b.b(appId);
        }

        @JvmStatic
        @Nullable
        public final TrackApi i() {
            long j = li0.a;
            if (j == 0) {
                return null;
            }
            return h(j);
        }

        public final void j() {
            NetworkUtil.c.g(pf8.m.c(), new NetworkUtil.b() { // from class: com.oplus.nearx.track.TrackApi$Companion$registerNetworkListener$1
                @Override // com.oplus.nearx.track.internal.utils.NetworkUtil.b
                public void a() {
                    pf8 pf8Var = pf8.m;
                    if (!pf8Var.h()) {
                        Logger.b(upn.b(), TrackApi.s, "SDK has not init, Make sure you have called the TrackApi.staticInit method!", null, null, 12, null);
                        return;
                    }
                    if (pf8Var.k()) {
                        RemoteGlobalConfigManager remoteGlobalConfigManager = RemoteGlobalConfigManager.g;
                        if (!StringsKt.isBlank(remoteGlobalConfigManager.d())) {
                            TrackApi.INSTANCE.g();
                        } else {
                            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$Companion$registerNetworkListener$1$onNetConnectSuccess$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    Long[] lArrD = ContextManager.b.d();
                                    if (lArrD != null) {
                                        for (Long l : lArrD) {
                                            long jLongValue = l.longValue();
                                            TrackApi.Companion companion = TrackApi.INSTANCE;
                                            if (!companion.h(jLongValue).isInit || companion.h(jLongValue).getRemoteConfigManager().j().length() <= 0 || companion.h(jLongValue).getRemoteConfigManager().m()) {
                                                Logger.b(upn.b(), TrackApi.s, "appId=[" + jLongValue + "] onNetConnectSuccess isInit = " + companion.h(jLongValue).isInit + ", disableNetConnectedFlush = " + companion.h(jLongValue).getRemoteConfigManager().m() + ", BziuploadHost = " + companion.h(jLongValue).getRemoteConfigManager().j(), null, null, 12, null);
                                            } else {
                                                companion.h(jLongValue).y().d();
                                            }
                                        }
                                    }
                                }
                            });
                            remoteGlobalConfigManager.c();
                        }
                    }
                }
            });
        }

        @JvmStatic
        @MainThread
        public final void k(@NotNull Application application, @NotNull final b staticConfig) {
            Intrinsics.checkParameterIsNotNull(application, "application");
            Intrinsics.checkParameterIsNotNull(staticConfig, "staticConfig");
            if (application.getApplicationContext() != null) {
                pf8 pf8Var = pf8.m;
                Context applicationContext = application.getApplicationContext();
                Intrinsics.checkExpressionValueIsNotNull(applicationContext, "application.applicationContext");
                pf8Var.n(applicationContext);
            } else {
                pf8.m.n(application);
            }
            upn.d(new Logger(staticConfig.getEnableLog()));
            upn.b().n(staticConfig.getLogHook());
            Logger.b(upn.b(), TrackApi.s, "SDK call the TrackApi.staticInit method!, staticConfig=[" + staticConfig.toString() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            if (staticConfig.getDefaultToDeviceProtectedStorage()) {
                pf8 pf8Var2 = pf8.m;
                pf8Var2.n(uj3.d.a(pf8Var2.c()));
            }
            pf8 pf8Var3 = pf8.m;
            pf8Var3.p(TrackEnv.RELEASE);
            pf8Var3.m(new DefaultApkBuildInfo(pf8Var3.c(), staticConfig.getEnableCacheStdid()));
            pf8Var3.r(TrackApiHelper.INSTANCE.checkUserRegion$core_statistics_release(staticConfig.getRegion()));
            Logger.b(upn.b(), TrackApi.s, "GlobalConfigHelper.region=[" + pf8Var3.i() + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            if (pf8Var3.i().length() == 0) {
                pf8Var3.q(false);
                Logger.d(upn.b(), TrackApi.s, "SDK TrackApi.staticInit fail, because region is empty!", null, null, 12, null);
                return;
            }
            pf8Var3.o(staticConfig.getEnableTrackInCurrentProcess());
            AppLifeManager.Companion aVar = AppLifeManager.INSTANCE;
            aVar.a().m(application);
            m17.b();
            m17.a(aVar.a());
            e();
            TrackTypeHelper.INSTANCE.k();
            upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$Companion$staticInit$1

                @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/nearx/track/TrackApi$Companion$staticInit$1$a", "Lcom/oplus/aiunit/vision/fvg;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
                public static final class a implements fvg {
                    @Override // com.oplus.aiunit.vision.fvg
                    public void a() {
                        Logger loggerB = upn.b();
                        String str = TrackApi.s;
                        StringBuilder sb = new StringBuilder();
                        sb.append("request remoteGlobalConfig success, ntpServerAddress:");
                        RemoteGlobalConfigManager remoteGlobalConfigManager = RemoteGlobalConfigManager.g;
                        sb.append(StringsKt.isBlank(remoteGlobalConfigManager.e()));
                        sb.append(", bizBackupDomain:");
                        sb.append(StringsKt.isBlank(remoteGlobalConfigManager.d()));
                        sb.append(", hasFlushAll:");
                        sb.append(TrackApi.u);
                        Logger.b(loggerB, str, sb.toString(), null, null, 12, null);
                        if (!StringsKt.isBlank(remoteGlobalConfigManager.e())) {
                            Logger.b(upn.b(), TrackApi.s, "initNetTimeAsync when remoteGlobalConfig success and ntpServerAddress is not blank", null, null, 12, null);
                            NtpHelper.e.i(remoteGlobalConfigManager.e());
                        }
                        if (StringsKt.isBlank(remoteGlobalConfigManager.d()) || TrackApi.u) {
                            return;
                        }
                        Logger.b(upn.b(), TrackApi.s, "flushAll when remoteGlobalConfig success and bizBackupDomain is not blank", null, null, 12, null);
                        TrackApi.INSTANCE.f();
                        TrackApi.u = true;
                    }
                }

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
                    if (staticConfig.getEnableTrackSdkCrash()) {
                        l5l.a.a();
                    }
                    TrackApi.INSTANCE.j();
                    RemoteGlobalConfigManager remoteGlobalConfigManager = RemoteGlobalConfigManager.g;
                    RemoteGlobalConfigManager.i(remoteGlobalConfigManager, false, 1, null);
                    remoteGlobalConfigManager.n(new a());
                }
            });
            pf8Var3.q(true);
        }

        @JvmStatic
        @MainThread
        public final void l(@NotNull Application application, @NotNull b staticConfig) {
            Intrinsics.checkParameterIsNotNull(application, "application");
            Intrinsics.checkParameterIsNotNull(staticConfig, "staticConfig");
            if (pf8.m.h()) {
                return;
            }
            Logger.b(upn.b(), TrackApi.s, "SDK call the TrackApi.staticInitIfUninitialized method!", null, null, 12, null);
            k(application, staticConfig);
        }

        public final void m() {
            mm8 mm8VarB = mm8.b();
            Intrinsics.checkExpressionValueIsNotNull(mm8VarB, "HLogManager.getInstance()");
            if (mm8VarB.d()) {
                upn.a(new Function0<Unit>() { // from class: com.oplus.nearx.track.TrackApi$Companion$uploadLog$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Long[] lArrD = ContextManager.b.d();
                        if (lArrD != null) {
                            for (Long l : lArrD) {
                                if (TrackApi.INSTANCE.h(l.longValue()).getRemoteConfigManager().n()) {
                                    mm8.b().a();
                                    return;
                                }
                            }
                        }
                    }
                });
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/nearx/track/TrackApi$a", "Lcom/oplus/aiunit/vision/zr9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements zr9 {
        @Override // com.oplus.aiunit.vision.zr9
        public void a() {
            Companion companion = TrackApi.INSTANCE;
            companion.f();
            companion.m();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/nearx/track/TrackApi$c;", "", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public interface c {
    }

    public TrackApi(long j) {
        this.appId = j;
        this.remoteConfigManager = new RemoteAppConfigManager(j);
    }

    @JvmStatic
    @MainThread
    public static final void H(@NotNull Application application, @NotNull b bVar) {
        INSTANCE.k(application, bVar);
    }

    @JvmStatic
    @MainThread
    public static final void I(@NotNull Application application, @NotNull b bVar) {
        INSTANCE.l(application, bVar);
    }

    @JvmStatic
    @NotNull
    public static final TrackApi q(long j) {
        return INSTANCE.h(j);
    }

    @MainThread
    public final boolean A(@NotNull Config config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        if (!pf8.m.h()) {
            this.isInit = false;
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] SdkVersion=[30421] has not init, Make sure you have called the TrackApi.staticInit method!", null, null, 12, null);
            return this.isInit;
        }
        if (config.b().getFirst().length() == 0) {
            this.isInit = false;
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] SdkVersion=[30421] appKey can't be empty", null, null, 12, null);
            return this.isInit;
        }
        if (config.b().getSecond().length() == 0) {
            this.isInit = false;
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] SdkVersion=[30421] appSecret can't be empty", null, null, 12, null);
            return this.isInit;
        }
        if (this.isInit) {
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] SdkVersion=[30421] You have already called the TrackApi.init method!", null, null, 12, null);
            return this.isInit;
        }
        G(config);
        upn.a(new TrackApi$init$1(this, config));
        this.isInit = true;
        Logger.b(upn.b(), s, "appId=[" + this.appId + "] SdkVersion=[30421] TrackApi.init success!!!", null, null, 12, null);
        return this.isInit;
    }

    /* renamed from: B, reason: from getter */
    public final boolean getIsFirstRequestEventRule() {
        return this.isFirstRequestEventRule;
    }

    public final void C(@NotNull String customClientId) {
        Intrinsics.checkParameterIsNotNull(customClientId, "customClientId");
        if (g()) {
            this.cacheCustomClientId = customClientId;
            SharePreferenceHelper.i(this.appId).c("custom_client_id", customClientId);
        }
    }

    public final void D(@NotNull qr9 process) {
        Intrinsics.checkParameterIsNotNull(process, "process");
        m().c(process);
    }

    public final void E(boolean z) {
        this.isFirstRequestEventRule = z;
    }

    public final void F(@NotNull String userId) {
        Intrinsics.checkParameterIsNotNull(userId, "userId");
        if (g()) {
            this.cacheUserId = userId;
            SharePreferenceHelper.i(this.appId).c("user_id", userId);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void G(@NotNull Config config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        this.keyAndSecret = config.b();
        this.maxCacheSize = config.getMaxCacheSize();
        this.cacheAppConfig = config.a(this.appId);
    }

    public final void J(@NotNull String eventGroup, @NotNull String eventId, @NotNull Map<String, ? extends Object> properties) throws JSONException {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(properties, "properties");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry : properties.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        K(eventGroup, eventId, jSONObject);
    }

    public final void K(@NotNull String eventGroup, @NotNull String eventId, @Nullable JSONObject properties) {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        L(eventGroup, eventId, properties, null);
    }

    public final void L(@NotNull final String eventGroup, @NotNull final String eventId, @Nullable JSONObject properties, @Nullable final c callBack) {
        Intrinsics.checkParameterIsNotNull(eventGroup, "eventGroup");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        if (g()) {
            ose oseVar = ose.a;
            boolean z = !TextUtils.isEmpty(eventGroup);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"eventGroup"}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
            oseVar.a(z, str);
            boolean z2 = !TextUtils.isEmpty(eventId);
            String str2 = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"eventId"}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
            oseVar.a(z2, str2);
            if (properties == null) {
                properties = new JSONObject();
            }
            EventTimer eventTimerRemove = this.trackTimerMap.remove(new TrackEvent(eventGroup, eventId));
            if (eventTimerRemove != null) {
                eventTimerRemove.c(SystemClock.elapsedRealtime());
                long endTime = eventTimerRemove.getEndTime() - eventTimerRemove.getStartTime();
                if (endTime > 0) {
                    synchronized (properties) {
                        properties.put("$duration", endTime);
                    }
                }
            }
            x().g(eventGroup, eventId, properties, new Function5<TrackBean, Integer, Boolean, Boolean, Integer, Unit>(callBack, eventGroup, eventId) { // from class: com.oplus.nearx.track.TrackApi$track$3
                final /* synthetic */ TrackApi.c $callBack;
                final /* synthetic */ String $eventGroup;
                final /* synthetic */ String $eventId;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(5);
                    this.$eventGroup = eventGroup;
                    this.$eventId = eventId;
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(TrackBean trackBean, Integer num, Boolean bool, Boolean bool2, Integer num2) {
                    invoke(trackBean, num.intValue(), bool.booleanValue(), bool2.booleanValue(), num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(@NotNull TrackBean trackBean, int i, boolean z3, boolean z4, int i2) {
                    Intrinsics.checkParameterIsNotNull(trackBean, "trackBean");
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    booleanRef.element = z3;
                    if (z3) {
                        Logger.l(upn.b(), "TrackRecord", "appId=[" + this.this$0.getAppId() + "], result=[success:true, msg:\"record ok\"], data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                        this.this$0.y().b(i, trackBean.getUpload_type(), trackBean.getData_type());
                        return;
                    }
                    if (i2 == -200 || i2 == -101) {
                        pf8 pf8Var = pf8.m;
                        if (pf8Var.k() && NetworkUtil.c.d(pf8Var.c())) {
                            Logger.l(upn.b(), "TrackRecord", "appId=[" + this.this$0.getAppId() + "], send flushWithTrackBean message when event save database failed, data=[" + trackBean + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
                            this.this$0.y().c(trackBean);
                            booleanRef.element = true;
                            return;
                        }
                    }
                    Logger loggerB = upn.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append("appId=[");
                    sb.append(this.this$0.getAppId());
                    sb.append("], isCtaOpen=");
                    pf8 pf8Var2 = pf8.m;
                    sb.append(pf8Var2.k());
                    sb.append(", isNetworkConnected=");
                    sb.append(NetworkUtil.c.d(pf8Var2.c()));
                    sb.append(", result=[success:false, errorCode:");
                    sb.append(i2);
                    sb.append("], data=[");
                    sb.append(trackBean);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    Logger.d(loggerB, "TrackRecord", sb.toString(), null, null, 12, null);
                }
            });
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(TrackApi.class, other != null ? other.getClass() : null)) {
            return false;
        }
        long j = this.appId;
        if (other != null) {
            return j == ((TrackApi) other).appId;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.TrackApi");
    }

    public final boolean g() {
        if (!pf8.m.h()) {
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] SDK has not init, Make sure you have called the TrackApi.staticInit method!", null, null, 12, null);
            return false;
        }
        if (this.isInit) {
            return true;
        }
        Logger.b(upn.b(), s, "appId=[" + this.appId + "] You have to call the TrackApi.init method first!", null, null, 12, null);
        return false;
    }

    @Deprecated(message = "reference realtime track")
    public final void h() {
        if (g()) {
            if (!this.remoteConfigManager.p()) {
                Logger.b(upn.b(), s, "appId=[" + this.appId + "] flush switch is off", null, null, 12, null);
                return;
            }
            Logger.b(upn.b(), s, "appId=[" + this.appId + "] 主动调用flush api 触发上报", null, null, 12, null);
            y().d();
        }
    }

    public int hashCode() {
        return Long.hashCode(this.appId);
    }

    /* renamed from: i, reason: from getter */
    public final long getAppId() {
        return this.appId;
    }

    @NotNull
    public final String j() {
        return this.keyAndSecret.getFirst();
    }

    @NotNull
    public final String k() {
        return this.keyAndSecret.getSecond();
    }

    @Nullable
    public final String l() {
        String string;
        if (!g()) {
            return "";
        }
        if (this.cacheClientId == null && (string = SharePreferenceHelper.i(this.appId).getString("client_id", "")) != null) {
            this.cacheClientId = string;
        }
        return this.cacheClientId;
    }

    public final qpn m() {
        Lazy lazy = this.collector;
        KProperty kProperty = r[0];
        return (qpn) lazy.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(@NotNull Function1<? super AppConfig, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        AppConfig appConfig = this.cacheAppConfig;
        if (appConfig != null) {
            String customHead = appConfig != null ? appConfig.getCustomHead() : null;
            if (customHead == null || customHead.length() == 0) {
                AppConfig appConfigE = TrackCommonDbManager.f.e().e(this.appId);
                if (appConfigE != null) {
                    this.cacheAppConfig = appConfigE;
                }
            } else {
                AppConfig appConfig2 = this.cacheAppConfig;
                String channel = appConfig2 != null ? appConfig2.getChannel() : null;
                if (channel == null || channel.length() == 0) {
                }
            }
        }
        callback.invoke(this.cacheAppConfig);
    }

    @Nullable
    public final String o() {
        String string;
        if (!g()) {
            return "";
        }
        if (this.cacheCustomClientId == null && (string = SharePreferenceHelper.i(this.appId).getString("custom_client_id", "")) != null) {
            this.cacheCustomClientId = string;
        }
        return this.cacheCustomClientId;
    }

    @Nullable
    public final qr9 p() {
        p17 p17VarB = m().b();
        if (p17VarB != null) {
            return p17VarB.c();
        }
        return null;
    }

    /* renamed from: r, reason: from getter */
    public final long getMaxCacheSize() {
        return this.maxCacheSize;
    }

    @JvmName(name = "getRecordCountManager")
    @NotNull
    public final khg s() {
        return t();
    }

    @NotNull
    public final khg t() {
        Lazy lazy = this.recordCountManager;
        KProperty kProperty = r[2];
        return (khg) lazy.getValue();
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final nv9 getRemoteConfigManager() {
        return this.remoteConfigManager;
    }

    @NotNull
    public final TrackBalanceManager v() {
        Lazy lazy = this.trackBalanceManager;
        KProperty kProperty = r[5];
        return (TrackBalanceManager) lazy.getValue();
    }

    @NotNull
    public final TrackDbManager w() {
        Lazy lazy = this.trackDbManager;
        KProperty kProperty = r[1];
        return (TrackDbManager) lazy.getValue();
    }

    public final TrackRecordManager x() {
        Lazy lazy = this.trackRecordManager;
        KProperty kProperty = r[3];
        return (TrackRecordManager) lazy.getValue();
    }

    @NotNull
    public final nx9 y() {
        Lazy lazy = this.trackUploadManager;
        KProperty kProperty = r[4];
        return (nx9) lazy.getValue();
    }

    @Nullable
    public final String z() {
        String string;
        if (!g()) {
            return "";
        }
        if (this.cacheUserId == null && (string = SharePreferenceHelper.i(this.appId).getString("user_id", "")) != null) {
            this.cacheUserId = string;
        }
        return this.cacheUserId;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001f2\u00020\u0001:\u0002\t\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R&\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006 "}, d2 = {"Lcom/oplus/nearx/track/TrackApi$Config;", "", "Lcom/oplus/nearx/track/TrackApi$b$a;", "builder", "<init>", "(Lcom/oplus/nearx/track/TrackApi$b$a;)V", "", "appId", "Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Lcom/oplus/nearx/track/internal/storage/db/common/entity/AppConfig;", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "getCustomHead$core_statistics_release", "()Lorg/json/JSONObject;", "customHead", "", "b", "Ljava/lang/String;", "getChannel$core_statistics_release", "()Ljava/lang/String;", AppConfig.CHANNEL, "Lkotlin/Pair;", "c", "Lkotlin/Pair;", "()Lkotlin/Pair;", "keyAndSecret", "d", "J", "()J", "maxCacheSize", "e", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class Config {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final JSONObject customHead;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String channel;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Pair<String, String> keyAndSecret;

        /* renamed from: d, reason: from kotlin metadata */
        public final long maxCacheSize;

        public Config(b.a aVar) {
            this.customHead = aVar.getCustomHead();
            this.channel = aVar.getChannel();
            this.keyAndSecret = aVar.d();
            this.maxCacheSize = aVar.getMaxCacheSize();
        }

        @NotNull
        public final AppConfig a(long appId) {
            return new AppConfig(0L, appId, this.channel, upn.e(this.customHead));
        }

        @NotNull
        public final Pair<String, String> b() {
            return this.keyAndSecret;
        }

        /* renamed from: c, reason: from getter */
        public final long getMaxCacheSize() {
            return this.maxCacheSize;
        }

        public /* synthetic */ Config(b.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bR\"\u0010\u0014\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u001a\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\t\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\"\u0010!\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010#\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\"\u0010\u0013R\"\u0010%\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011\"\u0004\b$\u0010\u0013¨\u0006&"}, d2 = {"Lcom/oplus/nearx/track/TrackApi$b;", "", "Lcom/oplus/nearx/track/TrackApi$b$b;", "builder", "<init>", "(Lcom/oplus/nearx/track/TrackApi$b$b;)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "g", "region", "", "b", "Z", "c", "()Z", "setEnableLog$core_statistics_release", "(Z)V", "enableLog", "e", "setEnableTrackSdkCrash$core_statistics_release", "enableTrackSdkCrash", "d", "setDefaultToDeviceProtectedStorage$core_statistics_release", "defaultToDeviceProtectedStorage", "Lcom/oplus/aiunit/vision/ts9;", "Lcom/oplus/aiunit/vision/ts9;", "f", "()Lcom/oplus/aiunit/vision/ts9;", "setLogHook$core_statistics_release", "(Lcom/oplus/aiunit/vision/ts9;)V", "logHook", "setEnableTrackInCurrentProcess$core_statistics_release", "enableTrackInCurrentProcess", "setEnableCacheStdid$core_statistics_release", "enableCacheStdid", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String region;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public boolean enableLog;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public boolean enableTrackSdkCrash;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public boolean defaultToDeviceProtectedStorage;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public ts9 logHook;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean enableTrackInCurrentProcess;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean enableCacheStdid;

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R.\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/nearx/track/TrackApi$b$a;", "", "", "appKey", "appSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/oplus/nearx/track/TrackApi$Config;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/nearx/track/TrackApi$Config;", "Lorg/json/JSONObject;", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "setCustomHead$core_statistics_release", "(Lorg/json/JSONObject;)V", "customHead", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "setChannel$core_statistics_release", "(Ljava/lang/String;)V", AppConfig.CHANNEL, "Lkotlin/Pair;", "Lkotlin/Pair;", "d", "()Lkotlin/Pair;", "setKeyAndSecret$core_statistics_release", "(Lkotlin/Pair;)V", "keyAndSecret", "", "J", "e", "()J", "setMaxCacheSize$core_statistics_release", "(J)V", "maxCacheSize", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
        public static final class a {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public JSONObject customHead;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public String channel;

            /* renamed from: c, reason: from kotlin metadata */
            @NotNull
            public Pair<String, String> keyAndSecret;

            /* renamed from: d, reason: from kotlin metadata */
            public long maxCacheSize;

            public a(@NotNull String appKey, @NotNull String appSecret) {
                Intrinsics.checkParameterIsNotNull(appKey, "appKey");
                Intrinsics.checkParameterIsNotNull(appSecret, "appSecret");
                this.customHead = new JSONObject();
                this.channel = "";
                this.keyAndSecret = new Pair<>("", "");
                this.maxCacheSize = 33554432L;
                ose oseVar = ose.a;
                boolean z = !TextUtils.isEmpty(appKey);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"appKey"}, 1));
                Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
                oseVar.a(z, str);
                boolean z2 = !TextUtils.isEmpty(appSecret);
                String str2 = String.format("%s can't be empty", Arrays.copyOf(new Object[]{"appSecret"}, 1));
                Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                oseVar.a(z2, str2);
                this.keyAndSecret = new Pair<>(appKey, appSecret);
            }

            @NotNull
            public final Config a() {
                return new Config(this, null);
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getChannel() {
                return this.channel;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final JSONObject getCustomHead() {
                return this.customHead;
            }

            @NotNull
            public final Pair<String, String> d() {
                return this.keyAndSecret;
            }

            /* renamed from: e, reason: from getter */
            public final long getMaxCacheSize() {
                return this.maxCacheSize;
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\tJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\"\u0010\n\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b*\u0010\u001dR\"\u0010-\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b,\u0010\u001d¨\u0006."}, d2 = {"Lcom/oplus/nearx/track/TrackApi$b$b;", "", "", "region", "<init>", "(Ljava/lang/String;)V", "", "enableLog", "c", "(Z)Lcom/oplus/nearx/track/TrackApi$b$b;", "defaultToDeviceProtectedStorage", "b", "Lcom/oplus/aiunit/vision/ts9;", "logHook", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/ts9;)Lcom/oplus/nearx/track/TrackApi$b$b;", XmlReader.VALUE_ENABLE, "d", "Lcom/oplus/nearx/track/TrackApi$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/nearx/track/TrackApi$b;", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "setRegion$core_statistics_release", "Z", "g", "()Z", "setEnableLog$core_statistics_release", "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setEnableTrackSdkCrash$core_statistics_release", "enableTrackSdkCrash", "e", "setDefaultToDeviceProtectedStorage$core_statistics_release", "Lcom/oplus/aiunit/vision/ts9;", "j", "()Lcom/oplus/aiunit/vision/ts9;", "setLogHook$core_statistics_release", "(Lcom/oplus/aiunit/vision/ts9;)V", "f", CmcdData.STREAMING_FORMAT_HLS, "setEnableTrackInCurrentProcess$core_statistics_release", "enableTrackInCurrentProcess", "setEnableCacheStdId$core_statistics_release", "enableCacheStdId", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
        /* renamed from: com.oplus.nearx.track.TrackApi$b$b, reason: collision with other inner class name */
        public static final class C0598b {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public String region;

            /* renamed from: b, reason: from kotlin metadata */
            public boolean enableLog;

            /* renamed from: c, reason: from kotlin metadata */
            public boolean enableTrackSdkCrash;

            /* renamed from: d, reason: from kotlin metadata */
            public boolean defaultToDeviceProtectedStorage;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public ts9 logHook;

            /* renamed from: f, reason: from kotlin metadata */
            public boolean enableTrackInCurrentProcess;

            /* renamed from: g, reason: from kotlin metadata */
            public boolean enableCacheStdId;

            public C0598b(@NotNull String region) {
                Intrinsics.checkParameterIsNotNull(region, "region");
                this.region = "";
                this.enableTrackSdkCrash = true;
                this.logHook = od5.INSTANCE.a();
                this.region = TextUtils.isEmpty(region) ? "" : region;
            }

            @NotNull
            public final b a() {
                return new b(this, null);
            }

            @NotNull
            public final C0598b b(boolean defaultToDeviceProtectedStorage) {
                this.defaultToDeviceProtectedStorage = defaultToDeviceProtectedStorage;
                return this;
            }

            @NotNull
            public final C0598b c(boolean enableLog) {
                this.enableLog = enableLog;
                return this;
            }

            @NotNull
            public final C0598b d(boolean enable) {
                this.enableTrackInCurrentProcess = enable;
                return this;
            }

            /* renamed from: e, reason: from getter */
            public final boolean getDefaultToDeviceProtectedStorage() {
                return this.defaultToDeviceProtectedStorage;
            }

            /* renamed from: f, reason: from getter */
            public final boolean getEnableCacheStdId() {
                return this.enableCacheStdId;
            }

            /* renamed from: g, reason: from getter */
            public final boolean getEnableLog() {
                return this.enableLog;
            }

            /* renamed from: h, reason: from getter */
            public final boolean getEnableTrackInCurrentProcess() {
                return this.enableTrackInCurrentProcess;
            }

            /* renamed from: i, reason: from getter */
            public final boolean getEnableTrackSdkCrash() {
                return this.enableTrackSdkCrash;
            }

            @NotNull
            /* renamed from: j, reason: from getter */
            public final ts9 getLogHook() {
                return this.logHook;
            }

            @NotNull
            /* renamed from: k, reason: from getter */
            public final String getRegion() {
                return this.region;
            }

            @NotNull
            public final C0598b l(@NotNull ts9 logHook) {
                Intrinsics.checkParameterIsNotNull(logHook, "logHook");
                this.logHook = logHook;
                return this;
            }
        }

        public b(C0598b c0598b) {
            this.region = c0598b.getRegion();
            this.enableLog = c0598b.getEnableLog();
            this.enableTrackSdkCrash = c0598b.getEnableTrackSdkCrash();
            this.defaultToDeviceProtectedStorage = c0598b.getDefaultToDeviceProtectedStorage();
            this.logHook = c0598b.getLogHook();
            this.enableTrackInCurrentProcess = c0598b.getEnableTrackInCurrentProcess();
            this.enableCacheStdid = c0598b.getEnableCacheStdId();
        }

        /* renamed from: a, reason: from getter */
        public final boolean getDefaultToDeviceProtectedStorage() {
            return this.defaultToDeviceProtectedStorage;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getEnableCacheStdid() {
            return this.enableCacheStdid;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getEnableLog() {
            return this.enableLog;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getEnableTrackInCurrentProcess() {
            return this.enableTrackInCurrentProcess;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getEnableTrackSdkCrash() {
            return this.enableTrackSdkCrash;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final ts9 getLogHook() {
            return this.logHook;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getRegion() {
            return this.region;
        }

        @NotNull
        public String toString() {
            return "region=" + this.region + ", enableLog=" + this.enableLog + ", enableTrackSdkCrash=" + this.enableTrackSdkCrash + ", defaultToDeviceProtectedStorage=" + this.defaultToDeviceProtectedStorage + ", enableTrackInCurrentProcess=" + this.enableTrackInCurrentProcess;
        }

        public /* synthetic */ b(C0598b c0598b, DefaultConstructorMarker defaultConstructorMarker) {
            this(c0598b);
        }
    }
}
