package com.heytap.device.sleep;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.protocol.fitness.FitnessProto$SleepModelSetting;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.pz8;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/device/sleep/SleepModeRepository;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepModeRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0013J!\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0004H\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001b2\b\b\u0002\u0010-\u001a\u00020\u000e¢\u0006\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u00101R\u0014\u00105\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00101¨\u00066"}, d2 = {"Lcom/heytap/device/sleep/SleepModeRepository$Companion;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/SleepModelSettings;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/databaseengine/model/SleepModelSettings;", "setting", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/databaseengine/model/SleepModelSettings;)V", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "", "c", "()I", "b", "k", "j", "", "d", "()Z", "g", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "useDefault", "e", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Z)Ljava/lang/String;", "", "time", "n", "(J)V", "o", "sleepMode", TtmlNode.TAG_P, "(Lcom/heytap/databaseengine/model/SleepModelSettings;)Z", "Lcom/heytap/health/protocol/fitness/FitnessProto$SleepModelSetting;", "deviceProtoData", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/protocol/fitness/FitnessProto$SleepModelSetting;)Lcom/heytap/databaseengine/model/SleepModelSettings;", "type", Constants.EXTRA_INTENT_ACTION, "q", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "NOTIFICATION_ID", "I", "ACTION_SLEEP_SETTING_CHANGED", "ACTION_SLEEP_SETTING_CHANGED_FROM_TP", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T> implements a04 {
            public final /* synthetic */ SportHealthSetting i;
            public final /* synthetic */ boolean j;
            public final /* synthetic */ List<String> k;
            public final /* synthetic */ CountDownLatch l;

            public a(SportHealthSetting sportHealthSetting, boolean z, List<String> list, CountDownLatch countDownLatch) {
                this.i = sportHealthSetting;
                this.j = z;
                this.k = list;
                this.l = countDownLatch;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void accept(CommonBackBean it) {
                String strC;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getErrorCode() != 0 || it.getObj() == null) {
                    strC = null;
                } else {
                    Object obj = it.getObj();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.heytap.databaseengine.model.UserPreference>");
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() != 0 && !TextUtils.isEmpty(((UserPreference) arrayList.get(0)).getValue())) {
                        strC = ((UserPreference) arrayList.get(0)).getValue();
                        f2b.o("SleepModeRepository", "Read preference success, name=" + this.i.name() + ", value=" + strC);
                    }
                }
                if (strC == null && this.j) {
                    strC = pcj.c(this.i);
                    f2b.o("SleepModeRepository", "Read preference is empty, name=" + this.i.name() + ", use default=" + strC);
                }
                List<String> list = this.k;
                Intrinsics.checkNotNull(strC);
                list.add(strC);
                this.l.countDown();
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class b<T> implements a04 {
            public final /* synthetic */ boolean i;
            public final /* synthetic */ SportHealthSetting j;
            public final /* synthetic */ List<String> k;
            public final /* synthetic */ CountDownLatch l;

            public b(boolean z, SportHealthSetting sportHealthSetting, List<String> list, CountDownLatch countDownLatch) {
                this.i = z;
                this.j = sportHealthSetting;
                this.k = list;
                this.l = countDownLatch;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (this.i) {
                    String strC = pcj.c(this.j);
                    f2b.o("SleepModeRepository", "Read preference fail, name=" + this.j.name() + ", use default=" + strC + ", error:" + it);
                    List<String> list = this.k;
                    Intrinsics.checkNotNull(strC);
                    list.add(strC);
                }
                this.l.countDown();
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class c<T> implements a04 {
            public final /* synthetic */ AtomicBoolean i;
            public final /* synthetic */ CountDownLatch j;

            public c(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
                this.i = atomicBoolean;
                this.j = countDownLatch;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(CommonBackBean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.i.set(it.getErrorCode() == 0);
                this.j.countDown();
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class d<T> implements a04 {
            public final /* synthetic */ AtomicBoolean i;
            public final /* synthetic */ CountDownLatch j;

            public d(AtomicBoolean atomicBoolean, CountDownLatch countDownLatch) {
                this.i = atomicBoolean;
                this.j = countDownLatch;
            }

            @Override // com.oplus.aiunit.vision.a04
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                f2b.g("SleepModeRepository", "Save sleep mode to db fail=" + it);
                this.i.set(false);
                this.j.countDown();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String f(Companion companion, SportHealthSetting sportHealthSetting, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.e(sportHealthSetting, z);
        }

        @NotNull
        public final SleepModelSettings a(@NotNull FitnessProto$SleepModelSetting deviceProtoData) {
            Intrinsics.checkNotNullParameter(deviceProtoData, "deviceProtoData");
            SleepModelSettings sleepModelSettings = new SleepModelSettings();
            sleepModelSettings.setTimestamp(deviceProtoData.getTime());
            sleepModelSettings.setStartNow(pcj.k(deviceProtoData.getStartNow()) ? 1 : 0);
            sleepModelSettings.setAccordRestSwitch(pcj.k(deviceProtoData.getAccordRestSwitch()) ? 1 : 0);
            sleepModelSettings.setStateSyncUpdateTime(deviceProtoData.getStateSyncTime());
            sleepModelSettings.setStateSync(pcj.k(deviceProtoData.getStateSync()) ? 1 : 0);
            return sleepModelSettings;
        }

        @JvmStatic
        public final int b() {
            String strF = f(this, SportHealthSetting.BED_TIME_SWITCH, false, 2, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                return Integer.parseInt(strF);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                if (Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th))) != null) {
                    return 0;
                }
                throw new KotlinNothingValueException();
            }
        }

        @JvmStatic
        public final int c() {
            String strF = f(this, SportHealthSetting.BED_TIME, false, 2, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                return Integer.parseInt(strF);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                if (Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th))) != null) {
                    return 15;
                }
                throw new KotlinNothingValueException();
            }
        }

        public final boolean d() {
            return Intrinsics.areEqual("1", f(this, SportHealthSetting.CLOSE_MUSIC, false, 2, null));
        }

        @JvmStatic
        @SuppressLint({"CheckResult"})
        @NotNull
        public final String e(@NotNull SportHealthSetting item, boolean useDefault) throws InterruptedException {
            Intrinsics.checkNotNullParameter(item, "item");
            String ssoid = bm.a().getSsoid();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList = new ArrayList();
            SportHealthDataAPI.getInstance().getUserPreferenceNew(ssoid, item.name(), "", true).D0(pz8.a()).h0(pz8.a()).b(new a(item, useDefault, arrayList, countDownLatch), new b(useDefault, item, arrayList, countDownLatch));
            countDownLatch.await(10L, TimeUnit.SECONDS);
            if (arrayList.size() > 0) {
                return (String) arrayList.get(0);
            }
            if (!useDefault) {
                return "";
            }
            String strC = pcj.c(item);
            f2b.o("SleepModeRepository", "Read preference fail, name=" + item.name() + ", use default=" + strC);
            Intrinsics.checkNotNull(strC);
            return strC;
        }

        public final int g() {
            String strF = f(this, SportHealthSetting.SLEEP_GOAL, false, 2, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                return Integer.parseInt(strF);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                if (Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th))) != null) {
                    return 0;
                }
                throw new KotlinNothingValueException();
            }
        }

        @JvmStatic
        @NotNull
        public final SleepModelSettings h() {
            SleepModelSettings sleepModelSettings = (SleepModelSettings) nk8.b(f(this, SportHealthSetting.SLEEP_MODEL_SETTINGS, false, 2, null), new TypeToken<SleepModelSettings>() { // from class: com.heytap.device.sleep.SleepModeRepository$Companion$readSleepModeFromDBAndSP$modeSettings$1
            }.getType());
            if (sleepModelSettings == null) {
                sleepModelSettings = new SleepModelSettings();
            }
            i(sleepModelSettings);
            f2b.o("SleepModeRepository", "Read sleep mode from DB+SP, it=" + sleepModelSettings);
            return sleepModelSettings;
        }

        public final void i(@NotNull SleepModelSettings setting) {
            Intrinsics.checkNotNullParameter(setting, "setting");
            setting.setStateSyncUpdateTime(hnh.l().r("sleep_setting_state_sync_last_time", 0L));
        }

        public final int j() {
            String strF = f(this, SportHealthSetting.STAY_UP_BED_TIME_SWITCH, false, 2, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                return Integer.parseInt(strF);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                if (Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th))) != null) {
                    return 0;
                }
                throw new KotlinNothingValueException();
            }
        }

        public final int k() {
            String strF = f(this, SportHealthSetting.STAY_UP_BED_TIME, false, 2, null);
            try {
                Result.Companion companion = Result.INSTANCE;
                return Integer.parseInt(strF);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                if (Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th))) != null) {
                    return 0;
                }
                throw new KotlinNothingValueException();
            }
        }

        @JvmStatic
        @Nullable
        public final SleepSettingBean.SleepRestSetting l() {
            return (SleepSettingBean.SleepRestSetting) nk8.b(m(), new TypeToken<SleepSettingBean.SleepRestSetting>() { // from class: com.heytap.device.sleep.SleepModeRepository$Companion$readUserRestFromDB$1
            }.getType());
        }

        @JvmStatic
        @NotNull
        public final String m() throws InterruptedException {
            String strE = e(SportHealthSetting.USER_REST_NEW, false);
            return strE.length() == 0 ? e(SportHealthSetting.USER_REST, true) : strE;
        }

        public final void n(long time) {
            hnh.l().A("sleep_setting_start_now_last_time", time);
        }

        public final void o(long time) {
            f2b.o("SleepModeRepository", "Save sleep mode sync update time=" + time);
            hnh.l().A("sleep_setting_state_sync_last_time", time);
        }

        @SuppressLint({"CheckResult"})
        public final boolean p(@NotNull SleepModelSettings sleepMode) {
            Intrinsics.checkNotNullParameter(sleepMode, "sleepMode");
            String dbJSON = sleepMode.toDbJSON();
            f2b.o("SleepModeRepository", "saveSleepModel: " + dbJSON);
            UserPreference userPreference = new UserPreference();
            userPreference.setSsoid(bm.a().getSsoid());
            userPreference.setSyncStatus(0);
            userPreference.setModifiedTime(System.currentTimeMillis());
            userPreference.setKey("SLEEP_MODEL_SETTINGS");
            userPreference.setValue(dbJSON);
            userPreference.setPushToCloud(true);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            SportHealthDataAPI.getInstance().setUserPreference(userPreference).D0(pz8.a()).b(new c(atomicBoolean, countDownLatch), new d(atomicBoolean, countDownLatch));
            countDownLatch.await(10L, TimeUnit.SECONDS);
            return atomicBoolean.get();
        }

        public final void q(@NotNull SportHealthSetting type, @NotNull String action) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(action, "action");
            f2b.o("SleepModeRepository", "Send sleep setting changed broadcast, type=" + type.name() + " action=" + action);
            Context contextA = jf8.a();
            Intent intent = new Intent(action);
            intent.putExtra("type", type.name());
            intent.setPackage(contextA.getPackageName());
            contextA.sendBroadcast(intent);
        }

        public Companion() {
        }
    }

    @JvmStatic
    @SuppressLint({"CheckResult"})
    @NotNull
    public static final String a(@NotNull SportHealthSetting sportHealthSetting, boolean z) {
        return INSTANCE.e(sportHealthSetting, z);
    }

    @JvmStatic
    @NotNull
    public static final String b() {
        return INSTANCE.m();
    }
}
