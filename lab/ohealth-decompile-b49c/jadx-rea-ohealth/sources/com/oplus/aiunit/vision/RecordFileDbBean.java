package com.oplus.aiunit.vision;

import androidx.core.provider.FontsContractCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.file.model.Constant;
import com.heytap.wearable.soundrecord.bean.SoundRecord$RecordInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Entity(primaryKeys = {FontsContractCompat.Columns.FILE_ID, "unique_flag"})
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b \b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001d\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u001c\u0010\u0012R\"\u0010 \u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001f\u0010\u0012R\"\u0010%\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010\n\"\u0004\b#\u0010$R\"\u0010(\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b!\u0010\u0017\"\u0004\b'\u0010\u0019R\"\u0010*\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b&\u0010\r\"\u0004\b)\u0010\u0012R\"\u00101\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00103\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u000f\u001a\u0004\b+\u0010\r\"\u0004\b2\u0010\u0012¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/gjg;", "", "<init>", "()V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "g", "q", "(Ljava/lang/String;)V", "uniqueFlag", "", "b", "J", "()J", "k", "(J)V", "fileId", "c", CmcdData.STREAM_TYPE_LIVE, "fileMd5", "d", CmcdData.OBJECT_TYPE_MANIFEST, "fileName", "e", "I", "n", "(I)V", Constant.FILE_SIZE, "f", "o", "modifyTime", TtmlNode.TAG_P, "path", CmcdData.STREAMING_FORMAT_HLS, "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "j", "(Z)V", "isDownloaded", "r", "uri", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gjg, reason: from toString */
/* loaded from: classes2.dex */
public final class RecordFileDbBean {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @ColumnInfo(defaultValue = "", name = FontsContractCompat.Columns.FILE_ID)
    public long fileId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public int fileSize;

    /* renamed from: f, reason: from kotlin metadata */
    public long modifyTime;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isDownloaded;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String uri;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @ColumnInfo(defaultValue = "", name = "unique_flag")
    @NotNull
    public String uniqueFlag = "";

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public String fileMd5 = "";

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String fileName = "";

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public String path = "";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/gjg$a;", "", "<init>", "()V", "", "fileName", "", "fileId", "", Constant.FILE_SIZE, "modifyTime", "fileMd5", "Lcom/oplus/aiunit/vision/gjg;", "b", "(Ljava/lang/String;JIJLjava/lang/String;)Lcom/oplus/aiunit/vision/gjg;", "Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordInfo;", "recordInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/wearable/soundrecord/bean/SoundRecord$RecordInfo;)Lcom/oplus/aiunit/vision/gjg;", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.gjg$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RecordFileDbBean a(@NotNull SoundRecord$RecordInfo recordInfo) {
            Intrinsics.checkNotNullParameter(recordInfo, "recordInfo");
            RecordFileDbBean recordFileDbBean = new RecordFileDbBean();
            String fileName = recordInfo.getFileName();
            Intrinsics.checkNotNullExpressionValue(fileName, "getFileName(...)");
            recordFileDbBean.m(fileName);
            recordFileDbBean.k(recordInfo.getFileId());
            recordFileDbBean.n(recordInfo.getFileSize());
            recordFileDbBean.o(recordInfo.getTimeStamp());
            String fileMd5 = recordInfo.getFileMd5();
            Intrinsics.checkNotNullExpressionValue(fileMd5, "getFileMd5(...)");
            recordFileDbBean.l(fileMd5);
            return recordFileDbBean;
        }

        @JvmStatic
        @NotNull
        public final RecordFileDbBean b(@NotNull String fileName, long fileId, int fileSize, long modifyTime, @NotNull String fileMd5) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(fileMd5, "fileMd5");
            RecordFileDbBean recordFileDbBean = new RecordFileDbBean();
            recordFileDbBean.m(fileName);
            recordFileDbBean.k(fileId);
            recordFileDbBean.n(fileSize);
            recordFileDbBean.o(modifyTime);
            recordFileDbBean.l(fileMd5);
            return recordFileDbBean;
        }

        public Companion() {
        }
    }

    /* renamed from: a, reason: from getter */
    public final long getFileId() {
        return this.fileId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: d, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    /* renamed from: e, reason: from getter */
    public final long getModifyTime() {
        return this.modifyTime;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(RecordFileDbBean.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.records.bean.RecordFileDbBean");
        RecordFileDbBean recordFileDbBean = (RecordFileDbBean) other;
        return Intrinsics.areEqual(this.uniqueFlag, recordFileDbBean.uniqueFlag) && this.fileId == recordFileDbBean.fileId;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getUniqueFlag() {
        return this.uniqueFlag;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (this.uniqueFlag.hashCode() * 31) + Long.hashCode(this.fileId);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsDownloaded() {
        return this.isDownloaded;
    }

    public final void j(boolean z) {
        this.isDownloaded = z;
    }

    public final void k(long j) {
        this.fileId = j;
    }

    public final void l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileMd5 = str;
    }

    public final void m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileName = str;
    }

    public final void n(int i) {
        this.fileSize = i;
    }

    public final void o(long j) {
        this.modifyTime = j;
    }

    public final void p(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueFlag = str;
    }

    public final void r(@Nullable String str) {
        this.uri = str;
    }

    @NotNull
    public String toString() {
        return "RecordFileDbBean(uniqueFlag='" + this.uniqueFlag + "', fileId='" + this.fileId + "', fileName='" + this.fileName + "', fileSize=" + this.fileSize + ", path='" + this.path + "', fileMd5='" + this.fileMd5 + "')";
    }
}
