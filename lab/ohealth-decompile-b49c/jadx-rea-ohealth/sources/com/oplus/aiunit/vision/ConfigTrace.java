package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00112\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\t2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R&\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00180*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b1\u0010$R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u0010&\"\u0004\b5\u0010\u0015R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00103\u001a\u0004\b6\u0010&\"\u0004\b7\u0010\u0015R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b\n\u0010\u0017\"\u0004\b:\u0010;R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00109\u001a\u0004\b\u000b\u0010\u0017\"\u0004\b<\u0010;R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00103\u001a\u0004\b=\u0010&\"\u0004\b>\u0010\u0015R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00103\u001a\u0004\b?\u0010&\"\u0004\b@\u0010\u0015R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00100\u001a\u0004\b8\u0010$\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/lr3;", "", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "", "configId", "", "configType", "configVersion", "", "isHardcode", "isPreload", "state", "currStep", "configPath", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Ljava/lang/String;IIZZIILjava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "(I)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "Lkotlin/Function1;", Constants.EXTRA_INTENT_ACTION, "n", "(Lkotlin/jvm/functions/Function1;)V", "u", "(Lkotlin/jvm/functions/Function1;)Z", "isFailed", "c", "(Z)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "(I)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "", "Ljava/util/List;", "listeners", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "j", "()Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Ljava/lang/String;", "e", "d", "I", "g", TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_HLS, "q", "f", "Z", CmcdData.STREAMING_FORMAT_SS, "(Z)V", "t", "k", "setState", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "r", "o", "(Ljava/lang/String;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.lr3, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ConfigTrace {

    /* renamed from: a, reason: from kotlin metadata */
    public final List<Function1<Integer, Unit>> listeners;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DirConfig dirConfig;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int configType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public int configVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isHardcode;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean isPreload;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public int state;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public int currStep;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public String configPath;

    public ConfigTrace(@NotNull DirConfig dirConfig, @NotNull String configId, int i, int i2, boolean z, boolean z2, int i3, int i4, @NotNull String configPath) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(configPath, "configPath");
        this.dirConfig = dirConfig;
        this.configId = configId;
        this.configType = i;
        this.configVersion = i2;
        this.isHardcode = z;
        this.isPreload = z2;
        this.state = i3;
        this.currStep = i4;
        this.configPath = configPath;
        this.listeners = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ String d(ConfigTrace configTrace, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return configTrace.c(z);
    }

    public final void a() {
        synchronized (this.listeners) {
            try {
                Iterator it = CollectionsKt.toList(this.listeners).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Integer.valueOf(this.state));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(int state) {
        if (state != -8 && state != 1) {
            if (state == 10 || state == 40) {
                this.state = (this.state % state) + state;
                return;
            } else if (state != 101) {
                if (state != 200) {
                    this.state += state;
                    return;
                } else {
                    this.state += state;
                    a();
                    return;
                }
            }
        }
        this.state = state;
        a();
    }

    @NotNull
    public final String c(boolean isFailed) {
        if (!isFailed && mr3.c(this.state)) {
            return "配置加载成功，开始数据查询";
        }
        int i = this.currStep;
        if (i == -101) {
            return "配置项检查更新失败";
        }
        if (i == 0) {
            return mr3.b(this.state) ? "配置项文件下载出错" : String.valueOf(this.currStep);
        }
        if (i == 1) {
            return mr3.b(this.state) ? "配置项文件校验异常" : String.valueOf(this.currStep);
        }
        if (i == 2) {
            return mr3.b(this.state) ? "配置项解压错误" : String.valueOf(this.currStep);
        }
        if (i == 3) {
            return mr3.b(this.state) ? "配置项数据预读取错误" : String.valueOf(this.currStep);
        }
        if (i != 4) {
            switch (i) {
            }
        }
        return mr3.b(this.state) ? "未匹配到正确的配置项" : String.valueOf(this.currStep);
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getConfigId() {
        return this.configId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigTrace)) {
            return false;
        }
        ConfigTrace configTrace = (ConfigTrace) other;
        return Intrinsics.areEqual(this.dirConfig, configTrace.dirConfig) && Intrinsics.areEqual(this.configId, configTrace.configId) && this.configType == configTrace.configType && this.configVersion == configTrace.configVersion && this.isHardcode == configTrace.isHardcode && this.isPreload == configTrace.isPreload && this.state == configTrace.state && this.currStep == configTrace.currStep && Intrinsics.areEqual(this.configPath, configTrace.configPath);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getConfigPath() {
        return this.configPath;
    }

    /* renamed from: g, reason: from getter */
    public final int getConfigType() {
        return this.configType;
    }

    /* renamed from: h, reason: from getter */
    public final int getConfigVersion() {
        return this.configVersion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        DirConfig dirConfig = this.dirConfig;
        int iHashCode = (dirConfig != null ? dirConfig.hashCode() : 0) * 31;
        String str = this.configId;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.configType)) * 31) + Integer.hashCode(this.configVersion)) * 31;
        boolean z = this.isHardcode;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode2 + i) * 31;
        boolean z2 = this.isPreload;
        int iHashCode3 = (((((i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + Integer.hashCode(this.state)) * 31) + Integer.hashCode(this.currStep)) * 31;
        String str2 = this.configPath;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getCurrStep() {
        return this.currStep;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final DirConfig getDirConfig() {
        return this.dirConfig;
    }

    /* renamed from: k, reason: from getter */
    public final int getState() {
        return this.state;
    }

    public final boolean l(int state) {
        if (state < 200) {
            return false;
        }
        int i = this.currStep;
        return i == -8 || i == -3 || i == -1 || i == -11 || i == -12;
    }

    public final boolean m() {
        if (mr3.a(this.state) || this.state >= 10) {
            return !mr3.a(this.state) && this.state > 200;
        }
        return true;
    }

    public final void n(@NotNull Function1<? super Integer, Unit> action) {
        Intrinsics.checkParameterIsNotNull(action, "action");
        synchronized (this.listeners) {
            try {
                if (!this.listeners.contains(action)) {
                    this.listeners.add(action);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.configPath = str;
    }

    public final void p(int i) {
        this.configType = i;
    }

    public final void q(int i) {
        this.configVersion = i;
    }

    public final void r(int i) {
        this.currStep = i;
    }

    public final void s(boolean z) {
        this.isHardcode = z;
    }

    public final void t(boolean z) {
        this.isPreload = z;
    }

    @NotNull
    public String toString() {
        return "ConfigTrace(dirConfig=" + this.dirConfig + ", configId=" + this.configId + ", configType=" + this.configType + ", configVersion=" + this.configVersion + ", isHardcode=" + this.isHardcode + ", isPreload=" + this.isPreload + ", state=" + this.state + ", currStep=" + this.currStep + ", configPath=" + this.configPath + ")";
    }

    public final boolean u(@NotNull Function1<? super Integer, Unit> action) {
        boolean zRemove;
        Intrinsics.checkParameterIsNotNull(action, "action");
        synchronized (this.listeners) {
            zRemove = this.listeners.remove(action);
        }
        return zRemove;
    }

    public /* synthetic */ ConfigTrace(DirConfig dirConfig, String str, int i, int i2, boolean z, boolean z2, int i3, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(dirConfig, str, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? false : z2, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? 0 : i4, (i5 & 256) != 0 ? "" : str2);
    }
}
