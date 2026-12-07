package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.c36;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H&¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010)\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/i6;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "Lcom/oplus/aiunit/vision/c36$c;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/c36;)Lcom/oplus/aiunit/vision/c36$c;", "n", "()Lcom/heytap/health/device_settings/health/SportHealthSetting;", "", "c", "Z", "o", "()Z", "q", "(Z)V", "switchEnable", "I", "getLocalModifyTime", "()I", TtmlNode.TAG_P, "(I)V", "localModifyTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class i6 extends y5 {

    /* renamed from: c, reason: from kotlin metadata */
    public boolean switchEnable = true;

    /* renamed from: d, reason: from kotlin metadata */
    public int localModifyTime;

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf(n());
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c36.c cVarM = m(deviceSettings);
        if (cVarM != null) {
            int iA = cVarM.a();
            boolean z = cVarM.c() != this.switchEnable;
            if (iA != 0 && iA >= this.localModifyTime && z) {
                f2b.o(getTAG(), "Device setting " + n().name() + " modify time is large than local");
                arrayList2.add(n());
                this.switchEnable = cVarM.c();
                dbRepository.c0(n(), bbo.s(cVarM.b()), 1000 * ((long) iA), khh.INSTANCE.b(n()));
            } else if (z) {
                arrayList.add(n());
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        this.switchEnable = bbo.w(value);
        this.localModifyTime = modifyTime;
    }

    @Nullable
    public abstract c36.c m(@NotNull c36 deviceSettings);

    @NotNull
    public abstract SportHealthSetting n();

    /* renamed from: o, reason: from getter */
    public final boolean getSwitchEnable() {
        return this.switchEnable;
    }

    public final void p(int i) {
        this.localModifyTime = i;
    }

    public final void q(boolean z) {
        this.switchEnable = z;
    }
}
