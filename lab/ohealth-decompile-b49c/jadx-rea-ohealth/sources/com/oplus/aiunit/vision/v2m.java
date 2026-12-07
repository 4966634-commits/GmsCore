package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.option.DataSyncOption;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0002\u0010\u0014\"\u0004\b\u0019\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/v2m;", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/x2m;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", CmcdData.STREAM_TYPE_LIVE, "J", "S", "()J", "setEarliestVersion", "(J)V", "earliestVersion", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "U", "()Ljava/lang/String;", "setVirtualSsoid", "(Ljava/lang/String;)V", "virtualSsoid", "n", "setEncryptedFriendSsoid", "encryptedFriendSsoid", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class v2m<T> extends x2m<T> {

    /* renamed from: l, reason: from kotlin metadata */
    public long earliestVersion;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String virtualSsoid;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String encryptedFriendSsoid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2m(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        if (ssoid != null) {
            if (StringsKt.startsWith$default(ssoid, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, false, 2, (Object) null)) {
                this.virtualSsoid = ssoid;
                this.b = ssoid;
                this.earliestVersion = h55.r(option.getEarliestVersion());
            } else {
                if (Intrinsics.areEqual(qm.a.b(), ssoid)) {
                    return;
                }
                this.encryptedFriendSsoid = new Regex("\r|\n").replace(q42.a.j().n(ssoid), "");
                this.b = ssoid;
                this.earliestVersion = h55.r(option.getEarliestVersion());
            }
        }
    }

    /* renamed from: S, reason: from getter */
    public final long getEarliestVersion() {
        return this.earliestVersion;
    }

    @Nullable
    /* renamed from: T, reason: from getter */
    public final String getEncryptedFriendSsoid() {
        return this.encryptedFriendSsoid;
    }

    @Nullable
    /* renamed from: U, reason: from getter */
    public final String getVirtualSsoid() {
        return this.virtualSsoid;
    }
}
