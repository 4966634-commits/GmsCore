package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/btl;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/btl$a;", "Lcom/oplus/aiunit/vision/btl$b;", "Lcom/oplus/aiunit/vision/btl$c;", "Lcom/oplus/aiunit/vision/btl$d;", "Lcom/oplus/aiunit/vision/btl$e;", "Lcom/oplus/aiunit/vision/btl$f;", "Lcom/oplus/aiunit/vision/btl$g;", "Lcom/oplus/aiunit/vision/btl$h;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class btl {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/btl$a;", "Lcom/oplus/aiunit/vision/btl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/us8;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/us8;", "b", "()Lcom/oplus/aiunit/vision/us8;", "health", "I", "d", "x", "c", "e", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$a, reason: from toString */
    public static final /* data */ class DataLinkageImageRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final HealthBindingSpec health;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: a, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final HealthBindingSpec getHealth() {
            return this.health;
        }

        /* renamed from: c, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: d, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: e, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataLinkageImageRes)) {
                return false;
            }
            DataLinkageImageRes dataLinkageImageRes = (DataLinkageImageRes) other;
            return Intrinsics.areEqual(this.health, dataLinkageImageRes.health) && this.x == dataLinkageImageRes.x && this.y == dataLinkageImageRes.y && this.w == dataLinkageImageRes.w && this.h == dataLinkageImageRes.h;
        }

        public int hashCode() {
            return (((((((this.health.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h);
        }

        @NotNull
        public String toString() {
            return "DataLinkageImageRes(health=" + this.health + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010 \u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u000e\u0010\u0007¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/btl$b;", "Lcom/oplus/aiunit/vision/btl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/us8;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/us8;", "b", "()Lcom/oplus/aiunit/vision/us8;", "health", "I", "c", "interval", "Z", "g", "()Z", "isLoop", "d", "e", "x", "f", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$b, reason: from toString */
    public static final /* data */ class DataLinkageSequenceFrameRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final HealthBindingSpec health;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int interval;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isLoop;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: a, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final HealthBindingSpec getHealth() {
            return this.health;
        }

        /* renamed from: c, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* renamed from: d, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: e, reason: from getter */
        public final int getX() {
            return this.x;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataLinkageSequenceFrameRes)) {
                return false;
            }
            DataLinkageSequenceFrameRes dataLinkageSequenceFrameRes = (DataLinkageSequenceFrameRes) other;
            return Intrinsics.areEqual(this.health, dataLinkageSequenceFrameRes.health) && this.interval == dataLinkageSequenceFrameRes.interval && this.isLoop == dataLinkageSequenceFrameRes.isLoop && this.x == dataLinkageSequenceFrameRes.x && this.y == dataLinkageSequenceFrameRes.y && this.w == dataLinkageSequenceFrameRes.w && this.h == dataLinkageSequenceFrameRes.h;
        }

        /* renamed from: f, reason: from getter */
        public final int getY() {
            return this.y;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsLoop() {
            return this.isLoop;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((this.health.hashCode() * 31) + Integer.hashCode(this.interval)) * 31;
            boolean z = this.isLoop;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return ((((((((iHashCode + i) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h);
        }

        @NotNull
        public String toString() {
            return "DataLinkageSequenceFrameRes(health=" + this.health + ", interval=" + this.interval + ", isLoop=" + this.isLoop + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u001b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0007R\u0019\u0010!\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010#\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\"\u0010 R\u0017\u0010&\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\r\u0010%R\u0019\u0010*\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b\u001a\u0010(\u001a\u0004\b\u001e\u0010)R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0019\u0010,\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0019\u0010\u0004¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/btl$c;", "Lcom/oplus/aiunit/vision/btl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "compositeFolder", "d", "fgFolder", "c", "I", "k", "x", CmcdData.STREAM_TYPE_LIVE, "y", "e", "j", "w", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "fps", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "loop", "Z", "()Z", "autoSplit", "Lcom/oplus/aiunit/vision/us8;", "Lcom/oplus/aiunit/vision/us8;", "()Lcom/oplus/aiunit/vision/us8;", "health", "compositeStaticFrame", "fgStaticFrame", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$c, reason: from toString */
    public static final /* data */ class FsRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String compositeFolder;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fgFolder;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer fps;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer loop;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean autoSplit;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final HealthBindingSpec health;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String compositeStaticFrame;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String fgStaticFrame;

        /* renamed from: a, reason: from getter */
        public final boolean getAutoSplit() {
            return this.autoSplit;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getCompositeFolder() {
            return this.compositeFolder;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final String getCompositeStaticFrame() {
            return this.compositeStaticFrame;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getFgFolder() {
            return this.fgFolder;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final String getFgStaticFrame() {
            return this.fgStaticFrame;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FsRes)) {
                return false;
            }
            FsRes fsRes = (FsRes) other;
            return Intrinsics.areEqual(this.compositeFolder, fsRes.compositeFolder) && Intrinsics.areEqual(this.fgFolder, fsRes.fgFolder) && this.x == fsRes.x && this.y == fsRes.y && this.w == fsRes.w && this.h == fsRes.h && Intrinsics.areEqual(this.fps, fsRes.fps) && Intrinsics.areEqual(this.loop, fsRes.loop) && this.autoSplit == fsRes.autoSplit && Intrinsics.areEqual(this.health, fsRes.health) && Intrinsics.areEqual(this.compositeStaticFrame, fsRes.compositeStaticFrame) && Intrinsics.areEqual(this.fgStaticFrame, fsRes.fgStaticFrame);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final Integer getFps() {
            return this.fps;
        }

        /* renamed from: g, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final HealthBindingSpec getHealth() {
            return this.health;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((((((((((this.compositeFolder.hashCode() * 31) + this.fgFolder.hashCode()) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            Integer num = this.fps;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.loop;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            boolean z = this.autoSplit;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (iHashCode3 + i) * 31;
            HealthBindingSpec healthBindingSpec = this.health;
            int iHashCode4 = (i2 + (healthBindingSpec == null ? 0 : healthBindingSpec.hashCode())) * 31;
            String str = this.compositeStaticFrame;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.fgStaticFrame;
            return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        @Nullable
        /* renamed from: i, reason: from getter */
        public final Integer getLoop() {
            return this.loop;
        }

        /* renamed from: j, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: k, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: l, reason: from getter */
        public final int getY() {
            return this.y;
        }

        @NotNull
        public String toString() {
            return "FsRes(compositeFolder=" + this.compositeFolder + ", fgFolder=" + this.fgFolder + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", fps=" + this.fps + ", loop=" + this.loop + ", autoSplit=" + this.autoSplit + ", health=" + this.health + ", compositeStaticFrame=" + this.compositeStaticFrame + ", fgStaticFrame=" + this.fgStaticFrame + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/btl$d;", "Lcom/oplus/aiunit/vision/btl;", "", "src", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "attribute", "<init>", "(Ljava/lang/String;IIIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "I", "e", "f", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$d, reason: from toString */
    public static final /* data */ class ImageRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String src;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String attribute;

        public /* synthetic */ ImageRes(String str, int i, int i2, int i3, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, (i5 & 32) != 0 ? null : str2);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getAttribute() {
            return this.attribute;
        }

        /* renamed from: b, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSrc() {
            return this.src;
        }

        /* renamed from: d, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: e, reason: from getter */
        public final int getX() {
            return this.x;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageRes)) {
                return false;
            }
            ImageRes imageRes = (ImageRes) other;
            return Intrinsics.areEqual(this.src, imageRes.src) && this.x == imageRes.x && this.y == imageRes.y && this.w == imageRes.w && this.h == imageRes.h && Intrinsics.areEqual(this.attribute, imageRes.attribute);
        }

        /* renamed from: f, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.src.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            String str = this.attribute;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ImageRes(src=" + this.src + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", attribute=" + this.attribute + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageRes(@NotNull String src, int i, int i2, int i3, int i4, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(src, "src");
            this.src = src;
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
            this.attribute = str;
            if (src.length() == 0) {
                throw new IllegalArgumentException("StyleResourceSpec.ImageRes 必填 src");
            }
            if (i < 0 || i2 < 0 || i3 < 0 || i4 < 0) {
                throw new IllegalArgumentException("StyleResourceSpec 坐标/尺寸非法: x=" + i + ",y=" + i2 + ",w=" + i3 + ",h=" + i4);
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u000e\u0010\u0004¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/btl$e;", "Lcom/oplus/aiunit/vision/btl;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "d", "()Ljava/util/List;", "srcList", "b", "I", "c", "spacing", "f", "x", "g", "y", "e", "w", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "attribute", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$e, reason: from toString */
    public static final /* data */ class MultiImageRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> srcList;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int spacing;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String attribute;

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAttribute() {
            return this.attribute;
        }

        /* renamed from: b, reason: from getter */
        public final int getH() {
            return this.h;
        }

        /* renamed from: c, reason: from getter */
        public final int getSpacing() {
            return this.spacing;
        }

        @NotNull
        public final List<String> d() {
            return this.srcList;
        }

        /* renamed from: e, reason: from getter */
        public final int getW() {
            return this.w;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiImageRes)) {
                return false;
            }
            MultiImageRes multiImageRes = (MultiImageRes) other;
            return Intrinsics.areEqual(this.srcList, multiImageRes.srcList) && this.spacing == multiImageRes.spacing && this.x == multiImageRes.x && this.y == multiImageRes.y && this.w == multiImageRes.w && this.h == multiImageRes.h && Intrinsics.areEqual(this.attribute, multiImageRes.attribute);
        }

        /* renamed from: f, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: g, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public int hashCode() {
            return (((((((((((this.srcList.hashCode() * 31) + Integer.hashCode(this.spacing)) * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31) + this.attribute.hashCode();
        }

        @NotNull
        public String toString() {
            return "MultiImageRes(srcList=" + this.srcList + ", spacing=" + this.spacing + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", attribute=" + this.attribute + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\b\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b!\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b\u001f\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\"\u0010\u0011¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/btl$f;", "Lcom/oplus/aiunit/vision/btl;", "", "frameFolder", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "fps", "loop", "Lcom/oplus/aiunit/vision/us8;", "health", "staticFrame", "<init>", "(Ljava/lang/String;IIIILjava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/us8;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", "g", "e", "f", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lcom/oplus/aiunit/vision/us8;", "()Lcom/oplus/aiunit/vision/us8;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$f, reason: from toString */
    public static final /* data */ class PdaRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String frameFolder;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer fps;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer loop;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final HealthBindingSpec health;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String staticFrame;

        public /* synthetic */ PdaRes(String str, int i, int i2, int i3, int i4, Integer num, Integer num2, HealthBindingSpec healthBindingSpec, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, (i5 & 32) != 0 ? null : num, (i5 & 64) != 0 ? null : num2, (i5 & 128) != 0 ? null : healthBindingSpec, (i5 & 256) != 0 ? null : str2);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getFps() {
            return this.fps;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFrameFolder() {
            return this.frameFolder;
        }

        /* renamed from: c, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final HealthBindingSpec getHealth() {
            return this.health;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Integer getLoop() {
            return this.loop;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PdaRes)) {
                return false;
            }
            PdaRes pdaRes = (PdaRes) other;
            return Intrinsics.areEqual(this.frameFolder, pdaRes.frameFolder) && this.x == pdaRes.x && this.y == pdaRes.y && this.w == pdaRes.w && this.h == pdaRes.h && Intrinsics.areEqual(this.fps, pdaRes.fps) && Intrinsics.areEqual(this.loop, pdaRes.loop) && Intrinsics.areEqual(this.health, pdaRes.health) && Intrinsics.areEqual(this.staticFrame, pdaRes.staticFrame);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final String getStaticFrame() {
            return this.staticFrame;
        }

        /* renamed from: g, reason: from getter */
        public final int getW() {
            return this.w;
        }

        /* renamed from: h, reason: from getter */
        public final int getX() {
            return this.x;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.frameFolder.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            Integer num = this.fps;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.loop;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            HealthBindingSpec healthBindingSpec = this.health;
            int iHashCode4 = (iHashCode3 + (healthBindingSpec == null ? 0 : healthBindingSpec.hashCode())) * 31;
            String str = this.staticFrame;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final int getY() {
            return this.y;
        }

        @NotNull
        public String toString() {
            return "PdaRes(frameFolder=" + this.frameFolder + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", fps=" + this.fps + ", loop=" + this.loop + ", health=" + this.health + ", staticFrame=" + this.staticFrame + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PdaRes(@NotNull String frameFolder, int i, int i2, int i3, int i4, @Nullable Integer num, @Nullable Integer num2, @Nullable HealthBindingSpec healthBindingSpec, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(frameFolder, "frameFolder");
            this.frameFolder = frameFolder;
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
            this.fps = num;
            this.loop = num2;
            this.health = healthBindingSpec;
            this.staticFrame = str;
            if (frameFolder.length() == 0) {
                throw new IllegalArgumentException("StyleResourceSpec.PdaRes 必填 frameFolder");
            }
            if (i < 0 || i2 < 0 || i3 < 0 || i4 < 0) {
                throw new IllegalArgumentException("StyleResourceSpec 坐标/尺寸非法: x=" + i + ",y=" + i2 + ",w=" + i3 + ",h=" + i4);
            }
            if (num != null && !new IntRange(1, 30).contains(num.intValue())) {
                throw new IllegalArgumentException("StyleResourceSpec.PdaRes fps 越界：实际=" + num + ",合法=[1,30]");
            }
            if (num2 == null || new IntRange(0, 1).contains(num2.intValue())) {
                return;
            }
            throw new IllegalArgumentException("StyleResourceSpec.PdaRes loop 越界：实际=" + num2 + ",合法=[0,1]");
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001a\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/btl$g;", "Lcom/oplus/aiunit/vision/btl;", "", "frameFolder", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "duration", "delay", "", "isLoop", "<init>", "(Ljava/lang/String;IIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "I", "f", "g", "d", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$g, reason: from toString */
    public static final /* data */ class SequenceFrameRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String frameFolder;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer duration;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer delay;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean isLoop;

        public /* synthetic */ SequenceFrameRes(String str, int i, int i2, int i3, int i4, Integer num, Integer num2, Boolean bool, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, (i5 & 32) != 0 ? null : num, (i5 & 64) != 0 ? null : num2, (i5 & 128) != 0 ? null : bool);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getDelay() {
            return this.delay;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Integer getDuration() {
            return this.duration;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getFrameFolder() {
            return this.frameFolder;
        }

        /* renamed from: d, reason: from getter */
        public final int getH() {
            return this.h;
        }

        /* renamed from: e, reason: from getter */
        public final int getW() {
            return this.w;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SequenceFrameRes)) {
                return false;
            }
            SequenceFrameRes sequenceFrameRes = (SequenceFrameRes) other;
            return Intrinsics.areEqual(this.frameFolder, sequenceFrameRes.frameFolder) && this.x == sequenceFrameRes.x && this.y == sequenceFrameRes.y && this.w == sequenceFrameRes.w && this.h == sequenceFrameRes.h && Intrinsics.areEqual(this.duration, sequenceFrameRes.duration) && Intrinsics.areEqual(this.delay, sequenceFrameRes.delay) && Intrinsics.areEqual(this.isLoop, sequenceFrameRes.isLoop);
        }

        /* renamed from: f, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: g, reason: from getter */
        public final int getY() {
            return this.y;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final Boolean getIsLoop() {
            return this.isLoop;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.frameFolder.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            Integer num = this.duration;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.delay;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Boolean bool = this.isLoop;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SequenceFrameRes(frameFolder=" + this.frameFolder + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", duration=" + this.duration + ", delay=" + this.delay + ", isLoop=" + this.isLoop + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SequenceFrameRes(@NotNull String frameFolder, int i, int i2, int i3, int i4, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool) {
            super(null);
            Intrinsics.checkNotNullParameter(frameFolder, "frameFolder");
            this.frameFolder = frameFolder;
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
            this.duration = num;
            this.delay = num2;
            this.isLoop = bool;
            if (frameFolder.length() == 0) {
                throw new IllegalArgumentException("StyleResourceSpec.SequenceFrameRes 必填 frameFolder");
            }
            if (i < 0 || i2 < 0 || i3 < 0 || i4 < 0) {
                throw new IllegalArgumentException("StyleResourceSpec 坐标/尺寸非法: x=" + i + ",y=" + i2 + ",w=" + i3 + ",h=" + i4);
            }
            if (num != null && num.intValue() < 0) {
                throw new IllegalArgumentException("StyleResourceSpec.SequenceFrameRes duration 非法：实际=" + num);
            }
            if (num2 == null || num2.intValue() >= 0) {
                return;
            }
            throw new IllegalArgumentException("StyleResourceSpec.SequenceFrameRes delay 非法：实际=" + num2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\b\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b\"\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b!\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b&\u0010\u0012¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/btl$h;", "Lcom/oplus/aiunit/vision/btl;", "", "frameFolder", "", "x", "y", "w", CmcdData.STREAMING_FORMAT_HLS, "fps", "jpegQuality", "loop", "Lcom/oplus/aiunit/vision/us8;", "health", "staticFrame", "<init>", "(Ljava/lang/String;IIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/us8;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "j", "d", "e", "f", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "g", "Lcom/oplus/aiunit/vision/us8;", "()Lcom/oplus/aiunit/vision/us8;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.btl$h, reason: from toString */
    public static final /* data */ class VjaRes extends btl {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String frameFolder;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int x;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int y;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int w;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int h;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer fps;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer jpegQuality;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer loop;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final HealthBindingSpec health;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String staticFrame;

        public /* synthetic */ VjaRes(String str, int i, int i2, int i3, int i4, Integer num, Integer num2, Integer num3, HealthBindingSpec healthBindingSpec, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, i2, i3, i4, (i5 & 32) != 0 ? null : num, (i5 & 64) != 0 ? null : num2, (i5 & 128) != 0 ? null : num3, (i5 & 256) != 0 ? null : healthBindingSpec, (i5 & 512) != 0 ? null : str2);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getFps() {
            return this.fps;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFrameFolder() {
            return this.frameFolder;
        }

        /* renamed from: c, reason: from getter */
        public final int getH() {
            return this.h;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final HealthBindingSpec getHealth() {
            return this.health;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Integer getJpegQuality() {
            return this.jpegQuality;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VjaRes)) {
                return false;
            }
            VjaRes vjaRes = (VjaRes) other;
            return Intrinsics.areEqual(this.frameFolder, vjaRes.frameFolder) && this.x == vjaRes.x && this.y == vjaRes.y && this.w == vjaRes.w && this.h == vjaRes.h && Intrinsics.areEqual(this.fps, vjaRes.fps) && Intrinsics.areEqual(this.jpegQuality, vjaRes.jpegQuality) && Intrinsics.areEqual(this.loop, vjaRes.loop) && Intrinsics.areEqual(this.health, vjaRes.health) && Intrinsics.areEqual(this.staticFrame, vjaRes.staticFrame);
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final Integer getLoop() {
            return this.loop;
        }

        @Nullable
        /* renamed from: g, reason: from getter */
        public final String getStaticFrame() {
            return this.staticFrame;
        }

        /* renamed from: h, reason: from getter */
        public final int getW() {
            return this.w;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.frameFolder.hashCode() * 31) + Integer.hashCode(this.x)) * 31) + Integer.hashCode(this.y)) * 31) + Integer.hashCode(this.w)) * 31) + Integer.hashCode(this.h)) * 31;
            Integer num = this.fps;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.jpegQuality;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.loop;
            int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
            HealthBindingSpec healthBindingSpec = this.health;
            int iHashCode5 = (iHashCode4 + (healthBindingSpec == null ? 0 : healthBindingSpec.hashCode())) * 31;
            String str = this.staticFrame;
            return iHashCode5 + (str != null ? str.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* renamed from: j, reason: from getter */
        public final int getY() {
            return this.y;
        }

        @NotNull
        public String toString() {
            return "VjaRes(frameFolder=" + this.frameFolder + ", x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", fps=" + this.fps + ", jpegQuality=" + this.jpegQuality + ", loop=" + this.loop + ", health=" + this.health + ", staticFrame=" + this.staticFrame + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VjaRes(@NotNull String frameFolder, int i, int i2, int i3, int i4, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable HealthBindingSpec healthBindingSpec, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(frameFolder, "frameFolder");
            this.frameFolder = frameFolder;
            this.x = i;
            this.y = i2;
            this.w = i3;
            this.h = i4;
            this.fps = num;
            this.jpegQuality = num2;
            this.loop = num3;
            this.health = healthBindingSpec;
            this.staticFrame = str;
            if (frameFolder.length() == 0) {
                throw new IllegalArgumentException("StyleResourceSpec.VjaRes 必填 frameFolder");
            }
            if (i >= 0 && i2 >= 0 && i3 >= 0 && i4 >= 0) {
                if (num == null || new IntRange(1, 30).contains(num.intValue())) {
                    return;
                }
                throw new IllegalArgumentException("StyleResourceSpec.VjaRes fps 越界：实际=" + num + ",合法=[1,30]");
            }
            throw new IllegalArgumentException("StyleResourceSpec 坐标/尺寸非法: x=" + i + ",y=" + i2 + ",w=" + i3 + ",h=" + i4);
        }
    }

    public /* synthetic */ btl(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public btl() {
    }
}
