package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\r\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/jrd;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "()Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "d", "(Lcom/heytap/databaseengine/model/snore/OsaResultBean;)V", "osaResultBean", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "spo2List", "", "Z", "()Z", "e", "(Z)V", "saveResult", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class jrd {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OsaResultBean osaResultBean;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public List<SportHealthData> spo2List;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean saveResult;

    @Nullable
    /* renamed from: a, reason: from getter */
    public final OsaResultBean getOsaResultBean() {
        return this.osaResultBean;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSaveResult() {
        return this.saveResult;
    }

    @Nullable
    public final List<SportHealthData> c() {
        return this.spo2List;
    }

    public final void d(@Nullable OsaResultBean osaResultBean) {
        this.osaResultBean = osaResultBean;
    }

    public final void e(boolean z) {
        this.saveResult = z;
    }

    public final void f(@Nullable List<SportHealthData> list) {
        this.spo2List = list;
    }
}
