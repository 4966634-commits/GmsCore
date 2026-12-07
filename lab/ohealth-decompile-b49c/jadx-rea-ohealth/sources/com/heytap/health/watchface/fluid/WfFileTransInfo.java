package com.heytap.health.watchface.fluid;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u0000 22\u00020\u0001:\u00013Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJt\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b*\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b.\u0010\u0012R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b1\u0010\u001c¨\u00064"}, d2 = {"Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "", "", "key", "", "code", "progress", "capsuleLeftText", "capsuleRightText", DBHealthReviewPlan.TITLE, DBDataCollection.CONTENT, "dplink", "", "needExpand", "autoClose", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Z", "component10", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getKey", "I", "getCode", "getProgress", "getCapsuleLeftText", "getCapsuleRightText", "getTitle", "getContent", "getDplink", "Z", "getNeedExpand", "getAutoClose", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WfFileTransInfo {
    public static final int $stable = 0;
    public static final int CODE_EXCEPTION = -1;
    public static final int CODE_PROGRESS = 1;
    public static final int CODE_SUCCESS = 2;
    private final boolean autoClose;

    @NotNull
    private final String capsuleLeftText;

    @NotNull
    private final String capsuleRightText;
    private final int code;

    @NotNull
    private final String content;

    @NotNull
    private final String dplink;

    @NotNull
    private final String key;
    private final boolean needExpand;
    private final int progress;

    @NotNull
    private final String title;

    public WfFileTransInfo(@NotNull String key, int i, int i2, @NotNull String capsuleLeftText, @NotNull String capsuleRightText, @NotNull String title, @NotNull String content, @NotNull String dplink, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(capsuleLeftText, "capsuleLeftText");
        Intrinsics.checkNotNullParameter(capsuleRightText, "capsuleRightText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(dplink, "dplink");
        this.key = key;
        this.code = i;
        this.progress = i2;
        this.capsuleLeftText = capsuleLeftText;
        this.capsuleRightText = capsuleRightText;
        this.title = title;
        this.content = content;
        this.dplink = dplink;
        this.needExpand = z;
        this.autoClose = z2;
    }

    public static /* synthetic */ WfFileTransInfo copy$default(WfFileTransInfo wfFileTransInfo, String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = wfFileTransInfo.key;
        }
        if ((i3 & 2) != 0) {
            i = wfFileTransInfo.code;
        }
        if ((i3 & 4) != 0) {
            i2 = wfFileTransInfo.progress;
        }
        if ((i3 & 8) != 0) {
            str2 = wfFileTransInfo.capsuleLeftText;
        }
        if ((i3 & 16) != 0) {
            str3 = wfFileTransInfo.capsuleRightText;
        }
        if ((i3 & 32) != 0) {
            str4 = wfFileTransInfo.title;
        }
        if ((i3 & 64) != 0) {
            str5 = wfFileTransInfo.content;
        }
        if ((i3 & 128) != 0) {
            str6 = wfFileTransInfo.dplink;
        }
        if ((i3 & 256) != 0) {
            z = wfFileTransInfo.needExpand;
        }
        if ((i3 & 512) != 0) {
            z2 = wfFileTransInfo.autoClose;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return wfFileTransInfo.copy(str, i, i2, str2, str9, str10, str7, str8, z3, z4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getAutoClose() {
        return this.autoClose;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* renamed from: component3, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCapsuleLeftText() {
        return this.capsuleLeftText;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCapsuleRightText() {
        return this.capsuleRightText;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getDplink() {
        return this.dplink;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getNeedExpand() {
        return this.needExpand;
    }

    @NotNull
    public final WfFileTransInfo copy(@NotNull String key, int code, int progress, @NotNull String capsuleLeftText, @NotNull String capsuleRightText, @NotNull String title, @NotNull String content, @NotNull String dplink, boolean needExpand, boolean autoClose) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(capsuleLeftText, "capsuleLeftText");
        Intrinsics.checkNotNullParameter(capsuleRightText, "capsuleRightText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(dplink, "dplink");
        return new WfFileTransInfo(key, code, progress, capsuleLeftText, capsuleRightText, title, content, dplink, needExpand, autoClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WfFileTransInfo)) {
            return false;
        }
        WfFileTransInfo wfFileTransInfo = (WfFileTransInfo) other;
        return Intrinsics.areEqual(this.key, wfFileTransInfo.key) && this.code == wfFileTransInfo.code && this.progress == wfFileTransInfo.progress && Intrinsics.areEqual(this.capsuleLeftText, wfFileTransInfo.capsuleLeftText) && Intrinsics.areEqual(this.capsuleRightText, wfFileTransInfo.capsuleRightText) && Intrinsics.areEqual(this.title, wfFileTransInfo.title) && Intrinsics.areEqual(this.content, wfFileTransInfo.content) && Intrinsics.areEqual(this.dplink, wfFileTransInfo.dplink) && this.needExpand == wfFileTransInfo.needExpand && this.autoClose == wfFileTransInfo.autoClose;
    }

    public final boolean getAutoClose() {
        return this.autoClose;
    }

    @NotNull
    public final String getCapsuleLeftText() {
        return this.capsuleLeftText;
    }

    @NotNull
    public final String getCapsuleRightText() {
        return this.capsuleRightText;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getDplink() {
        return this.dplink;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final boolean getNeedExpand() {
        return this.needExpand;
    }

    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((this.key.hashCode() * 31) + Integer.hashCode(this.code)) * 31) + Integer.hashCode(this.progress)) * 31) + this.capsuleLeftText.hashCode()) * 31) + this.capsuleRightText.hashCode()) * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.dplink.hashCode()) * 31) + Boolean.hashCode(this.needExpand)) * 31) + Boolean.hashCode(this.autoClose);
    }

    @NotNull
    public String toString() {
        return "WfFileTransInfo(key=" + this.key + ", code=" + this.code + ", progress=" + this.progress + ", capsuleLeftText=" + this.capsuleLeftText + ", capsuleRightText=" + this.capsuleRightText + ", title=" + this.title + ", content=" + this.content + ", dplink=" + this.dplink + ", needExpand=" + this.needExpand + ", autoClose=" + this.autoClose + ")";
    }

    public /* synthetic */ WfFileTransInfo(String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, str4, str5, (i3 & 128) != 0 ? "" : str6, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? false : z2);
    }
}
