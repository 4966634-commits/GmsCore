package com.heytap.health.home.rankpage;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class RankListBean {

    @SerializedName("rank")
    private int mRank;

    @SerializedName("rankList")
    private List<a> mRankList;

    @SerializedName("listResult")
    private boolean mUserListResult;

    public static class a {

        @SerializedName("totalSteps")
        private int a;

        @SerializedName("userName")
        private String b;

        @SerializedName("rank")
        private int c;

        @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.AVATAR)
        private String d;

        public String a() {
            return this.d;
        }

        public String b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public int d() {
            return this.a;
        }
    }

    public RankListBean(boolean z, int i, List<a> list) {
        this.mUserListResult = z;
        this.mRank = i;
        this.mRankList = list;
    }

    public int getRank() {
        return this.mRank;
    }

    public List<a> getRankList() {
        return this.mRankList;
    }

    public boolean isUserListResult() {
        return this.mUserListResult;
    }

    public void setRank(int i) {
        this.mRank = i;
    }

    public void setRankList(List<a> list) {
        this.mRankList = list;
    }

    public void setUserListResult(boolean z) {
        this.mUserListResult = z;
    }
}
