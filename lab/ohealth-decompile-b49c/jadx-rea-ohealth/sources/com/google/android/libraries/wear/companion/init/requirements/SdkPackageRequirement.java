package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfyl;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@PublicApi
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB<\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012#\b\u0002\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement;", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirement;", "packageName", "", "minVersion", "", "isPackageRequired", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "", "<init>", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;)V", "getPackageName", "()Ljava/lang/String;", "getMinVersion", "()J", "description", "getDescription", "getPackageVersion", "(Landroid/content/Context;)Ljava/lang/Long;", "isApplicable", "isMet", "toString", "Companion", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SdkPackageRequirement extends SdkRequirement {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String zza;
    private final long zzb;
    private final Function1 zzc;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement$Companion;", "", "<init>", "()V", "isChinaEdition", "", "context", "Landroid/content/Context;", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @JvmStatic
        public final boolean zza(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new zzfyl(context).zza();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public SdkPackageRequirement(String packageName, long j, Function1<? super Context, Boolean> isPackageRequired) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(isPackageRequired, "isPackageRequired");
        this.zza = packageName;
        this.zzb = j;
        this.zzc = isPackageRequired;
    }

    @JvmStatic
    public static final boolean isChinaEdition(Context context) {
        return INSTANCE.zza(context);
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public String getDescription() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        long j = this.zzb;
        StringBuilder sb = new StringBuilder(length + 41 + String.valueOf(j).length());
        sb.append("Requires package ");
        sb.append(str);
        sb.append(" to be at least version ");
        sb.append(j);
        return sb.toString();
    }

    /* renamed from: getMinVersion, reason: from getter */
    public final long getZzb() {
        return this.zzb;
    }

    /* renamed from: getPackageName, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    public final Long getPackageVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Long.valueOf(context.getPackageManager().getPackageInfo(this.zza, 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            String[] strArr = zzb.zza;
            if (!Log.isLoggable(strArr[0], 5)) {
                return null;
            }
            for (String str : StringsKt.chunked("Could not find package: ".concat(String.valueOf(e.getMessage())), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
            return null;
        }
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public boolean isApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((Boolean) this.zzc.invoke(context)).booleanValue();
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public boolean isMet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long packageVersion = getPackageVersion(context);
        if (packageVersion != null) {
            if (packageVersion.longValue() >= this.zzb) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        long j = this.zzb;
        StringBuilder sb = new StringBuilder(length + 24 + String.valueOf(j).length() + 1);
        sb.append("SdkPackageRequirement(");
        sb.append(str);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ SdkPackageRequirement(String str, long j, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? zza.zza : function1);
    }
}
