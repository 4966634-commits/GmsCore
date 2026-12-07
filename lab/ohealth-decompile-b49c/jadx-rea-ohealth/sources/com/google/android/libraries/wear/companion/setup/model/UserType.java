package com.google.android.libraries.wear.companion.setup.model;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/UserType;", "", "<init>", "(Ljava/lang/String;I)V", "SUPERVISED_CHILD", "DEFAULT", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UserType {
    public static final UserType DEFAULT;
    public static final UserType SUPERVISED_CHILD;
    private static final /* synthetic */ UserType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        UserType userType = new UserType("SUPERVISED_CHILD", 0);
        SUPERVISED_CHILD = userType;
        UserType userType2 = new UserType("DEFAULT", 1);
        DEFAULT = userType2;
        UserType[] userTypeArr = {userType, userType2};
        zza = userTypeArr;
        zzb = EnumEntriesKt.enumEntries(userTypeArr);
    }

    private UserType(String str, int i) {
    }

    public static EnumEntries<UserType> getEntries() {
        return zzb;
    }

    public static UserType valueOf(String str) {
        return (UserType) Enum.valueOf(UserType.class, str);
    }

    public static UserType[] values() {
        return (UserType[]) zza.clone();
    }
}
