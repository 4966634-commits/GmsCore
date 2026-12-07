package com.heytap.health.insight.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.router.UnitType;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.manager.DevicePairHelper;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.hrv.viewmodel.AchievementSkipVM;
import com.heytap.health.insight.service.InsightBroadcast;
import com.heytap.health.insight.singledimen.SingleDimenDevApi;
import com.heytap.health.insight.singledimen.d;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fba;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.qk9;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0004\r\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/insight/service/InsightBroadcast;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "f", "(Lcom/heytap/health/base/base/BaseActivity;)V", "e", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/insight/service/InsightBroadcast$InsightSyncBroadcastReceiver;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "c", "()Lcom/heytap/health/insight/service/InsightBroadcast$InsightSyncBroadcastReceiver;", "receiver", "b", "InsightSyncBroadcastReceiver", "PushCommonMsg", "InsightPushContent", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightBroadcast {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy receiver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightBroadcast.d();
        }
    });

    @StabilityInferred(parameters = 1)
    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/insight/service/InsightBroadcast$InsightPushContent;", "", "date", "", "type", "subType", "code", "", "<init>", "(IIILjava/lang/String;)V", "getDate", "()I", "getType", "getSubType", "getCode", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InsightPushContent {
        public static final int $stable = 0;

        @NotNull
        private final String code;
        private final int date;
        private final int subType;
        private final int type;

        public InsightPushContent(int i, int i2, int i3, @NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.date = i;
            this.type = i2;
            this.subType = i3;
            this.code = code;
        }

        public static /* synthetic */ InsightPushContent copy$default(InsightPushContent insightPushContent, int i, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = insightPushContent.date;
            }
            if ((i4 & 2) != 0) {
                i2 = insightPushContent.type;
            }
            if ((i4 & 4) != 0) {
                i3 = insightPushContent.subType;
            }
            if ((i4 & 8) != 0) {
                str = insightPushContent.code;
            }
            return insightPushContent.copy(i, i2, i3, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        /* renamed from: component2, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* renamed from: component3, reason: from getter */
        public final int getSubType() {
            return this.subType;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final InsightPushContent copy(int date, int type, int subType, @NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new InsightPushContent(date, type, subType, code);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsightPushContent)) {
                return false;
            }
            InsightPushContent insightPushContent = (InsightPushContent) other;
            return this.date == insightPushContent.date && this.type == insightPushContent.type && this.subType == insightPushContent.subType && Intrinsics.areEqual(this.code, insightPushContent.code);
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        public final int getDate() {
            return this.date;
        }

        public final int getSubType() {
            return this.subType;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.date) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.subType)) * 31) + this.code.hashCode();
        }

        @NotNull
        public String toString() {
            return "InsightPushContent(date=" + this.date + ", type=" + this.type + ", subType=" + this.subType + ", code=" + this.code + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/insight/service/InsightBroadcast$InsightSyncBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", DataCollection.CONTENT, "", "b", "(Ljava/lang/String;)Z", "needDelay", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InsightSyncBroadcastReceiver extends BroadcastReceiver {
        public final void a(boolean needDelay) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new InsightBroadcast$InsightSyncBroadcastReceiver$doQuery$1(needDelay, null), 3, null);
        }

        public final boolean b(String content) {
            try {
                f2b.o("InsightBroadcast", "isInsightPush push content:" + content);
                if (content != null && !StringsKt.isBlank(content)) {
                    return ((PushCommonMsg) new Gson().fromJson(content, PushCommonMsg.class)).getMessageType() == 20;
                }
                return false;
            } catch (Exception e) {
                f2b.g("InsightBroadcast", "isInsightPush " + content + ", error:" + e.getMessage());
                return false;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            f2b.o("InsightBroadcast", "InsightSyncBroadcastReceiver " + (intent != null ? intent.getAction() : null));
            String action = intent != null ? intent.getAction() : null;
            if (action != null) {
                switch (action.hashCode()) {
                    case -2112708277:
                        if (action.equals("action_broadcast_spt_push_msg")) {
                            f2b.o("InsightBroadcast", "InsightSyncBroadcastReceiver obtain push");
                            if (b(intent.getStringExtra(DataCollection.CONTENT))) {
                                a(false);
                                break;
                            }
                        }
                        break;
                    case 189628405:
                        if (action.equals("ACTION_DB_SYNC_ALL")) {
                            f2b.o("InsightBroadcast", "InsightSyncBroadcastReceiver obtain db sync");
                            a(true);
                            break;
                        }
                        break;
                    case 647021111:
                        if (action.equals("com.heytap.health.action_data_refresh") && intent.getIntExtra("refresh_type", -1) == 3) {
                            f2b.o("InsightBroadcast", "receive db data sleep refresh, refresh sleep data");
                            Context contextA = jf8.a();
                            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                            if (c0f.b(contextA)) {
                                d.a.p(ModuleType.SLEEP);
                                break;
                            }
                        }
                        break;
                    case 919037506:
                        if (action.equals("ACTION_UNIT_CHANGE")) {
                            int[] intArrayExtra = intent.getIntArrayExtra("unit_type");
                            f2b.o("InsightBroadcast", "account unit change:" + intArrayExtra);
                            if (intArrayExtra != null && ArraysKt.contains(intArrayExtra, UnitType.TEMPER.getType())) {
                                InsightDevSync.a.B();
                                break;
                            }
                        }
                        break;
                    case 1385219113:
                        if (action.equals("action_broadcast_device_sleep_wakeup")) {
                            f2b.o("InsightBroadcast", "receive wakeup notify");
                            new fba().d();
                            break;
                        }
                        break;
                    case 1490900669:
                        if (action.equals("ACTION_DB_SLEEP_SCORE_CHANGE")) {
                            f2b.o("InsightBroadcast", "obtain sleep score change");
                            Context contextA2 = jf8.a();
                            Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                            if (c0f.h(contextA2)) {
                                new SingleDimenDevApi(InsightDevSync.a).q();
                                break;
                            }
                        }
                        break;
                }
            }
        }
    }

    @StabilityInferred(parameters = 1)
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/insight/service/InsightBroadcast$PushCommonMsg;", "", "messageType", "", "packageObject", "Lcom/heytap/health/insight/service/InsightBroadcast$InsightPushContent;", "<init>", "(ILcom/heytap/health/insight/service/InsightBroadcast$InsightPushContent;)V", "getMessageType", "()I", "getPackageObject", "()Lcom/heytap/health/insight/service/InsightBroadcast$InsightPushContent;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PushCommonMsg {
        public static final int $stable = 0;
        private final int messageType;

        @NotNull
        private final InsightPushContent packageObject;

        public PushCommonMsg(int i, @NotNull InsightPushContent packageObject) {
            Intrinsics.checkNotNullParameter(packageObject, "packageObject");
            this.messageType = i;
            this.packageObject = packageObject;
        }

        public static /* synthetic */ PushCommonMsg copy$default(PushCommonMsg pushCommonMsg, int i, InsightPushContent insightPushContent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pushCommonMsg.messageType;
            }
            if ((i2 & 2) != 0) {
                insightPushContent = pushCommonMsg.packageObject;
            }
            return pushCommonMsg.copy(i, insightPushContent);
        }

        /* renamed from: component1, reason: from getter */
        public final int getMessageType() {
            return this.messageType;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final InsightPushContent getPackageObject() {
            return this.packageObject;
        }

        @NotNull
        public final PushCommonMsg copy(int messageType, @NotNull InsightPushContent packageObject) {
            Intrinsics.checkNotNullParameter(packageObject, "packageObject");
            return new PushCommonMsg(messageType, packageObject);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PushCommonMsg)) {
                return false;
            }
            PushCommonMsg pushCommonMsg = (PushCommonMsg) other;
            return this.messageType == pushCommonMsg.messageType && Intrinsics.areEqual(this.packageObject, pushCommonMsg.packageObject);
        }

        public final int getMessageType() {
            return this.messageType;
        }

        @NotNull
        public final InsightPushContent getPackageObject() {
            return this.packageObject;
        }

        public int hashCode() {
            return (Integer.hashCode(this.messageType) * 31) + this.packageObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "PushCommonMsg(messageType=" + this.messageType + ", packageObject=" + this.packageObject + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/insight/service/InsightBroadcast$b", "Lcom/heytap/health/devicemanager/manager/DevicePairHelper$a;", "", IDeviceEvent.FLAG_MAC, "", "isReset", "isOobeFinish", "", "b", "(Ljava/lang/String;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements DevicePairHelper.a {
        public final /* synthetic */ WeakReference<BaseActivity> a;

        public b(WeakReference<BaseActivity> weakReference) {
            this.a = weakReference;
        }

        @Override // com.heytap.health.devicemanager.manager.DevicePairHelper.a
        public void a(String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
        }

        @Override // com.heytap.health.devicemanager.manager.DevicePairHelper.a
        public void b(String mac, boolean isReset, boolean isOobeFinish) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            BaseActivity baseActivity = this.a.get();
            if (baseActivity == null || baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                f2b.o("InsightBroadcast", "registerDeviceConnect onConnect ignored, activity invalid");
                DevicePairHelper.j.f(this);
                return;
            }
            boolean zK0 = qk9.a(mac).K0();
            f2b.o("InsightBroadcast", "registerDeviceConnect onConnect:" + isOobeFinish + ", isReset:" + isReset + ", support:" + zK0);
            if (isReset && isOobeFinish && zK0) {
                ((AchievementSkipVM) new ViewModelProvider(baseActivity).get(AchievementSkipVM.class)).B();
            }
        }
    }

    public static final InsightSyncBroadcastReceiver d() {
        return new InsightSyncBroadcastReceiver();
    }

    public static final void g(BaseActivity baseActivity) {
        final b bVar = new b(new WeakReference(baseActivity));
        DevicePairHelper.j.e(bVar);
        baseActivity.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.heytap.health.insight.service.InsightBroadcast$registerDeviceConnect$1$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onCreate(LifecycleOwner lifecycleOwner) {
                super.onCreate(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                DevicePairHelper.j.f(bVar);
                owner.getLifecycle().removeObserver(this);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner lifecycleOwner) {
                super.onPause(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                super.onResume(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStart(LifecycleOwner lifecycleOwner) {
                super.onStart(lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onStop(LifecycleOwner lifecycleOwner) {
                super.onStop(lifecycleOwner);
            }
        });
    }

    public final InsightSyncBroadcastReceiver c() {
        return (InsightSyncBroadcastReceiver) this.receiver.getValue();
    }

    public final void e() {
        f2b.o("InsightBroadcast", "registerDbReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ACTION_DB_SYNC_ALL");
        intentFilter.addAction("com.heytap.health.action_data_refresh");
        intentFilter.addAction("ACTION_DB_SLEEP_SCORE_CHANGE");
        intentFilter.addAction("ACTION_UNIT_CHANGE");
        intentFilter.addAction("action_broadcast_device_sleep_wakeup");
        orf.a(jf8.a(), c(), intentFilter, 4);
    }

    public final void f(@NotNull final BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        f2b.o("InsightBroadcast", "registerDeviceConnect");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n8a
            @Override // java.lang.Runnable
            public final void run() {
                InsightBroadcast.g(baseActivity);
            }
        });
    }

    public final void h() {
        f2b.o("InsightBroadcast", "registerPushReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_broadcast_spt_push_msg");
        orf.a(jf8.a(), c(), intentFilter, 4);
    }

    public final void i() {
        h();
        e();
    }
}
