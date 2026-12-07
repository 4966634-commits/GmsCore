package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskFailure;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b9\b\u0087\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0011\u0012\b\b\u0002\u0010!\u001a\u00020\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b#\u0010$J¨\u0002\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010(R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\b;\u0010(R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b<\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b>\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\bD\u0010(R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bF\u0010(R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u00102\u001a\u0004\b:\u0010(R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u00102\u001a\u0004\bL\u0010(R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\bM\u0010(R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bI\u00102\u001a\u0004\bK\u0010(R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bN\u00102\u001a\u0004\bN\u0010(R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u00102\u001a\u0004\b=\u0010(R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\bG\u00100R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\b?\u0010PR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\bA\u00100R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b;\u0010T\u001a\u0004\bE\u0010UR\u0017\u0010 \u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\b8\u0010JR\u0017\u0010!\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bV\u0010JR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bV\u00102\u001a\u0004\b4\u0010(¨\u0006W"}, d2 = {"Lcom/oplus/aiunit/vision/zr;", "", "", "shareId", "", "shareCode", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "stage", "contentHash", "templateId", "packageName", "deviceMac", "wfName", "", "shareDays", "previewPath", "packageDirPath", "", "perShareDir", "configFileName", "zipPath", "uploadUrl", "ocsUrl", "preUploadId", "contentMd5Base64", Constant.FILE_SIZE, "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "createReq", "createdAt", "uploadStartedAt", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "failure", "backDialogShown", "viewed", "accountKey", "<init>", "(JLjava/lang/String;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;JLjava/lang/Long;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;ZZLjava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/String;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;JLjava/lang/Long;Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;ZZLjava/lang/String;)Lcom/oplus/aiunit/vision/zr;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "u", "()J", "b", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "c", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "v", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "d", "f", "e", "w", "o", "g", "j", CmcdData.STREAMING_FORMAT_HLS, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "t", "r", "k", "n", CmcdData.STREAM_TYPE_LIVE, "Z", TtmlNode.TAG_P, "()Z", CmcdData.OBJECT_TYPE_MANIFEST, "B", "y", "q", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "()Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "Ljava/lang/Long;", "x", "()Ljava/lang/Long;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.zr, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActiveShareTask {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long shareId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String shareCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareTaskStage stage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentHash;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceMac;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String wfName;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int shareDays;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewPath;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageDirPath;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean perShareDir;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configFileName;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String zipPath;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadUrl;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final String ocsUrl;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final String preUploadId;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentMd5Base64;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final long fileSize;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareCreateReq createReq;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final long createdAt;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long uploadStartedAt;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @Nullable
    public final ShareTaskFailure failure;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final boolean backDialogShown;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final boolean viewed;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    @Nullable
    public final String accountKey;

    public ActiveShareTask(long j, @Nullable String str, @NotNull ShareTaskStage stage, @NotNull String contentHash, @Nullable String str2, @NotNull String packageName, @Nullable String str3, @Nullable String str4, int i, @Nullable String str5, @NotNull String packageDirPath, boolean z, @NotNull String configFileName, @NotNull String zipPath, @NotNull String uploadUrl, @Nullable String str6, @Nullable String str7, @NotNull String contentMd5Base64, long j2, @NotNull ShareCreateReq createReq, long j3, @Nullable Long l, @Nullable ShareTaskFailure shareTaskFailure, boolean z2, boolean z3, @Nullable String str8) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(packageDirPath, "packageDirPath");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(contentMd5Base64, "contentMd5Base64");
        Intrinsics.checkNotNullParameter(createReq, "createReq");
        this.shareId = j;
        this.shareCode = str;
        this.stage = stage;
        this.contentHash = contentHash;
        this.templateId = str2;
        this.packageName = packageName;
        this.deviceMac = str3;
        this.wfName = str4;
        this.shareDays = i;
        this.previewPath = str5;
        this.packageDirPath = packageDirPath;
        this.perShareDir = z;
        this.configFileName = configFileName;
        this.zipPath = zipPath;
        this.uploadUrl = uploadUrl;
        this.ocsUrl = str6;
        this.preUploadId = str7;
        this.contentMd5Base64 = contentMd5Base64;
        this.fileSize = j2;
        this.createReq = createReq;
        this.createdAt = j3;
        this.uploadStartedAt = l;
        this.failure = shareTaskFailure;
        this.backDialogShown = z2;
        this.viewed = z3;
        this.accountKey = str8;
    }

    public static /* synthetic */ ActiveShareTask b(ActiveShareTask activeShareTask, long j, String str, ShareTaskStage shareTaskStage, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, boolean z, String str9, String str10, String str11, String str12, String str13, String str14, long j2, ShareCreateReq shareCreateReq, long j3, Long l, ShareTaskFailure shareTaskFailure, boolean z2, boolean z3, String str15, int i2, Object obj) {
        String str16;
        boolean z4;
        long j4 = (i2 & 1) != 0 ? activeShareTask.shareId : j;
        String str17 = (i2 & 2) != 0 ? activeShareTask.shareCode : str;
        ShareTaskStage shareTaskStage2 = (i2 & 4) != 0 ? activeShareTask.stage : shareTaskStage;
        String str18 = (i2 & 8) != 0 ? activeShareTask.contentHash : str2;
        String str19 = (i2 & 16) != 0 ? activeShareTask.templateId : str3;
        String str20 = (i2 & 32) != 0 ? activeShareTask.packageName : str4;
        String str21 = (i2 & 64) != 0 ? activeShareTask.deviceMac : str5;
        String str22 = (i2 & 128) != 0 ? activeShareTask.wfName : str6;
        int i3 = (i2 & 256) != 0 ? activeShareTask.shareDays : i;
        String str23 = (i2 & 512) != 0 ? activeShareTask.previewPath : str7;
        String str24 = (i2 & 1024) != 0 ? activeShareTask.packageDirPath : str8;
        boolean z5 = (i2 & 2048) != 0 ? activeShareTask.perShareDir : z;
        String str25 = (i2 & 4096) != 0 ? activeShareTask.configFileName : str9;
        long j5 = j4;
        String str26 = (i2 & 8192) != 0 ? activeShareTask.zipPath : str10;
        String str27 = (i2 & 16384) != 0 ? activeShareTask.uploadUrl : str11;
        String str28 = (i2 & 32768) != 0 ? activeShareTask.ocsUrl : str12;
        String str29 = (i2 & 65536) != 0 ? activeShareTask.preUploadId : str13;
        String str30 = (i2 & 131072) != 0 ? activeShareTask.contentMd5Base64 : str14;
        String str31 = str26;
        long j6 = (i2 & 262144) != 0 ? activeShareTask.fileSize : j2;
        ShareCreateReq shareCreateReq2 = (i2 & 524288) != 0 ? activeShareTask.createReq : shareCreateReq;
        long j7 = (i2 & 1048576) != 0 ? activeShareTask.createdAt : j3;
        Long l2 = (i2 & 2097152) != 0 ? activeShareTask.uploadStartedAt : l;
        ShareTaskFailure shareTaskFailure2 = (i2 & 4194304) != 0 ? activeShareTask.failure : shareTaskFailure;
        Long l3 = l2;
        boolean z6 = (i2 & 8388608) != 0 ? activeShareTask.backDialogShown : z2;
        boolean z7 = (i2 & 16777216) != 0 ? activeShareTask.viewed : z3;
        if ((i2 & 33554432) != 0) {
            z4 = z7;
            str16 = activeShareTask.accountKey;
        } else {
            str16 = str15;
            z4 = z7;
        }
        return activeShareTask.a(j5, str17, shareTaskStage2, str18, str19, str20, str21, str22, i3, str23, str24, z5, str25, str31, str27, str28, str29, str30, j6, shareCreateReq2, j7, l3, shareTaskFailure2, z6, z4, str16);
    }

    @Nullable
    /* renamed from: A, reason: from getter */
    public final String getWfName() {
        return this.wfName;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final String getZipPath() {
        return this.zipPath;
    }

    @NotNull
    public final ActiveShareTask a(long shareId, @Nullable String shareCode, @NotNull ShareTaskStage stage, @NotNull String contentHash, @Nullable String templateId, @NotNull String packageName, @Nullable String deviceMac, @Nullable String wfName, int shareDays, @Nullable String previewPath, @NotNull String packageDirPath, boolean perShareDir, @NotNull String configFileName, @NotNull String zipPath, @NotNull String uploadUrl, @Nullable String ocsUrl, @Nullable String preUploadId, @NotNull String contentMd5Base64, long fileSize, @NotNull ShareCreateReq createReq, long createdAt, @Nullable Long uploadStartedAt, @Nullable ShareTaskFailure failure, boolean backDialogShown, boolean viewed, @Nullable String accountKey) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(packageDirPath, "packageDirPath");
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        Intrinsics.checkNotNullParameter(contentMd5Base64, "contentMd5Base64");
        Intrinsics.checkNotNullParameter(createReq, "createReq");
        return new ActiveShareTask(shareId, shareCode, stage, contentHash, templateId, packageName, deviceMac, wfName, shareDays, previewPath, packageDirPath, perShareDir, configFileName, zipPath, uploadUrl, ocsUrl, preUploadId, contentMd5Base64, fileSize, createReq, createdAt, uploadStartedAt, failure, backDialogShown, viewed, accountKey);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getAccountKey() {
        return this.accountKey;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getBackDialogShown() {
        return this.backDialogShown;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getConfigFileName() {
        return this.configFileName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveShareTask)) {
            return false;
        }
        ActiveShareTask activeShareTask = (ActiveShareTask) other;
        return this.shareId == activeShareTask.shareId && Intrinsics.areEqual(this.shareCode, activeShareTask.shareCode) && this.stage == activeShareTask.stage && Intrinsics.areEqual(this.contentHash, activeShareTask.contentHash) && Intrinsics.areEqual(this.templateId, activeShareTask.templateId) && Intrinsics.areEqual(this.packageName, activeShareTask.packageName) && Intrinsics.areEqual(this.deviceMac, activeShareTask.deviceMac) && Intrinsics.areEqual(this.wfName, activeShareTask.wfName) && this.shareDays == activeShareTask.shareDays && Intrinsics.areEqual(this.previewPath, activeShareTask.previewPath) && Intrinsics.areEqual(this.packageDirPath, activeShareTask.packageDirPath) && this.perShareDir == activeShareTask.perShareDir && Intrinsics.areEqual(this.configFileName, activeShareTask.configFileName) && Intrinsics.areEqual(this.zipPath, activeShareTask.zipPath) && Intrinsics.areEqual(this.uploadUrl, activeShareTask.uploadUrl) && Intrinsics.areEqual(this.ocsUrl, activeShareTask.ocsUrl) && Intrinsics.areEqual(this.preUploadId, activeShareTask.preUploadId) && Intrinsics.areEqual(this.contentMd5Base64, activeShareTask.contentMd5Base64) && this.fileSize == activeShareTask.fileSize && Intrinsics.areEqual(this.createReq, activeShareTask.createReq) && this.createdAt == activeShareTask.createdAt && Intrinsics.areEqual(this.uploadStartedAt, activeShareTask.uploadStartedAt) && this.failure == activeShareTask.failure && this.backDialogShown == activeShareTask.backDialogShown && this.viewed == activeShareTask.viewed && Intrinsics.areEqual(this.accountKey, activeShareTask.accountKey);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getContentHash() {
        return this.contentHash;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getContentMd5Base64() {
        return this.contentMd5Base64;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ShareCreateReq getCreateReq() {
        return this.createReq;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.shareId) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.stage.hashCode()) * 31) + this.contentHash.hashCode()) * 31;
        String str2 = this.templateId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.packageName.hashCode()) * 31;
        String str3 = this.deviceMac;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.wfName;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.shareDays)) * 31;
        String str5 = this.previewPath;
        int iHashCode6 = (((((((((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.packageDirPath.hashCode()) * 31) + Boolean.hashCode(this.perShareDir)) * 31) + this.configFileName.hashCode()) * 31) + this.zipPath.hashCode()) * 31) + this.uploadUrl.hashCode()) * 31;
        String str6 = this.ocsUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.preUploadId;
        int iHashCode8 = (((((((((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.contentMd5Base64.hashCode()) * 31) + Long.hashCode(this.fileSize)) * 31) + this.createReq.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31;
        Long l = this.uploadStartedAt;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        ShareTaskFailure shareTaskFailure = this.failure;
        int iHashCode10 = (((((iHashCode9 + (shareTaskFailure == null ? 0 : shareTaskFailure.hashCode())) * 31) + Boolean.hashCode(this.backDialogShown)) * 31) + Boolean.hashCode(this.viewed)) * 31;
        String str8 = this.accountKey;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final ShareTaskFailure getFailure() {
        return this.failure;
    }

    /* renamed from: l, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final String getOcsUrl() {
        return this.ocsUrl;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getPackageDirPath() {
        return this.packageDirPath;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getPerShareDir() {
        return this.perShareDir;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final String getPreUploadId() {
        return this.preUploadId;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    @Nullable
    /* renamed from: s, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    /* renamed from: t, reason: from getter */
    public final int getShareDays() {
        return this.shareDays;
    }

    @NotNull
    public String toString() {
        return "ActiveShareTask(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", stage=" + this.stage + ", contentHash=" + this.contentHash + ", templateId=" + this.templateId + ", packageName=" + this.packageName + ", deviceMac=" + this.deviceMac + ", wfName=" + this.wfName + ", shareDays=" + this.shareDays + ", previewPath=" + this.previewPath + ", packageDirPath=" + this.packageDirPath + ", perShareDir=" + this.perShareDir + ", configFileName=" + this.configFileName + ", zipPath=" + this.zipPath + ", uploadUrl=" + this.uploadUrl + ", ocsUrl=" + this.ocsUrl + ", preUploadId=" + this.preUploadId + ", contentMd5Base64=" + this.contentMd5Base64 + ", fileSize=" + this.fileSize + ", createReq=" + this.createReq + ", createdAt=" + this.createdAt + ", uploadStartedAt=" + this.uploadStartedAt + ", failure=" + this.failure + ", backDialogShown=" + this.backDialogShown + ", viewed=" + this.viewed + ", accountKey=" + this.accountKey + ")";
    }

    /* renamed from: u, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final ShareTaskStage getStage() {
        return this.stage;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final Long getUploadStartedAt() {
        return this.uploadStartedAt;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getViewed() {
        return this.viewed;
    }

    public /* synthetic */ ActiveShareTask(long j, String str, ShareTaskStage shareTaskStage, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, boolean z, String str9, String str10, String str11, String str12, String str13, String str14, long j2, ShareCreateReq shareCreateReq, long j3, Long l, ShareTaskFailure shareTaskFailure, boolean z2, boolean z3, String str15, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? null : str, shareTaskStage, str2, str3, str4, str5, str6, i, str7, str8, (i2 & 2048) != 0 ? false : z, str9, str10, str11, str12, str13, str14, j2, shareCreateReq, j3, (2097152 & i2) != 0 ? null : l, (4194304 & i2) != 0 ? null : shareTaskFailure, (8388608 & i2) != 0 ? false : z2, (16777216 & i2) != 0 ? false : z3, (i2 & 33554432) != 0 ? null : str15);
    }
}
