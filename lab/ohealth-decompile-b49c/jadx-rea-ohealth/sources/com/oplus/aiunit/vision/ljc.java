package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \r2\u00020\u0001:\u0001\bB!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\f\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/ljc;", "", "", "appId", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "<init>", "(III)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "b", "c", "d", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ljc {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int appId;

    /* renamed from: b, reason: from kotlin metadata */
    public final int sid;

    /* renamed from: c, reason: from kotlin metadata */
    public final int cid;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ljc$a;", "", "<init>", "()V", "", "appId", CmcdConfiguration.KEY_SESSION_ID, "Lcom/oplus/aiunit/vision/ljc;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Lcom/oplus/aiunit/vision/ljc;", CmcdConfiguration.KEY_CONTENT_ID, "b", "(III)Lcom/oplus/aiunit/vision/ljc;", "NONE", "I", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ljc$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ljc a(int appId, int sid) {
            if (appId > 0) {
                return new ljc(appId, sid, -1, null);
            }
            throw new IllegalArgumentException("appId must > 0");
        }

        @NotNull
        public final ljc b(int appId, int sid, int cid) {
            if (appId > 0) {
                return new ljc(appId, sid, cid, null);
            }
            throw new IllegalArgumentException("appId must > 0");
        }

        public Companion() {
        }
    }

    public /* synthetic */ ljc(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }

    /* renamed from: a, reason: from getter */
    public final int getAppId() {
        return this.appId;
    }

    /* renamed from: b, reason: from getter */
    public final int getCid() {
        return this.cid;
    }

    /* renamed from: c, reason: from getter */
    public final int getSid() {
        return this.sid;
    }

    public ljc(int i, int i2, int i3) {
        this.appId = i;
        this.sid = i2;
        this.cid = i3;
    }
}
