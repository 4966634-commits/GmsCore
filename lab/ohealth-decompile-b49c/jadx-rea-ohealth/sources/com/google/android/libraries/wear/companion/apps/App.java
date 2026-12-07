package com.google.android.libraries.wear.companion.apps;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003*+,B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0012\u0010\u0014\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019R\u0012\u0010#\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R\u0012\u0010$\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\u0082\u0001\u0002-.¨\u0006/"}, d2 = {"Lcom/google/android/libraries/wear/companion/apps/App;", "", "<init>", "()V", DBHealthReviewPlan.TITLE, "", "getTitle", "()Ljava/lang/String;", "packageName", "getPackageName", "iconHttpUrl", "getIconHttpUrl", "developerName", "getDeveloperName", "starRating", "", "getStarRating", "()F", "iarcTitle", "getIarcTitle", "iarcIconUrl", "getIarcIconUrl", "matureKr", "", "getMatureKr", "()Z", "hasPurchases", "getHasPurchases", "installNotes", "getInstallNotes", "downloadSize", "", "getDownloadSize", "()J", "isRequired", "isDefault", "category", "getCategory", "group", "Lcom/google/android/libraries/wear/companion/apps/App$Group;", "getGroup", "()Lcom/google/android/libraries/wear/companion/apps/App$Group;", "Group", "RecommendedApp", "PaiApp", "Lcom/google/android/libraries/wear/companion/apps/App$PaiApp;", "Lcom/google/android/libraries/wear/companion/apps/App$RecommendedApp;", "java.com.google.android.libraries.wear.companion.apps_apps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class App {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/apps/App$Group;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "FAR", "MERCH", "GOOGLE", "OEM", "CARRIER", "CROSS_DEVICE", "NON_PERSONALIZED_RECOMMENDATIONS", "java.com.google.android.libraries.wear.companion.apps_apps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Group {
        public static final Group CARRIER;
        public static final Group CROSS_DEVICE;
        public static final Group FAR;
        public static final Group GOOGLE;
        public static final Group MERCH;
        public static final Group NON_PERSONALIZED_RECOMMENDATIONS;
        public static final Group OEM;
        public static final Group UNKNOWN;
        private static final /* synthetic */ Group[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Group group = new Group("UNKNOWN", 0);
            UNKNOWN = group;
            Group group2 = new Group("FAR", 1);
            FAR = group2;
            Group group3 = new Group("MERCH", 2);
            MERCH = group3;
            Group group4 = new Group("GOOGLE", 3);
            GOOGLE = group4;
            Group group5 = new Group("OEM", 4);
            OEM = group5;
            Group group6 = new Group("CARRIER", 5);
            CARRIER = group6;
            Group group7 = new Group("CROSS_DEVICE", 6);
            CROSS_DEVICE = group7;
            Group group8 = new Group("NON_PERSONALIZED_RECOMMENDATIONS", 7);
            NON_PERSONALIZED_RECOMMENDATIONS = group8;
            Group[] groupArr = {group, group2, group3, group4, group5, group6, group7, group8};
            zza = groupArr;
            zzb = EnumEntriesKt.enumEntries(groupArr);
        }

        private Group(String str, int i) {
        }

        public static EnumEntries<Group> getEntries() {
            return zzb;
        }

        public static Group valueOf(String str) {
            return (Group) Enum.valueOf(Group.class, str);
        }

        public static Group[] values() {
            return (Group[]) zza.clone();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0015HÆ\u0003J\u009f\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\r\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010\u0011\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\"R\u0014\u0010\u0012\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\"R\u0014\u0010\u0013\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006@"}, d2 = {"Lcom/google/android/libraries/wear/companion/apps/App$PaiApp;", "Lcom/google/android/libraries/wear/companion/apps/App;", DBHealthReviewPlan.TITLE, "", "packageName", "iconHttpUrl", "developerName", "starRating", "", "iarcTitle", "iarcIconUrl", "matureKr", "", "hasPurchases", "installNotes", "downloadSize", "", "isRequired", "isDefault", "category", "group", "Lcom/google/android/libraries/wear/companion/apps/App$Group;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;JZZLjava/lang/String;Lcom/google/android/libraries/wear/companion/apps/App$Group;)V", "getTitle", "()Ljava/lang/String;", "getPackageName", "getIconHttpUrl", "getDeveloperName", "getStarRating", "()F", "getIarcTitle", "getIarcIconUrl", "getMatureKr", "()Z", "getHasPurchases", "getInstallNotes", "getDownloadSize", "()J", "getCategory", "getGroup", "()Lcom/google/android/libraries/wear/companion/apps/App$Group;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.apps_apps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PaiApp extends App {

        /* renamed from: zza, reason: from toString */
        private final String title;

        /* renamed from: zzb, reason: from toString */
        private final String packageName;

        /* renamed from: zzc, reason: from toString */
        private final String iconHttpUrl;

        /* renamed from: zzd, reason: from toString */
        private final String developerName;

        /* renamed from: zze, reason: from toString */
        private final float starRating;

        /* renamed from: zzf, reason: from toString */
        private final String iarcTitle;

        /* renamed from: zzg, reason: from toString */
        private final String iarcIconUrl;

        /* renamed from: zzh, reason: from toString */
        private final boolean matureKr;

        /* renamed from: zzi, reason: from toString */
        private final boolean hasPurchases;

        /* renamed from: zzj, reason: from toString */
        private final String installNotes;

        /* renamed from: zzk, reason: from toString */
        private final long downloadSize;

        /* renamed from: zzl, reason: from toString */
        private final boolean isRequired;

        /* renamed from: zzm, reason: from toString */
        private final boolean isDefault;

        /* renamed from: zzn, reason: from toString */
        private final String category;

        /* renamed from: zzo, reason: from toString */
        private final Group group;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaiApp(String title, String packageName, String iconHttpUrl, String developerName, float f, String iarcTitle, String iarcIconUrl, boolean z, boolean z2, String installNotes, long j, boolean z3, boolean z4, String category, Group group) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(iconHttpUrl, "iconHttpUrl");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(iarcTitle, "iarcTitle");
            Intrinsics.checkNotNullParameter(iarcIconUrl, "iarcIconUrl");
            Intrinsics.checkNotNullParameter(installNotes, "installNotes");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(group, "group");
            this.title = title;
            this.packageName = packageName;
            this.iconHttpUrl = iconHttpUrl;
            this.developerName = developerName;
            this.starRating = f;
            this.iarcTitle = iarcTitle;
            this.iarcIconUrl = iarcIconUrl;
            this.matureKr = z;
            this.hasPurchases = z2;
            this.installNotes = installNotes;
            this.downloadSize = j;
            this.isRequired = z3;
            this.isDefault = z4;
            this.category = category;
            this.group = group;
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component10, reason: from getter */
        public final String getInstallNotes() {
            return this.installNotes;
        }

        /* renamed from: component11, reason: from getter */
        public final long getDownloadSize() {
            return this.downloadSize;
        }

        /* renamed from: component12, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        /* renamed from: component13, reason: from getter */
        public final boolean getIsDefault() {
            return this.isDefault;
        }

        /* renamed from: component14, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: component15, reason: from getter */
        public final Group getGroup() {
            return this.group;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIconHttpUrl() {
            return this.iconHttpUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final String getDeveloperName() {
            return this.developerName;
        }

        /* renamed from: component5, reason: from getter */
        public final float getStarRating() {
            return this.starRating;
        }

        /* renamed from: component6, reason: from getter */
        public final String getIarcTitle() {
            return this.iarcTitle;
        }

        /* renamed from: component7, reason: from getter */
        public final String getIarcIconUrl() {
            return this.iarcIconUrl;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getMatureKr() {
            return this.matureKr;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getHasPurchases() {
            return this.hasPurchases;
        }

        public final PaiApp copy(String title, String packageName, String iconHttpUrl, String developerName, float starRating, String iarcTitle, String iarcIconUrl, boolean matureKr, boolean hasPurchases, String installNotes, long downloadSize, boolean isRequired, boolean isDefault, String category, Group group) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(iconHttpUrl, "iconHttpUrl");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(iarcTitle, "iarcTitle");
            Intrinsics.checkNotNullParameter(iarcIconUrl, "iarcIconUrl");
            Intrinsics.checkNotNullParameter(installNotes, "installNotes");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(group, "group");
            return new PaiApp(title, packageName, iconHttpUrl, developerName, starRating, iarcTitle, iarcIconUrl, matureKr, hasPurchases, installNotes, downloadSize, isRequired, isDefault, category, group);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaiApp)) {
                return false;
            }
            PaiApp paiApp = (PaiApp) other;
            return Intrinsics.areEqual(this.title, paiApp.title) && Intrinsics.areEqual(this.packageName, paiApp.packageName) && Intrinsics.areEqual(this.iconHttpUrl, paiApp.iconHttpUrl) && Intrinsics.areEqual(this.developerName, paiApp.developerName) && Float.compare(this.starRating, paiApp.starRating) == 0 && Intrinsics.areEqual(this.iarcTitle, paiApp.iarcTitle) && Intrinsics.areEqual(this.iarcIconUrl, paiApp.iarcIconUrl) && this.matureKr == paiApp.matureKr && this.hasPurchases == paiApp.hasPurchases && Intrinsics.areEqual(this.installNotes, paiApp.installNotes) && this.downloadSize == paiApp.downloadSize && this.isRequired == paiApp.isRequired && this.isDefault == paiApp.isDefault && Intrinsics.areEqual(this.category, paiApp.category) && this.group == paiApp.group;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getCategory() {
            return this.category;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getDeveloperName() {
            return this.developerName;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public long getDownloadSize() {
            return this.downloadSize;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public Group getGroup() {
            return this.group;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean getHasPurchases() {
            return this.hasPurchases;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIarcIconUrl() {
            return this.iarcIconUrl;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIarcTitle() {
            return this.iarcTitle;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIconHttpUrl() {
            return this.iconHttpUrl;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getInstallNotes() {
            return this.installNotes;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean getMatureKr() {
            return this.matureKr;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public float getStarRating() {
            return this.starRating;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((this.title.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.iconHttpUrl.hashCode()) * 31) + this.developerName.hashCode()) * 31) + Float.hashCode(this.starRating)) * 31) + this.iarcTitle.hashCode()) * 31) + this.iarcIconUrl.hashCode()) * 31) + Boolean.hashCode(this.matureKr)) * 31) + Boolean.hashCode(this.hasPurchases)) * 31) + this.installNotes.hashCode()) * 31) + Long.hashCode(this.downloadSize)) * 31) + Boolean.hashCode(this.isRequired)) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.category.hashCode()) * 31) + this.group.hashCode();
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean isDefault() {
            return this.isDefault;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean isRequired() {
            return this.isRequired;
        }

        public String toString() {
            String str = this.title;
            int length = String.valueOf(str).length();
            String str2 = this.packageName;
            int length2 = String.valueOf(str2).length();
            String str3 = this.iconHttpUrl;
            int length3 = String.valueOf(str3).length();
            String str4 = this.developerName;
            int length4 = String.valueOf(str4).length();
            float f = this.starRating;
            int length5 = String.valueOf(f).length();
            String str5 = this.iarcTitle;
            int length6 = String.valueOf(str5).length();
            String str6 = this.iarcIconUrl;
            int length7 = String.valueOf(str6).length();
            boolean z = this.matureKr;
            int length8 = String.valueOf(z).length();
            boolean z2 = this.hasPurchases;
            int length9 = String.valueOf(z2).length();
            String str7 = this.installNotes;
            int length10 = String.valueOf(str7).length();
            long j = this.downloadSize;
            int length11 = String.valueOf(j).length();
            boolean z3 = this.isRequired;
            int length12 = String.valueOf(z3).length();
            boolean z4 = this.isDefault;
            int length13 = String.valueOf(z4).length();
            String str8 = this.category;
            int length14 = String.valueOf(str8).length();
            Group group = this.group;
            StringBuilder sb = new StringBuilder(length + 27 + length2 + 14 + length3 + 16 + length4 + 13 + length5 + 12 + length6 + 14 + length7 + 11 + length8 + 15 + length9 + 15 + length10 + 15 + length11 + 13 + length12 + 12 + length13 + 11 + length14 + 8 + String.valueOf(group).length() + 1);
            sb.append("PaiApp(title=");
            sb.append(str);
            sb.append(", packageName=");
            sb.append(str2);
            sb.append(", iconHttpUrl=");
            sb.append(str3);
            sb.append(", developerName=");
            sb.append(str4);
            sb.append(", starRating=");
            sb.append(f);
            sb.append(", iarcTitle=");
            sb.append(str5);
            sb.append(", iarcIconUrl=");
            sb.append(str6);
            sb.append(", matureKr=");
            sb.append(z);
            sb.append(", hasPurchases=");
            sb.append(z2);
            sb.append(", installNotes=");
            sb.append(str7);
            sb.append(", downloadSize=");
            sb.append(j);
            sb.append(", isRequired=");
            sb.append(z3);
            sb.append(", isDefault=");
            sb.append(z4);
            sb.append(", category=");
            sb.append(str8);
            sb.append(", group=");
            sb.append(group);
            sb.append(")");
            return sb.toString();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0015HÆ\u0003J\u009f\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010:\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\r\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010\u0011\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\"R\u0014\u0010\u0012\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\"R\u0014\u0010\u0013\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006@"}, d2 = {"Lcom/google/android/libraries/wear/companion/apps/App$RecommendedApp;", "Lcom/google/android/libraries/wear/companion/apps/App;", DBHealthReviewPlan.TITLE, "", "packageName", "iconHttpUrl", "developerName", "starRating", "", "iarcTitle", "iarcIconUrl", "matureKr", "", "hasPurchases", "installNotes", "downloadSize", "", "isRequired", "isDefault", "category", "group", "Lcom/google/android/libraries/wear/companion/apps/App$Group;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;JZZLjava/lang/String;Lcom/google/android/libraries/wear/companion/apps/App$Group;)V", "getTitle", "()Ljava/lang/String;", "getPackageName", "getIconHttpUrl", "getDeveloperName", "getStarRating", "()F", "getIarcTitle", "getIarcIconUrl", "getMatureKr", "()Z", "getHasPurchases", "getInstallNotes", "getDownloadSize", "()J", "getCategory", "getGroup", "()Lcom/google/android/libraries/wear/companion/apps/App$Group;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.apps_apps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecommendedApp extends App {

        /* renamed from: zza, reason: from toString */
        private final String title;

        /* renamed from: zzb, reason: from toString */
        private final String packageName;

        /* renamed from: zzc, reason: from toString */
        private final String iconHttpUrl;

        /* renamed from: zzd, reason: from toString */
        private final String developerName;

        /* renamed from: zze, reason: from toString */
        private final float starRating;

        /* renamed from: zzf, reason: from toString */
        private final String iarcTitle;

        /* renamed from: zzg, reason: from toString */
        private final String iarcIconUrl;

        /* renamed from: zzh, reason: from toString */
        private final boolean matureKr;

        /* renamed from: zzi, reason: from toString */
        private final boolean hasPurchases;

        /* renamed from: zzj, reason: from toString */
        private final String installNotes;

        /* renamed from: zzk, reason: from toString */
        private final long downloadSize;

        /* renamed from: zzl, reason: from toString */
        private final boolean isRequired;

        /* renamed from: zzm, reason: from toString */
        private final boolean isDefault;

        /* renamed from: zzn, reason: from toString */
        private final String category;

        /* renamed from: zzo, reason: from toString */
        private final Group group;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendedApp(String title, String packageName, String iconHttpUrl, String developerName, float f, String iarcTitle, String iarcIconUrl, boolean z, boolean z2, String installNotes, long j, boolean z3, boolean z4, String category, Group group) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(iconHttpUrl, "iconHttpUrl");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(iarcTitle, "iarcTitle");
            Intrinsics.checkNotNullParameter(iarcIconUrl, "iarcIconUrl");
            Intrinsics.checkNotNullParameter(installNotes, "installNotes");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(group, "group");
            this.title = title;
            this.packageName = packageName;
            this.iconHttpUrl = iconHttpUrl;
            this.developerName = developerName;
            this.starRating = f;
            this.iarcTitle = iarcTitle;
            this.iarcIconUrl = iarcIconUrl;
            this.matureKr = z;
            this.hasPurchases = z2;
            this.installNotes = installNotes;
            this.downloadSize = j;
            this.isRequired = z3;
            this.isDefault = z4;
            this.category = category;
            this.group = group;
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component10, reason: from getter */
        public final String getInstallNotes() {
            return this.installNotes;
        }

        /* renamed from: component11, reason: from getter */
        public final long getDownloadSize() {
            return this.downloadSize;
        }

        /* renamed from: component12, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        /* renamed from: component13, reason: from getter */
        public final boolean getIsDefault() {
            return this.isDefault;
        }

        /* renamed from: component14, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* renamed from: component15, reason: from getter */
        public final Group getGroup() {
            return this.group;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIconHttpUrl() {
            return this.iconHttpUrl;
        }

        /* renamed from: component4, reason: from getter */
        public final String getDeveloperName() {
            return this.developerName;
        }

        /* renamed from: component5, reason: from getter */
        public final float getStarRating() {
            return this.starRating;
        }

        /* renamed from: component6, reason: from getter */
        public final String getIarcTitle() {
            return this.iarcTitle;
        }

        /* renamed from: component7, reason: from getter */
        public final String getIarcIconUrl() {
            return this.iarcIconUrl;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getMatureKr() {
            return this.matureKr;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getHasPurchases() {
            return this.hasPurchases;
        }

        public final RecommendedApp copy(String title, String packageName, String iconHttpUrl, String developerName, float starRating, String iarcTitle, String iarcIconUrl, boolean matureKr, boolean hasPurchases, String installNotes, long downloadSize, boolean isRequired, boolean isDefault, String category, Group group) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(iconHttpUrl, "iconHttpUrl");
            Intrinsics.checkNotNullParameter(developerName, "developerName");
            Intrinsics.checkNotNullParameter(iarcTitle, "iarcTitle");
            Intrinsics.checkNotNullParameter(iarcIconUrl, "iarcIconUrl");
            Intrinsics.checkNotNullParameter(installNotes, "installNotes");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(group, "group");
            return new RecommendedApp(title, packageName, iconHttpUrl, developerName, starRating, iarcTitle, iarcIconUrl, matureKr, hasPurchases, installNotes, downloadSize, isRequired, isDefault, category, group);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendedApp)) {
                return false;
            }
            RecommendedApp recommendedApp = (RecommendedApp) other;
            return Intrinsics.areEqual(this.title, recommendedApp.title) && Intrinsics.areEqual(this.packageName, recommendedApp.packageName) && Intrinsics.areEqual(this.iconHttpUrl, recommendedApp.iconHttpUrl) && Intrinsics.areEqual(this.developerName, recommendedApp.developerName) && Float.compare(this.starRating, recommendedApp.starRating) == 0 && Intrinsics.areEqual(this.iarcTitle, recommendedApp.iarcTitle) && Intrinsics.areEqual(this.iarcIconUrl, recommendedApp.iarcIconUrl) && this.matureKr == recommendedApp.matureKr && this.hasPurchases == recommendedApp.hasPurchases && Intrinsics.areEqual(this.installNotes, recommendedApp.installNotes) && this.downloadSize == recommendedApp.downloadSize && this.isRequired == recommendedApp.isRequired && this.isDefault == recommendedApp.isDefault && Intrinsics.areEqual(this.category, recommendedApp.category) && this.group == recommendedApp.group;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getCategory() {
            return this.category;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getDeveloperName() {
            return this.developerName;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public long getDownloadSize() {
            return this.downloadSize;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public Group getGroup() {
            return this.group;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean getHasPurchases() {
            return this.hasPurchases;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIarcIconUrl() {
            return this.iarcIconUrl;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIarcTitle() {
            return this.iarcTitle;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getIconHttpUrl() {
            return this.iconHttpUrl;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getInstallNotes() {
            return this.installNotes;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean getMatureKr() {
            return this.matureKr;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getPackageName() {
            return this.packageName;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public float getStarRating() {
            return this.starRating;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((this.title.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.iconHttpUrl.hashCode()) * 31) + this.developerName.hashCode()) * 31) + Float.hashCode(this.starRating)) * 31) + this.iarcTitle.hashCode()) * 31) + this.iarcIconUrl.hashCode()) * 31) + Boolean.hashCode(this.matureKr)) * 31) + Boolean.hashCode(this.hasPurchases)) * 31) + this.installNotes.hashCode()) * 31) + Long.hashCode(this.downloadSize)) * 31) + Boolean.hashCode(this.isRequired)) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.category.hashCode()) * 31) + this.group.hashCode();
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean isDefault() {
            return this.isDefault;
        }

        @Override // com.google.android.libraries.wear.companion.apps.App
        public boolean isRequired() {
            return this.isRequired;
        }

        public String toString() {
            String str = this.title;
            int length = String.valueOf(str).length();
            String str2 = this.packageName;
            int length2 = String.valueOf(str2).length();
            String str3 = this.iconHttpUrl;
            int length3 = String.valueOf(str3).length();
            String str4 = this.developerName;
            int length4 = String.valueOf(str4).length();
            float f = this.starRating;
            int length5 = String.valueOf(f).length();
            String str5 = this.iarcTitle;
            int length6 = String.valueOf(str5).length();
            String str6 = this.iarcIconUrl;
            int length7 = String.valueOf(str6).length();
            boolean z = this.matureKr;
            int length8 = String.valueOf(z).length();
            boolean z2 = this.hasPurchases;
            int length9 = String.valueOf(z2).length();
            String str7 = this.installNotes;
            int length10 = String.valueOf(str7).length();
            long j = this.downloadSize;
            int length11 = String.valueOf(j).length();
            boolean z3 = this.isRequired;
            int length12 = String.valueOf(z3).length();
            boolean z4 = this.isDefault;
            int length13 = String.valueOf(z4).length();
            String str8 = this.category;
            int length14 = String.valueOf(str8).length();
            Group group = this.group;
            StringBuilder sb = new StringBuilder(length + 35 + length2 + 14 + length3 + 16 + length4 + 13 + length5 + 12 + length6 + 14 + length7 + 11 + length8 + 15 + length9 + 15 + length10 + 15 + length11 + 13 + length12 + 12 + length13 + 11 + length14 + 8 + String.valueOf(group).length() + 1);
            sb.append("RecommendedApp(title=");
            sb.append(str);
            sb.append(", packageName=");
            sb.append(str2);
            sb.append(", iconHttpUrl=");
            sb.append(str3);
            sb.append(", developerName=");
            sb.append(str4);
            sb.append(", starRating=");
            sb.append(f);
            sb.append(", iarcTitle=");
            sb.append(str5);
            sb.append(", iarcIconUrl=");
            sb.append(str6);
            sb.append(", matureKr=");
            sb.append(z);
            sb.append(", hasPurchases=");
            sb.append(z2);
            sb.append(", installNotes=");
            sb.append(str7);
            sb.append(", downloadSize=");
            sb.append(j);
            sb.append(", isRequired=");
            sb.append(z3);
            sb.append(", isDefault=");
            sb.append(z4);
            sb.append(", category=");
            sb.append(str8);
            sb.append(", group=");
            sb.append(group);
            sb.append(")");
            return sb.toString();
        }
    }

    private App() {
        throw null;
    }

    public abstract String getCategory();

    public abstract String getDeveloperName();

    public abstract long getDownloadSize();

    public abstract Group getGroup();

    public abstract boolean getHasPurchases();

    public abstract String getIarcIconUrl();

    public abstract String getIarcTitle();

    public abstract String getIconHttpUrl();

    public abstract String getInstallNotes();

    public abstract boolean getMatureKr();

    public abstract String getPackageName();

    public abstract float getStarRating();

    public abstract String getTitle();

    public abstract boolean isDefault();

    public abstract boolean isRequired();

    public /* synthetic */ App(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
