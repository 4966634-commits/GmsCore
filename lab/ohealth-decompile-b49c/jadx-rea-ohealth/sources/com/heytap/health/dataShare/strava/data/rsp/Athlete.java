package com.heytap.health.dataShare.strava.data.rsp;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.weight.DBWeightGoal;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001\u0012\u0006\u0010\u000b\u001a\u00020\u0001\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0001\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\u0001\u0012\u0006\u0010\u0019\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0001HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u0001HÆ\u0003J\t\u0010;\u001a\u00020\u0001HÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\bHÆ\u0003J\t\u0010>\u001a\u00020\u0001HÆ\u0003J\t\u0010?\u001a\u00020\u0010HÆ\u0003J\t\u0010@\u001a\u00020\u0010HÆ\u0003J\t\u0010A\u001a\u00020\bHÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0001HÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\u0001HÆ\u0003J\t\u0010H\u001a\u00020\u0001HÆ\u0003JÑ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0001HÆ\u0001J\u0013\u0010J\u001a\u00020\u00102\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010L\u001a\u00020\u0006HÖ\u0001J\t\u0010M\u001a\u00020\bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0016\u0010\n\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0016\u0010\u000b\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0016\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0016\u0010\u000e\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0016\u0010\u0012\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0016\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0016\u0010\u0014\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0016\u0010\u0015\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0016\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0016\u0010\u0017\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0016\u0010\u0018\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0016\u0010\u0019\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001f¨\u0006N"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/rsp/Athlete;", "", "id", "", HintConstants.AUTOFILL_HINT_USERNAME, "resourceState", "", "firstname", "", "lastname", "bio", "city", "state", AcOpenGetTokenExecutor.COUNTRY_KEY, DBTableConstants.DBFamilyMemberInfoTable.SEX, "premium", "", "summit", "createdAt", "updatedAt", "badgeTypeId", "weight", "profileMedium", "profile", "friend", "follower", "<init>", "(JLjava/lang/Object;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getId", "()J", "getUsername", "()Ljava/lang/Object;", "getResourceState", "()I", "getFirstname", "()Ljava/lang/String;", "getLastname", "getBio", "getCity", "getState", "getCountry", "getSex", "getPremium", "()Z", "getSummit", "getCreatedAt", "getUpdatedAt", "getBadgeTypeId", "getWeight", "getProfileMedium", "getProfile", "getFriend", "getFollower", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class Athlete {
    public static final int $stable = 8;

    @SerializedName("badge_type_id")
    private final int badgeTypeId;

    @SerializedName("bio")
    @NotNull
    private final Object bio;

    @SerializedName("city")
    @NotNull
    private final Object city;

    @SerializedName(AcOpenGetTokenExecutor.COUNTRY_KEY)
    @NotNull
    private final String country;

    @SerializedName(DBWeightGoal.CREATED_AT)
    @NotNull
    private final String createdAt;

    @SerializedName("firstname")
    @NotNull
    private final String firstname;

    @SerializedName("follower")
    @NotNull
    private final Object follower;

    @SerializedName("friend")
    @NotNull
    private final Object friend;

    @SerializedName("id")
    private final long id;

    @SerializedName("lastname")
    @NotNull
    private final String lastname;

    @SerializedName("premium")
    private final boolean premium;

    @SerializedName("profile")
    @NotNull
    private final String profile;

    @SerializedName("profile_medium")
    @NotNull
    private final String profileMedium;

    @SerializedName("resource_state")
    private final int resourceState;

    @SerializedName(DBTableConstants.DBFamilyMemberInfoTable.SEX)
    @NotNull
    private final Object sex;

    @SerializedName("state")
    @NotNull
    private final String state;

    @SerializedName("summit")
    private final boolean summit;

    @SerializedName("updated_at")
    @NotNull
    private final String updatedAt;

    @SerializedName(HintConstants.AUTOFILL_HINT_USERNAME)
    @NotNull
    private final Object username;

    @SerializedName("weight")
    @NotNull
    private final Object weight;

    public Athlete(long j, @NotNull Object username, int i, @NotNull String firstname, @NotNull String lastname, @NotNull Object bio, @NotNull Object city, @NotNull String state, @NotNull String country, @NotNull Object sex, boolean z, boolean z2, @NotNull String createdAt, @NotNull String updatedAt, int i2, @NotNull Object weight, @NotNull String profileMedium, @NotNull String profile, @NotNull Object friend, @NotNull Object follower) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(firstname, "firstname");
        Intrinsics.checkNotNullParameter(lastname, "lastname");
        Intrinsics.checkNotNullParameter(bio, "bio");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(sex, "sex");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(profileMedium, "profileMedium");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(friend, "friend");
        Intrinsics.checkNotNullParameter(follower, "follower");
        this.id = j;
        this.username = username;
        this.resourceState = i;
        this.firstname = firstname;
        this.lastname = lastname;
        this.bio = bio;
        this.city = city;
        this.state = state;
        this.country = country;
        this.sex = sex;
        this.premium = z;
        this.summit = z2;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.badgeTypeId = i2;
        this.weight = weight;
        this.profileMedium = profileMedium;
        this.profile = profile;
        this.friend = friend;
        this.follower = follower;
    }

    public static /* synthetic */ Athlete copy$default(Athlete athlete, long j, Object obj, int i, String str, String str2, Object obj2, Object obj3, String str3, String str4, Object obj4, boolean z, boolean z2, String str5, String str6, int i2, Object obj5, String str7, String str8, Object obj6, Object obj7, int i3, Object obj8) {
        Object obj9;
        Object obj10;
        long j2 = (i3 & 1) != 0 ? athlete.id : j;
        Object obj11 = (i3 & 2) != 0 ? athlete.username : obj;
        int i4 = (i3 & 4) != 0 ? athlete.resourceState : i;
        String str9 = (i3 & 8) != 0 ? athlete.firstname : str;
        String str10 = (i3 & 16) != 0 ? athlete.lastname : str2;
        Object obj12 = (i3 & 32) != 0 ? athlete.bio : obj2;
        Object obj13 = (i3 & 64) != 0 ? athlete.city : obj3;
        String str11 = (i3 & 128) != 0 ? athlete.state : str3;
        String str12 = (i3 & 256) != 0 ? athlete.country : str4;
        Object obj14 = (i3 & 512) != 0 ? athlete.sex : obj4;
        boolean z3 = (i3 & 1024) != 0 ? athlete.premium : z;
        boolean z4 = (i3 & 2048) != 0 ? athlete.summit : z2;
        String str13 = (i3 & 4096) != 0 ? athlete.createdAt : str5;
        long j3 = j2;
        String str14 = (i3 & 8192) != 0 ? athlete.updatedAt : str6;
        int i5 = (i3 & 16384) != 0 ? athlete.badgeTypeId : i2;
        Object obj15 = (i3 & 32768) != 0 ? athlete.weight : obj5;
        String str15 = (i3 & 65536) != 0 ? athlete.profileMedium : str7;
        String str16 = (i3 & 131072) != 0 ? athlete.profile : str8;
        Object obj16 = (i3 & 262144) != 0 ? athlete.friend : obj6;
        if ((i3 & 524288) != 0) {
            obj10 = obj16;
            obj9 = athlete.follower;
        } else {
            obj9 = obj7;
            obj10 = obj16;
        }
        return athlete.copy(j3, obj11, i4, str9, str10, obj12, obj13, str11, str12, obj14, z3, z4, str13, str14, i5, obj15, str15, str16, obj10, obj9);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final Object getSex() {
        return this.sex;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getPremium() {
        return this.premium;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getSummit() {
        return this.summit;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* renamed from: component15, reason: from getter */
    public final int getBadgeTypeId() {
        return this.badgeTypeId;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final Object getWeight() {
        return this.weight;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final String getProfileMedium() {
        return this.profileMedium;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getProfile() {
        return this.profile;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final Object getFriend() {
        return this.friend;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Object getUsername() {
        return this.username;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final Object getFollower() {
        return this.follower;
    }

    /* renamed from: component3, reason: from getter */
    public final int getResourceState() {
        return this.resourceState;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getFirstname() {
        return this.firstname;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLastname() {
        return this.lastname;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Object getBio() {
        return this.bio;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final Object getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final Athlete copy(long id, @NotNull Object username, int resourceState, @NotNull String firstname, @NotNull String lastname, @NotNull Object bio, @NotNull Object city, @NotNull String state, @NotNull String country, @NotNull Object sex, boolean premium, boolean summit, @NotNull String createdAt, @NotNull String updatedAt, int badgeTypeId, @NotNull Object weight, @NotNull String profileMedium, @NotNull String profile, @NotNull Object friend, @NotNull Object follower) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(firstname, "firstname");
        Intrinsics.checkNotNullParameter(lastname, "lastname");
        Intrinsics.checkNotNullParameter(bio, "bio");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(sex, "sex");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(profileMedium, "profileMedium");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(friend, "friend");
        Intrinsics.checkNotNullParameter(follower, "follower");
        return new Athlete(id, username, resourceState, firstname, lastname, bio, city, state, country, sex, premium, summit, createdAt, updatedAt, badgeTypeId, weight, profileMedium, profile, friend, follower);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Athlete)) {
            return false;
        }
        Athlete athlete = (Athlete) other;
        return this.id == athlete.id && Intrinsics.areEqual(this.username, athlete.username) && this.resourceState == athlete.resourceState && Intrinsics.areEqual(this.firstname, athlete.firstname) && Intrinsics.areEqual(this.lastname, athlete.lastname) && Intrinsics.areEqual(this.bio, athlete.bio) && Intrinsics.areEqual(this.city, athlete.city) && Intrinsics.areEqual(this.state, athlete.state) && Intrinsics.areEqual(this.country, athlete.country) && Intrinsics.areEqual(this.sex, athlete.sex) && this.premium == athlete.premium && this.summit == athlete.summit && Intrinsics.areEqual(this.createdAt, athlete.createdAt) && Intrinsics.areEqual(this.updatedAt, athlete.updatedAt) && this.badgeTypeId == athlete.badgeTypeId && Intrinsics.areEqual(this.weight, athlete.weight) && Intrinsics.areEqual(this.profileMedium, athlete.profileMedium) && Intrinsics.areEqual(this.profile, athlete.profile) && Intrinsics.areEqual(this.friend, athlete.friend) && Intrinsics.areEqual(this.follower, athlete.follower);
    }

    public final int getBadgeTypeId() {
        return this.badgeTypeId;
    }

    @NotNull
    public final Object getBio() {
        return this.bio;
    }

    @NotNull
    public final Object getCity() {
        return this.city;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final String getFirstname() {
        return this.firstname;
    }

    @NotNull
    public final Object getFollower() {
        return this.follower;
    }

    @NotNull
    public final Object getFriend() {
        return this.friend;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getLastname() {
        return this.lastname;
    }

    public final boolean getPremium() {
        return this.premium;
    }

    @NotNull
    public final String getProfile() {
        return this.profile;
    }

    @NotNull
    public final String getProfileMedium() {
        return this.profileMedium;
    }

    public final int getResourceState() {
        return this.resourceState;
    }

    @NotNull
    public final Object getSex() {
        return this.sex;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public final boolean getSummit() {
        return this.summit;
    }

    @NotNull
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    @NotNull
    public final Object getUsername() {
        return this.username;
    }

    @NotNull
    public final Object getWeight() {
        return this.weight;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((Long.hashCode(this.id) * 31) + this.username.hashCode()) * 31) + Integer.hashCode(this.resourceState)) * 31) + this.firstname.hashCode()) * 31) + this.lastname.hashCode()) * 31) + this.bio.hashCode()) * 31) + this.city.hashCode()) * 31) + this.state.hashCode()) * 31) + this.country.hashCode()) * 31) + this.sex.hashCode()) * 31) + Boolean.hashCode(this.premium)) * 31) + Boolean.hashCode(this.summit)) * 31) + this.createdAt.hashCode()) * 31) + this.updatedAt.hashCode()) * 31) + Integer.hashCode(this.badgeTypeId)) * 31) + this.weight.hashCode()) * 31) + this.profileMedium.hashCode()) * 31) + this.profile.hashCode()) * 31) + this.friend.hashCode()) * 31) + this.follower.hashCode();
    }

    @NotNull
    public String toString() {
        return "Athlete(id=" + this.id + ", username=" + this.username + ", resourceState=" + this.resourceState + ", firstname=" + this.firstname + ", lastname=" + this.lastname + ", bio=" + this.bio + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", sex=" + this.sex + ", premium=" + this.premium + ", summit=" + this.summit + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", badgeTypeId=" + this.badgeTypeId + ", weight=" + this.weight + ", profileMedium=" + this.profileMedium + ", profile=" + this.profile + ", friend=" + this.friend + ", follower=" + this.follower + ")";
    }
}
