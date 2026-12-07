package com.google.android.clockwork.companion.partnerapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.clockwork.companion.partnerapi.AutoValue_AppNotificationConfig;

/* loaded from: classes5.dex */
public abstract class AppNotificationConfig implements Parcelable {
    static final Parcelable.Creator<AppNotificationConfig> CREATOR = new a();

    public class a implements Parcelable.Creator<AppNotificationConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppNotificationConfig createFromParcel(Parcel parcel) {
            return AppNotificationConfig.newBuilder().e(parcel.readString()).b(parcel.readString()).c(parcel.readInt() == 1).d(parcel.readInt()).a();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppNotificationConfig[] newArray(int i) {
            return new AppNotificationConfig[i];
        }
    }

    public static abstract class b {
        public abstract AppNotificationConfig a();

        public abstract b b(String str);

        public abstract b c(boolean z);

        public abstract b d(int i);

        public abstract b e(String str);
    }

    public static b newBuilder() {
        return new AutoValue_AppNotificationConfig.b().c(false).b("");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract String getAppName();

    public abstract boolean getCanChangeMuteSetting();

    public abstract int getNotificationStatus();

    public abstract String getPackageName();

    public abstract b toBuilder();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getPackageName());
        parcel.writeString(getAppName());
        parcel.writeInt(getCanChangeMuteSetting() ? 1 : 0);
        parcel.writeInt(getNotificationStatus());
    }
}
