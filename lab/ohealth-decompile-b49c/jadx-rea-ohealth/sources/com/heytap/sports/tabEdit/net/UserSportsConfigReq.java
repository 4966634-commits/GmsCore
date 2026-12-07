package com.heytap.sports.tabEdit.net;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002#$B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ:\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010 R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010 ¨\u0006%"}, d2 = {"Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq;", "", "", "catalog", "", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$a;", "cardInfoList", "hideCardInfoList", "<init>", "(ILjava/util/List;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/util/List;", "component3", "copy", "(ILjava/util/List;Ljava/util/List;)Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq;", "", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getCatalog", "setCatalog", "(I)V", "Ljava/util/List;", "getCardInfoList", "setCardInfoList", "(Ljava/util/List;)V", "getHideCardInfoList", "setHideCardInfoList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class UserSportsConfigReq {
    public static final int $stable = 8;

    @SerializedName("cardInfoList")
    @NotNull
    private List<CardInfo> cardInfoList;

    @SerializedName("catalog")
    private int catalog;

    @SerializedName("hideCardInfoList")
    @NotNull
    private List<CardInfo> hideCardInfoList;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$a;", "", "", "cardCode", "", DBHealthIndicatorDetail.SORT, "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "setCardCode", "(Ljava/lang/String;)V", "b", "I", "getSort", "setSort", "(I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.tabEdit.net.UserSportsConfigReq$a, reason: from toString */
    public static final /* data */ class CardInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @SerializedName("cardCode")
        @NotNull
        private String cardCode;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @SerializedName(DBHealthIndicatorDetail.SORT)
        private int sort;

        public CardInfo(@NotNull String cardCode, int i) {
            Intrinsics.checkNotNullParameter(cardCode, "cardCode");
            this.cardCode = cardCode;
            this.sort = i;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCardCode() {
            return this.cardCode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardInfo)) {
                return false;
            }
            CardInfo cardInfo = (CardInfo) other;
            return Intrinsics.areEqual(this.cardCode, cardInfo.cardCode) && this.sort == cardInfo.sort;
        }

        public int hashCode() {
            return (this.cardCode.hashCode() * 31) + Integer.hashCode(this.sort);
        }

        @NotNull
        public String toString() {
            return "CardInfo(cardCode=" + this.cardCode + ", sort=" + this.sort + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$b;", "", "", "timeStamp", "", "Lcom/heytap/sports/tabEdit/net/UserSportsConfigReq$a;", "userCardList", "hideUserCardList", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTimeStamp", "setTimeStamp", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "setUserCardList", "(Ljava/util/List;)V", "c", "setHideUserCardList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.tabEdit.net.UserSportsConfigReq$b, reason: from toString */
    public static final /* data */ class QueryResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @SerializedName("modifiedTimeStamp")
        @NotNull
        private String timeStamp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @SerializedName("userCardList")
        @Nullable
        private List<CardInfo> userCardList;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @SerializedName("hideUserCardList")
        @Nullable
        private List<CardInfo> hideUserCardList;

        public QueryResult(@NotNull String timeStamp, @Nullable List<CardInfo> list, @Nullable List<CardInfo> list2) {
            Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
            this.timeStamp = timeStamp;
            this.userCardList = list;
            this.hideUserCardList = list2;
        }

        @Nullable
        public final List<CardInfo> a() {
            return this.hideUserCardList;
        }

        @Nullable
        public final List<CardInfo> b() {
            return this.userCardList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueryResult)) {
                return false;
            }
            QueryResult queryResult = (QueryResult) other;
            return Intrinsics.areEqual(this.timeStamp, queryResult.timeStamp) && Intrinsics.areEqual(this.userCardList, queryResult.userCardList) && Intrinsics.areEqual(this.hideUserCardList, queryResult.hideUserCardList);
        }

        public int hashCode() {
            int iHashCode = this.timeStamp.hashCode() * 31;
            List<CardInfo> list = this.userCardList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<CardInfo> list2 = this.hideUserCardList;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QueryResult(timeStamp=" + this.timeStamp + ", userCardList=" + this.userCardList + ", hideUserCardList=" + this.hideUserCardList + ")";
        }
    }

    public UserSportsConfigReq(int i, @NotNull List<CardInfo> cardInfoList, @NotNull List<CardInfo> hideCardInfoList) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        Intrinsics.checkNotNullParameter(hideCardInfoList, "hideCardInfoList");
        this.catalog = i;
        this.cardInfoList = cardInfoList;
        this.hideCardInfoList = hideCardInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserSportsConfigReq copy$default(UserSportsConfigReq userSportsConfigReq, int i, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userSportsConfigReq.catalog;
        }
        if ((i2 & 2) != 0) {
            list = userSportsConfigReq.cardInfoList;
        }
        if ((i2 & 4) != 0) {
            list2 = userSportsConfigReq.hideCardInfoList;
        }
        return userSportsConfigReq.copy(i, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCatalog() {
        return this.catalog;
    }

    @NotNull
    public final List<CardInfo> component2() {
        return this.cardInfoList;
    }

    @NotNull
    public final List<CardInfo> component3() {
        return this.hideCardInfoList;
    }

    @NotNull
    public final UserSportsConfigReq copy(int catalog, @NotNull List<CardInfo> cardInfoList, @NotNull List<CardInfo> hideCardInfoList) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        Intrinsics.checkNotNullParameter(hideCardInfoList, "hideCardInfoList");
        return new UserSportsConfigReq(catalog, cardInfoList, hideCardInfoList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSportsConfigReq)) {
            return false;
        }
        UserSportsConfigReq userSportsConfigReq = (UserSportsConfigReq) other;
        return this.catalog == userSportsConfigReq.catalog && Intrinsics.areEqual(this.cardInfoList, userSportsConfigReq.cardInfoList) && Intrinsics.areEqual(this.hideCardInfoList, userSportsConfigReq.hideCardInfoList);
    }

    @NotNull
    public final List<CardInfo> getCardInfoList() {
        return this.cardInfoList;
    }

    public final int getCatalog() {
        return this.catalog;
    }

    @NotNull
    public final List<CardInfo> getHideCardInfoList() {
        return this.hideCardInfoList;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.catalog) * 31) + this.cardInfoList.hashCode()) * 31) + this.hideCardInfoList.hashCode();
    }

    public final void setCardInfoList(@NotNull List<CardInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cardInfoList = list;
    }

    public final void setCatalog(int i) {
        this.catalog = i;
    }

    public final void setHideCardInfoList(@NotNull List<CardInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hideCardInfoList = list;
    }

    @NotNull
    public String toString() {
        return "UserSportsConfigReq(catalog=" + this.catalog + ", cardInfoList=" + this.cardInfoList + ", hideCardInfoList=" + this.hideCardInfoList + ")";
    }
}
