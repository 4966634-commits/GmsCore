package com.heytap.health.watch.notification.impl.quickreply;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001(B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0018¨\u0006)"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "", "", "id", "", "type", "termId", "", DBDataCollection.CONTENT, "<init>", "(JIILjava/lang/String;)V", "Lkotlin/Function1;", "termTextProvider", "getDisplayText", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "isDisplayable", "()Z", "component1", "()J", "component2", "()I", "component3", "component4", "()Ljava/lang/String;", "copy", "(JIILjava/lang/String;)Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "toString", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "getId", "I", "getType", "getTermId", "Ljava/lang/String;", "getContent", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class QuickReplyItem {
    public static final int MAX_CHAR_COUNT = 30;
    public static final int MAX_ITEM_COUNT = 15;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_DEFAULT = 0;

    @SerializedName(DBDataCollection.CONTENT)
    @NotNull
    private final String content;

    @SerializedName("id")
    private final long id;

    @SerializedName("termId")
    private final int termId;

    @SerializedName("type")
    private final int type;

    public QuickReplyItem() {
        this(0L, 0, 0, null, 15, null);
    }

    public static /* synthetic */ QuickReplyItem copy$default(QuickReplyItem quickReplyItem, long j, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = quickReplyItem.id;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            i = quickReplyItem.type;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = quickReplyItem.termId;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str = quickReplyItem.content;
        }
        return quickReplyItem.copy(j2, i4, i5, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTermId() {
        return this.termId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final QuickReplyItem copy(long id, int type, int termId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new QuickReplyItem(id, type, termId, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickReplyItem)) {
            return false;
        }
        QuickReplyItem quickReplyItem = (QuickReplyItem) other;
        return this.id == quickReplyItem.id && this.type == quickReplyItem.type && this.termId == quickReplyItem.termId && Intrinsics.areEqual(this.content, quickReplyItem.content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getDisplayText(@NotNull Function1<? super Integer, String> termTextProvider) {
        Intrinsics.checkNotNullParameter(termTextProvider, "termTextProvider");
        return this.type == 0 ? termTextProvider.invoke(Integer.valueOf(this.termId)) : this.content;
    }

    public final long getId() {
        return this.id;
    }

    public final int getTermId() {
        return this.termId;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.id) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.termId)) * 31) + this.content.hashCode();
    }

    public final boolean isDisplayable() {
        int i = this.type;
        if (i != 0) {
            return i == 1 && !StringsKt.isBlank(this.content);
        }
        int i2 = this.termId;
        return 1 <= i2 && i2 < 9;
    }

    @NotNull
    public String toString() {
        return "QuickReplyItem(id=" + this.id + ", type=" + this.type + ", termId=" + this.termId + ", content=" + this.content + ")";
    }

    public QuickReplyItem(long j, int i, int i2, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = j;
        this.type = i;
        this.termId = i2;
        this.content = content;
    }

    public /* synthetic */ QuickReplyItem(long j, int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? System.currentTimeMillis() : j, (i3 & 2) != 0 ? 1 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str);
    }
}
