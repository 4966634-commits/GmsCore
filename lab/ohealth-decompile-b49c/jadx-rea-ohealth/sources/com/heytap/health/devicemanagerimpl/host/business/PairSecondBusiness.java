package com.heytap.health.devicemanagerimpl.host.business;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.device_settings.unpair.UnPairService;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness;
import com.heytap.wearable.devicemanager.bean.second.PairSecond;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b46;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ifi;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.qyn;
import com.oplus.aiunit.vision.s41;
import com.oplus.aiunit.vision.sn4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u00142\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b)\u0010*R\"\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness;", "Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/aiunit/vision/tx5;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "manager", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/devicemanager/manager/IDeviceManager;)Lcom/oplus/aiunit/vision/s41;", "Lcom/oplus/aiunit/vision/tq5;", "j", "()Lcom/oplus/aiunit/vision/tq5;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfoList", "q", "(Ljava/util/List;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "u", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", CmcdData.STREAMING_FORMAT_SS, "G", "J", "(Ljava/lang/String;)V", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "maps", "M", "(Lcom/heytap/health/devicemanager/lock/LockDMHashMap;)V", "I", "()Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "n", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "deviceSecondStatusMaps", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nPairSecondBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairSecondBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,345:1\n17#2,5:346\n23#2,3:353\n17#2,5:356\n23#2,3:363\n1869#3,2:351\n1252#3,4:368\n1252#3,4:374\n216#4,2:361\n463#5:366\n413#5:367\n463#5:372\n413#5:373\n*S KotlinDebug\n*F\n+ 1 PairSecondBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness\n*L\n143#1:346,5\n143#1:353,3\n182#1:356,5\n182#1:363,3\n148#1:351,2\n286#1:368,4\n302#1:374,4\n183#1:361,2\n286#1:366\n286#1:367\n302#1:372\n302#1:373\n*E\n"})
/* loaded from: classes10.dex */
public final class PairSecondBusiness extends s41 implements tx5 {

    @NotNull
    public static final PairSecondBusiness m = new PairSecondBusiness();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static LockDMHashMap<String, a> deviceSecondStatusMaps = new LockDMHashMap<>();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000 \t2\u00020\u0001:\u0004\t\n\u0006\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "", "", "status", "<init>", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "b", "d", "c", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$a;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$c;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$d;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public final int status;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$a;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$a$a, reason: collision with other inner class name */
        public static final class C0345a extends a {

            @NotNull
            public static final C0345a c = new C0345a();

            public C0345a() {
                super(1, null);
            }

            @NotNull
            public String toString() {
                return "BindSecond";
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$b;", "", "<init>", "()V", "", "status", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "STATUS_BIND_SECOND", "I", "STATUS_NEED_UNBIND_SECOND", "STATUS_UNBIND_DONE", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$a$b, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final a a(int status) {
                return status != 1 ? status != 2 ? d.c : c.c : C0345a.c;
            }

            public Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$c;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends a {

            @NotNull
            public static final c c = new c();

            public c() {
                super(2, null);
            }

            @NotNull
            public String toString() {
                return "NeedUnBindSecond";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a$d;", "Lcom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends a {

            @NotNull
            public static final d c = new d();

            public d() {
                super(3, null);
            }

            @NotNull
            public String toString() {
                return "UnBindSecondDone";
            }
        }

        public /* synthetic */ a(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        /* renamed from: a, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public a(int i) {
            this.status = i;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$b", "Lcom/oplus/aiunit/vision/jp4$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements jp4.b {
        public final /* synthetic */ PairSecond.Refresh a;
        public final /* synthetic */ String b;
        public final /* synthetic */ tq5.c c;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$b$a", "Lcom/oplus/aiunit/vision/qyn;", "", "onSuccess", "()V", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements qyn {
            public final /* synthetic */ UnPairService a;
            public final /* synthetic */ String b;
            public final /* synthetic */ UserDeviceInfo c;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$b$a$a, reason: collision with other inner class name */
            public static final class C0346a<T> implements a04 {
                public static final C0346a<T> i = new C0346a<>();

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(z2h<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    gp4.d(PairSecondBusiness.m.getTAG(), "disableUnbindDeviceTryConnectAndDeletePairedRelation done");
                    lo4.businessApi.q(true);
                }
            }

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$b$a$b, reason: collision with other inner class name */
            public static final class C0347b<T> implements a04 {
                public static final C0347b<T> i = new C0347b<>();

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    gp4.b(PairSecondBusiness.m.getTAG(), "disableUnbindDeviceTryConnectAndDeletePairedRelation fail " + it.getMessage());
                }
            }

            public a(UnPairService unPairService, String str, UserDeviceInfo userDeviceInfo) {
                this.a = unPairService;
                this.b = str;
                this.c = userDeviceInfo;
            }

            @Override // com.oplus.aiunit.vision.qyn
            @SuppressLint({"CheckResult"})
            public void onSuccess() {
                this.a.p(this.b, this.c.getModel()).b(C0346a.i, C0347b.i);
            }
        }

        public b(PairSecond.Refresh refresh, String str, tq5.c cVar) {
            this.a = refresh;
            this.b = str;
            this.c = cVar;
        }

        @Override // com.oplus.aiunit.vision.jp4.b
        public void a(boolean success, int code) {
            PairSecondBusiness pairSecondBusiness = PairSecondBusiness.m;
            gp4.a(pairSecondBusiness.getTAG(), "isPairSecondDone onSendResult 138 rsp " + success);
            if (this.a.getType() != 2) {
                if (Intrinsics.areEqual(this.c, tq5.c.b.d)) {
                    er5.a.l(this.b);
                    pairSecondBusiness.J(this.b);
                    return;
                }
                return;
            }
            UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(this.b);
            if (boundDeviceInfoByMac != null) {
                Object objNavigation = u1.c().a("/device_settings_impl/device/UnPairServiceImpl").navigation();
                UnPairService unPairService = objNavigation instanceof UnPairService ? (UnPairService) objNavigation : null;
                if (unPairService != null) {
                    unPairService.q1(jf8.a(), this.b, boundDeviceInfoByMac.getModel(), new a(unPairService, this.b, boundDeviceInfoByMac));
                    return;
                }
                return;
            }
            gp4.b(pairSecondBusiness.getTAG(), "unbind second no find " + d7b.a(this.b));
        }
    }

    public PairSecondBusiness() {
        super("Second");
    }

    public static final boolean H(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.Z8();
    }

    public static final Unit K(String str, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        UserDeviceInfo deviceInfo = applyInfo.getDeviceInfo();
        if (deviceInfo == null) {
            return Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(sn4.j, null, null, new PairSecondBusiness$getSecondPhoneName$1$1(applyInfo, deviceInfo, str, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final boolean L(UserDeviceInfo userDeviceInfo, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.n9() && applyInfo.a0() && userDeviceInfo.isCurrTerminal();
    }

    public final void G() {
        LockDMHashMap<String, a> lockDMHashMap = deviceSecondStatusMaps;
        try {
            lockDMHashMap.writeLock();
            for (Map.Entry<String, a> entry : deviceSecondStatusMaps.entrySet()) {
                String key = entry.getKey();
                b46.a.b(key, "");
                if (((Boolean) ur5.d(key).a(new Function1() { // from class: com.oplus.aiunit.vision.e7e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(PairSecondBusiness.H((uv5) obj));
                    }
                })).booleanValue() && Intrinsics.areEqual(entry.getValue(), a.c.c)) {
                    BuildersKt__Builders_commonKt.launch$default(sn4.j, null, null, new PairSecondBusiness$checkSendUnBindSecond$1$1$2(key, null), 3, null);
                }
            }
            Unit unit = Unit.INSTANCE;
            lockDMHashMap.writeUnLock();
        } catch (Throwable th) {
            lockDMHashMap.writeUnLock();
            throw th;
        }
    }

    public final LockDMHashMap<String, a> I() {
        LockDMHashMap lockDMHashMap = (LockDMHashMap) new Gson().fromJson(ifi.d(jf8.b(), "device_second_status", ""), new TypeToken<LockDMHashMap<String, Integer>>() { // from class: com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$getDeviceSecondStatusFromSp$1
        }.getType());
        if (lockDMHashMap == null) {
            lockDMHashMap = new LockDMHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(lockDMHashMap.size()));
        for (Map.Entry entry : lockDMHashMap.entrySet()) {
            linkedHashMap.put(entry.getKey(), a.INSTANCE.a(((Number) entry.getValue()).intValue()));
        }
        LockDMHashMap<String, a> lockDMHashMap2 = new LockDMHashMap<>();
        lockDMHashMap2.putAll(linkedHashMap);
        return lockDMHashMap2;
    }

    public final void J(final String mac) {
        ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.f7e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairSecondBusiness.K(mac, (uv5) obj);
            }
        });
    }

    public final void M(LockDMHashMap<String, a> maps) {
        gp4.a(getTAG(), "saveDeviceSecondStatusToSp " + maps);
        Context contextL = l();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(maps.size()));
        Iterator<T> it = maps.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), Integer.valueOf(((a) entry.getValue()).getStatus()));
        }
        ifi.g(contextL, "device_second_status", GsonUtil.e(linkedHashMap));
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public tq5 j() {
        return tq5.a.c;
    }

    @Override // com.oplus.aiunit.vision.s41
    @NotNull
    public s41 p(@NotNull Context context, @NotNull IDeviceManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        s41 s41VarP = super.p(context, manager);
        ip4 ip4Var = lo4.managerApi;
        PairSecondBusiness pairSecondBusiness = m;
        ip4Var.e(pairSecondBusiness);
        deviceSecondStatusMaps = pairSecondBusiness.I();
        return s41VarP;
    }

    @Override // com.oplus.aiunit.vision.tx5
    public void q(@NotNull List<? extends UserDeviceInfo> deviceInfoList) {
        Intrinsics.checkNotNullParameter(deviceInfoList, "deviceInfoList");
        LockDMHashMap<String, a> lockDMHashMap = deviceSecondStatusMaps;
        try {
            lockDMHashMap.writeLock();
            boolean z = false;
            if (deviceInfoList.isEmpty()) {
                deviceSecondStatusMaps.clear();
                m.M(deviceSecondStatusMaps);
            } else {
                for (final UserDeviceInfo userDeviceInfo : deviceInfoList) {
                    if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.g7e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(PairSecondBusiness.L(userDeviceInfo, (uv5) obj));
                        }
                    })).booleanValue()) {
                        a aVar = deviceSecondStatusMaps.get(userDeviceInfo.getMac());
                        a aVar2 = userDeviceInfo.isBindSecondary() ? a.C0345a.c : a.c.c;
                        gp4.a(m.getTAG(), "notify deviceinfo " + d7b.a(userDeviceInfo.getMac()) + " cacheSecondStatus:" + aVar + " newSecondStatus:" + aVar2);
                        if (!Intrinsics.areEqual(aVar, a.d.c) || !Intrinsics.areEqual(aVar2, a.c.c)) {
                            deviceSecondStatusMaps.put(userDeviceInfo.getMac(), aVar2);
                            z = true;
                        }
                    }
                }
                if (z) {
                    m.M(deviceSecondStatusMaps);
                }
            }
            Unit unit = Unit.INSTANCE;
            lockDMHashMap.writeUnLock();
            if (z) {
                G();
            }
        } catch (Throwable th) {
            lockDMHashMap.writeUnLock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.s41
    public void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.s(node);
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        J(nodeId);
        G();
    }

    @Override // com.oplus.aiunit.vision.s41
    public void u(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        super.u(node);
    }

    @Override // com.oplus.aiunit.vision.s41
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        super.w(role, mac, event);
        if (f5c.h(event)) {
            PairSecond.Refresh from = PairSecond.Refresh.parseFrom(event.getData());
            gp4.a(getTAG(), "isPairSecondDone onMessageReceived 138 -> " + from);
            lo4.deviceMultiple.messageApi.f(tq5.a.c, mac, event, new b(from, mac, role));
        }
    }
}
