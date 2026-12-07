package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0005\u0006\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/ic4;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "Lcom/oplus/aiunit/vision/ic4$b;", "Lcom/oplus/aiunit/vision/ic4$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class ic4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ic4$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/i9n;", "state", "Lcom/oplus/aiunit/vision/ic4;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i9n;)Lcom/oplus/aiunit/vision/ic4;", "", "b", "(Lcom/oplus/aiunit/vision/i9n;)Z", "", "EPS", UserInfo.SEX_FEMALE, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ic4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ic4 a(@NotNull TextureWindowState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return b(state) ? b.b : new User(state.getVisibleWidth(), state.getVisibleHeight(), state.getPanX(), state.getPanY());
        }

        public final boolean b(@NotNull TextureWindowState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return Math.abs(state.getVisibleWidth() - 1.0f) <= 0.002f && Math.abs(state.getVisibleHeight() - 1.0f) <= 0.002f && Math.abs(state.getPanX()) <= 0.002f && Math.abs(state.getPanY()) <= 0.002f;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/ic4$b;", "Lcom/oplus/aiunit/vision/ic4;", "<init>", "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ic4 {

        @NotNull
        public static final b b = new b();

        public b() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/ic4$c;", "Lcom/oplus/aiunit/vision/ic4;", "", "visibleWidth", "visibleHeight", "panX", "panY", "<init>", "(FFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "b", UserInfo.SEX_FEMALE, "d", "()F", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ic4$c, reason: from toString */
    public static final /* data */ class User extends ic4 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float visibleWidth;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float visibleHeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float panX;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float panY;

        public User(float f, float f2, float f3, float f4) {
            super(null);
            this.visibleWidth = f;
            this.visibleHeight = f2;
            this.panX = f3;
            this.panY = f4;
        }

        /* renamed from: a, reason: from getter */
        public final float getPanX() {
            return this.panX;
        }

        /* renamed from: b, reason: from getter */
        public final float getPanY() {
            return this.panY;
        }

        /* renamed from: c, reason: from getter */
        public final float getVisibleHeight() {
            return this.visibleHeight;
        }

        /* renamed from: d, reason: from getter */
        public final float getVisibleWidth() {
            return this.visibleWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return Float.compare(this.visibleWidth, user.visibleWidth) == 0 && Float.compare(this.visibleHeight, user.visibleHeight) == 0 && Float.compare(this.panX, user.panX) == 0 && Float.compare(this.panY, user.panY) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.visibleWidth) * 31) + Float.hashCode(this.visibleHeight)) * 31) + Float.hashCode(this.panX)) * 31) + Float.hashCode(this.panY);
        }

        @NotNull
        public String toString() {
            return "User(visibleWidth=" + this.visibleWidth + ", visibleHeight=" + this.visibleHeight + ", panX=" + this.panX + ", panY=" + this.panY + ")";
        }
    }

    public /* synthetic */ ic4(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ic4() {
    }
}
