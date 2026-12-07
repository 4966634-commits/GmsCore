package com.oplus.aiunit.core.data;

import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.yo5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 I2\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tB\u0019\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\"\u0010\u001f\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R(\u0010(\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010 \u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010#R\"\u0010,\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010#R\"\u00100\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b.\u0010\u0016\"\u0004\b/\u0010\u001eR\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010<\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0019\u001a\u0004\b:\u0010\u000e\"\u0004\b;\u0010\u0005R*\u0010E\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/oplus/aiunit/core/data/a;", "", "", "detectName", "<init>", "(Ljava/lang/String;)V", "name", "Landroid/os/Bundle;", "data", "(Ljava/lang/String;Landroid/os/Bundle;)V", "", "available", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/yo5;", "g", "()Lcom/oplus/aiunit/vision/yo5;", "b", "()Landroid/os/Bundle;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "e", "()Z", "Ljava/lang/String;", "getDetectName", "I", "c", "setState", "(I)V", "state", "Z", "f", "setSupport", "(Z)V", "isSupport", "d", "setAvailable", "isAvailable", "isUnavailableBySelf", "setUnavailableBySelf", "isUnavailableBySelf$annotations", "()V", "isLLM", "setLLM", "getRunType", "setRunType", "runType", "", CmcdData.STREAMING_FORMAT_HLS, "J", "getDownloadSize", "()J", "setDownloadSize", "(J)V", "downloadSize", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getCustom", "setCustom", "custom", "", "Lcom/oplus/aiunit/core/data/AIConfig;", "j", "Ljava/util/List;", "getConfigList", "()Ljava/util/List;", "setConfigList", "(Ljava/util/List;)V", "configList", "k", "Landroid/os/Bundle;", "inData", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String detectName;

    /* renamed from: b, reason: from kotlin metadata */
    public int state;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isSupport;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isAvailable;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isUnavailableBySelf;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isLLM;

    /* renamed from: g, reason: from kotlin metadata */
    public int runType;

    /* renamed from: h, reason: from kotlin metadata */
    public long downloadSize;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String custom;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public List<AIConfig> configList;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Bundle inData;

    public a(String str) {
        this.detectName = str;
        this.inData = new Bundle();
    }

    public final int a() {
        return e() ? 1 : 0;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Bundle getInData() {
        return this.inData;
    }

    /* renamed from: c, reason: from getter */
    public final int getState() {
        return this.state;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final boolean e() {
        return Intrinsics.areEqual(this.detectName, "aigc_call_summary") || Intrinsics.areEqual(this.detectName, "aigc_sdinpainting") || Intrinsics.areEqual(this.detectName, "aigc_article_summary") || Intrinsics.areEqual(this.detectName, "aigc_segmentation") || Intrinsics.areEqual(this.detectName, "audio_asr");
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsSupport() {
        return this.isSupport;
    }

    @NotNull
    public final yo5 g() {
        ArrayList arrayList;
        try {
            arrayList = this.inData.getParcelableArrayList("ai::key::detect_data_unit_info_list");
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } catch (Throwable th) {
            o1.c("DetectData", "toDetectInfo " + th.getMessage());
            arrayList = new ArrayList();
        }
        return !arrayList.isEmpty() ? new yo5(this.detectName, arrayList) : new yo5(this.detectName, this.isAvailable, this.isSupport);
    }

    @NotNull
    public String toString() {
        return "DetectData(name=" + this.detectName + ", state=" + this.state + ", support=" + this.isSupport + ", available=" + this.isAvailable + ", config=" + this.configList + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String name, @NotNull Bundle data) {
        Object objM4889constructorimpl;
        this(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.inData = data;
        data.setClassLoader(a.class.getClassLoader());
        this.state = data.getInt("ai::key::detect_data_state", 0);
        this.isAvailable = data.getBoolean("ai::key::detect_data_available", false);
        this.isUnavailableBySelf = data.getBoolean("ai::key::detect_data_unavailable_self", false);
        this.isSupport = data.getBoolean("package::unit_supported", false);
        if (data.containsKey("package::unit_supported") && !this.isSupport && !this.isUnavailableBySelf) {
            this.isSupport = true;
        }
        if (!this.isSupport && this.isAvailable) {
            this.isSupport = true;
        }
        this.isLLM = data.getBoolean("ai::key::detect_data_llm", false);
        int i = data.getInt("ai::key::detect_data_run_type", -1);
        this.runType = i;
        if (i == -1) {
            int iA = a();
            this.runType = iA;
            data.putInt("ai::key::detect_data_run_type", iA);
        }
        this.downloadSize = data.getLong("ai::key::detect_download_size", 0L);
        this.custom = data.getString("ai::key::unit_config_custom", null);
        String string = data.getString("package::ai_config_list", "");
        if (string == null || string.length() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                AIConfig.Companion companion2 = AIConfig.INSTANCE;
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                arrayList.add(companion2.parse(jSONObject));
            }
            this.configList = arrayList;
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            o1.c("DetectData", "AIConfig parse failed " + thM4892exceptionOrNullimpl.getMessage());
            this.configList = CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String name, boolean z) {
        this(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.isAvailable = z;
        this.state = z ? 1 : 0;
        this.isUnavailableBySelf = !z;
        this.isSupport = z;
        this.isLLM = e();
        this.runType = a();
        Bundle bundle = new Bundle();
        bundle.setClassLoader(a.class.getClassLoader());
        bundle.putBoolean("ai::key::detect_data_available", this.isAvailable);
        bundle.putInt("ai::key::detect_data_state", this.state);
        bundle.putBoolean("ai::key::detect_data_unavailable_self", this.isUnavailableBySelf);
        bundle.putBoolean("package::unit_supported", this.isSupport);
        bundle.putBoolean("ai::key::detect_data_llm", this.isLLM);
        bundle.putInt("ai::key::detect_data_run_type", this.runType);
        this.inData = bundle;
    }
}
