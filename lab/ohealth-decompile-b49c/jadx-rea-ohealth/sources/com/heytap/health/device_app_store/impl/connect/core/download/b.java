package com.heytap.health.device_app_store.impl.connect.core.download;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0006\u0007\u0005\u0003\b\t\n\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "", "b", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.STREAMING_FORMAT_HLS, "d", "c", "g", "f", "e", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$a;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$b;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$c;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$d;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$e;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$f;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$g;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b$h;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface b {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$a;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "md5", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String md5;

        public a(@NotNull String md5) {
            Intrinsics.checkNotNullParameter(md5, "md5");
            this.md5 = md5;
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMd5() {
            return this.md5;
        }

        @NotNull
        public String toString() {
            return "DownloadComplete";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$b;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "message", "", "code", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "I", "c", "()I", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.b$b, reason: collision with other inner class name and from toString */
    public static final class DownloadFail implements b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String message;

        /* renamed from: b, reason: from kotlin metadata */
        public final int code;

        public DownloadFail(@NotNull String message, int i) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.code = i;
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        /* renamed from: c, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public String toString() {
            return "DownloadFail(" + this.message + ")";
        }

        public /* synthetic */ DownloadFail(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 9 : i);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$c;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements b {

        @NotNull
        public static final c a = new c();

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        public String toString() {
            return "DownloadPause";
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$d;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "progress", "<init>", "(F)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "d", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.b$d, reason: from toString */
    public static final class Downloading implements b {

        /* renamed from: a, reason: from kotlin metadata */
        public float progress;

        public Downloading(float f) {
            this.progress = f;
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        /* renamed from: c, reason: from getter */
        public final float getProgress() {
            return this.progress;
        }

        public final void d(float f) {
            this.progress = f;
        }

        @NotNull
        public String toString() {
            return "Downloading(" + this.progress + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$e;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements b {

        @NotNull
        public static final e a = new e();

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        public String toString() {
            return "InstallDone";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$f;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "", "message", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.device_app_store.impl.connect.core.download.b$f, reason: from toString */
    public static final class InstallFail implements b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String message;

        public InstallFail(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public String toString() {
            return "InstallFail(" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$g;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements b {

        @NotNull
        public static final g a = new g();

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        public String toString() {
            return "Installing";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/device_app_store/impl/connect/core/download/b$h;", "Lcom/heytap/health/device_app_store/impl/connect/core/download/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_app_store_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements b {

        @NotNull
        public static final h a = new h();

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int a() {
            return super.a();
        }

        @Override // com.heytap.health.device_app_store.impl.connect.core.download.b
        public int b() {
            return super.b();
        }

        @NotNull
        public String toString() {
            return "None";
        }
    }

    default int a() {
        if (this instanceof a) {
            return 23;
        }
        if (Intrinsics.areEqual(this, e.a)) {
            return 32;
        }
        if (this instanceof Downloading) {
            return 22;
        }
        if (this instanceof InstallFail) {
            return 31;
        }
        if (Intrinsics.areEqual(this, g.a)) {
            return 30;
        }
        if (this instanceof DownloadFail) {
            return 0;
        }
        if (Intrinsics.areEqual(this, c.a)) {
            return 21;
        }
        if (Intrinsics.areEqual(this, h.a)) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    default int b() {
        if (this instanceof a) {
            return 3;
        }
        if (Intrinsics.areEqual(this, e.a)) {
            return 5;
        }
        if (this instanceof DownloadFail) {
            return -1;
        }
        if (Intrinsics.areEqual(this, c.a)) {
            return 2;
        }
        if (this instanceof Downloading) {
            return 1;
        }
        if (this instanceof InstallFail) {
            return -1;
        }
        if (Intrinsics.areEqual(this, g.a)) {
            return 4;
        }
        if (Intrinsics.areEqual(this, h.a)) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
