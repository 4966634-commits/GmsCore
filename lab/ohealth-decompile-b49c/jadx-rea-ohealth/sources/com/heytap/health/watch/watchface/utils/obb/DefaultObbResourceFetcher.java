package com.heytap.health.watch.watchface.utils.obb;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.wbd;
import com.oplus.aiunit.vision.x1e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\t\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher;", "", "<init>", "()V", "", "tag", "Lcom/oplus/aiunit/vision/wbd;", "callback", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/wbd;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "TAG", "SwitchGlobalResult", "watchface_common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DefaultObbResourceFetcher {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ObbResourceFetcher";

    @Keep
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher$SwitchGlobalResult;", "", "switchStatus", "", DBTableConstants.BreathRateTable.CONFIG, "", "<init>", "(ILjava/lang/String;)V", "getSwitchStatus", "()I", "getConfig", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SwitchGlobalResult {

        @Nullable
        private final String config;
        private final int switchStatus;

        public SwitchGlobalResult(int i, @Nullable String str) {
            this.switchStatus = i;
            this.config = str;
        }

        public static /* synthetic */ SwitchGlobalResult copy$default(SwitchGlobalResult switchGlobalResult, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = switchGlobalResult.switchStatus;
            }
            if ((i2 & 2) != 0) {
                str = switchGlobalResult.config;
            }
            return switchGlobalResult.copy(i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSwitchStatus() {
            return this.switchStatus;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getConfig() {
            return this.config;
        }

        @NotNull
        public final SwitchGlobalResult copy(int switchStatus, @Nullable String config) {
            return new SwitchGlobalResult(switchStatus, config);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SwitchGlobalResult)) {
                return false;
            }
            SwitchGlobalResult switchGlobalResult = (SwitchGlobalResult) other;
            return this.switchStatus == switchGlobalResult.switchStatus && Intrinsics.areEqual(this.config, switchGlobalResult.config);
        }

        @Nullable
        public final String getConfig() {
            return this.config;
        }

        public final int getSwitchStatus() {
            return this.switchStatus;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.switchStatus) * 31;
            String str = this.config;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "SwitchGlobalResult(switchStatus=" + this.switchStatus + ", config=" + this.config + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher$a;", "", "", "", "switchType", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher$SwitchGlobalResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/ocd;", "watchface_common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @x1e("v1/c2s/globalSwitch/queryGlobalOpenSwitch")
        @NotNull
        ocd<BaseResponse<SwitchGlobalResult>> a(@gy1 @NotNull Map<String, String> switchType);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nObbResourceFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObbResourceFetcher.kt\ncom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher$fetch$1\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n*L\n1#1,64:1\n64#2,10:65\n*S KotlinDebug\n*F\n+ 1 ObbResourceFetcher.kt\ncom/heytap/health/watch/watchface/utils/obb/DefaultObbResourceFetcher$fetch$1\n*L\n50#1:65,10\n*E\n"})
    public static final class b<T> implements a04 {
        public final /* synthetic */ String j;
        public final /* synthetic */ wbd k;

        public b(String str, wbd wbdVar) {
            this.j = str;
            this.k = wbdVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(BaseResponse<SwitchGlobalResult> result) throws JSONException {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c(DefaultObbResourceFetcher.this.getTAG(), "fetch -> tag:" + this.j + " => " + result);
            if (!result.isSuccess()) {
                this.k.a(new IllegalStateException(result.getMessage()));
                return;
            }
            String config = result.getBody().getConfig();
            if (config == null) {
                config = "{}";
            }
            String string = new JSONObject(config).getString(this.j);
            Intrinsics.checkNotNull(string);
            Object objFromJson = null;
            try {
                if (string.length() != 0) {
                    objFromJson = new Gson().fromJson(string, (Class<Object>) ObbResourceInfo.class);
                }
            } catch (JsonSyntaxException e) {
                iha.c("toListObj error " + e.getMessage() + " > " + string);
            }
            ObbResourceInfo obbResourceInfo = (ObbResourceInfo) objFromJson;
            if (obbResourceInfo != null) {
                this.k.b(obbResourceInfo);
            } else {
                this.k.a(new IllegalStateException(string));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ wbd j;

        public c(wbd wbdVar) {
            this.j = wbdVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.h(DefaultObbResourceFetcher.this.getTAG(), "ObbResourceFetcher fetch error: " + it.getMessage(), it);
            this.j.a(new IllegalStateException(it.getMessage()));
        }
    }

    @SuppressLint({"CheckResult"})
    public void a(@NotNull String tag, @NotNull wbd callback) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((a) k3h.c(a.class)).a(MapsKt.mapOf(TuplesKt.to("switchType", "1000"))).D0(mqh.d()).b(new b(tag, callback), new c(callback));
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }
}
