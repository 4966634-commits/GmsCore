package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import com.google.android.gms.wearable.Asset;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.MessageImage;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedChannel;
import com.google.android.libraries.wear.companion.notification.parser.ParsedContentIntent;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.android.libraries.wear.companion.notification.parser.Point;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.Segment;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbl implements ParsedNotification {
    public static final zzfbk zza = new zzfbk(null);
    private final zzfbi zzA;
    private final List zzB;
    private final List zzC;
    private final boolean zzD;
    private final boolean zzE;
    private final String zzF;
    private final long zzG;
    private final boolean zzH;
    private final int zzI;
    private final ParsedChannel zzJ;
    private final String zzK;
    private final boolean zzL;
    private final boolean zzM;
    private final CharSequence zzN;
    private final boolean zzO;
    private final boolean zzP;
    private zzaco zzQ;
    private final int zzb;
    private final String zzc;
    private final String zzd;
    private final boolean zze;
    private final String zzf;
    private final CharSequence zzg;
    private final long zzh;
    private final long zzi;
    private final String zzj;
    private final String zzk;
    private final int zzl;
    private final int zzm;
    private final String zzn;
    private final boolean zzo;
    private final Bitmap zzp;
    private final Bitmap zzq;
    private final boolean zzr;
    private final Bitmap zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;
    private final Integer zzw;
    private final String zzx;
    private final CharSequence zzy;
    private final NotificationStyle zzz;

    public zzfbl(int i, String key, String groupKey, boolean z, String str, CharSequence charSequence, long j, long j2, String packageName, String str2, int i2, int i3, String str3, boolean z2, Bitmap bitmap, Bitmap bitmap2, boolean z3, Bitmap bitmap3, @ColorInt int i4, boolean z4, boolean z5, Integer num, String str4, CharSequence charSequence2, NotificationStyle style, zzfbi zzfbiVar, List actions, List wearableActions, boolean z6, boolean z7, String str5, long j3, boolean z8, int i5, ParsedChannel parsedChannel, String str6, boolean z9, boolean z10, CharSequence charSequence3, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(wearableActions, "wearableActions");
        this.zzb = i;
        this.zzc = key;
        this.zzd = groupKey;
        this.zze = z;
        this.zzf = str;
        this.zzg = charSequence;
        this.zzh = j;
        this.zzi = j2;
        this.zzj = packageName;
        this.zzk = str2;
        this.zzl = i2;
        this.zzm = i3;
        this.zzn = str3;
        this.zzo = z2;
        this.zzp = bitmap;
        this.zzq = bitmap2;
        this.zzr = z3;
        this.zzs = bitmap3;
        this.zzt = i4;
        this.zzu = z4;
        this.zzv = z5;
        this.zzw = num;
        this.zzx = str4;
        this.zzy = charSequence2;
        this.zzz = style;
        this.zzA = zzfbiVar;
        this.zzB = actions;
        this.zzC = wearableActions;
        this.zzD = z6;
        this.zzE = false;
        this.zzF = str5;
        this.zzG = j3;
        this.zzH = z8;
        this.zzI = i5;
        this.zzJ = parsedChannel;
        this.zzK = str6;
        this.zzL = z9;
        this.zzM = z10;
        this.zzN = charSequence3;
        this.zzO = z11;
        this.zzP = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfbl)) {
            return false;
        }
        zzfbl zzfblVar = (zzfbl) obj;
        return this.zzb == zzfblVar.zzb && Intrinsics.areEqual(this.zzc, zzfblVar.zzc) && Intrinsics.areEqual(this.zzd, zzfblVar.zzd) && this.zze == zzfblVar.zze && Intrinsics.areEqual(this.zzf, zzfblVar.zzf) && Intrinsics.areEqual(this.zzg, zzfblVar.zzg) && this.zzh == zzfblVar.zzh && this.zzi == zzfblVar.zzi && Intrinsics.areEqual(this.zzj, zzfblVar.zzj) && Intrinsics.areEqual(this.zzk, zzfblVar.zzk) && this.zzl == zzfblVar.zzl && this.zzm == zzfblVar.zzm && Intrinsics.areEqual(this.zzn, zzfblVar.zzn) && this.zzo == zzfblVar.zzo && Intrinsics.areEqual(this.zzp, zzfblVar.zzp) && Intrinsics.areEqual(this.zzq, zzfblVar.zzq) && this.zzr == zzfblVar.zzr && Intrinsics.areEqual(this.zzs, zzfblVar.zzs) && this.zzt == zzfblVar.zzt && this.zzu == zzfblVar.zzu && this.zzv == zzfblVar.zzv && Intrinsics.areEqual(this.zzw, zzfblVar.zzw) && Intrinsics.areEqual(this.zzx, zzfblVar.zzx) && Intrinsics.areEqual(this.zzy, zzfblVar.zzy) && Intrinsics.areEqual(this.zzz, zzfblVar.zzz) && Intrinsics.areEqual(this.zzA, zzfblVar.zzA) && Intrinsics.areEqual(this.zzB, zzfblVar.zzB) && Intrinsics.areEqual(this.zzC, zzfblVar.zzC) && this.zzD == zzfblVar.zzD && Intrinsics.areEqual(this.zzF, zzfblVar.zzF) && this.zzG == zzfblVar.zzG && this.zzH == zzfblVar.zzH && this.zzI == zzfblVar.zzI && Intrinsics.areEqual(this.zzJ, zzfblVar.zzJ) && Intrinsics.areEqual(this.zzK, zzfblVar.zzK) && this.zzL == zzfblVar.zzL && this.zzM == zzfblVar.zzM && Intrinsics.areEqual(this.zzN, zzfblVar.zzN) && this.zzO == zzfblVar.zzO && this.zzP == zzfblVar.zzP;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final List<zzfbj> getActions() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final Bitmap getAppIconBitmap() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getAppName() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getBridgeTag() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getCategory() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final ParsedChannel getChannel() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final int getColor() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final /* synthetic */ ParsedContentIntent getContentIntent() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final int getDefaults() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final int getFlags() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getGroup() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final Integer getGroupAlertBehavior() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getGroupKey() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final int getId() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getKey() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final Bitmap getLargeIconBitmap() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getPackageName() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final long getPostTimeMillis() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final long getRevision() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean getShouldOnlyAlertOnce() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean getShowWhen() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final Bitmap getSmallIconBitmap() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final NotificationStyle getStyle() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final CharSequence getSubText() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final String getTag() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final CharSequence getTitle() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final int getUserId() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean getWasSuspended() {
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final List<zzfbj> getWearableActions() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final long getWhenTimeMillis() {
        return this.zzh;
    }

    public final int hashCode() {
        int iHashCode = (((((Integer.hashCode(this.zzb) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + Boolean.hashCode(this.zze);
        String str = this.zzf;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.zzg;
        int iHashCode3 = (((((((iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Long.hashCode(this.zzh)) * 31) + Long.hashCode(this.zzi)) * 31) + this.zzj.hashCode()) * 31;
        String str2 = this.zzk;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.zzl)) * 31) + Integer.hashCode(this.zzm)) * 31;
        String str3 = this.zzn;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.zzo)) * 31;
        Bitmap bitmap = this.zzp;
        int iHashCode6 = (iHashCode5 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.zzq;
        int iHashCode7 = (((iHashCode6 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31) + Boolean.hashCode(this.zzr)) * 31;
        Bitmap bitmap3 = this.zzs;
        int iHashCode8 = (((((((((iHashCode7 + (bitmap3 == null ? 0 : bitmap3.hashCode())) * 31) + Integer.hashCode(this.zzt)) * 31) + Boolean.hashCode(this.zzu)) * 31) + Boolean.hashCode(this.zzv)) * 31) + this.zzw.hashCode()) * 31;
        String str4 = this.zzx;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CharSequence charSequence2 = this.zzy;
        int iHashCode10 = (((iHashCode9 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + this.zzz.hashCode()) * 31;
        zzfbi zzfbiVar = this.zzA;
        int iHashCode11 = (((((((((iHashCode10 + (zzfbiVar == null ? 0 : zzfbiVar.hashCode())) * 31) + this.zzB.hashCode()) * 31) + this.zzC.hashCode()) * 31) + Boolean.hashCode(this.zzD)) * 31) + Boolean.hashCode(false)) * 31;
        String str5 = this.zzF;
        int iHashCode12 = (((((((iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31) + Long.hashCode(this.zzG)) * 31) + Boolean.hashCode(this.zzH)) * 31) + Integer.hashCode(this.zzI)) * 31;
        ParsedChannel parsedChannel = this.zzJ;
        int iHashCode13 = (iHashCode12 + (parsedChannel == null ? 0 : parsedChannel.hashCode())) * 31;
        String str6 = this.zzK;
        int iHashCode14 = (((((iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.zzL)) * 31) + Boolean.hashCode(this.zzM)) * 31;
        CharSequence charSequence3 = this.zzN;
        return ((((iHashCode14 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31) + Boolean.hashCode(this.zzO)) * 31) + Boolean.hashCode(this.zzP);
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean isEmergency() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean isGroupSummary() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean isInterruptible() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean isSmallIconVectorDrawable() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.ParsedNotification
    public final boolean isWorkProfile() {
        return this.zzo;
    }

    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        String str = this.zzc;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzd;
        int length3 = String.valueOf(str2).length();
        boolean z = this.zze;
        int length4 = String.valueOf(z).length();
        String str3 = this.zzf;
        int length5 = String.valueOf(str3).length();
        CharSequence charSequence = this.zzg;
        int length6 = String.valueOf(charSequence).length();
        long j = this.zzh;
        int length7 = String.valueOf(j).length();
        long j2 = this.zzi;
        int length8 = String.valueOf(j2).length();
        String str4 = this.zzj;
        int length9 = String.valueOf(str4).length();
        String str5 = this.zzk;
        int length10 = String.valueOf(str5).length();
        int i2 = this.zzl;
        int length11 = String.valueOf(i2).length();
        int i3 = this.zzm;
        int length12 = String.valueOf(i3).length();
        String str6 = this.zzn;
        int length13 = String.valueOf(str6).length();
        boolean z2 = this.zzo;
        int length14 = String.valueOf(z2).length();
        Bitmap bitmap = this.zzp;
        int length15 = String.valueOf(bitmap).length();
        int i4 = length + 32 + length2 + 11 + length3 + 17 + length4 + 6 + length5 + 8 + length6 + 17 + length7 + 17 + length8 + 14 + length9 + 10 + length10 + 8 + length11 + 9 + length12 + 8 + length13 + 16 + length14;
        zzfbi zzfbiVar = this.zzA;
        NotificationStyle notificationStyle = this.zzz;
        CharSequence charSequence2 = this.zzy;
        String str7 = this.zzx;
        Integer num = this.zzw;
        boolean z3 = this.zzv;
        boolean z4 = this.zzu;
        int i5 = this.zzt;
        Bitmap bitmap2 = this.zzs;
        boolean z5 = this.zzr;
        Bitmap bitmap3 = this.zzq;
        String str8 = this.zzK;
        int length16 = i4 + 16 + length15 + 18 + String.valueOf(bitmap3).length();
        int length17 = length16 + 28 + String.valueOf(z5).length() + 18 + String.valueOf(bitmap2).length() + 8 + String.valueOf(i5).length() + 18 + String.valueOf(z4).length() + 22 + String.valueOf(z3).length() + 21 + num.toString().length() + 12 + String.valueOf(str7).length() + 10 + String.valueOf(charSequence2).length() + 8 + String.valueOf(notificationStyle).length() + 16;
        int length18 = String.valueOf(zzfbiVar).length();
        boolean z6 = this.zzO;
        CharSequence charSequence3 = this.zzN;
        boolean z7 = this.zzM;
        boolean z8 = this.zzL;
        ParsedChannel parsedChannel = this.zzJ;
        int i6 = this.zzI;
        boolean z9 = this.zzH;
        long j3 = this.zzG;
        String str9 = this.zzF;
        boolean z10 = this.zzD;
        List list = this.zzC;
        List list2 = this.zzB;
        int length19 = length17 + length18 + 10 + list2.toString().length() + 18 + list.toString().length() + 14 + String.valueOf(z10).length() + 31 + String.valueOf(str9).length() + 11 + String.valueOf(j3).length() + 11 + String.valueOf(z9).length() + 11 + String.valueOf(i6).length() + 10 + String.valueOf(parsedChannel).length() + 12 + String.valueOf(str8).length() + 18 + String.valueOf(z8).length() + 23 + String.valueOf(z7).length();
        String strValueOf = String.valueOf(charSequence3);
        boolean z11 = this.zzP;
        StringBuilder sb = new StringBuilder(length19 + 20 + strValueOf.length() + 20 + String.valueOf(z6).length() + 31 + String.valueOf(z11).length() + 1);
        sb.append("ParsedNotificationImpl(id=");
        sb.append(i);
        sb.append(", key=");
        sb.append(str);
        sb.append(", groupKey=");
        sb.append(str2);
        sb.append(", isGroupSummary=");
        sb.append(z);
        sb.append(", tag=");
        sb.append(str3);
        sb.append(", title=");
        sb.append((Object) charSequence);
        sb.append(", whenTimeMillis=");
        sb.append(j);
        sb.append(", postTimeMillis=");
        sb.append(j2);
        sb.append(", packageName=");
        sb.append(str4);
        sb.append(", appName=");
        sb.append(str5);
        sb.append(", flags=");
        sb.append(i2);
        sb.append(", userId=");
        sb.append(i3);
        sb.append(", group=");
        sb.append(str6);
        sb.append(", isWorkProfile=");
        sb.append(z2);
        sb.append(", appIconBitmap=");
        sb.append(bitmap);
        sb.append(", smallIconBitmap=");
        sb.append(bitmap3);
        sb.append(", isSmallIconVectorDrawable=");
        sb.append(z5);
        sb.append(", largeIconBitmap=");
        sb.append(bitmap2);
        sb.append(", color=");
        sb.append(i5);
        sb.append(", isInterruptible=");
        sb.append(z4);
        sb.append(", shouldOnlyAlertOnce=");
        sb.append(z3);
        sb.append(", groupAlertBehavior=");
        sb.append(num);
        sb.append(", bridgeTag=");
        sb.append(str7);
        sb.append(", subText=");
        sb.append((Object) charSequence2);
        sb.append(", style=");
        sb.append(notificationStyle);
        sb.append(", contentIntent=");
        sb.append(zzfbiVar);
        sb.append(", actions=");
        sb.append(list2);
        sb.append(", wearableActions=");
        sb.append(list);
        sb.append(", isEmergency=");
        sb.append(z10);
        sb.append(", wasSuspended=false, category=");
        sb.append(str9);
        sb.append(", revision=");
        sb.append(j3);
        sb.append(", showWhen=");
        sb.append(z9);
        sb.append(", defaults=");
        sb.append(i6);
        sb.append(", channel=");
        sb.append(parsedChannel);
        sb.append(", styleName=");
        sb.append(str8);
        sb.append(", showChronometer=");
        sb.append(z8);
        sb.append(", chronometerCountDown=");
        sb.append(z7);
        sb.append(", shortCriticalText=");
        sb.append((Object) charSequence3);
        sb.append(", isPromotedOngoing=");
        sb.append(z6);
        sb.append(", hasPromotableCharacteristics=");
        sb.append(z11);
        sb.append(")");
        return sb.toString();
    }

    public final zzfbi zza() {
        return this.zzA;
    }

    public final boolean zzb() {
        return this.zzL;
    }

    public final boolean zzc() {
        return this.zzM;
    }

    public final CharSequence zzd() {
        return this.zzN;
    }

    public final boolean zze() {
        return this.zzO;
    }

    public final boolean zzf() {
        return this.zzP;
    }

    public final zzfbd zzg(zzete notificationImageProcessor) {
        Asset assetZza;
        Asset assetZza2;
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        zzaco zzacoVar = this.zzQ;
        if (zzacoVar != null) {
            int i = this.zzb;
            String str = this.zzf;
            String str2 = this.zzj;
            String str3 = this.zzc;
            Intrinsics.checkNotNull(zzacoVar);
            return new zzfbd(i, str, str2, str3, zzacoVar);
        }
        long j = this.zzh;
        zzacn builder = zzaco.zza();
        builder.zzg(j);
        builder.zzH(this.zzi);
        builder.zzh(true);
        builder.zzi(this.zzk);
        builder.zzj(this.zzd);
        builder.zzk(this.zze);
        builder.zzt(this.zzt);
        zzfbi zzfbiVar = this.zzA;
        int i2 = 0;
        builder.zzv(zzfbiVar != null);
        builder.zzx(this.zzl);
        builder.zzy(this.zzm);
        builder.zzz(this.zzn);
        builder.zzA(this.zzv);
        builder.zzI(this.zzo);
        builder.zzN(this.zzD);
        builder.zzs(this.zzr);
        builder.zzJ(this.zzG);
        String str4 = this.zzK;
        if (str4 != null) {
            builder.zzP(str4);
        }
        CharSequence charSequence = this.zzg;
        if (charSequence != null) {
            zzetc zzetcVarZzb = zzetd.zza.zzb(charSequence);
            builder.zzc(zzetcVarZzb.zza());
            String strZzb = zzetcVarZzb.zzb();
            if (strZzb != null) {
                builder.zzd(strZzb);
            }
        }
        CharSequence charSequence2 = this.zzy;
        if (charSequence2 != null) {
            zzetc zzetcVarZzb2 = zzetd.zza.zzb(charSequence2);
            builder.zzL(zzetcVarZzb2.zza());
            String strZzb2 = zzetcVarZzb2.zzb();
            if (strZzb2 != null) {
                builder.zzM(strZzb2);
            }
        }
        if (this.zzu) {
            builder.zzn(2);
        }
        if (zzfbiVar != null) {
            builder.zzu(zzfbiVar.getId());
        }
        List list = this.zzB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzfbj) it.next()).zza());
        }
        builder.zzag(arrayList);
        List list2 = this.zzC;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((zzfbj) it2.next()).zza());
        }
        builder.zzae(arrayList2);
        Bitmap bitmap = this.zzp;
        if (bitmap != null) {
            builder.zzY(notificationImageProcessor.zza(bitmap, zzetf.zza));
        }
        Bitmap bitmap2 = this.zzq;
        if (bitmap2 != null) {
            builder.zzU(notificationImageProcessor.zza(bitmap2, zzetf.zzb));
        }
        Bitmap bitmap3 = this.zzs;
        if (bitmap3 != null) {
            builder.zzX(notificationImageProcessor.zza(bitmap3, zzetf.zzc));
        }
        builder.zzB(this.zzw.intValue());
        String str5 = this.zzx;
        if (str5 != null) {
            builder.zzE(str5);
        }
        String str6 = this.zzF;
        if (str6 != null) {
            builder.zzO(str6);
        }
        NotificationStyle notificationStyle = this.zzz;
        Intrinsics.checkNotNull(builder);
        Intrinsics.checkNotNullParameter(notificationStyle, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        if (notificationStyle instanceof StandardStyle) {
            StandardStyle style = (StandardStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.zzaj(zzacs.zzb);
            zzetc zzetcVarZzb3 = zzetd.zza.zzb(style.getBody());
            builder.zze(zzetcVarZzb3.zza());
            String strZzb3 = zzetcVarZzb3.zzb();
            if (strZzb3 != null) {
                builder.zzf(strZzb3);
            }
        } else if (notificationStyle instanceof MessagingStyle) {
            MessagingStyle style2 = (MessagingStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style2, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
            builder.zzaj(zzacs.zzj);
            CharSequence title = style2.getTitle();
            if (title != null) {
                zzetc zzetcVarZzb4 = zzetd.zza.zzb(title);
                builder.zzl(zzetcVarZzb4.zza());
                String strZzb4 = zzetcVarZzb4.zzb();
                if (strZzb4 != null) {
                    builder.zzm(strZzb4);
                }
            }
            CharSequence deviceUser = style2.getDeviceUser();
            if (deviceUser != null) {
                zzetc zzetcVarZzb5 = zzetd.zza.zzb(deviceUser);
                builder.zzC(zzetcVarZzb5.zza());
                String strZzb5 = zzetcVarZzb5.zzb();
                if (strZzb5 != null) {
                    builder.zzD(strZzb5);
                }
            }
            String deviceUserKey = style2.getDeviceUserKey();
            if (deviceUserKey != null) {
                builder.zzK(deviceUserKey);
            }
            Bitmap deviceUserAvatar = style2.getDeviceUserAvatar();
            if (deviceUserAvatar != null) {
                builder.zzZ(notificationImageProcessor.zza(deviceUserAvatar, zzetf.zzg));
            }
            builder.zzw(style2.isGroupConversation());
            for (Message message : style2.getMessages()) {
                int i3 = i2 + 1;
                zzacl zzaclVarZza = zzacm.zza();
                CharSequence senderName = message.getSenderName();
                if (senderName != null) {
                    zzetc zzetcVarZzb6 = zzetd.zza.zzb(senderName);
                    zzaclVarZza.zzd(zzetcVarZzb6.zza());
                    String strZzb6 = zzetcVarZzb6.zzb();
                    if (strZzb6 != null) {
                        zzaclVarZza.zze(strZzb6);
                    }
                }
                String senderKey = message.getSenderKey();
                if (senderKey != null) {
                    zzaclVarZza.zzi(senderKey);
                }
                CharSequence text = message.getText();
                if (text != null) {
                    zzetc zzetcVarZzb7 = zzetd.zza.zzb(text);
                    zzaclVarZza.zzb(zzetcVarZzb7.zza());
                    String strZzb7 = zzetcVarZzb7.zzb();
                    if (strZzb7 != null) {
                        zzaclVarZza.zzc(strZzb7);
                    }
                }
                zzaclVarZza.zzh(message.getTimestampMillis());
                Bitmap senderAvatar = message.getSenderAvatar();
                if (senderAvatar != null) {
                    zzaclVarZza.zzk(notificationImageProcessor.zza(senderAvatar, zzetf.zzf));
                }
                MessageImage image = message.getImage();
                if (image != null) {
                    zzaclVarZza.zzf(String.valueOf(i2));
                    zzaclVarZza.zzg(image.getZza());
                    if (image instanceof MessageImage.BytesImage) {
                        assetZza2 = Asset.createFromBytes(((MessageImage.BytesImage) image).getZza());
                    } else {
                        if (!(image instanceof MessageImage.BitmapImage)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        assetZza2 = notificationImageProcessor.zza(((MessageImage.BitmapImage) image).getZza(), zzetf.zze);
                    }
                    zzaclVarZza.zzj(assetZza2);
                }
                builder.zzaf(zzaclVarZza.zza());
                i2 = i3;
            }
        } else if (notificationStyle instanceof InboxStyle) {
            zzfaz.zza.zza((InboxStyle) notificationStyle, builder);
        } else if (notificationStyle instanceof BigTextStyle) {
            BigTextStyle style3 = (BigTextStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style3, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.zzaj(zzacs.zzd);
            CharSequence bigText = style3.getBigText();
            if (bigText != null) {
                zzetc zzetcVarZzb8 = zzetd.zza.zzb(bigText);
                builder.zzo(zzetcVarZzb8.zza());
                String strZzb8 = zzetcVarZzb8.zzb();
                if (strZzb8 != null) {
                    builder.zzp(strZzb8);
                }
            }
            CharSequence body = style3.getBody();
            if (body != null) {
                zzetc zzetcVarZzb9 = zzetd.zza.zzb(body);
                builder.zze(zzetcVarZzb9.zza());
                String strZzb9 = zzetcVarZzb9.zzb();
                if (strZzb9 != null) {
                    builder.zzf(strZzb9);
                }
            }
            CharSequence bigTitle = style3.getBigTitle();
            if (bigTitle != null) {
                zzetc zzetcVarZzb10 = zzetd.zza.zzb(bigTitle);
                builder.zzq(zzetcVarZzb10.zza());
                String strZzb10 = zzetcVarZzb10.zzb();
                if (strZzb10 != null) {
                    builder.zzr(strZzb10);
                }
            }
        } else if (notificationStyle instanceof ProgressStyle) {
            ProgressStyle style4 = (ProgressStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style4, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
            builder.zzaj(zzacs.zzk);
            CharSequence body2 = style4.getBody();
            if (body2 != null) {
                zzetc zzetcVarZzb11 = zzetd.zza.zzb(body2);
                builder.zze(zzetcVarZzb11.zza());
                String strZzb11 = zzetcVarZzb11.zzb();
                if (strZzb11 != null) {
                    builder.zzf(strZzb11);
                }
            }
            for (Segment segment : style4.getProgressSegments()) {
                zzadk zzadkVarZza = zzadl.zza();
                zzadkVarZza.zzc(segment.getLength());
                zzadkVarZza.zzb(segment.getId());
                zzadkVarZza.zzd(segment.getColor());
                builder.zzah(zzadkVarZza.zza());
            }
            for (Point point : style4.getProgressPoints()) {
                zzacy zzacyVarZza = zzacz.zza();
                zzacyVarZza.zzc(point.getPosition());
                zzacyVarZza.zzb(point.getId());
                zzacyVarZza.zzd(point.getColor());
                builder.zzai(zzacyVarZza.zza());
            }
            builder.zzQ(style4.getProgress());
            builder.zzT(style4.getProgressMax());
            builder.zzR(style4.isProgressIndeterminate());
            builder.zzS(style4.isStyledByProgress());
            Bitmap progressTrackerIconBitmap = style4.getProgressTrackerIconBitmap();
            if (progressTrackerIconBitmap != null) {
                builder.zzaa(notificationImageProcessor.zza(progressTrackerIconBitmap, zzetf.zzb));
            }
            Bitmap progressStartIconBitmap = style4.getProgressStartIconBitmap();
            if (progressStartIconBitmap != null) {
                builder.zzab(notificationImageProcessor.zza(progressStartIconBitmap, zzetf.zzb));
            }
            Bitmap progressEndIconBitmap = style4.getProgressEndIconBitmap();
            if (progressEndIconBitmap != null) {
                builder.zzac(notificationImageProcessor.zza(progressEndIconBitmap, zzetf.zzb));
            }
        } else if (notificationStyle instanceof BigPictureStyle) {
            BigPictureStyle style5 = (BigPictureStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style5, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
            builder.zzaj(zzacs.zzc);
            BigPictureImage bigPicture = style5.getBigPicture();
            if (bigPicture instanceof BigPictureImage.BytesImage) {
                assetZza = Asset.createFromBytes(((BigPictureImage.BytesImage) bigPicture).getZza());
            } else {
                if (!(bigPicture instanceof BigPictureImage.BitmapImage)) {
                    throw new NoWhenBranchMatchedException();
                }
                assetZza = notificationImageProcessor.zza(((BigPictureImage.BitmapImage) bigPicture).getZza(), zzetf.zzd);
            }
            builder.zzW(assetZza);
            CharSequence bigTitle2 = style5.getBigTitle();
            if (bigTitle2 != null) {
                zzetc zzetcVarZzb12 = zzetd.zza.zzb(bigTitle2);
                builder.zzq(zzetcVarZzb12.zza());
                String strZzb12 = zzetcVarZzb12.zzb();
                if (strZzb12 != null) {
                    builder.zzr(strZzb12);
                }
            }
            CharSequence body3 = style5.getBody();
            if (body3 != null) {
                zzetc zzetcVarZzb13 = zzetd.zza.zzb(body3);
                builder.zze(zzetcVarZzb13.zza());
                String strZzb13 = zzetcVarZzb13.zzb();
                if (strZzb13 != null) {
                    builder.zzf(strZzb13);
                }
            }
            CharSequence summary = style5.getSummary();
            if (summary != null) {
                zzetc zzetcVarZzb14 = zzetd.zza.zzb(summary);
                builder.zzF(zzetcVarZzb14.zza());
                String strZzb14 = zzetcVarZzb14.zzb();
                if (strZzb14 != null) {
                    builder.zzG(strZzb14);
                }
            }
        } else {
            if (!(notificationStyle instanceof CustomStyle)) {
                throw new NoWhenBranchMatchedException();
            }
            CustomStyle style6 = (CustomStyle) notificationStyle;
            Intrinsics.checkNotNullParameter(style6, "style");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
            builder.zzaj(zzacs.zzf);
            CharSequence title2 = style6.getTitle();
            if (title2 != null) {
                zzetc zzetcVarZzb15 = zzetd.zza.zzb(title2);
                builder.zzc(zzetcVarZzb15.zza());
                String strZzb15 = zzetcVarZzb15.zzb();
                if (strZzb15 != null) {
                    builder.zzd(strZzb15);
                }
            }
            CharSequence body4 = style6.getBody();
            if (body4 != null) {
                zzetc zzetcVarZzb16 = zzetd.zza.zzb(body4);
                builder.zze(zzetcVarZzb16.zza());
                String strZzb16 = zzetcVarZzb16.zzb();
                if (strZzb16 != null) {
                    builder.zzf(strZzb16);
                }
            }
            BigPictureImage image2 = style6.getImage();
            builder.zzW(image2 instanceof BigPictureImage.BytesImage ? Asset.createFromBytes(((BigPictureImage.BytesImage) image2).getZza()) : image2 instanceof BigPictureImage.BitmapImage ? notificationImageProcessor.zza(((BigPictureImage.BitmapImage) image2).getZza(), zzetf.zzh) : null);
        }
        this.zzQ = builder.zza();
        int i4 = this.zzb;
        String str7 = this.zzf;
        String str8 = this.zzj;
        String str9 = this.zzc;
        zzaco zzacoVar2 = this.zzQ;
        Intrinsics.checkNotNull(zzacoVar2);
        return new zzfbd(i4, str7, str8, str9, zzacoVar2);
    }
}
