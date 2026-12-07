package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.device_settings.health.SportHealthSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/fcj;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "item", "", "useDefault", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Z)Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class fcj {

    @NotNull
    public static final fcj a = new fcj();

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

    @JvmStatic
    @SuppressLint({"CheckResult"})
    @NotNull
    public static final String a(@NotNull SportHealthSetting item, boolean useDefault) throws InterruptedException {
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

    @JvmStatic
    @NotNull
    public static final String b() throws InterruptedException {
        String strA = a(SportHealthSetting.USER_REST_NEW, false);
        return strA.length() == 0 ? a(SportHealthSetting.USER_REST, true) : strA;
    }
}
