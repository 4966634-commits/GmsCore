package com.heytap.health.settings.watch.sporthealthsettings2;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e43;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jhh;
import com.oplus.aiunit.vision.khh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nxa;
import com.oplus.aiunit.vision.r5k;
import com.oplus.aiunit.vision.r6i;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.y5;
import com.oplus.aiunit.vision.yok;
import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001DB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010\u0012J\u001b\u0010*\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0(¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u0012J3\u00102\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J5\u00105\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u00104\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\u00020\t2\u0006\u0010:\u001a\u00020=¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0007¢\u0006\u0004\b@\u0010 J\u0015\u0010A\u001a\u00020\t2\u0006\u0010:\u001a\u000209¢\u0006\u0004\bA\u0010<J\u0015\u0010B\u001a\u00020\t2\u0006\u0010:\u001a\u00020=¢\u0006\u0004\bB\u0010?J\u000f\u0010C\u001a\u00020\tH\u0007¢\u0006\u0004\bC\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020=0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010O\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010C\u001a\u0004\bL\u0010#\"\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u0002090S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010QR\u0016\u0010[\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\r0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010U¨\u0006c"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "", "", "deviceMac", "deviceModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isChangeLoadState", "", ExifInterface.LONGITUDE_EAST, "(Z)V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "list", "D", "(Ljava/util/List;)V", "J", "()V", "item", "", "data", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "x", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/util/Map;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "w", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "L", "(Ljava/util/Map;)V", CmcdData.STREAMING_FORMAT_SS, "()Ljava/util/List;", "z", "()Z", "", "r", "()I", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "t", "()Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "items", "C", "(Ljava/util/Collection;)V", "switchType", "B", "(Ljava/lang/String;)V", "K", "Lcom/oplus/aiunit/vision/e43;", "callback", TtmlNode.TAG_P, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/util/Map;Lcom/oplus/aiunit/vision/e43;)V", "ignoreResult", "o", "(Ljava/util/Map;ZLcom/oplus/aiunit/vision/e43;)V", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)V", "Lcom/oplus/aiunit/vision/nxa;", "listener", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/nxa;)V", "Lcom/oplus/aiunit/vision/r6i;", "n", "(Lcom/oplus/aiunit/vision/r6i;)V", "y", "G", "H", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/util/concurrent/CopyOnWriteArrayList;", "c", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "d", "u", "setLocalSettingLoadState", "(I)V", "localSettingLoadState", "e", "Z", "isLoadSettingFromDeviceFinish", "", "f", "Ljava/util/List;", "loadAllCompleteListenerList", "g", "isNeedSendAllSettingToDevice", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "j", "sendDeviceSettings", "k", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSHSettingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SHSettingManager.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,494:1\n1869#2,2:495\n1869#2,2:497\n1869#2,2:499\n*S KotlinDebug\n*F\n+ 1 SHSettingManager.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager\n*L\n255#1:495,2\n273#1:497,2\n467#1:499,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SHSettingManager {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    @NotNull
    public static final Map<String, SHSettingManager> m = new LinkedHashMap();

    @JvmField
    @NotNull
    public static String n = "0";

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String deviceMac;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String deviceModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<r6i> listeners;

    /* renamed from: d, reason: from kotlin metadata */
    public volatile int localSettingLoadState;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile boolean isLoadSettingFromDeviceFinish;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<nxa> loadAllCompleteListenerList;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile boolean isNeedSendAllSettingToDevice;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public volatile DeviceSettings deviceSettings;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final jhh dbRepository;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<SportHealthSetting> sendDeviceSettings;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0003R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager$a;", "", "<init>", "()V", "", "deviceMac", "Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "deviceModel", "b", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "c", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)Z", "", "d", "TAG", "Ljava/lang/String;", "", LanConstants.STATE_IDLE, "I", "LOADING", "LOADED", "", "managerMap", "Ljava/util/Map;", "SYNC_SWITCH_ALL", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final SHSettingManager a(@Nullable String deviceMac) {
            return (SHSettingManager) SHSettingManager.m.get(deviceMac);
        }

        @JvmStatic
        @NotNull
        public final SHSettingManager b(@NotNull String deviceMac, @NotNull String deviceModel) {
            Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            SHSettingManager sHSettingManager = (SHSettingManager) SHSettingManager.m.get(deviceMac);
            if (sHSettingManager != null) {
                return sHSettingManager;
            }
            SHSettingManager sHSettingManager2 = new SHSettingManager(deviceMac, deviceModel, null);
            SHSettingManager.m.put(deviceMac, sHSettingManager2);
            return sHSettingManager2;
        }

        @JvmStatic
        public final boolean c(@NotNull SportHealthSetting item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return khh.INSTANCE.b(item);
        }

        @JvmStatic
        public final void d() {
            SHSettingManager.m.clear();
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ CountDownLatch i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ y5 k;
        public final /* synthetic */ SportHealthSetting l;
        public final /* synthetic */ Map<SportHealthSetting, String> m;
        public final /* synthetic */ SHSettingManager n;
        public final /* synthetic */ e43 o;
        public final /* synthetic */ AtomicInteger p;

        public b(CountDownLatch countDownLatch, boolean z, y5 y5Var, SportHealthSetting sportHealthSetting, Map<SportHealthSetting, String> map, SHSettingManager sHSettingManager, e43 e43Var, AtomicInteger atomicInteger) {
            this.i = countDownLatch;
            this.j = z;
            this.k = y5Var;
            this.l = sportHealthSetting;
            this.m = map;
            this.n = sHSettingManager;
            this.o = e43Var;
            this.p = atomicInteger;
        }

        public final void a(boolean z) {
            e43 e43Var;
            f2b.o("SHS-SHSettingManager", "Change DB device setting success, save to db result=" + z);
            this.i.countDown();
            if (!this.j && z) {
                y5 y5Var = this.k;
                if (y5Var != null) {
                    SportHealthSetting sportHealthSetting = this.l;
                    String str = this.m.get(sportHealthSetting);
                    Intrinsics.checkNotNull(str);
                    y5Var.l(sportHealthSetting, str, this.n.r());
                }
                this.n.F(this.l);
            }
            if (this.i.getCount() != 0 || (e43Var = this.o) == null) {
                return;
            }
            e43Var.a(this.l, (z && this.p.get() == 0) ? 0 : 2);
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ AtomicInteger i;
        public final /* synthetic */ CountDownLatch j;
        public final /* synthetic */ e43 k;
        public final /* synthetic */ SportHealthSetting l;

        public c(AtomicInteger atomicInteger, CountDownLatch countDownLatch, e43 e43Var, SportHealthSetting sportHealthSetting) {
            this.i = atomicInteger;
            this.j = countDownLatch;
            this.k = e43Var;
            this.l = sportHealthSetting;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            e43 e43Var;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("SHS-SHSettingManager", "Change device setting success, save to db fail=" + throwable);
            this.i.addAndGet(1);
            this.j.countDown();
            if (this.j.getCount() != 0 || (e43Var = this.k) == null) {
                return;
            }
            e43Var.a(this.l, 2);
        }
    }

    public /* synthetic */ SHSettingManager(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public static final void q(SHSettingManager sHSettingManager, Map map, e43 e43Var, SportHealthSetting sportHealthSetting, int i) {
        if (i == 0) {
            sHSettingManager.L(map);
            sHSettingManager.o(map, true, null);
            e43Var.a(sportHealthSetting, 0);
        } else {
            f2b.o("SHS-SHSettingManager", "Change device setting fail, resultCode=" + i);
            e43Var.a(sportHealthSetting, i);
        }
    }

    @JvmStatic
    @NotNull
    public static final SHSettingManager v(@NotNull String str, @NotNull String str2) {
        return INSTANCE.b(str, str2);
    }

    public final void A() {
        if (this.localSettingLoadState != 0) {
            f2b.o("SHS-SHSettingManager", "All setting is loading or loaded");
            return;
        }
        this.localSettingLoadState = 1;
        this.isLoadSettingFromDeviceFinish = false;
        List<SportHealthSetting> listS = s();
        CountDownLatch countDownLatch = new CountDownLatch(listS.size());
        for (SportHealthSetting sportHealthSetting : listS) {
            y5 y5VarA = khh.INSTANCE.a(sportHealthSetting, this.deviceSettings);
            if (y5VarA != null) {
                BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new SHSettingManager$loadAllSetting$1(y5VarA, this, sportHealthSetting, countDownLatch, null), 3, null);
            } else {
                SHSettingManager sHSettingManager = this;
                f2b.o("SHS-SHSettingManager", "Read preference name=" + sportHealthSetting.name() + " is null");
                this = sHSettingManager;
            }
        }
    }

    public final void B(@NotNull String switchType) {
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        f2b.o("SHS-SHSettingManager", "Start load sport health setting from device type = " + switchType + ",mac = " + d7b.a(this.deviceMac) + ",currmac = " + d7b.a(currentConnectId));
        if (Intrinsics.areEqual(this.deviceMac, currentConnectId)) {
            BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new SHSettingManager$loadSettingFromDevice$1(switchType, this, new ArrayList(), new ArrayList(), null), 3, null);
        }
    }

    public final void C(@NotNull Collection<? extends SportHealthSetting> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return;
        }
        if (this.localSettingLoadState == 1) {
            f2b.o("SHS-SHSettingManager", "Full load in progress, skip on-demand load");
        } else {
            BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new SHSettingManager$loadSettingsByItems$1(CollectionsKt.distinct(items), this, null), 3, null);
        }
    }

    public final void D(List<? extends SportHealthSetting> list) {
        this.sendDeviceSettings.clear();
        this.sendDeviceSettings.addAll(apk.a(this.deviceMac).V5());
        for (SportHealthSetting sportHealthSetting : list) {
            if (!this.sendDeviceSettings.contains(sportHealthSetting)) {
                this.sendDeviceSettings.add(sportHealthSetting);
            }
        }
    }

    public final void E(boolean isChangeLoadState) {
        if (isChangeLoadState) {
            this.localSettingLoadState = 2;
        }
        if (apk.a(this.deviceMac).h2() && !this.isLoadSettingFromDeviceFinish && this.localSettingLoadState == 2) {
            f2b.o("SHS-SHSettingManager", "Load setting from local success, start load from device mac = " + d7b.a(this.deviceMac));
            B(n);
            return;
        }
        f2b.o("SHS-SHSettingManager", "Load all setting finish");
        if (this.isNeedSendAllSettingToDevice) {
            this.isNeedSendAllSettingToDevice = false;
            J();
        }
        Iterator it = new ArrayList(this.loadAllCompleteListenerList).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((nxa) it.next()).k();
        }
    }

    public final void F(@NotNull SportHealthSetting item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<r6i> it = this.listeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().l(item);
        }
    }

    public final void G(@NotNull nxa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.loadAllCompleteListenerList.remove(listener);
    }

    public final void H(@NotNull r6i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    @SuppressLint({"CheckResult"})
    public final void I() {
        f2b.o("SHS-SHSettingManager", "Start reset all SHS, deviceMac=" + d7b.a(this.deviceMac));
        Iterator<SportHealthSetting> it = s().iterator();
        while (it.hasNext()) {
            y5 y5VarA = khh.INSTANCE.a(it.next(), this.deviceSettings);
            if (y5VarA != null) {
                y5VarA.k(this.dbRepository);
            }
        }
    }

    public final void J() {
        f2b.o("SHS-SHSettingManager", "Load all setting finish, start send to device");
        ArrayList<SportHealthSetting> arrayList = new ArrayList();
        if (apk.a(this.deviceMac).h2()) {
            arrayList.addAll(this.sendDeviceSettings);
        } else {
            arrayList.addAll(s());
        }
        for (SportHealthSetting sportHealthSetting : arrayList) {
            SHSettingBTRepository.INSTANCE.c(sportHealthSetting, w(sportHealthSetting));
        }
    }

    public final void K() {
        f2b.o("SHS-SHSettingManager", "Call sync setting to device, deviceMac=" + d7b.a(this.deviceMac));
        if (!lo4.managerApi.isCurrentConnected()) {
            f2b.o("SHS-SHSettingManager", "Device not connect, can not sync setting");
            return;
        }
        this.isNeedSendAllSettingToDevice = true;
        f2b.o("SHS-SHSettingManager", "localSettingLoadState ==" + this.localSettingLoadState);
        if (this.localSettingLoadState != 2) {
            A();
        } else if (apk.a(this.deviceMac).h2()) {
            this.isLoadSettingFromDeviceFinish = false;
            B(n);
        } else {
            this.isNeedSendAllSettingToDevice = false;
            J();
        }
    }

    public final void L(Map<SportHealthSetting, String> data) {
        for (SportHealthSetting sportHealthSetting : data.keySet()) {
            y5 y5VarA = khh.INSTANCE.a(sportHealthSetting, this.deviceSettings);
            if (y5VarA != null) {
                String str = data.get(sportHealthSetting);
                Intrinsics.checkNotNull(str);
                y5VarA.l(sportHealthSetting, str, r());
            }
        }
    }

    public final void m(@NotNull nxa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.loadAllCompleteListenerList.contains(listener)) {
            return;
        }
        this.loadAllCompleteListenerList.add(listener);
    }

    public final void n(@NotNull r6i listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
    }

    @SuppressLint({"CheckResult"})
    public final void o(@NotNull Map<SportHealthSetting, String> data, boolean ignoreResult, @Nullable e43 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        CountDownLatch countDownLatch = new CountDownLatch(data.size());
        AtomicInteger atomicInteger = new AtomicInteger(0);
        for (SportHealthSetting sportHealthSetting : data.keySet()) {
            y5 y5VarA = khh.INSTANCE.a(sportHealthSetting, this.deviceSettings);
            SHSettingManager sHSettingManager = this;
            Map<SportHealthSetting, String> map = data;
            e43 e43Var = callback;
            boolean z = ignoreResult;
            this.dbRepository.a0(sportHealthSetting, data.get(sportHealthSetting), System.currentTimeMillis(), INSTANCE.c(sportHealthSetting)).b(new b(countDownLatch, z, y5VarA, sportHealthSetting, map, sHSettingManager, e43Var, atomicInteger), new c(atomicInteger, countDownLatch, e43Var, sportHealthSetting));
            if (z) {
                sHSettingManager.F(sportHealthSetting);
            }
            ignoreResult = z;
            data = map;
            this = sHSettingManager;
            callback = e43Var;
        }
    }

    @SuppressLint({"CheckResult"})
    public final void p(@NotNull final SportHealthSetting item, @NotNull final Map<SportHealthSetting, String> data, @NotNull final e43 callback) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!INSTANCE.c(item)) {
            khh.Companion aVar = khh.INSTANCE;
            if (!aVar.d(item) && !aVar.c(item)) {
                if (z()) {
                    SHSettingBTRepository.INSTANCE.d(item, x(item, data), new ci3() { // from class: com.oplus.aiunit.vision.nmh
                        @Override // com.oplus.aiunit.vision.ci3
                        public final void onResult(Object obj) {
                            SHSettingManager.q(this.a, data, callback, item, ((Integer) obj).intValue());
                        }
                    });
                    return;
                } else {
                    callback.a(item, 1);
                    return;
                }
            }
        }
        if (!wrc.e()) {
            f2b.o("SHS-SHSettingManager", "Change device setting fail, network not enable");
            callback.a(item, 2);
            return;
        }
        o(data, false, callback);
        if (khh.INSTANCE.d(item) || !z()) {
            return;
        }
        SHSettingBTRepository.INSTANCE.d(item, x(item, data), null);
    }

    public final int r() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public final List<SportHealthSetting> s() {
        ArrayList arrayList = new ArrayList();
        yok yokVarA = apk.a(this.deviceMac);
        for (SHSettingMainAdapter.d dVar : yok.w4(yokVarA, false, 1, null)) {
            SportHealthSetting sportHealthSetting = dVar.c;
            if (sportHealthSetting != null && !arrayList.contains(sportHealthSetting)) {
                SportHealthSetting settings = dVar.c;
                Intrinsics.checkNotNullExpressionValue(settings, "settings");
                arrayList.add(settings);
            }
        }
        for (SportHealthSetting sportHealthSetting2 : yokVarA.r2()) {
            if (!arrayList.contains(sportHealthSetting2)) {
                arrayList.add(sportHealthSetting2);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final DeviceSettings getDeviceSettings() {
        return this.deviceSettings;
    }

    /* renamed from: u, reason: from getter */
    public final int getLocalSettingLoadState() {
        return this.localSettingLoadState;
    }

    public final MessageEvent w(SportHealthSetting item) {
        if (item == null) {
            f2b.o("SHS-SHSettingManager", "get setting pb msg item is null");
            return null;
        }
        y5 y5VarA = khh.INSTANCE.a(item, this.deviceSettings);
        if (y5VarA != null) {
            return y5VarA.b(item, this.deviceModel);
        }
        return null;
    }

    public final MessageEvent x(SportHealthSetting item, Map<SportHealthSetting, String> data) {
        y5 y5VarA = khh.INSTANCE.a(item, this.deviceSettings);
        y5 y5VarJ = y5VarA != null ? y5VarA.j() : null;
        for (SportHealthSetting sportHealthSetting : data.keySet()) {
            if (y5VarJ != null) {
                String str = data.get(sportHealthSetting);
                Intrinsics.checkNotNull(str);
                y5VarJ.l(sportHealthSetting, str, r());
            }
        }
        if (y5VarJ != null) {
            return y5VarJ.b(item, this.deviceModel);
        }
        return null;
    }

    public final boolean y() {
        return this.localSettingLoadState == 2;
    }

    public final boolean z() {
        return lo4.managerApi.isCurrentConnected();
    }

    public SHSettingManager(String str, String str2) {
        this.deviceMac = str;
        this.deviceModel = str2;
        this.listeners = new CopyOnWriteArrayList<>();
        this.loadAllCompleteListenerList = new ArrayList();
        this.deviceSettings = new DeviceSettings(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 3, null);
        this.dbRepository = new jhh(str, str2);
        this.sendDeviceSettings = new ArrayList();
        SHSettingsSyncMonitor sHSettingsSyncMonitor = SHSettingsSyncMonitor.a;
    }
}
