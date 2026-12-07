package com.google.android.libraries.wear.companion.accounts;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "", NotificationCompat.CATEGORY_EMAIL, "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getType", "toString", "obfuscatedEmail", "getObfuscatedEmail", "obfuscatedEmail$delegate", "Lkotlin/Lazy;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GoogleAccount {
    private final String zza;
    private final String zzb;
    private final Lazy zzc;

    public GoogleAccount(String email, String type) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = email;
        this.zzb = type;
        this.zzc = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.google.android.libraries.wear.companion.accounts.zzb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return GoogleAccount.zza(this.zza);
            }
        });
    }

    public static /* synthetic */ GoogleAccount copy$default(GoogleAccount googleAccount, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = googleAccount.zza;
        }
        if ((i & 2) != 0) {
            str2 = googleAccount.zzb;
        }
        return googleAccount.copy(str, str2);
    }

    public static /* synthetic */ String zza(GoogleAccount googleAccount) {
        StringBuilder sb = new StringBuilder(googleAccount.zza);
        int i = 2;
        while (i < sb.length() - 1) {
            int i2 = i + 1;
            if (sb.charAt(i2) == '@') {
                break;
            }
            sb.setCharAt(i, '*');
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: component1, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    /* renamed from: component2, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    public final GoogleAccount copy(String email, String type) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(type, "type");
        return new GoogleAccount(email, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleAccount)) {
            return false;
        }
        GoogleAccount googleAccount = (GoogleAccount) other;
        return Intrinsics.areEqual(this.zza, googleAccount.zza) && Intrinsics.areEqual(this.zzb, googleAccount.zzb);
    }

    public final String getEmail() {
        return this.zza;
    }

    public final String getType() {
        return this.zzb;
    }

    public int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public String toString() {
        String str = (String) this.zzc.getValue();
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 28 + String.valueOf(str2).length() + 1);
        sb.append("GoogleAccount(email=");
        sb.append(str);
        sb.append(", type: ");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
