package com.heytap.health.wallet.model.response;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/wallet/model/response/PayCardInfo;", "", "uid", "", "sak", "atqa", "cardName", "cardStatus", "cardImg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUid", "()Ljava/lang/String;", "getSak", "getAtqa", "getCardName", "getCardStatus", "getCardImg", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "commonlib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class PayCardInfo {

    @NotNull
    private final String atqa;

    @NotNull
    private final String cardImg;

    @NotNull
    private final String cardName;

    @NotNull
    private final String cardStatus;

    @NotNull
    private final String sak;

    @NotNull
    private final String uid;

    public PayCardInfo(@NotNull String uid, @NotNull String sak, @NotNull String atqa, @NotNull String cardName, @NotNull String cardStatus, @NotNull String cardImg) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(sak, "sak");
        Intrinsics.checkNotNullParameter(atqa, "atqa");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(cardStatus, "cardStatus");
        Intrinsics.checkNotNullParameter(cardImg, "cardImg");
        this.uid = uid;
        this.sak = sak;
        this.atqa = atqa;
        this.cardName = cardName;
        this.cardStatus = cardStatus;
        this.cardImg = cardImg;
    }

    public static /* synthetic */ PayCardInfo copy$default(PayCardInfo payCardInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payCardInfo.uid;
        }
        if ((i & 2) != 0) {
            str2 = payCardInfo.sak;
        }
        if ((i & 4) != 0) {
            str3 = payCardInfo.atqa;
        }
        if ((i & 8) != 0) {
            str4 = payCardInfo.cardName;
        }
        if ((i & 16) != 0) {
            str5 = payCardInfo.cardStatus;
        }
        if ((i & 32) != 0) {
            str6 = payCardInfo.cardImg;
        }
        String str7 = str5;
        String str8 = str6;
        return payCardInfo.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSak() {
        return this.sak;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAtqa() {
        return this.atqa;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCardStatus() {
        return this.cardStatus;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getCardImg() {
        return this.cardImg;
    }

    @NotNull
    public final PayCardInfo copy(@NotNull String uid, @NotNull String sak, @NotNull String atqa, @NotNull String cardName, @NotNull String cardStatus, @NotNull String cardImg) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(sak, "sak");
        Intrinsics.checkNotNullParameter(atqa, "atqa");
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(cardStatus, "cardStatus");
        Intrinsics.checkNotNullParameter(cardImg, "cardImg");
        return new PayCardInfo(uid, sak, atqa, cardName, cardStatus, cardImg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayCardInfo)) {
            return false;
        }
        PayCardInfo payCardInfo = (PayCardInfo) other;
        return Intrinsics.areEqual(this.uid, payCardInfo.uid) && Intrinsics.areEqual(this.sak, payCardInfo.sak) && Intrinsics.areEqual(this.atqa, payCardInfo.atqa) && Intrinsics.areEqual(this.cardName, payCardInfo.cardName) && Intrinsics.areEqual(this.cardStatus, payCardInfo.cardStatus) && Intrinsics.areEqual(this.cardImg, payCardInfo.cardImg);
    }

    @NotNull
    public final String getAtqa() {
        return this.atqa;
    }

    @NotNull
    public final String getCardImg() {
        return this.cardImg;
    }

    @NotNull
    public final String getCardName() {
        return this.cardName;
    }

    @NotNull
    public final String getCardStatus() {
        return this.cardStatus;
    }

    @NotNull
    public final String getSak() {
        return this.sak;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((((((this.uid.hashCode() * 31) + this.sak.hashCode()) * 31) + this.atqa.hashCode()) * 31) + this.cardName.hashCode()) * 31) + this.cardStatus.hashCode()) * 31) + this.cardImg.hashCode();
    }

    @NotNull
    public String toString() {
        return "PayCardInfo(uid=" + this.uid + ", sak=" + this.sak + ", atqa=" + this.atqa + ", cardName=" + this.cardName + ", cardStatus=" + this.cardStatus + ", cardImg=" + this.cardImg + ")";
    }
}
