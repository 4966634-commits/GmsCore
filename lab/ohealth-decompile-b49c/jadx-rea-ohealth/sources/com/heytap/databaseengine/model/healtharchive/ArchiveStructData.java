package com.heytap.databaseengine.model.healtharchive;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003JO\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0001J\u0006\u0010#\u001a\u00020\u0003J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006/"}, d2 = {"Lcom/heytap/databaseengine/model/healtharchive/ArchiveStructData;", "Landroid/os/Parcelable;", "fileIndex", "", Constants.KEY_WEB_URL, "", "clientFileId", "quality", "", "pageData", "Lcom/heytap/databaseengine/model/healtharchive/ArchivePageData;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFileIndex", "()I", "setFileIndex", "(I)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getClientFileId", "setClientFileId", "getQuality", "()Ljava/util/List;", "setQuality", "(Ljava/util/List;)V", "getPageData", "setPageData", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class ArchiveStructData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ArchiveStructData> CREATOR = new Creator();

    @Nullable
    private String clientFileId;
    private int fileIndex;

    @SerializedName("page_data")
    @Nullable
    private List<ArchivePageData> pageData;

    @Nullable
    private List<String> quality;

    @Nullable
    private String url;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ArchiveStructData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ArchiveStructData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList2.add(ArchivePageData.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ArchiveStructData(i, string, string2, arrayListCreateStringArrayList, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ArchiveStructData[] newArray(int i) {
            return new ArchiveStructData[i];
        }
    }

    public ArchiveStructData() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ArchiveStructData copy$default(ArchiveStructData archiveStructData, int i, String str, String str2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = archiveStructData.fileIndex;
        }
        if ((i2 & 2) != 0) {
            str = archiveStructData.url;
        }
        if ((i2 & 4) != 0) {
            str2 = archiveStructData.clientFileId;
        }
        if ((i2 & 8) != 0) {
            list = archiveStructData.quality;
        }
        if ((i2 & 16) != 0) {
            list2 = archiveStructData.pageData;
        }
        List list3 = list2;
        String str3 = str2;
        return archiveStructData.copy(i, str, str3, list, list3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFileIndex() {
        return this.fileIndex;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    public final List<String> component4() {
        return this.quality;
    }

    @Nullable
    public final List<ArchivePageData> component5() {
        return this.pageData;
    }

    @NotNull
    public final ArchiveStructData copy(int fileIndex, @Nullable String url, @Nullable String clientFileId, @Nullable List<String> quality, @Nullable List<ArchivePageData> pageData) {
        return new ArchiveStructData(fileIndex, url, clientFileId, quality, pageData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArchiveStructData)) {
            return false;
        }
        ArchiveStructData archiveStructData = (ArchiveStructData) other;
        return this.fileIndex == archiveStructData.fileIndex && Intrinsics.areEqual(this.url, archiveStructData.url) && Intrinsics.areEqual(this.clientFileId, archiveStructData.clientFileId) && Intrinsics.areEqual(this.quality, archiveStructData.quality) && Intrinsics.areEqual(this.pageData, archiveStructData.pageData);
    }

    @Nullable
    public final String getClientFileId() {
        return this.clientFileId;
    }

    public final int getFileIndex() {
        return this.fileIndex;
    }

    @Nullable
    public final List<ArchivePageData> getPageData() {
        return this.pageData;
    }

    @Nullable
    public final List<String> getQuality() {
        return this.quality;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.fileIndex) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clientFileId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.quality;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ArchivePageData> list2 = this.pageData;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setClientFileId(@Nullable String str) {
        this.clientFileId = str;
    }

    public final void setFileIndex(int i) {
        this.fileIndex = i;
    }

    public final void setPageData(@Nullable List<ArchivePageData> list) {
        this.pageData = list;
    }

    public final void setQuality(@Nullable List<String> list) {
        this.quality = list;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "ArchiveStructData(fileIndex=" + this.fileIndex + ", url=" + this.url + ", clientFileId=" + this.clientFileId + ", quality=" + this.quality + ", pageData=" + this.pageData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.fileIndex);
        dest.writeString(this.url);
        dest.writeString(this.clientFileId);
        dest.writeStringList(this.quality);
        List<ArchivePageData> list = this.pageData;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<ArchivePageData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public ArchiveStructData(int i, @Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable List<ArchivePageData> list2) {
        this.fileIndex = i;
        this.url = str;
        this.clientFileId = str2;
        this.quality = list;
        this.pageData = list2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ArchiveStructData(int r2, java.lang.String r3, java.lang.String r4, java.util.List r5, java.util.List r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L5
            r2 = 0
        L5:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            r5 = r0
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L20
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L26
        L20:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L26:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.databaseengine.model.healtharchive.ArchiveStructData.<init>(int, java.lang.String, java.lang.String, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
