package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemActionPolicy;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\u0005\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "code", "b", "d", "c", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$a;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$b;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$c;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$d;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class c {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!¨\u0006\""}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$a;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "", "code", "", "progress", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Ljava/lang/String;FLcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", UserInfo.SEX_FEMALE, "getProgress", "()F", "c", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "d", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c$a, reason: from toString */
    public static final /* data */ class Downloading extends c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float progress;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedeemResourceResp resource;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Proto.DeviceInfo deviceInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Downloading(@NotNull String code, float f, @NotNull RedeemResourceResp resource, @Nullable Proto.DeviceInfo deviceInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.code = code;
            this.progress = f;
            this.resource = resource;
            this.deviceInfo = deviceInfo;
        }

        @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getCode() {
            return this.code;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Proto.DeviceInfo getDeviceInfo() {
            return this.deviceInfo;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RedeemResourceResp getResource() {
            return this.resource;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Downloading)) {
                return false;
            }
            Downloading downloading = (Downloading) other;
            return Intrinsics.areEqual(this.code, downloading.code) && Float.compare(this.progress, downloading.progress) == 0 && Intrinsics.areEqual(this.resource, downloading.resource) && Intrinsics.areEqual(this.deviceInfo, downloading.deviceInfo);
        }

        public int hashCode() {
            int iHashCode = ((((this.code.hashCode() * 31) + Float.hashCode(this.progress)) * 31) + this.resource.hashCode()) * 31;
            Proto.DeviceInfo deviceInfo = this.deviceInfo;
            return iHashCode + (deviceInfo == null ? 0 : deviceInfo.hashCode());
        }

        @NotNull
        public String toString() {
            return "Downloading(code=" + this.code + ", progress=" + this.progress + ", resource=" + this.resource + ", deviceInfo=" + this.deviceInfo + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$b;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "", "code", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c$b, reason: from toString */
    public static final /* data */ class Input extends c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String errorMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public Input() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getCode() {
            return this.code;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.code, input.code) && Intrinsics.areEqual(this.errorMessage, input.errorMessage);
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            String str = this.errorMessage;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Input(code=" + this.code + ", errorMessage=" + this.errorMessage + ")";
        }

        public /* synthetic */ Input(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Input(@NotNull String code, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.errorMessage = str;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$c;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "", "code", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c$c, reason: collision with other inner class name and from toString */
    public static final /* data */ class LoadFailed extends c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        /* JADX WARN: Multi-variable type inference failed */
        public LoadFailed() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getCode() {
            return this.code;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadFailed) && Intrinsics.areEqual(this.code, ((LoadFailed) other).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadFailed(code=" + this.code + ")";
        }

        public /* synthetic */ LoadFailed(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadFailed(@NotNull String code) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b'\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b#\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$d;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "", "code", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", "policy", "", "isApplying", "isEditing", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;ZZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "b", "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;ZZLcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "f", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "c", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", "e", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", "d", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c$d, reason: from toString */
    public static final /* data */ class Success extends c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedeemResourceResp resource;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final RedeemActionPolicy policy;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isApplying;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isEditing;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final Proto.DeviceInfo deviceInfo;

        public /* synthetic */ Success(String str, RedeemResourceResp redeemResourceResp, RedeemActionPolicy redeemActionPolicy, boolean z, boolean z2, Proto.DeviceInfo deviceInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, redeemResourceResp, redeemActionPolicy, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : deviceInfo);
        }

        public static /* synthetic */ Success c(Success success, String str, RedeemResourceResp redeemResourceResp, RedeemActionPolicy redeemActionPolicy, boolean z, boolean z2, Proto.DeviceInfo deviceInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.code;
            }
            if ((i & 2) != 0) {
                redeemResourceResp = success.resource;
            }
            if ((i & 4) != 0) {
                redeemActionPolicy = success.policy;
            }
            if ((i & 8) != 0) {
                z = success.isApplying;
            }
            if ((i & 16) != 0) {
                z2 = success.isEditing;
            }
            if ((i & 32) != 0) {
                deviceInfo = success.deviceInfo;
            }
            boolean z3 = z2;
            Proto.DeviceInfo deviceInfo2 = deviceInfo;
            return success.b(str, redeemResourceResp, redeemActionPolicy, z, z3, deviceInfo2);
        }

        @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c
        @NotNull
        /* renamed from: a, reason: from getter */
        public String getCode() {
            return this.code;
        }

        @NotNull
        public final Success b(@NotNull String code, @NotNull RedeemResourceResp resource, @NotNull RedeemActionPolicy policy, boolean isApplying, boolean isEditing, @Nullable Proto.DeviceInfo deviceInfo) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(policy, "policy");
            return new Success(code, resource, policy, isApplying, isEditing, deviceInfo);
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final Proto.DeviceInfo getDeviceInfo() {
            return this.deviceInfo;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final RedeemActionPolicy getPolicy() {
            return this.policy;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.code, success.code) && Intrinsics.areEqual(this.resource, success.resource) && this.policy == success.policy && this.isApplying == success.isApplying && this.isEditing == success.isEditing && Intrinsics.areEqual(this.deviceInfo, success.deviceInfo);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final RedeemResourceResp getResource() {
            return this.resource;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsApplying() {
            return this.isApplying;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsEditing() {
            return this.isEditing;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.code.hashCode() * 31) + this.resource.hashCode()) * 31) + this.policy.hashCode()) * 31) + Boolean.hashCode(this.isApplying)) * 31) + Boolean.hashCode(this.isEditing)) * 31;
            Proto.DeviceInfo deviceInfo = this.deviceInfo;
            return iHashCode + (deviceInfo == null ? 0 : deviceInfo.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(code=" + this.code + ", resource=" + this.resource + ", policy=" + this.policy + ", isApplying=" + this.isApplying + ", isEditing=" + this.isEditing + ", deviceInfo=" + this.deviceInfo + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String code, @NotNull RedeemResourceResp resource, @NotNull RedeemActionPolicy policy, boolean z, boolean z2, @Nullable Proto.DeviceInfo deviceInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(policy, "policy");
            this.code = code;
            this.resource = resource;
            this.policy = policy;
            this.isApplying = z;
            this.isEditing = z2;
            this.deviceInfo = deviceInfo;
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String getCode();

    public c() {
    }
}
