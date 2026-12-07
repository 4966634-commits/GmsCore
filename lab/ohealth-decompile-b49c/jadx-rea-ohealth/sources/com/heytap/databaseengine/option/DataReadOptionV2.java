package com.heytap.databaseengine.option;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00013B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R.\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0015\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010\u0019R$\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/heytap/databaseengine/option/DataReadOptionV2;", "Lcom/heytap/databaseengine/option/DataReadOption;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "readConfig", "Ljava/util/Map;", "getReadConfig", "()Ljava/util/Map;", "setReadConfig", "(Ljava/util/Map;)V", "", "readValidCountData", "Z", "getReadValidCountData", "()Z", "setReadValidCountData", "(Z)V", "", "deviceCategoryList", "Ljava/util/List;", "getDeviceCategoryList", "()Ljava/util/List;", "setDeviceCategoryList", "(Ljava/util/List;)V", "readCondition", "getReadCondition", "setReadCondition", "", "intConditionArray", "[I", "getIntConditionArray", "()[I", "setIntConditionArray", "([I)V", "CREATOR", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DataReadOptionV2 extends DataReadOption implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private List<String> deviceCategoryList;

    @Nullable
    private int[] intConditionArray;

    @NotNull
    private Map<String, String> readCondition;

    @NotNull
    private Map<Integer, Integer> readConfig;
    private boolean readValidCountData;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/databaseengine/option/DataReadOptionV2$a;", "Landroid/os/Parcelable$Creator;", "Lcom/heytap/databaseengine/option/DataReadOptionV2;", "<init>", "()V", "Landroid/os/Parcel;", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Parcel;)Lcom/heytap/databaseengine/option/DataReadOptionV2;", "", "size", "", "b", "(I)[Lcom/heytap/databaseengine/option/DataReadOptionV2;", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengine.option.DataReadOptionV2$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<DataReadOptionV2> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DataReadOptionV2 createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new DataReadOptionV2(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DataReadOptionV2[] newArray(int size) {
            return new DataReadOptionV2[size];
        }

        public Companion() {
        }
    }

    public DataReadOptionV2() {
        this.readConfig = new HashMap();
        this.readCondition = new HashMap();
    }

    @Override // com.heytap.databaseengine.option.DataReadOption, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final List<String> getDeviceCategoryList() {
        return this.deviceCategoryList;
    }

    @Nullable
    public final int[] getIntConditionArray() {
        return this.intConditionArray;
    }

    @NotNull
    public final Map<String, String> getReadCondition() {
        return this.readCondition;
    }

    @NotNull
    public final Map<Integer, Integer> getReadConfig() {
        return this.readConfig;
    }

    public final boolean getReadValidCountData() {
        return this.readValidCountData;
    }

    public final void setDeviceCategoryList(@Nullable List<String> list) {
        this.deviceCategoryList = list;
    }

    public final void setIntConditionArray(@Nullable int[] iArr) {
        this.intConditionArray = iArr;
    }

    public final void setReadCondition(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.readCondition = map;
    }

    public final void setReadConfig(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.readConfig = map;
    }

    public final void setReadValidCountData(boolean z) {
        this.readValidCountData = z;
    }

    @Override // com.heytap.databaseengine.option.DataReadOption
    @NotNull
    public String toString() {
        return "DataReadOptionV2(readConfig=" + this.readConfig + ", readValidCountData=" + this.readValidCountData + ", deviceCategoryList=" + this.deviceCategoryList + ", readCondition=" + this.readCondition + "， intConditionArray=" + this.intConditionArray + ")";
    }

    @Override // com.heytap.databaseengine.option.DataReadOption, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeInt(this.readConfig.size());
        for (Map.Entry<Integer, Integer> entry : this.readConfig.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            dest.writeValue(Integer.valueOf(iIntValue));
            dest.writeValue(Integer.valueOf(iIntValue2));
        }
        dest.writeByte(this.readValidCountData ? (byte) 1 : (byte) 0);
        dest.writeStringList(this.deviceCategoryList);
        dest.writeInt(this.readCondition.size());
        for (Map.Entry<String, String> entry2 : this.readCondition.entrySet()) {
            String key = entry2.getKey();
            String value = entry2.getValue();
            dest.writeValue(key);
            dest.writeValue(value);
        }
        dest.writeIntArray(this.intConditionArray);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataReadOptionV2(@NotNull Parcel in) {
        super(in);
        Intrinsics.checkNotNullParameter(in, "in");
        this.readConfig = new HashMap();
        this.readCondition = new HashMap();
        int i = in.readInt();
        this.readConfig = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            Class cls = Integer.TYPE;
            Object value = in.readValue(cls.getClassLoader());
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) value;
            num.intValue();
            Object value2 = in.readValue(cls.getClassLoader());
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Int");
            Integer num2 = (Integer) value2;
            num2.intValue();
            Map<Integer, Integer> map = this.readConfig;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type java.util.HashMap<kotlin.Int, kotlin.Int>");
            ((HashMap) map).put(num, num2);
        }
        this.readValidCountData = in.readByte() != 0;
        this.deviceCategoryList = in.createStringArrayList();
        int i3 = in.readInt();
        this.readCondition = new HashMap(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            Object value3 = in.readValue(String.class.getClassLoader());
            Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.String");
            Object value4 = in.readValue(String.class.getClassLoader());
            Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.String");
            Map<String, String> map2 = this.readCondition;
            Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            ((HashMap) map2).put((String) value3, (String) value4);
        }
        this.intConditionArray = in.createIntArray();
    }
}
