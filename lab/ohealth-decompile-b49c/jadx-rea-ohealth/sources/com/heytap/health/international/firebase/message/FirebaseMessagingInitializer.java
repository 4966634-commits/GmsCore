package com.heytap.health.international.firebase.message;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.firebase.messaging.FirebaseMessaging;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.firebase.FirebaseApi;
import com.heytap.health.international.firebase.message.FirebaseMessagingInitializer;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.my5;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.x1e;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.y6a;
import com.oplus.aiunit.vision.yb1;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/international/firebase/message/FirebaseMessagingInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "monitorDeviceStatus", "registerAccount", "", "topic", "cacheKey", "subscribeTopic", "(Ljava/lang/String;Ljava/lang/String;)V", "sendToken", "getVersion", "()Ljava/lang/String;", zzfjs.zzad, "sendTokenToServer", "(Ljava/lang/String;)V", "oldToken", "unregisterServerToken", "", "configProcess", "()I", "init", "initAfterPrivacyAgreed", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FirebaseMessagingInitializer extends y6a {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J1\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\t\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/international/firebase/message/FirebaseMessagingInitializer$a;", "", "", "", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/network/core/BaseResponse;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/ocd;", "b", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @x1e("v1/c2s/push/reportUserPushInfo")
        @NotNull
        ocd<BaseResponse<String>> a(@gy1 @NotNull Map<String, String> params);

        @x1e("v1/c2s/push/logoutUserPushInfo")
        @NotNull
        ocd<BaseResponse<String>> b(@gy1 @NotNull Map<String, String> params);
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/international/firebase/message/FirebaseMessagingInitializer$b", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements up4.b {
        public static final Unit b(Bundle bundle, uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            if (applyInfo.P7()) {
                FirebaseApi.INSTANCE.a().D2("ohealth_smart_watch", bundle);
            } else if (applyInfo.Q7()) {
                FirebaseApi.INSTANCE.a().D2("ohealth_sports_watch", bundle);
            } else if (applyInfo.G7()) {
                FirebaseApi.INSTANCE.a().D2("ohealth_band", bundle);
            } else if (applyInfo.N7()) {
                FirebaseApi.INSTANCE.a().D2("ohealth_rtos_watch", bundle);
            }
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.J(node, nodeStatus);
            if (Intrinsics.areEqual(nodeStatus, mvc.j.e)) {
                f2b.c("FirebaseMessagingInit", "onNodeStatusChanged() UnBond called with: node = " + node + ", nodeStatus = " + nodeStatus);
                FirebaseApi.Companion companion = FirebaseApi.INSTANCE;
                FirebaseApi firebaseApiA = companion.a();
                String model = node.getModel();
                Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                firebaseApiA.u(model, "device.model.topic");
                companion.a().n1("device.unbond", "device.topic");
                return;
            }
            if (!Intrinsics.areEqual(nodeStatus, mvc.e.e)) {
                Intrinsics.areEqual(nodeStatus, mvc.f.e);
                return;
            }
            f2b.c("FirebaseMessagingInit", "onNodeStatusChanged() NodeConn called with: node = " + node + ", nodeStatus = " + nodeStatus);
            FirebaseApi.Companion companion2 = FirebaseApi.INSTANCE;
            companion2.a().n1("device.bond", "device.topic");
            String model2 = node.getModel();
            final Bundle bundle = null;
            if (model2 != null) {
                companion2.a().n1(model2, "device.model.topic");
                companion2.a().D2(model2, null);
                bundle = new Bundle();
                bundle.putString("device.model", model2);
            }
            ur5.d(node.getNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.gt7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FirebaseMessagingInitializer.b.b(bundle, (uv5) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.e.e);
            interests.add(mvc.f.e);
            interests.add(mvc.j.e);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/international/firebase/message/FirebaseMessagingInitializer$c", "Lcom/oplus/aiunit/vision/xs9;", "", "Q6", "()V", "onLogout", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements xs9 {
        public c() {
        }

        public static final void b(nkm it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("FirebaseMessagingInit", "deleteToken " + it.p());
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void G1(String msg) {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void M5() {
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            f2b.o("FirebaseMessagingInit", "onLoginSuccess");
            FirebaseMessagingInitializer.this.sendToken();
            FirebaseMessagingInitializer.this.subscribeTopic("o.topic." + bm.a().f(), "o.topic.region");
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void onLogout() {
            f2b.o("FirebaseMessagingInit", "onLogout");
            hnh.m("firebase_sp").H("firebase.token");
            FirebaseMessaging.t().q().b(new lfd() { // from class: com.oplus.aiunit.vision.ht7
                @Override // com.oplus.aiunit.vision.lfd
                public final void onComplete(nkm nkmVar) {
                    FirebaseMessagingInitializer.c.b(nkmVar);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/international/firebase/message/FirebaseMessagingInitializer$d", "Lcom/oplus/aiunit/vision/yb1;", "", "result", "", "e", "(Ljava/lang/String;)V", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends yb1<String> {
        public final /* synthetic */ String i;

        public d(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            f2b.c("FirebaseMessagingInit", "sendTokenToServer onFailure() called with: e = " + e + ", errMsg = " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(String result) {
            f2b.c("FirebaseMessagingInit", "sendTokenToServer onSuccess() called with: result = " + result + ", cls = " + (result != null ? result.getClass() : null));
            hnh.m("firebase_sp").B("firebase.token", this.i);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/international/firebase/message/FirebaseMessagingInitializer$e", "Lcom/oplus/aiunit/vision/yb1;", "", "result", "", "e", "(Ljava/lang/String;)V", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends yb1<String> {
        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            f2b.c("FirebaseMessagingInit", "unregisterServerToken onFailure() called with: e = " + e + ", errMsg = " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(String result) {
            f2b.c("FirebaseMessagingInit", "unregisterServerToken onSuccess() called with: result = " + result);
        }
    }

    private final String getVersion() {
        String str = tg0.d;
        Intrinsics.checkNotNull(str);
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() <= 1) {
            return "";
        }
        return listSplit$default.get(0) + "." + listSplit$default.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAfterPrivacyAgreed$lambda$0(FirebaseMessagingInitializer firebaseMessagingInitializer, String str) {
        try {
            nr7.q(jf8.a());
            FirebaseMessaging.t().E(true);
            firebaseMessagingInitializer.subscribeTopic(str, "app.version.topic");
            firebaseMessagingInitializer.subscribeTopic("o.health.v.1.0", "version.topic");
            firebaseMessagingInitializer.sendToken();
            firebaseMessagingInitializer.registerAccount();
            firebaseMessagingInitializer.monitorDeviceStatus();
        } catch (Exception e2) {
            f2b.h("FirebaseMessagingInit", "FcmInit " + e2.getMessage(), e2);
        }
    }

    private final void monitorDeviceStatus() {
        lo4.devicePrimary.nodeApi.b(new b());
        lo4.managerApi.j(new my5() { // from class: com.oplus.aiunit.vision.ft7
            @Override // com.oplus.aiunit.vision.my5
            public final void b(int i) {
                FirebaseMessagingInitializer.monitorDeviceStatus$lambda$1(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void monitorDeviceStatus$lambda$1(int i) {
        f2b.c("FirebaseMessagingInit", "monitorDeviceStatus() called addDeviceListSizeChangeListener " + i);
        if (i == 0) {
            FirebaseApi.INSTANCE.a().n1("device.unbond", "device.topic");
        } else {
            FirebaseApi.INSTANCE.a().n1("device.bond", "device.topic");
        }
    }

    private final void registerAccount() {
        f2b.c("FirebaseMessagingInit", "registerAccount");
        bm.a().w(new c());
        subscribeTopic("o.topic." + bm.a().f(), "o.topic.region");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendToken() {
        FirebaseMessaging.t().w().b(new lfd() { // from class: com.oplus.aiunit.vision.dt7
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                FirebaseMessagingInitializer.sendToken$lambda$2(this.a, nkmVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendToken$lambda$2(FirebaseMessagingInitializer firebaseMessagingInitializer, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.p()) {
            f2b.w("FirebaseMessagingInit", "Fetching FCM registration token failed", it.k());
            return;
        }
        String str = (String) it.l();
        String strT = hnh.m("firebase_sp").t("firebase.token");
        if (!Intrinsics.areEqual(strT, str)) {
            Intrinsics.checkNotNull(str);
            firebaseMessagingInitializer.sendTokenToServer(str);
        }
        f2b.c("FirebaseMessagingInit", "OnCompleteListener token is " + str + ", oldToken is " + strT);
    }

    private final void sendTokenToServer(String token) {
        f2b.c("FirebaseMessagingInit", "sendTokenToServer() called with: token = " + token);
        if (TextUtils.isEmpty(token)) {
            return;
        }
        ((a) k3h.b(a.class)).a(MapsKt.mapOf(TuplesKt.to(AppConfig.CHANNEL, "Google"), TuplesKt.to("registerId", token))).D0(mqh.d()).subscribe(new d(token));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void subscribeTopic(String topic, String cacheKey) {
        FirebaseApi.INSTANCE.a().n1(topic, cacheKey);
    }

    private final void unregisterServerToken(String oldToken) {
        f2b.c("FirebaseMessagingInit", "unregisterServerToken() called with: oldToken = " + oldToken);
        if (TextUtils.isEmpty(oldToken)) {
            return;
        }
        ((a) k3h.b(a.class)).b(MapsKt.mapOf(TuplesKt.to(AppConfig.CHANNEL, "Google"), TuplesKt.to("registerId", oldToken))).D0(mqh.d()).subscribe(new e());
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        super.initAfterPrivacyAgreed();
        final String version = getVersion();
        f2b.c("FirebaseMessagingInit", "initAfterPrivacyAgreed version " + version);
        ThreadUtils.doInBackground("FcmInit", new Runnable() { // from class: com.oplus.aiunit.vision.et7
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessagingInitializer.initAfterPrivacyAgreed$lambda$0(this.i, version);
            }
        });
    }
}
